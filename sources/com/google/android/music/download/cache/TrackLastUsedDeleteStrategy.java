package com.google.android.music.download.cache;

import android.content.Context;
import android.database.Cursor;
import com.google.android.music.store.Store;
import java.io.File;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class TrackLastUsedDeleteStrategy extends LastUsedDeleteStrategy {
    public TrackLastUsedDeleteStrategy(Context context, FileSystem fileSystem, Store store) {
        super(context, fileSystem, store);
    }

    @Override // com.google.android.music.download.cache.LastUsedDeleteStrategy
    protected void deleteFromDatabase(String deleteId) {
        getStore().removeFileLocation(Long.parseLong(deleteId));
    }

    @Override // com.google.android.music.download.cache.LastUsedDeleteStrategy
    protected File resolvePath(Context context, String localCopyPath, int localCopyStorageType, UUID volUuid) {
        return CacheUtils.resolveMusicPath(context, localCopyPath, localCopyStorageType, volUuid);
    }

    @Override // com.google.android.music.download.cache.LastUsedDeleteStrategy
    protected Cursor getLeastRecentlyUsedCacheFiles(CacheLocation cacheLocation, Set<String> blacklistedIds) {
        HashSet hashSet;
        if (blacklistedIds != null && blacklistedIds.size() > 0) {
            hashSet = new HashSet();
            for (String str : blacklistedIds) {
                hashSet.add(Long.valueOf(str));
            }
        } else {
            hashSet = null;
        }
        return getStore().getLeastRecentlyUsedMusicCacheFiles(cacheLocation.getSchemaValueForStorageType(), hashSet);
    }
}
