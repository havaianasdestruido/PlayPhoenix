package com.google.android.music.store.upgrades;

import android.content.Context;
import android.database.Cursor;
import android.provider.MediaStore;
import android.support.v4.util.Pair;
import android.text.TextUtils;
import com.google.android.music.download.cache.CacheLocation;
import com.google.android.music.download.cache.CacheLocationManager;
import com.google.android.music.store.DatabaseUpgrade;
import com.google.android.music.store.DatabaseWrapper;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.PermissionUtils;
import java.util.Map;
import java.util.UUID;

/* loaded from: classes2.dex */
public class MusicDatabaseUpgradeV145 implements DatabaseUpgrade {
    private final CacheLocationManager mCacheLocationManager;
    private final Context mContext;

    public MusicDatabaseUpgradeV145(Context context, CacheLocationManager cacheLocationManager) {
        this.mContext = context;
        this.mCacheLocationManager = cacheLocationManager;
    }

    @Override // com.google.android.music.store.DatabaseUpgrade
    public int getVersion() {
        return 145;
    }

    @Override // com.google.android.music.store.DatabaseUpgrade
    public void upgrade(DatabaseWrapper db) {
        ColumnIndexableCursor rawQuery;
        Pair<UUID, String> uuidAndRelativePath;
        addNewColumns(db);
        if (PermissionUtils.checkReadStoragePermission(this.mContext) && (rawQuery = db.rawQuery("SELECT DISTINCT MUSIC.SourceId, MUSIC.Id FROM MUSIC JOIN LISTITEMS ON MUSIC.Id=MusicId WHERE LocalCopyType=300", null)) != null) {
            while (rawQuery.moveToNext()) {
                try {
                    String absolutePath = getAbsolutePath(rawQuery.getInt(0));
                    if (!TextUtils.isEmpty(absolutePath) && (uuidAndRelativePath = getUuidAndRelativePath(absolutePath)) != null) {
                        updateSideloadedLocationAndUuid(db, rawQuery.getInt(1), uuidAndRelativePath.first, uuidAndRelativePath.second);
                    }
                } finally {
                    IOUtils.safeClose(rawQuery);
                }
            }
        }
    }

    private void updateSideloadedLocationAndUuid(DatabaseWrapper db, int musicId, UUID volumeUuid, String relativeFilePath) {
        db.execSQL("UPDATE LISTITEMS SET SideloadedFileLocation=?, SideloadedVolumeUuid=? WHERE LISTITEMS.MusicId=?", new String[]{relativeFilePath, volumeUuid.toString(), String.valueOf(musicId)});
    }

    private Pair<UUID, String> getUuidAndRelativePath(String absolutePath) {
        UUID volumeId;
        for (Map.Entry<CacheLocation, CacheLocationManager.StorageMetadata> entry : this.mCacheLocationManager.getStorageMetadataForKnownUsableLocations().entrySet()) {
            String concat = String.valueOf(entry.getValue().getMountPoint()).concat("/");
            if (absolutePath.startsWith(concat) && (volumeId = entry.getKey().getVolumeId()) != null) {
                String substring = absolutePath.substring(concat.length());
                if (!TextUtils.isEmpty(substring)) {
                    return new Pair<>(volumeId, substring);
                }
            }
        }
        return null;
    }

    private String getAbsolutePath(int mediaStoreId) {
        Cursor query = this.mContext.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI.buildUpon().appendPath(String.valueOf(mediaStoreId)).build(), new String[]{"_data"}, null, null, null);
        if (query == null) {
            return null;
        }
        try {
            if (!query.moveToFirst()) {
                return null;
            }
            return query.getString(0);
        } finally {
            IOUtils.safeClose(query);
        }
    }

    private void addNewColumns(DatabaseWrapper db) {
        db.execSQL("ALTER TABLE LISTITEMS ADD COLUMN SideloadedFileLocation TEXT");
        db.execSQL("ALTER TABLE LISTITEMS ADD COLUMN SideloadedVolumeUuid TEXT");
    }
}
