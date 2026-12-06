package com.google.android.music.sync.common;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes2.dex */
public class ClosableBlockingQueue<E> {
    private final int mCapacity;
    private volatile boolean mIsClosed = false;
    private final Condition mNotEmpty;
    private final Condition mNotFull;
    private final LinkedList<E> mQueue;
    private final ReentrantLock mQueueLock;

    public ClosableBlockingQueue(int capacity) {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.mQueueLock = reentrantLock;
        this.mNotEmpty = reentrantLock.newCondition();
        this.mNotFull = this.mQueueLock.newCondition();
        this.mCapacity = capacity;
        this.mQueue = new LinkedList<>();
    }

    /* loaded from: classes2.dex */
    public static class QueueClosedException extends RuntimeException {
        public QueueClosedException() {
            super("Queue already closed");
        }
    }

    public E take() throws InterruptedException {
        try {
            this.mQueueLock.lock();
            while (this.mQueue.isEmpty() && !this.mIsClosed) {
                try {
                    this.mNotEmpty.await();
                } catch (InterruptedException e) {
                    this.mNotEmpty.signal();
                    throw e;
                }
            }
            if (!this.mQueue.isEmpty()) {
                E removeFirst = this.mQueue.removeFirst();
                this.mNotFull.signal();
                return removeFirst;
            }
            return null;
        } finally {
            this.mQueueLock.unlock();
        }
    }

    public ArrayList<E> take(int n) throws InterruptedException {
        ArrayList<E> arrayList = new ArrayList<>(n > 0 ? n : 1);
        for (int i = 0; i < n; i++) {
            E take = take();
            if (take == null) {
                break;
            }
            arrayList.add(take);
        }
        return arrayList;
    }

    public void put(E element) throws InterruptedException {
        if (element == null) {
            throw null;
        }
        try {
            this.mQueueLock.lock();
            while (this.mQueue.size() >= this.mCapacity && !this.mIsClosed) {
                try {
                    this.mNotFull.await();
                } catch (InterruptedException e) {
                    this.mNotFull.signal();
                    throw e;
                }
            }
            if (this.mIsClosed) {
                throw new QueueClosedException();
            }
            this.mQueue.add(element);
            this.mNotEmpty.signal();
        } finally {
            this.mQueueLock.unlock();
        }
    }

    public void close() {
        try {
            this.mQueueLock.lock();
            this.mIsClosed = true;
            this.mNotEmpty.signalAll();
        } finally {
            this.mQueueLock.unlock();
        }
    }

    public void kill() {
        try {
            this.mQueueLock.lock();
            this.mIsClosed = true;
            this.mQueue.clear();
            this.mNotFull.signalAll();
            this.mNotEmpty.signalAll();
        } finally {
            this.mQueueLock.unlock();
        }
    }
}
