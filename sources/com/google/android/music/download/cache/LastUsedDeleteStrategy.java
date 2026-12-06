package com.google.android.music.download.cache;

import android.content.Context;
import android.database.Cursor;
import com.google.android.music.log.Log;
import com.google.android.music.store.Store;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;
import java.io.File;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/* loaded from: classes.dex */
abstract class LastUsedDeleteStrategy extends BaseDeletionStrategy {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.DOWNLOAD);

    protected abstract void deleteFromDatabase(String deleteId);

    protected abstract Cursor getLeastRecentlyUsedCacheFiles(CacheLocation cacheLocation, Set<String> blackListedIds);

    protected abstract File resolvePath(Context context, String localCopyPath, int localCopyStorageType, UUID volUuid);

    public LastUsedDeleteStrategy(Context context, FileSystem fileSystem, Store store) {
        super(context, fileSystem, store);
    }

    @Override // com.google.android.music.download.cache.DeletionStrategy
    public boolean createSpace(final long requiredSpace, CacheLocation cacheLocation, FilteredFileDeleter fileDeleter) {
        HashSet hashSet = new HashSet();
        long j = 0;
        long j2 = 0;
        while (true) {
            int i = 0;
            int i2 = 3;
            if (j2 < requiredSpace) {
                Cursor leastRecentlyUsedCacheFiles = getLeastRecentlyUsedCacheFiles(cacheLocation, hashSet);
                if (leastRecentlyUsedCacheFiles == null) {
                    break;
                }
                try {
                    if (leastRecentlyUsedCacheFiles.getCount() == 0) {
                        break;
                    }
                    while (j2 < requiredSpace && leastRecentlyUsedCacheFiles.moveToNext()) {
                        String string = leastRecentlyUsedCacheFiles.getString(i);
                        UUID uuid = null;
                        if (!leastRecentlyUsedCacheFiles.isNull(i2)) {
                            uuid = MusicUtils.getUUIDFromString(leastRecentlyUsedCacheFiles.getString(i2));
                        }
                        File resolvePath = resolvePath(getContext(), leastRecentlyUsedCacheFiles.getString(1), leastRecentlyUsedCacheFiles.getInt(2), uuid);
                        if (resolvePath != null && resolvePath.exists()) {
                            long length = getFileSystem().getLength(resolvePath);
                            if (length > j) {
                                if (LOGV) {
                                    String valueOf = String.valueOf(resolvePath.getAbsolutePath());
                                    Log.i("MusicCache", valueOf.length() != 0 ? "About to delete local file for: ".concat(valueOf) : new String("About to delete local file for: "));
                                }
                                if (getFileSystem().delete(resolvePath)) {
                                    deleteFromDatabase(string);
                                    j2 += length;
                                } else {
                                    hashSet.add(string);
                                    if (LOGV) {
                                        String valueOf2 = String.valueOf(resolvePath.getAbsolutePath());
                                        Log.w("MusicCache", valueOf2.length() != 0 ? "Failed to delete local file: ".concat(valueOf2) : new String("Failed to delete local file: "));
                                    }
                                }
                            }
                        }
                        j = 0;
                        i = 0;
                        i2 = 3;
                    }
                    IOUtils.safeClose(leastRecentlyUsedCacheFiles);
                    j = 0;
                } finally {
                    IOUtils.safeClose(leastRecentlyUsedCacheFiles);
                }
            } else {
                break;
            }
        }
        if (j2 >= requiredSpace) {
            return true;
        }
        Log.w("MusicCache", String.format("Could not create enough space in %s requiredSpace=%d recoveredSize=%d", cacheLocation, Long.valueOf(requiredSpace), Long.valueOf(j2)));
        return false;
    }
}
