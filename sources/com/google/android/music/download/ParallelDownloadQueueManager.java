package com.google.android.music.download;

import android.content.Context;
import android.util.Log;
import com.google.android.music.download.DownloadRequest;
import com.google.android.music.download.DownloadTask;
import com.google.android.music.download.cache.InternalCacheManager;
import com.google.android.music.net.NetworkBandwidthMonitor;
import com.google.android.music.net.NetworkConnectivityManager;
import com.google.android.music.net.NetworkConnectivityMonitor;
import com.google.android.music.net.NetworkPolicyMonitor;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.ThrowingThreadPoolExecutor;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class ParallelDownloadQueueManager<RequestType extends DownloadRequest, TaskType extends DownloadTask> extends BaseDownloadQueueManager<RequestType, TaskType> {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.DOWNLOAD);
    private final Comparator<TaskType> mComparator;
    private final ParallelDownloadQueueManager<RequestType, TaskType>.InternalExecutor mExecutor;

    public ParallelDownloadQueueManager(Context context, NetworkConnectivityMonitor networkConnectivityMonitor, NetworkBandwidthMonitor networkBandwidthMonitor, NetworkPolicyMonitor networkPolicyMonitor, int coreThreads, int maxThreads, NetworkConnectivityManager networkConnectivityManager, InternalCacheManager<RequestType, ? extends DownloadProgress> cacheManager) {
        super(context, networkConnectivityMonitor, networkBandwidthMonitor, networkPolicyMonitor, networkConnectivityManager, cacheManager);
        this.mComparator = new DownloadTaskComparator();
        getWifiLock().setReferenceCounted(false);
        this.mExecutor = new InternalExecutor(coreThreads, maxThreads, 10L, TimeUnit.SECONDS, new PriorityBlockingQueue(10, new Comparator<Runnable>() { // from class: com.google.android.music.download.ParallelDownloadQueueManager.1
            @Override // java.util.Comparator
            public int compare(Runnable lhs, Runnable rhs) {
                return ParallelDownloadQueueManager.this.mComparator.compare((TaskType) ((InternalFutureTask) lhs).getRunnable(), (TaskType) ((InternalFutureTask) rhs).getRunnable());
            }
        }), new ThreadFactoryBuilder().setNameFormat("ParallelDownloadQueueManager worker thread: %d").build(), new ThreadPoolExecutor.AbortPolicy());
    }

    @Override // com.google.android.music.download.BaseDownloadQueueManager
    protected void addTasks(List<TaskType> tasks, int purgePolicy) {
        if (tasks == null || tasks.isEmpty()) {
            if (LOGV) {
                Log.w("ParallelDLQueueManager", "addTasks called with null/empty task list");
                return;
            }
            return;
        }
        this.mExecutor.addTasks(tasks, tasks.get(0).getDownloadRequest().getOwner(), purgePolicy);
    }

    @Override // com.google.android.music.download.DownloadQueueManager
    public void cancelAndPurge(int ownerOrdinal, int purgePolicy) {
        this.mExecutor.purgeTasks(getOwnerFromInt(ownerOrdinal), purgePolicy, null);
    }

    @Override // com.google.android.music.download.DownloadQueueManager
    public void removeRequest(DownloadRequest request) {
        this.mExecutor.cancel((RequestType) request);
    }

    /* loaded from: classes.dex */
    private class InternalExecutor extends ThrowingThreadPoolExecutor {
        private final Object mLock;
        private final Map<TaskType, Future> mTaskToFutureMap;

        public InternalExecutor(int corePoolSize, int maximumPoolSize, long keepAliveTime, TimeUnit unit, BlockingQueue<Runnable> workQueue, ThreadFactory threadFactory, RejectedExecutionHandler handler) {
            super(corePoolSize, maximumPoolSize, keepAliveTime, unit, workQueue, threadFactory, handler);
            this.mLock = new Object();
            this.mTaskToFutureMap = new HashMap();
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        protected void beforeExecute(Thread t, Runnable r) {
            synchronized (this.mLock) {
                ParallelDownloadQueueManager.this.getNetworkConnectivityManager().requestNetworkBlocking();
                maybeAcquireWifiLock();
            }
        }

        @Override // com.google.android.music.utils.ThrowingThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor
        protected void afterExecute(Runnable r, Throwable t) {
            DownloadTask runnable = ((InternalFutureTask) r).getRunnable();
            synchronized (this.mLock) {
                if (!this.mTaskToFutureMap.containsKey(runnable)) {
                    throw new IllegalStateException();
                }
                this.mTaskToFutureMap.remove(runnable);
                if (this.mTaskToFutureMap.isEmpty()) {
                    releaseWiFiLock();
                }
                ParallelDownloadQueueManager.this.getNetworkConnectivityManager().releaseNetwork();
            }
        }

        private void maybeAcquireWifiLock() {
            if (ParallelDownloadQueueManager.this.getNetworkConnectivityMonitor().isWifiConnected()) {
                ParallelDownloadQueueManager.this.getWifiLock().acquire();
            }
        }

        private void releaseWiFiLock() {
            ParallelDownloadQueueManager.this.getWifiLock().release();
        }

        public void addTasks(List<TaskType> newTasks, DownloadRequest.Owner owner, int purgePolicy) {
            synchronized (this.mLock) {
                purgeTasks(owner, purgePolicy, newTasks);
                for (TaskType tasktype : newTasks) {
                    this.mTaskToFutureMap.put(tasktype, submit(tasktype));
                }
            }
        }

        public void purgeTasks(DownloadRequest.Owner owner, int purgePolicy, List<TaskType> newTasks) {
            if (purgePolicy != 0) {
                if (purgePolicy == 1) {
                    for (Map.Entry<TaskType, Future> entry : this.mTaskToFutureMap.entrySet()) {
                        if (entry.getKey().getDownloadRequest().getOwner() == owner) {
                            entry.getKey().cancel();
                            entry.getValue().cancel(true);
                        }
                    }
                } else if (purgePolicy == 2) {
                    int priority = newTasks.get(0).getDownloadRequest().getPriority();
                    for (TaskType tasktype : newTasks) {
                        if (tasktype.getDownloadRequest().getPriority() < priority) {
                            priority = tasktype.getDownloadRequest().getPriority();
                        }
                    }
                    for (TaskType tasktype2 : this.mTaskToFutureMap.keySet()) {
                        if (tasktype2.getDownloadRequest().getOwner() == owner && tasktype2.getDownloadRequest().getPriority() >= priority) {
                            this.mTaskToFutureMap.get(tasktype2).cancel(true);
                        }
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
        }

        @Override // java.util.concurrent.AbstractExecutorService
        protected <T> RunnableFuture<T> newTaskFor(Runnable command, T result) {
            return new InternalFutureTask(ParallelDownloadQueueManager.this, (DownloadTask) command, result);
        }

        public void cancel(RequestType request) {
            synchronized (this.mLock) {
                Iterator<TaskType> it = this.mTaskToFutureMap.keySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    TaskType next = it.next();
                    if (next.getDownloadRequest().equals(request)) {
                        this.mTaskToFutureMap.get(next).cancel(true);
                        break;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class InternalFutureTask<V> extends FutureTask<V> {
        private final TaskType mRunnable;

        public InternalFutureTask(final ParallelDownloadQueueManager this$0, TaskType runnable, V result) {
            super(runnable, result);
            this.mRunnable = runnable;
        }

        public TaskType getRunnable() {
            return this.mRunnable;
        }
    }
}
