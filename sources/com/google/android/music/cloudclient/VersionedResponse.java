package com.google.android.music.cloudclient;

import com.google.android.music.cache.VersionedEntry;

/* loaded from: classes.dex */
public abstract class VersionedResponse<T> {
    public abstract long fetchTime();

    public abstract boolean isExpired();

    public abstract T response();

    public abstract String version();

    public static <T> VersionedResponse<T> create(T object, String version, long fetchTime, boolean isExpired) {
        return new AutoValue_VersionedResponse(object, version, fetchTime, isExpired);
    }

    public static <T> VersionedResponse<T> newFromVersionedEntry(VersionedEntry<T> versionedEntry, long now) {
        return create(versionedEntry.entry().value(), versionedEntry.version(), versionedEntry.entry().creationTime(), versionedEntry.entry().isExpired(now));
    }
}
