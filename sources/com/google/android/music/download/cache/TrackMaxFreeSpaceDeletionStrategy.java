package com.google.android.music.download.cache;

import android.content.Context;
import android.database.Cursor;
import com.google.android.music.store.Store;
import java.io.File;
import java.util.UUID;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class TrackMaxFreeSpaceDeletionStrategy extends MaxFreeSpaceDeletionStrategy {
    public TrackMaxFreeSpaceDeletionStrategy(Context context, FileSystem fileSys, Store store) {
        super(context, fileSys, store);
    }

    @Override // com.google.android.music.download.cache.MaxFreeSpaceDeletionStrategy
    protected Cursor getDeletableFiles(CacheLocation cacheLocation) {
        return getStore().getDeletableMusicFiles(cacheLocation.getSchemaValueForStorageType());
    }

    @Override // com.google.android.music.download.cache.MaxFreeSpaceDeletionStrategy
    protected File resolvePath(Context context, String localCopyPath, int localCopyStorageType, UUID volUuid) {
        return CacheUtils.resolveMusicPath(context, localCopyPath, localCopyStorageType, volUuid);
    }

    @Override // com.google.android.music.download.cache.MaxFreeSpaceDeletionStrategy
    protected void deleteFromDatabase(String deleteId) {
        getStore().removeFileLocation(Long.parseLong(deleteId));
    }
}
