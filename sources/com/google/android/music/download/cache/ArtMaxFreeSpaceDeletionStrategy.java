package com.google.android.music.download.cache;

import android.content.Context;
import android.database.Cursor;
import com.google.android.music.store.Store;
import java.io.File;
import java.util.UUID;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ArtMaxFreeSpaceDeletionStrategy extends MaxFreeSpaceDeletionStrategy {
    public ArtMaxFreeSpaceDeletionStrategy(Context context, FileSystem fileSys, Store store) {
        super(context, fileSys, store);
    }

    @Override // com.google.android.music.download.cache.MaxFreeSpaceDeletionStrategy
    protected Cursor getDeletableFiles(CacheLocation cac) {
        return getStore().getLeastRecentlyUsedArtCacheFiles(0, null);
    }

    @Override // com.google.android.music.download.cache.MaxFreeSpaceDeletionStrategy
    protected File resolvePath(Context context, String localCopyPath, int localCopyStorageType, UUID volUuid) {
        return CacheUtils.resolveArtPath(context, localCopyPath, localCopyStorageType, volUuid);
    }

    @Override // com.google.android.music.download.cache.MaxFreeSpaceDeletionStrategy
    protected void deleteFromDatabase(String deleteId) {
        getStore().deleteArtwork(deleteId);
    }
}
