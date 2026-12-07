package com.google.android.music.download.cache;

import com.google.android.music.store.Store;

/* loaded from: classes.dex */
abstract class FillUpToLimitCacheStrategy extends BaseCacheStrategy {
    private final long mMaxSizeToUse;
    private final long mMinSizeToLeaveFree;
    private final float mPercentToUse;

    protected abstract long getTotalCachedSize();

    public FillUpToLimitCacheStrategy(FileSystem fileSystem, Store store, float percentToUse, long maxSizeToUse, long minSizeToLeaveFree) {
        super(store, fileSystem);
        this.mMaxSizeToUse = maxSizeToUse;
        this.mPercentToUse = percentToUse;
        this.mMinSizeToLeaveFree = minSizeToLeaveFree;
    }

    @Override // com.google.android.music.download.cache.CacheStrategy
    public long checkRequiredSpace(long fileSize, CacheLocation location, boolean auto) throws OutOfSpaceException {
        long totalCachedSize = getTotalCachedSize();
        long checkMaxSize = checkMaxSize(fileSize, location, totalCachedSize);
        long checkPercentageUsed = checkPercentageUsed(fileSize, location, totalCachedSize);
        long checkMinFree = checkMinFree(fileSize, location, totalCachedSize);
        long max = Math.max(Math.max(checkMaxSize, checkMinFree), checkPercentageUsed);
        if (auto && max > 0 && (checkMinFree > 0 || checkPercentageUsed > 0)) {
            StringBuilder sb = new StringBuilder(177);
            sb.append("Cannot auto-cache because cache cannot reach its max size. Needed by max: ");
            sb.append(checkMaxSize);
            sb.append(". Needed by min-free: ");
            sb.append(checkMinFree);
            sb.append(". Needed by percent: ");
            sb.append(checkPercentageUsed);
            throw new OutOfSpaceException(sb.toString());
        }
        return max;
    }

    private long checkMaxSize(long fileSize, CacheLocation location, long cacheUsedSize) {
        long j = this.mMaxSizeToUse;
        if (j == -1) {
            return 0L;
        }
        long j2 = cacheUsedSize + fileSize;
        if (j2 > j) {
            return j2 - j;
        }
        return 0L;
    }

    private long checkPercentageUsed(long fileSize, CacheLocation location, long cacheUsedSize) {
        if (this.mPercentToUse == -1.0f) {
            return 0L;
        }
        long j = cacheUsedSize + fileSize;
        long totalSpace = (long) (((float) getFileSystem().getTotalSpace(location.getPath())) * this.mPercentToUse);
        if (j > totalSpace) {
            return j - totalSpace;
        }
        return 0L;
    }

    private long checkMinFree(long fileSize, CacheLocation location, long cacheUsedSize) {
        long j = this.mMinSizeToLeaveFree;
        if (j == -1) {
            j = 0;
        }
        long freeSpace = getFileSystem().getFreeSpace(location.getPath());
        if (freeSpace < j) {
            return (j - freeSpace) + fileSize;
        }
        long j2 = freeSpace - j;
        if (fileSize <= j2) {
            return 0L;
        }
        return fileSize - j2;
    }
}
