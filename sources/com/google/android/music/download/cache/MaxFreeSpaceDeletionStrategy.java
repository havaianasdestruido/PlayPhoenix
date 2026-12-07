package com.google.android.music.download.cache;

import android.content.Context;
import android.database.Cursor;
import com.google.android.music.store.Store;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;
import java.io.File;
import java.util.UUID;

/* loaded from: classes.dex */
abstract class MaxFreeSpaceDeletionStrategy extends BaseDeletionStrategy {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.DOWNLOAD);

    protected abstract void deleteFromDatabase(String deleteId);

    protected abstract Cursor getDeletableFiles(CacheLocation cacheLocation);

    protected abstract File resolvePath(Context context, String localCopyPath, int localCopyStorageType, UUID volUuid);

    public MaxFreeSpaceDeletionStrategy(Context context, FileSystem fileSys, Store store) {
        super(context, fileSys, store);
    }

    @Override // com.google.android.music.download.cache.DeletionStrategy
    public boolean createSpace(long space, CacheLocation cacheLocation, FilteredFileDeleter fileDeleter) {
        Cursor cursor;
        UUID uuid;
        try {
            cursor = getDeletableFiles(cacheLocation);
            while (cursor.moveToNext()) {
                try {
                    String string = cursor.getString(0);
                    if (cursor.isNull(3)) {
                        uuid = null;
                    } else {
                        uuid = MusicUtils.getUUIDFromString(cursor.getString(3));
                    }
                    if (getFileSystem().delete(resolvePath(getContext(), cursor.getString(1), cursor.getInt(2), uuid))) {
                        deleteFromDatabase(string);
                    }
                } catch (Throwable th) {
                    th = th;
                    IOUtils.safeClose(cursor);
                    throw th;
                }
            }
            IOUtils.safeClose(cursor);
            return space < getFileSystem().getFreeSpace(cacheLocation.getPath());
        } catch (Throwable th2) {
            /* JADX unused: th = th2; */
            cursor = null;
        }
        return false;
    }
}
