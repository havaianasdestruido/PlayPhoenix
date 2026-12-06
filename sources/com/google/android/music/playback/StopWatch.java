package com.google.android.music.playback;

import android.os.SystemClock;

/* loaded from: classes2.dex */
public class StopWatch {
    private Listener mListener;
    private long mCumulativeTime = 0;
    private long mStart = 0;
    private boolean mIsRunning = false;

    /* loaded from: classes2.dex */
    public interface Listener {
        void onPause(StopWatch watch);

        void onReset(StopWatch watch);

        void onStart(StopWatch watch);
    }

    public void start() {
        Listener listener;
        synchronized (this) {
            if (this.mIsRunning) {
                listener = null;
            } else {
                listener = this.mListener;
                this.mStart = SystemClock.elapsedRealtime();
                this.mIsRunning = true;
            }
        }
        if (listener != null) {
            listener.onStart(this);
        }
    }

    public void pause() {
        Listener listener;
        synchronized (this) {
            if (!this.mIsRunning) {
                listener = null;
            } else {
                listener = this.mListener;
                this.mCumulativeTime += SystemClock.elapsedRealtime() - this.mStart;
                this.mIsRunning = false;
            }
        }
        if (listener != null) {
            listener.onPause(this);
        }
    }

    public synchronized long getTime() {
        if (!this.mIsRunning) {
            return this.mCumulativeTime;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        return this.mCumulativeTime + (elapsedRealtime - this.mStart);
    }

    public void reset() {
        Listener listener;
        synchronized (this) {
            listener = this.mListener;
            this.mCumulativeTime = 0L;
            this.mStart = SystemClock.elapsedRealtime();
        }
        if (listener != null) {
            listener.onReset(this);
        }
    }
}
