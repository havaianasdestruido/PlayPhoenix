package com.google.android.music.download.cache;

import android.content.ContentValues;
import android.content.Context;
import com.google.android.music.Factory;
import com.google.android.music.download.ArtContentIdentifier;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.download.DownloadRequest;
import com.google.android.music.download.artwork.ArtDownloadProgress;
import com.google.android.music.download.artwork.ArtDownloadRequest;
import com.google.android.music.download.artwork.ArtOwner;
import com.google.android.music.download.cache.CacheUtils;
import com.google.android.music.log.Log;
import com.google.android.music.log.LogFile;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.ArtFileInfo;
import com.google.android.music.store.DatabaseWrapper;
import com.google.android.music.store.Store;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;
import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;

/* loaded from: classes.dex */
public class ArtCacheManager extends BaseCacheManager<ArtDownloadProgress, ArtDownloadRequest> {
    private static final boolean LOGV;
    private final CacheStrategy mLowMemCacheStrategy;
    private final Store mStore;

    static {
        LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.DOWNLOAD) || DebugUtils.isLoggable(DebugUtils.MusicTag.CACHE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArtCacheManager(Context context, Store store) {
        super(context);
        this.mStore = store;
        this.mLowMemCacheStrategy = Factory.getArtLowMemoryCacheStrategy(context, getFileSystem(), getMaxPercentageSpaceToUse(), getMaxBytesSpaceToUse());
    }

    public FileLocation getFileLocationLowMemory(ContentIdentifier id, int ownerInt, long size, int cacheType) {
        return super.getTempFileLocation(id, ownerInt, size, cacheType, this.mLowMemCacheStrategy);
    }

    @Override // com.google.android.music.download.cache.BaseCacheManager
    protected DownloadRequest.Owner getOwnerFromInt(int val) {
        return ArtOwner.values()[val];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.download.cache.BaseCacheManager
    public boolean updateCachedFileLocation(ArtDownloadRequest request, String finalFilename, FileLocation finalLocation, CacheLocation cacheLocation, ArtDownloadProgress progress) {
        if (!requiresDownload(request)) {
            return false;
        }
        saveArtwork(this.mStore, request.getRemoteUrl(), finalFilename, cacheLocation.getStorageType() == CacheUtils.StorageType.INTERNAL ? 1 : 2, cacheLocation.getVolumeId(), progress.getSizeToStore(), finalLocation.getFullPath().length());
        return true;
    }

    private boolean requiresDownload(ArtDownloadRequest request) {
        File resolveArtPath;
        ArtFileInfo artFileInfo = this.mStore.getArtFileInfo(request.getRemoteUrl());
        return artFileInfo == null || MusicPreferences.getBucketedArtSize(request.getBucketedSize()) > artFileInfo.bucketedSize || (resolveArtPath = CacheUtils.resolveArtPath(getContext(), artFileInfo.localLocation, artFileInfo.localLocationStorageType, artFileInfo.volumeUUID)) == null || !resolveArtPath.exists() || resolveArtPath.length() == 0;
    }

    private void saveArtwork(Store store, String remoteUrl, String location, int storageType, UUID volumeId, int bucketedSize, long fileSize) {
        DatabaseWrapper beginWriteTxn = store.beginWriteTxn();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("RemoteLocation", remoteUrl);
            contentValues.put("LocalLocation", location);
            contentValues.put("LocalLocationStorageType", Integer.valueOf(storageType));
            contentValues.put("Timestamp", Long.valueOf(System.currentTimeMillis()));
            contentValues.put("FileSize", Long.valueOf(fileSize));
            contentValues.put("BucketedSize", Integer.valueOf(bucketedSize));
            contentValues.put("VolumeUUID", volumeId.toString());
            beginWriteTxn.insertWithOnConflict("ARTWORK_CACHE", null, contentValues, 5);
            store.endWriteTxn(beginWriteTxn, true);
        } catch (Throwable th) {
            store.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    @Override // com.google.android.music.download.cache.BaseCacheManager
    protected String getCacheSubdirectory() {
        return "artwork";
    }

    @Override // com.google.android.music.download.cache.BaseCacheManager
    protected void initCacheStrategies() {
        setCacheStrategy(Factory.getArtCacheStrategy(getContext(), getFileSystem(), getMaxPercentageSpaceToUse(), getMaxBytesSpaceToUse()));
        setLongTermCacheStrategy(Factory.getArtLongTermCacheStrategy(getContext(), getFileSystem()));
        setDeletionStrategy(Factory.getArtCacheDeletionStrategy(getContext(), getFileSystem()));
    }

    @Override // com.google.android.music.download.cache.BaseCacheManager
    protected long getMaxBytesSpaceToUse() {
        return 524288000L;
    }

    @Override // com.google.android.music.download.cache.BaseCacheManager
    protected float getMaxPercentageSpaceToUse() {
        return 0.05f;
    }

    @Override // com.google.android.music.download.cache.BaseCacheManager
    protected void handleClearCache() {
        DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
        try {
            beginWriteTxn.delete("ARTWORK_CACHE", null, null);
            this.mStore.endWriteTxn(beginWriteTxn, true);
            handleClearOrphanedFiles();
        } catch (Throwable th) {
            this.mStore.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    @Override // com.google.android.music.download.cache.BaseCacheManager
    protected void handleClearOrphanedFiles() {
        ColumnIndexableCursor columnIndexableCursor;
        if (getLogFile() != null) {
            getLogFile().d("ArtCacheManager", "clearOrphanedFiles");
        }
        DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        try {
            columnIndexableCursor = beginWriteTxn.query("ARTWORK_CACHE", new String[]{"RemoteLocation", "LocalLocation", "LocalLocationStorageType", "VolumeUUID"}, (String) null, (String[]) null, (String) null, (String) null, (String) null);
            if (columnIndexableCursor != null) {
                while (columnIndexableCursor.moveToNext()) {
                    try {
                        String string = columnIndexableCursor.getString(0);
                        File resolveArtPath = CacheUtils.resolveArtPath(getContext(), columnIndexableCursor.getString(1), columnIndexableCursor.getInt(2), MusicUtils.getUUIDFromString(columnIndexableCursor.getString(3)));
                        if (resolveArtPath.exists() && resolveArtPath.length() != 0) {
                            hashSet.add(resolveArtPath.toString());
                        }
                        hashSet2.add(string);
                    } catch (Throwable th) {
                        th = th;
                        this.mStore.endWriteTxn(beginWriteTxn, false);
                        IOUtils.safeClose(columnIndexableCursor);
                        throw th;
                    }
                }
            }
            Iterator it = hashSet2.iterator();
            while (it.hasNext()) {
                beginWriteTxn.delete("ARTWORK_CACHE", "RemoteLocation=?", new String[]{(String) it.next()});
            }
            this.mStore.endWriteTxn(beginWriteTxn, true);
            IOUtils.safeClose(columnIndexableCursor);
            CacheLocationManager cacheLocationManager = CacheLocationManager.getInstance(getContext());
            Collection<CacheLocation> knownUsableLocations = cacheLocationManager.getKnownUsableLocations();
            CacheLocation internal = cacheLocationManager.getInternal(getContext());
            if (internal != null) {
                for (CacheLocation cacheLocation : knownUsableLocations) {
                    if (getLogFile() != null) {
                        getLogFile().d("ArtCacheManager", String.format("validateLocalFiles: cacheLocation=%s", cacheLocation.toString()));
                    }
                    boolean z = !cacheLocation.equals(internal);
                    File path = cacheLocation.getPath();
                    CacheLocation asArtCacheLocation = cacheLocationManager.asArtCacheLocation(cacheLocation);
                    if (asArtCacheLocation != null) {
                        path = asArtCacheLocation.getPath();
                    }
                    try {
                        validateLocalFiles(hashSet, path, z);
                    } catch (IOException e) {
                        String valueOf = String.valueOf(e.getMessage());
                        Log.e("ArtCacheManager", valueOf.length() != 0 ? "Failed to validate files: ".concat(valueOf) : new String("Failed to validate files: "));
                        if (getLogFile() != null) {
                            LogFile logFile = getLogFile();
                            String valueOf2 = String.valueOf(e.getMessage());
                            logFile.e("ArtCacheManager", valueOf2.length() != 0 ? "Failed to validate files: ".concat(valueOf2) : new String("Failed to validate files: "), e);
                        }
                    }
                }
            }
            deleteMissingFiles(CacheUtils.getInternalCacheDirectory(getContext(), "artwork"), hashSet, getFileSystem());
            cleanUpDirectoryIfExists(CacheUtils.getExternalCacheDirectory(getContext(), "artwork2/folder"));
            cleanUpDirectoryIfExists(CacheUtils.getExternalCacheDirectory(getContext(), "artwork2"));
            cleanUpDirectoryIfExists(CacheUtils.getInternalCacheDirectory(getContext(), "artwork2/folder"));
            cleanUpDirectoryIfExists(CacheUtils.getInternalCacheDirectory(getContext(), "artwork2"));
        } catch (Throwable th2) {
            /* JADX unused: th = th2; */
            columnIndexableCursor = null;
        }
    }

    @Override // com.google.android.music.download.cache.BaseCacheManager
    protected String getStorageLowHandledKey() {
        return "storagelow.handled.art.time";
    }

    private static void deleteMissingFiles(File dir, Set<String> presentFileNames, FileSystem fileSystem) {
        File[] listFiles;
        if (dir != null && (listFiles = dir.listFiles()) != null) {
            for (File file : listFiles) {
                if (!presentFileNames.contains(file.toString())) {
                    fileSystem.delete(file);
                }
            }
        }
    }

    @Override // com.google.android.music.download.cache.InternalCacheManager
    public FileLocation getExistingFileLocation(ContentIdentifier identifier, int owner, int cacheType) {
        File resolveArtPath;
        ArtContentIdentifier artContentIdentifier = (ArtContentIdentifier) identifier;
        ArtFileInfo artFileInfo = this.mStore.getArtFileInfo(artContentIdentifier.getRemoteUrl());
        int bucketedArtSize = MusicPreferences.getBucketedArtSize(artContentIdentifier.getBucketedSize());
        if (artFileInfo == null || bucketedArtSize > artFileInfo.bucketedSize || (resolveArtPath = CacheUtils.resolveArtPath(getContext(), artFileInfo.localLocation, artFileInfo.localLocationStorageType, artFileInfo.volumeUUID)) == null || !resolveArtPath.exists() || resolveArtPath.length() == 0) {
            return null;
        }
        return FileLocation.newBuilder().setFullPath(resolveArtPath.getAbsoluteFile()).setStorageType(CacheUtils.getStorageTypeForSchemaValue(artFileInfo.localLocationStorageType)).setCacheType(2).setQuality(0).setIsHighestFidelity(true).build();
    }

    @Override // com.google.android.music.download.cache.InternalCacheManager
    public boolean isInCache(ArtDownloadRequest request) {
        return getExistingFileLocation(request.getId(), request.getOwner().toInt(), request.getFileLocation().getCacheType()) != null;
    }
}
