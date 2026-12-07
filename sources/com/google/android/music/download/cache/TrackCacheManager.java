package com.google.android.music.download.cache;

import android.content.ContentValues;
import android.content.Context;
import android.text.TextUtils;
import com.google.android.music.Factory;
import com.google.android.music.Feature;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.download.TrackDownloadProgress;
import com.google.android.music.download.TrackDownloadRequest;
import com.google.android.music.download.TrackOwner;
import com.google.android.music.log.Log;
import com.google.android.music.log.LogFile;
import com.google.android.music.store.DatabaseWrapper;
import com.google.android.music.store.MusicFile;
import com.google.android.music.store.Schema;
import com.google.android.music.store.Store;
import com.google.android.music.utils.Clock;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.DbUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;
import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class TrackCacheManager extends BaseCacheManager<TrackDownloadProgress, TrackDownloadRequest> {
    private static final boolean LOGV;
    private final Clock mClock;
    private final long mEphemeralStalenessThresholdMillis;
    private final boolean mIncludePinnedWhenClearingEphemeral;
    private final CacheStrategy mLowMemoryCacheStrategy;
    private final Store mStore;

    static {
        LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.DOWNLOAD) || DebugUtils.isLoggable(DebugUtils.MusicTag.CACHE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public TrackCacheManager(Context context) {
        this(context, Store.getInstance(context), Factory.getClock(), TimeUnit.DAYS.toMillis(ConfigUtils.getCachedEphemeralTrackTtlDays()), ConfigUtils.shouldIncludePinnedEphemeralInTrackTtl());
    }

    TrackCacheManager(Context context, Store store, Clock clock, long ephemeralStalenessThresholdMillis, boolean includePinnedWhenClearingEphemeral) {
        super(context);
        this.mStore = store;
        this.mClock = clock;
        this.mEphemeralStalenessThresholdMillis = ephemeralStalenessThresholdMillis;
        this.mIncludePinnedWhenClearingEphemeral = includePinnedWhenClearingEphemeral;
        this.mLowMemoryCacheStrategy = Factory.getTrackLowMemoryCacheStrategy(context, getFileSystem());
    }

    @Override // com.google.android.music.download.cache.BaseCacheManager
    public FileLocation getTempFileLocation(ContentIdentifier id, int ownerInt, long size, int cacheType, int priority) {
        FileLocation tempFileLocation = super.getTempFileLocation(id, ownerInt, size, cacheType, priority);
        if (getOwnerFromInt(ownerInt) != TrackOwner.MUSIC_PLAYBACK || tempFileLocation != null) {
            return tempFileLocation;
        }
        if (priority == TrackDownloadRequest.PRIORITY_STREAM || priority == TrackDownloadRequest.PRIORITY_PREFETCH1) {
            handleClearOrphanedFiles();
        }
        return super.getTempFileLocation(id, ownerInt, size, cacheType, this.mLowMemoryCacheStrategy);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.download.cache.BaseCacheManager
    public TrackOwner getOwnerFromInt(int val) {
        return TrackOwner.values()[val];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.download.cache.BaseCacheManager
    public boolean updateCachedFileLocation(TrackDownloadRequest request, String finalFilename, FileLocation finalLocation, CacheLocation cacheLocation, TrackDownloadProgress progress) {
        this.mStore.updateCachedFileLocation(request.getId(), finalFilename, finalLocation.getSchemaValueForCacheType(), progress.getDownloadByteLength(), finalLocation.getSchemaValueForStorageType(), cacheLocation.getVolumeId(), progress.getStreamFidelity(), progress.getStreamQuality());
        return true;
    }

    @Override // com.google.android.music.download.cache.BaseCacheManager
    protected String getCacheSubdirectory() {
        return "music";
    }

    @Override // com.google.android.music.download.cache.BaseCacheManager
    protected void initCacheStrategies() {
        setCacheStrategy(Factory.getTrackCacheStrategy(getContext(), getFileSystem(), getMaxPercentageSpaceToUse(), getMaxBytesSpaceToUse()));
        setLongTermCacheStrategy(Factory.getTrackLongTermCacheStrategy(getContext(), getFileSystem()));
        setDeletionStrategy(Factory.getTrackCacheDeletionStrategy(getContext(), getFileSystem()));
    }

    @Override // com.google.android.music.download.cache.BaseCacheManager
    protected long getMaxBytesSpaceToUse() {
        return 2147483648L;
    }

    @Override // com.google.android.music.download.cache.BaseCacheManager
    protected float getMaxPercentageSpaceToUse() {
        return 0.8f;
    }

    @Override // com.google.android.music.download.cache.BaseCacheManager
    protected void handleClearCache() {
        ContentValues contentValues = new ContentValues();
        MusicFile.configureResetCacheEntry(contentValues);
        StringBuilder sb = new StringBuilder();
        sb.append("LocalCopyType");
        sb.append('=');
        sb.append(100);
        Set<ContentIdentifier> filteredIds = getFilteredFileDeleter().getFilteredIds();
        HashSet hashSet = new HashSet();
        for (ContentIdentifier contentIdentifier : filteredIds) {
            if (contentIdentifier.isCacheable()) {
                hashSet.add(Long.valueOf(contentIdentifier.getId()));
            }
        }
        if (hashSet.size() != 0) {
            sb.append(" AND ");
            sb.append("Id");
            sb.append(" NOT ");
            DbUtils.appendIN(sb, hashSet);
        }
        DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
        try {
            beginWriteTxn.update("MUSIC", contentValues, sb.toString(), null);
            this.mStore.endWriteTxn(beginWriteTxn, true);
            handleClearOrphanedFiles();
        } catch (Throwable th) {
            this.mStore.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    @Override // com.google.android.music.download.cache.BaseCacheManager
    protected void handleClearOrphanedFiles() {
        HashSet hashSet = null;
        HashSet hashSet2 = null;
        HashMap hashMap = null;
        HashSet hashSet3 = null;
        Collection<CacheLocation> collection = null;
        UUID uuid;
        Collection<CacheLocation> collection2;
        File file;
        CacheLocation knownLocationByID;
        if (getLogFile() != null) {
            getLogFile().d("TrackCacheManager", "clearOrphanedFiles");
        }
        UUID selectedStorageVolumeId = getSelectedStorageVolumeId();
        CacheLocationManager cacheLocationManager = CacheLocationManager.getInstance(getContext());
        if (selectedStorageVolumeId != null && (knownLocationByID = cacheLocationManager.getKnownLocationByID(selectedStorageVolumeId)) != null) {
            this.mStore.restoreTrumpedMusicFiles(knownLocationByID.getVolumeId());
        }
        this.mStore.deleteOrphanedExternalMusic();
        DatabaseWrapper beginRead = this.mStore.beginRead();
        try {
            Collection<CacheLocation> knownUsableLocations = cacheLocationManager.getKnownUsableLocations();
            int i = 0;
            int i2 = 1;
            ColumnIndexableCursor query = beginRead.query("MUSIC", new String[]{"Id", "LocalCopyPath", "LocalCopySize", "LocalCopyStorageType", "LocalCopyStorageVolumeId"}, "LocalCopyType IN (100,200)", (String[]) null, (String) null, (String) null, (String) null);
            hashSet = new HashSet();
            hashSet2 = new HashSet();
            hashMap = new HashMap();
            hashSet3 = new HashSet();
            while (query != null && query.moveToNext()) {
                String string = query.getString(i2);
                long j = query.getLong(i);
                int i3 = query.getInt(3);
                UUID uUIDFromString = MusicUtils.getUUIDFromString(query.getString(4));
                if (TextUtils.isEmpty(string)) {
                    Log.wtf("TrackCacheManager", "Cleanup requested on row but LocalCopyPath is empty. This should not happen.");
                    i2 = 1;
                    i = 0;
                } else {
                    if (uUIDFromString != null) {
                        CacheLocation knownLocationByID2 = cacheLocationManager.getKnownLocationByID(uUIDFromString);
                        if (knownLocationByID2 != null) {
                            CacheLocation asMusicCacheLocation = cacheLocationManager.asMusicCacheLocation(knownLocationByID2);
                            if (asMusicCacheLocation != null) {
                                file = new File(asMusicCacheLocation.getPath(), string);
                            } else {
                                file = new File(knownLocationByID2.getPath(), string);
                            }
                        } else {
                            if (uUIDFromString.equals(selectedStorageVolumeId)) {
                                hashSet3.add(Long.valueOf(j));
                            } else {
                                hashSet2.add(Long.valueOf(j));
                            }
                            file = null;
                        }
                        uuid = selectedStorageVolumeId;
                        collection2 = knownUsableLocations;
                    } else {
                        File externalMusicCacheDirectory = CacheUtils.getExternalMusicCacheDirectory(getContext());
                        uuid = selectedStorageVolumeId;
                        File internalMusicCacheDirectory = CacheUtils.getInternalMusicCacheDirectory(getContext());
                        collection2 = knownUsableLocations;
                        if (i3 != 2 && (i3 != 3 || externalMusicCacheDirectory == null)) {
                            if (internalMusicCacheDirectory == null) {
                                file = null;
                            } else {
                                file = new File(internalMusicCacheDirectory, string);
                            }
                        }
                        file = new File(externalMusicCacheDirectory, string);
                    }
                    if (file != null) {
                        if (!file.exists()) {
                            hashSet2.add(Long.valueOf(j));
                        } else {
                            hashSet.add(file.getAbsolutePath());
                            if (query.getLong(2) == 0) {
                                hashMap.put(Long.valueOf(j), Long.valueOf(file.length()));
                            }
                        }
                    }
                    knownUsableLocations = collection2;
                    selectedStorageVolumeId = uuid;
                    i2 = 1;
                    i = 0;
                }
            }
            collection = knownUsableLocations;
            IOUtils.safeClose(query);
            this.mStore.endRead(beginRead);
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (getLogFile() != null) {
                getLogFile().d("TrackCacheManager", String.format("Before validation: knownFiles=%d nonExisting=%d filesMissingOnSelectedVolume=%d", Integer.valueOf(hashSet.size()), Integer.valueOf(hashSet2.size()), Integer.valueOf(hashSet3.size())));
            }
            if (!hashSet2.isEmpty()) {
                int size = hashSet2.size();
                StringBuilder sb = new StringBuilder(56);
                sb.append("Detected ");
                sb.append(size);
                sb.append(" non-existing files referenced in db");
                Log.w("TrackCacheManager", sb.toString());
                if (getLogFile() != null) {
                    getLogFile().i("TrackCacheManager", String.format("nonExisting=%d Clear references: %s", Integer.valueOf(hashSet2.size()), hashSet2));
                }
                this.mStore.clearReferencesInDatabase(hashSet2);
            }
            try {
                CacheLocation internal = cacheLocationManager.getInternal(getContext());
                if (internal != null) {
                    for (CacheLocation cacheLocation : collection) {
                        if (getLogFile() != null) {
                            getLogFile().d("TrackCacheManager", String.format("validateLocalFiles: cacheLocation=%s", cacheLocation.toString()));
                        }
                        boolean z = !cacheLocation.equals(internal);
                        File path = cacheLocation.getPath();
                        CacheLocation asMusicCacheLocation2 = cacheLocationManager.asMusicCacheLocation(cacheLocation);
                        if (asMusicCacheLocation2 != null) {
                            path = asMusicCacheLocation2.getPath();
                        }
                        validateLocalFiles(hashSet, path, z);
                    }
                }
            } catch (IOException e) {
                String valueOf = String.valueOf(e.getMessage());
                Log.e("TrackCacheManager", valueOf.length() != 0 ? "Failed to validate files: ".concat(valueOf) : new String("Failed to validate files: "));
                if (getLogFile() != null) {
                    LogFile logFile = getLogFile();
                    String valueOf2 = String.valueOf(e.getMessage());
                    logFile.e("TrackCacheManager", valueOf2.length() != 0 ? "Failed to validate files: ".concat(valueOf2) : new String("Failed to validate files: "), e);
                }
            }
            this.mStore.fixLocalPathSize(hashMap);
            cleanUpDirectoryIfExists(CacheUtils.getExternalMusicCacheDirectory_Old(getContext()));
            cleanUpDirectoryIfExists(CacheUtils.getInternalMusicCacheDirectory_Old(getContext()));
        } catch (Throwable th2) {
            beginRead = null;
            if (beginRead != null) {
                this.mStore.endRead(beginRead);
            }
            throw th2;
        }
    }

    @Override // com.google.android.music.download.cache.BaseCacheManager
    protected String getStorageLowHandledKey() {
        return "storagelow.handled.songs.time";
    }

    @Override // com.google.android.music.download.cache.InternalCacheManager
    public synchronized FileLocation getExistingFileLocation(ContentIdentifier identifier, int owner, int localCopyCacheType) {
        ColumnIndexableCursor columnIndexableCursor;
        DatabaseWrapper beginRead = this.mStore.beginRead();
        try {
            columnIndexableCursor = beginRead.query("MUSIC", new String[]{"LocalCopyPath", "LocalCopyType", "LocalCopyStorageType", "LocalCopyStorageVolumeId", "LocalCopyQuality", "LocalCopyStreamFidelity"}, "Id =?", new String[]{Long.toString(identifier.getId())}, (String) null, (String) null, (String) null);
            if (columnIndexableCursor != null) {
                try {
                    if (columnIndexableCursor.moveToNext() && !columnIndexableCursor.isNull(0)) {
                        String string = columnIndexableCursor.getString(0);
                        if (string == null) {
                            if (LOGV) {
                                Log.v("TrackCacheManager", "requiresDownload: returning true due to null cursorLocalCopyPath");
                            }
                            IOUtils.safeClose(columnIndexableCursor);
                            this.mStore.endRead(beginRead);
                            return null;
                        }
                        int i = columnIndexableCursor.getInt(1);
                        if (localCopyCacheType == 2 && 100 != i && 200 != i) {
                            if (LOGV) {
                                StringBuilder sb = new StringBuilder(118);
                                sb.append("requiresDownload: returning true due to requested/actual cache type mismatch: requested=");
                                sb.append(localCopyCacheType);
                                sb.append(" actual=");
                                sb.append(i);
                                Log.v("TrackCacheManager", sb.toString());
                            }
                            IOUtils.safeClose(columnIndexableCursor);
                            this.mStore.endRead(beginRead);
                            return null;
                        } else if (localCopyCacheType == 3 && 200 != i && 300 != i) {
                            if (LOGV) {
                                StringBuilder sb2 = new StringBuilder(118);
                                sb2.append("requiresDownload: returning true due to requested/actual cache type mismatch: requested=");
                                sb2.append(localCopyCacheType);
                                sb2.append(" actual=");
                                sb2.append(i);
                                Log.v("TrackCacheManager", sb2.toString());
                            }
                            IOUtils.safeClose(columnIndexableCursor);
                            this.mStore.endRead(beginRead);
                            return null;
                        } else {
                            int i2 = columnIndexableCursor.getInt(2);
                            if (i2 == 0) {
                                if (LOGV) {
                                    Log.v("TrackCacheManager", "requiresDownload: returning false due to cursorStorageType=none");
                                }
                                IOUtils.safeClose(columnIndexableCursor);
                                this.mStore.endRead(beginRead);
                                return null;
                            } else if (i == 0) {
                                if (LOGV) {
                                    Log.v("TrackCacheManager", "requiresDownload: returning null due to cursorLocalCopyType=none");
                                }
                                IOUtils.safeClose(columnIndexableCursor);
                                this.mStore.endRead(beginRead);
                                return null;
                            } else {
                                UUID uUIDFromString = !columnIndexableCursor.isNull(3) ? MusicUtils.getUUIDFromString(columnIndexableCursor.getString(3)) : null;
                                File resolveMusicPath = CacheUtils.resolveMusicPath(getContext(), string, i2, uUIDFromString);
                                if (resolveMusicPath == null) {
                                    if (LOGV) {
                                        String valueOf = String.valueOf(uUIDFromString);
                                        StringBuilder sb3 = new StringBuilder(String.valueOf(string).length() + 106 + String.valueOf(valueOf).length());
                                        sb3.append("requiresDownload: returning true due to null resolved file: localPath=");
                                        sb3.append(string);
                                        sb3.append(" storageType=");
                                        sb3.append(i2);
                                        sb3.append(" volumeUUID=");
                                        sb3.append(valueOf);
                                        Log.v("TrackCacheManager", sb3.toString());
                                    }
                                    IOUtils.safeClose(columnIndexableCursor);
                                    this.mStore.endRead(beginRead);
                                    return null;
                                } else if (resolveMusicPath.exists()) {
                                    if (LOGV) {
                                        Log.v("TrackCacheManager", "requiresDownload: required file is present, returning false");
                                    }
                                    FileLocation build = FileLocation.newBuilder().setFullPath(resolveMusicPath.getAbsoluteFile()).setStorageType(CacheUtils.getStorageTypeForSchemaValue(i2)).setCacheType(FileLocation.getCacheTypeForSchemaValue(i)).setQuality(Schema.toLocalCopyQuality(columnIndexableCursor.getInt(4))).setIsHighestFidelity(columnIndexableCursor.getInt(5) == 1).build();
                                    IOUtils.safeClose(columnIndexableCursor);
                                    this.mStore.endRead(beginRead);
                                    return build;
                                } else {
                                    if (LOGV) {
                                        String valueOf2 = String.valueOf(resolveMusicPath);
                                        StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf2).length() + 57);
                                        sb4.append("requiresDownload: returning true due to nonexistent file:");
                                        sb4.append(valueOf2);
                                        Log.v("TrackCacheManager", sb4.toString());
                                    }
                                    IOUtils.safeClose(columnIndexableCursor);
                                    this.mStore.endRead(beginRead);
                                    return null;
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    IOUtils.safeClose(columnIndexableCursor);
                    this.mStore.endRead(beginRead);
                    throw th;
                }
            }
            if (LOGV) {
                Log.v("TrackCacheManager", "requiresDownload: returning true due to null/empty cursor");
            }
            IOUtils.safeClose(columnIndexableCursor);
            this.mStore.endRead(beginRead);
            return null;
        } catch (Throwable th2) {
            /* JADX unused: th = th2; */
            columnIndexableCursor = null;
        }
        return null;
    }

    @Override // com.google.android.music.download.cache.BaseCacheManager, com.google.android.music.download.cache.ICacheManager
    public void clearOrphanedFiles() {
        if (Feature.get().isNonUiTestSafeDbOperationsAllowed(getContext())) {
            super.clearOrphanedFiles();
        }
    }

    public synchronized void clearStaleEphemeralContent() {
        if (Feature.get().isNonUiTestSafeDbOperationsAllowed(getContext())) {
            int clearStaleEphemeralTracks = MusicFile.clearStaleEphemeralTracks(this.mStore, this.mClock.nowAsDate().getTime() - this.mEphemeralStalenessThresholdMillis, this.mIncludePinnedWhenClearingEphemeral);
            if (LOGV) {
                StringBuilder sb = new StringBuilder(41);
                sb.append("Removed ");
                sb.append(clearStaleEphemeralTracks);
                sb.append(" stale ephemeral files");
                Log.v("TrackCacheManager", sb.toString());
            }
            if (clearStaleEphemeralTracks > 0) {
                clearOrphanedFiles();
            }
        }
    }

    @Override // com.google.android.music.download.cache.InternalCacheManager
    public boolean isInCache(TrackDownloadRequest request) {
        FileLocation existingFileLocation = getExistingFileLocation(request.getId(), request.getOwner().toInt(), request.getFileLocation().getCacheType());
        if (existingFileLocation == null) {
            return false;
        }
        if (existingFileLocation.getCacheType() != 2 || existingFileLocation.getIsHighestFidelity()) {
            return true;
        }
        return existingFileLocation.getQuality() == 0 ? request.getOwner() == TrackOwner.MUSIC_PLAYBACK : existingFileLocation.getQuality() >= request.getRequestedQuality();
    }
}
