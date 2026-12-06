package com.google.android.music.utils;

import android.support.v4.util.LruCache;
import android.text.TextUtils;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public class ExpiringCache<V> {
    private final LruCache<String, Entry<V>> mCache;
    private Clock mClock;
    private long mDefaultTimeToLiveInMilliseconds;
    public static long NEVER_EXPIRES = -1;
    public static long EXPIRED_EXPIRATION_ELAPSED_REALTIME_MILLIS = 0;

    /* loaded from: classes2.dex */
    public static abstract class Entry<T> {
        public abstract boolean allowStale();

        public abstract long getExpirationTimeInElapsedRealtimeMilliseconds();

        public abstract T getObject();

        public boolean isExpired(Clock clock) {
            return getExpirationTimeInElapsedRealtimeMilliseconds() != ExpiringCache.NEVER_EXPIRES && getExpirationTimeInElapsedRealtimeMilliseconds() <= clock.elapsedRealtimeInMilliseconds();
        }

        public static <T> Entry<T> createDisallowStale(T object, long expirationTimeInElapsedRealtimeMilliseconds) {
            return create(object, expirationTimeInElapsedRealtimeMilliseconds, false);
        }

        private static <T> Entry<T> create(T object, long expirationTimeInElapsedRealtimeMilliseconds, boolean allowStale) {
            Preconditions.checkNotNull(object, "ObjectCache does not support caching null objects");
            boolean z = expirationTimeInElapsedRealtimeMilliseconds >= ExpiringCache.NEVER_EXPIRES;
            StringBuilder sb = new StringBuilder(77);
            sb.append("Invalid value for expirationTimeInMillisecondsSinceBoot: ");
            sb.append(expirationTimeInElapsedRealtimeMilliseconds);
            Preconditions.checkArgument(z, sb.toString());
            return new AutoValue_ExpiringCache_Entry(object, expirationTimeInElapsedRealtimeMilliseconds, allowStale);
        }
    }

    public ExpiringCache(int capacity, long defaultTimeToLiveInMilliseconds, Clock clock) {
        this.mCache = new LruCache<>(capacity);
        this.mClock = clock;
        this.mDefaultTimeToLiveInMilliseconds = defaultTimeToLiveInMilliseconds;
    }

    public void add(String key, V object) {
        add(key, object, this.mDefaultTimeToLiveInMilliseconds);
    }

    public void add(String key, V object, long timeToLiveInMilliseconds) {
        assertValidKey(key);
        synchronized (this.mCache) {
            this.mCache.put(key, Entry.createDisallowStale(object, getExpirationTimeInElapsedRealtimeMilliseconds(timeToLiveInMilliseconds)));
        }
    }

    public void remove(String key) {
        assertValidKey(key);
        synchronized (this.mCache) {
            this.mCache.remove(key);
        }
    }

    public V get(String key) {
        assertValidKey(key);
        Entry<V> entry = getEntry(key);
        if (entry == null) {
            return null;
        }
        return entry.getObject();
    }

    public Entry<V> getEntry(String key) {
        assertValidKey(key);
        synchronized (this.mCache) {
            Entry<V> entry = this.mCache.get(key);
            if (entry == null) {
                return null;
            }
            if (!entry.isExpired(this.mClock) || entry.allowStale()) {
                return entry;
            }
            this.mCache.remove(key);
            return null;
        }
    }

    public void clear() {
        synchronized (this.mCache) {
            this.mCache.evictAll();
        }
    }

    private void assertValidKey(String key) throws IllegalArgumentException {
        if (TextUtils.isEmpty(key)) {
            throw new IllegalArgumentException("Cache key was null or empty");
        }
    }

    private long getExpirationTimeInElapsedRealtimeMilliseconds(long timeToLiveInMilliseconds) {
        long j = NEVER_EXPIRES;
        if (timeToLiveInMilliseconds == j) {
            return j;
        }
        return this.mClock.elapsedRealtimeInMilliseconds() + timeToLiveInMilliseconds;
    }
}
