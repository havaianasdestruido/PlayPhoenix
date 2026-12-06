package com.google.android.music.download.cache;

import com.google.android.music.store.Store;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ArtFillUpToLimitCacheStrategy extends FillUpToLimitCacheStrategy {
    public ArtFillUpToLimitCacheStrategy(FileSystem fileSystem, Store store, float percentToUse, long maxSizeToUse, long minSizeToLeaveFree) {
        super(fileSystem, store, percentToUse, maxSizeToUse, minSizeToLeaveFree);
    }

    @Override // com.google.android.music.download.cache.FillUpToLimitCacheStrategy
    protected long getTotalCachedSize() {
        return getStore().getTotalCachedArtSizeBytes();
    }
}
