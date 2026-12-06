package com.google.android.music.store;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.support.v4.util.Pair;
import android.util.Log;
import com.google.android.music.download.EncapsulatedBroadcastReceiver;
import com.google.android.music.download.cache.CacheLocationManager;
import com.google.android.music.store.utils.DatabaseWrapperProvider;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async.AsyncWorkers;
import com.google.android.music.utils.async.HandlerExecutor;
import java.io.File;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* loaded from: classes2.dex */
public class PlaylistItemRelinker extends EncapsulatedBroadcastReceiver {
    private static final boolean LOGV;
    private final CacheLocationManager mCacheLocationManager;
    private final Context mContext;
    private final DatabaseWrapperProvider mDbProvider;
    private final Executor mExecutor;
    private final MediaStoreContentProviderRepository mMediaStoreRepo;
    private final MusicFileDatabaseRepository mMusicFileRepo;
    private final PlaylistItemRelinkerDatabaseRepository mPlaylistRelinkerRepo;

    static {
        LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.STORE_IMPORTER) || DebugUtils.isLoggable(DebugUtils.MusicTag.STORE);
    }

    public PlaylistItemRelinker(Context context) {
        this(context, CacheLocationManager.getInstance(context), new HandlerExecutor(AsyncWorkers.getBackendServiceWorker()), Store.getInstance(context).newDatabaseWrapperProvider(), new PlaylistItemRelinkerDatabaseRepository(), new MediaStoreContentProviderRepository(context), new MusicFileDatabaseRepository(Store.getInstance(context)));
    }

    PlaylistItemRelinker(Context context, CacheLocationManager cacheLocationManager, Executor executor, DatabaseWrapperProvider dbProvider, PlaylistItemRelinkerDatabaseRepository playlistRelinkerRepo, MediaStoreContentProviderRepository mediaStoreContentProviderRepository, MusicFileDatabaseRepository musicFileDatabaseRepository) {
        super(context);
        MusicUtils.assertMainProcess(context, "only supported in main process");
        this.mContext = context.getApplicationContext();
        this.mCacheLocationManager = cacheLocationManager;
        this.mExecutor = executor;
        this.mDbProvider = dbProvider;
        this.mPlaylistRelinkerRepo = playlistRelinkerRepo;
        this.mMediaStoreRepo = mediaStoreContentProviderRepository;
        this.mMusicFileRepo = musicFileDatabaseRepository;
    }

    @Override // com.google.android.music.download.EncapsulatedBroadcastReceiver
    protected void onBroadcastReceived(Context context, Intent intent) {
        final BroadcastReceiver.PendingResult goAsync = goAsync();
        this.mExecutor.execute(new Runnable() { // from class: com.google.android.music.store.PlaylistItemRelinker.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    PlaylistItemRelinker.this.beginRelinkingInternal();
                } finally {
                    BroadcastReceiver.PendingResult pendingResult = goAsync;
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                }
            }
        });
    }

    @Override // com.google.android.music.download.EncapsulatedBroadcastReceiver
    protected IntentFilter getIntentFilter() {
        return new IntentFilter("com.google.android.music.IMPORT_COMPLETE");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void beginRelinkingInternal() {
        Map<String, CacheLocationManager.StorageMetadata> knownUsableUuidStringsWithStorageMetadata = this.mCacheLocationManager.getKnownUsableUuidStringsWithStorageMetadata();
        if (knownUsableUuidStringsWithStorageMetadata.isEmpty()) {
            Log.e("PlaylistItemRelinker", "Found no usable UUIDs?");
            return;
        }
        DatabaseWrapper databaseWrapper = this.mDbProvider.getDatabaseWrapper();
        databaseWrapper.beginTransaction();
        try {
            for (Pair<String, String> pair : this.mPlaylistRelinkerRepo.getOrphanedFileLocationsAndUuids(databaseWrapper, knownUsableUuidStringsWithStorageMetadata.keySet())) {
                String str = pair.second;
                relinkPlaylistEntries(databaseWrapper, pair.first, str, knownUsableUuidStringsWithStorageMetadata.get(str));
            }
            databaseWrapper.endTransaction(true);
            this.mContext.getContentResolver().notifyChange(MusicContent.CONTENT_URI, (ContentObserver) null, false);
        } catch (Throwable th) {
            databaseWrapper.endTransaction(false);
            throw th;
        }
    }

    private boolean relinkPlaylistEntries(DatabaseWrapper db, String relativePath, String uuidString, CacheLocationManager.StorageMetadata storageMetadata) {
        String file = new File(storageMetadata.getMountPoint(), relativePath).toString();
        long mediaStoreIdForAbsolutePath = this.mMediaStoreRepo.getMediaStoreIdForAbsolutePath(file);
        if (mediaStoreIdForAbsolutePath == -1) {
            return false;
        }
        List<Long> musicIdsForSourceIds = this.mMusicFileRepo.getMusicIdsForSourceIds(db, Collections.singletonList(Long.valueOf(mediaStoreIdForAbsolutePath)), 0);
        if (musicIdsForSourceIds.isEmpty()) {
            return false;
        }
        boolean relinkFilePathToMusicId = this.mPlaylistRelinkerRepo.relinkFilePathToMusicId(db, relativePath, uuidString, musicIdsForSourceIds.get(0).longValue());
        if (LOGV) {
            if (relinkFilePathToMusicId) {
                String valueOf = String.valueOf(file);
                Log.v("PlaylistItemRelinker", valueOf.length() != 0 ? "Relinked playlist entries for ".concat(valueOf) : new String("Relinked playlist entries for "));
            } else {
                String valueOf2 = String.valueOf(file);
                Log.v("PlaylistItemRelinker", valueOf2.length() != 0 ? "Failed to relink playlist entries for ".concat(valueOf2) : new String("Failed to relink playlist entries for "));
            }
        }
        return relinkFilePathToMusicId;
    }
}
