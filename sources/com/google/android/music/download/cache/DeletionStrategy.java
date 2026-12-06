package com.google.android.music.download.cache;

/* loaded from: classes.dex */
public interface DeletionStrategy {
    boolean createSpace(long space, CacheLocation location, FilteredFileDeleter fileDeleter);
}
