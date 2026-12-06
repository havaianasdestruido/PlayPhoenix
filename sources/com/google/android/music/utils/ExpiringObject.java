package com.google.android.music.utils;

import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public class ExpiringObject<T> {
    private Clock mClock;
    private T mObject;
    private long mObjectExpirationTimeInMilliseconds;
    private long mTimeToLiveInMilliseconds;

    public ExpiringObject(long timeToLiveInMilliseconds, Clock clock) {
        this.mClock = clock;
        this.mTimeToLiveInMilliseconds = timeToLiveInMilliseconds;
    }

    public synchronized void set(T object) {
        Preconditions.checkNotNull(object);
        this.mObject = object;
        this.mObjectExpirationTimeInMilliseconds = this.mClock.elapsedRealtimeInMilliseconds() + this.mTimeToLiveInMilliseconds;
    }

    public synchronized T get() {
        if (hasExpired()) {
            return null;
        }
        return this.mObject;
    }

    private synchronized boolean hasExpired() {
        return this.mClock.elapsedRealtimeInMilliseconds() > this.mObjectExpirationTimeInMilliseconds;
    }

    public synchronized void clear() {
        this.mObject = null;
        this.mObjectExpirationTimeInMilliseconds = 0L;
    }
}
