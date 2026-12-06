package com.google.android.music.download;

import com.google.android.music.download.DownloadRequest;
import com.google.android.music.download.DownloadTask;
import com.google.android.music.log.Log;
import com.google.android.music.utils.DebugUtils;
import java.util.AbstractQueue;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class DownloadQueue<TaskType extends DownloadTask> {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.DOWNLOAD);
    private TaskType mCurrentTask;
    private final Thread mDownloadThread;
    private final AbstractQueue<TaskType> mQueue;
    private final Object mQueueLock;

    DownloadQueue() {
        this.mQueueLock = new Object();
        this.mQueue = new PriorityQueue(10, new DownloadTaskComparator());
        this.mDownloadThread = null;
    }

    public DownloadQueue(Thread downloadThread) {
        this.mQueueLock = new Object();
        this.mQueue = new PriorityQueue(10, new DownloadTaskComparator());
        if (downloadThread == null) {
            throw new IllegalArgumentException("The download thread passed is null");
        }
        this.mDownloadThread = downloadThread;
    }

    public boolean addTasks(List<TaskType> tasks, int purgePolicy) {
        if (tasks == null || tasks.size() == 0) {
            if (LOGV) {
                Log.w("DownloadQueue", "addTasks: Empty list of tasks provided");
            }
            return false;
        }
        DownloadRequest.Owner owner = tasks.get(0).getDownloadRequest().getOwner();
        synchronized (this.mQueueLock) {
            purgeTasks(owner, purgePolicy, tasks);
            for (TaskType tasktype : tasks) {
                this.mQueue.add(tasktype);
            }
            TaskType peek = this.mQueue.peek();
            if (peek != null && this.mCurrentTask != null && peek.getDownloadRequest().getPriority() <= this.mCurrentTask.getDownloadRequest().getPriority()) {
                if (this.mCurrentTask.upgrade(peek)) {
                    this.mQueue.poll();
                } else if (purgePolicy != 2) {
                    cancelCurrentTask();
                }
            }
            if (LOGV) {
                Log.d("DownloadQueue", String.format("addTasks: queue=%s", queueToString(this.mQueue)));
            }
            this.mQueueLock.notifyAll();
        }
        return true;
    }

    public void cancelAndPurge(DownloadRequest.Owner owner, int purgePolicy) {
        if (LOGV) {
            Log.d("DownloadQueue", String.format("cancelAndPurge: owner=%s, policy=%d", owner, Integer.valueOf(purgePolicy)));
        }
        synchronized (this.mQueueLock) {
            if (this.mCurrentTask != null && this.mCurrentTask.getDownloadRequest().getOwner() == owner && purgePolicy != 2) {
                cancelCurrentTask();
            }
            purgeTasks(owner, purgePolicy, null);
            this.mQueueLock.notifyAll();
        }
    }

    public void removeRequest(DownloadRequest request) {
        if (LOGV) {
            String valueOf = String.valueOf(request);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 15);
            sb.append("removeRequest: ");
            sb.append(valueOf);
            Log.d("DownloadQueue", sb.toString());
        }
        synchronized (this.mQueueLock) {
            if (this.mCurrentTask != null && this.mCurrentTask.getDownloadRequest().equals(request)) {
                cancelCurrentTask();
            }
            Iterator<TaskType> it = this.mQueue.iterator();
            while (it.hasNext()) {
                if (it.next().getDownloadRequest().equals(request)) {
                    it.remove();
                }
            }
            this.mQueueLock.notifyAll();
        }
    }

    private void purgeTasks(DownloadRequest.Owner owner, int purgePolicy, List<TaskType> tasks) {
        if (purgePolicy == 1) {
            Iterator<TaskType> it = this.mQueue.iterator();
            while (it.hasNext()) {
                if (it.next().getDownloadRequest().getOwner() == owner) {
                    it.remove();
                }
            }
        } else if (purgePolicy == 2) {
            if (tasks != null && tasks.size() > 0) {
                int priority = tasks.get(0).getDownloadRequest().getPriority();
                for (TaskType tasktype : tasks) {
                    if (tasktype.getDownloadRequest().getPriority() < priority) {
                        priority = tasktype.getDownloadRequest().getPriority();
                    }
                }
                Iterator<TaskType> it2 = this.mQueue.iterator();
                while (it2.hasNext()) {
                    TaskType next = it2.next();
                    if (next.getDownloadRequest().getOwner() == owner && next.getDownloadRequest().getPriority() >= priority) {
                        it2.remove();
                    }
                }
                return;
            }
            Iterator<TaskType> it3 = this.mQueue.iterator();
            while (it3.hasNext()) {
                if (it3.next().getDownloadRequest().getOwner() == owner) {
                    it3.remove();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public TaskType getNextTask() throws InterruptedException {
        synchronized (this.mQueueLock) {
            while (this.mQueue.size() == 0) {
                if (LOGV) {
                    Log.d("DownloadQueue", "getNextTask(): wait");
                }
                this.mQueueLock.wait();
            }
            TaskType poll = this.mQueue.poll();
            this.mCurrentTask = poll;
            if (LOGV) {
                Log.d("DownloadQueue", String.format("currentTask=%s mQueue.size=%d queue=%s", poll, Integer.valueOf(this.mQueue.size()), queueToString(this.mQueue)));
            }
        }
        return this.mCurrentTask;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void clearCurrentTask() {
        if (LOGV) {
            Log.d("DownloadQueue", "clearCurrentTask");
        }
        synchronized (this.mQueueLock) {
            this.mCurrentTask = null;
        }
    }

    private void cancelCurrentTask() {
        TaskType tasktype = this.mCurrentTask;
        if (tasktype == null) {
            return;
        }
        if (LOGV) {
            String valueOf = String.valueOf(tasktype);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 19);
            sb.append("Canceling current: ");
            sb.append(valueOf);
            Log.d("DownloadQueue", sb.toString());
        }
        this.mCurrentTask.cancel();
        this.mCurrentTask = null;
        Thread thread = this.mDownloadThread;
        if (thread != null) {
            thread.interrupt();
        }
    }

    static <TaskType extends DownloadTask> String queueToString(AbstractQueue<TaskType> queue) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Iterator<TaskType> it = queue.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append(", ");
        }
        int length = sb.length();
        if (length > 2) {
            sb.delete(length - 2, length);
        }
        sb.append("]");
        return sb.toString();
    }
}
