package com.google.android.music.download.cache;

import android.content.Context;
import android.database.Cursor;
import com.google.android.music.store.Store;
import java.io.File;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ArtLastUsedDeleteStrategy extends LastUsedDeleteStrategy {
    public ArtLastUsedDeleteStrategy(Context context, FileSystem fileSystem, Store store) {
        super(context, fileSystem, store);
    }

    @Override // com.google.android.music.download.cache.LastUsedDeleteStrategy
    protected void deleteFromDatabase(String deleteId) {
        getStore().deleteArtwork(deleteId);
    }

    @Override // com.google.android.music.download.cache.LastUsedDeleteStrategy
    protected File resolvePath(Context context, String localCopyPath, int localCopyStorageType, UUID volUuid) {
        return CacheUtils.resolveArtPath(context, localCopyPath, localCopyStorageType, volUuid);
    }

    @Override // com.google.android.music.download.cache.LastUsedDeleteStrategy
    protected Cursor getLeastRecentlyUsedCacheFiles(CacheLocation cacheLocation, Set<String> blacklistedIds) {
        return getStore().getLeastRecentlyUsedArtCacheFiles(100, blacklistedIds);
    }
}
