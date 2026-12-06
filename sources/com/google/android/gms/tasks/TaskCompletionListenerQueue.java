package com.google.android.gms.tasks;

import java.util.ArrayDeque;
import java.util.Queue;

/* loaded from: classes.dex */
class TaskCompletionListenerQueue<TResult> {
    private boolean mFlushing;
    private final Object mLock = new Object();
    private Queue<TaskCompletionListener<TResult>> mQueue;

    public void add(TaskCompletionListener<TResult> taskCompletionListener) {
        synchronized (this.mLock) {
            if (this.mQueue == null) {
                this.mQueue = new ArrayDeque();
            }
            this.mQueue.add(taskCompletionListener);
        }
    }

    public void flush(Task<TResult> task) {
        TaskCompletionListener<TResult> poll;
        synchronized (this.mLock) {
            if (this.mQueue != null && !this.mFlushing) {
                this.mFlushing = true;
                while (true) {
                    synchronized (this.mLock) {
                        poll = this.mQueue.poll();
                        if (poll == null) {
                            this.mFlushing = false;
                            return;
                        }
                    }
                    poll.onComplete(task);
                }
            }
        }
    }
}
