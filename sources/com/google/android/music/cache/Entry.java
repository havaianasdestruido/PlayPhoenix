package com.google.android.music.cache;

import com.google.android.music.cache.AutoValue_Entry;

/* loaded from: classes.dex */
public abstract class Entry<T> {

    /* loaded from: classes.dex */
    public static abstract class Builder<T> {
        public abstract Builder<T> accountId(int accountId);

        public abstract Entry<T> build();

        public abstract Builder<T> buildVersion(int buildVersion);

        public abstract Builder<T> creationTime(long creationTime);

        public abstract Builder<T> expirationMilliseconds(long expirationMilliseconds);

        public abstract Builder<T> key(String key);

        public abstract Builder<T> value(T value);
    }

    public abstract int accountId();

    public abstract int buildVersion();

    public abstract long creationTime();

    public abstract long expirationMilliseconds();

    public abstract String key();

    public abstract T value();

    public static <T> Builder<T> newBuilder() {
        return new AutoValue_Entry.Builder();
    }

    public boolean isExpired(long now) {
        return now > creationTime() + expirationMilliseconds();
    }
}
