package com.google.android.music.download.cache;

/* loaded from: classes.dex */
public interface CacheStrategy {
    long checkRequiredSpace(long fileSize, CacheLocation location, boolean auto) throws OutOfSpaceException;
}
