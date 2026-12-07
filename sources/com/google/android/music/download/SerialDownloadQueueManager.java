package com.google.android.music.download;

import android.content.Context;
import com.google.android.music.download.DownloadRequest;
import com.google.android.music.download.DownloadTask;
import com.google.android.music.download.cache.InternalCacheManager;
import com.google.android.music.log.Log;
import com.google.android.music.net.NetworkBandwidthMonitor;
import com.google.android.music.net.NetworkConnectivityManager;
import com.google.android.music.net.NetworkConnectivityMonitor;
import com.google.android.music.net.NetworkPolicyMonitor;
import com.google.android.music.utils.DebugUtils;
import java.util.List;

/* loaded from: classes.dex */
abstract class SerialDownloadQueueManager<RequestType extends DownloadRequest, TaskType extends DownloadTask> extends BaseDownloadQueueManager<RequestType, TaskType> {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.DOWNLOAD);
    private final DownloadQueue<TaskType> mDownloadQueue;
    private final Thread mDownloadThread;

    public SerialDownloadQueueManager(Context context, NetworkConnectivityMonitor networkConnectivityMonitor, NetworkBandwidthMonitor networkBandwidthMonitor, NetworkPolicyMonitor networkPolicyMonitor, NetworkConnectivityManager networkConnectivityManager, InternalCacheManager<RequestType, ? extends DownloadProgress> cacheManager) {
        super(context, networkConnectivityMonitor, networkBandwidthMonitor, networkPolicyMonitor, networkConnectivityManager, cacheManager);
        this.mDownloadThread = new Thread("DownloadThread") { // from class: com.google.android.music.download.SerialDownloadQueueManager.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                DownloadTask downloadTask = null;
                while (true) {
                    if (SerialDownloadQueueManager.this.isShutdown()) {
                        break;
                    }
                    try {
                        SerialDownloadQueueManager.this.mDownloadQueue.clearCurrentTask();
                        Thread.interrupted();
                        downloadTask = null;
                        try {
                            downloadTask = SerialDownloadQueueManager.this.mDownloadQueue.getNextTask();
                        } catch (InterruptedException e) {
                            if (SerialDownloadQueueManager.LOGV) {
                                Log.d("SerialDwnldQueueManager", "Interrupted:", e);
                            }
                        }
                    } catch (Throwable th) {
                        Log.w("SerialDwnldQueueManager", "Unhandled exception: ", th);
                    }
                    if (SerialDownloadQueueManager.this.isShutdown()) {
                        if (SerialDownloadQueueManager.LOGV) {
                            Log.d("SerialDwnldQueueManager", "Shutting down");
                        }
                    } else if (downloadTask != null) {
                        if (!Thread.interrupted()) {
                            SerialDownloadQueueManager.this.runTask(downloadTask);
                        } else if (SerialDownloadQueueManager.this.isShutdown()) {
                            if (SerialDownloadQueueManager.LOGV) {
                                Log.d("SerialDwnldQueueManager", "We have a task but need to shutdown");
                            }
                        } else {
                            SerialDownloadQueueManager.this.mDownloadQueue.clearCurrentTask();
                        }
                    }
                }
                if (SerialDownloadQueueManager.LOGV) {
                    boolean isShutdown = SerialDownloadQueueManager.this.isShutdown();
                    StringBuilder sb = new StringBuilder(41);
                    sb.append("Download thread finished: mShutdown=");
                    sb.append(isShutdown);
                    Log.d("SerialDwnldQueueManager", sb.toString());
                }
            }
        };
        getWifiLock().setReferenceCounted(false);
        this.mDownloadQueue = new DownloadQueue<>(this.mDownloadThread);
        this.mDownloadThread.start();
    }

    @Override // com.google.android.music.download.BaseDownloadQueueManager
    protected void addTasks(List<TaskType> tasks, int purgePolicy) {
        this.mDownloadQueue.addTasks(tasks, purgePolicy);
    }

    @Override // com.google.android.music.download.DownloadQueueManager
    public void cancelAndPurge(int ownerOrdinal, int purgePolicy) {
        this.mDownloadQueue.cancelAndPurge(getOwnerFromInt(ownerOrdinal), purgePolicy);
    }

    @Override // com.google.android.music.download.DownloadQueueManager
    public void removeRequest(DownloadRequest request) {
        this.mDownloadQueue.removeRequest(request);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void runTask(DownloadTask task) {
        try {
            getNetworkConnectivityManager().requestNetworkBlocking();
            if (getNetworkConnectivityMonitor().isWifiConnected()) {
                getWifiLock().acquire();
            }
            task.run();
        } finally {
            getWifiLock().release();
            getNetworkConnectivityManager().releaseNetwork();
        }
    }
}
