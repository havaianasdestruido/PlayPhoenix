package com.google.android.music.download.cache;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.support.v4.util.ArrayMap;
import android.support.v4.util.Pair;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.Factory;
import com.google.android.music.Provider;
import com.google.android.music.R;
import com.google.android.music.download.cache.CacheUtils;
import com.google.android.music.download.cache.StorageProbeUtils;
import com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.MusicContent;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async.AsyncWorkers;
import com.google.common.base.Preconditions;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes.dex */
public class CacheLocationManager {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.CACHE);
    private static final IntentFilter MEDIA_STORAGE_FILTER;
    private static volatile CacheLocationManager sInstance;
    private final Context mApplicationContext;
    private BroadcastReceiver mStorageReceiver;
    private final Provider<TrackCacheManager> mTrackCacheManager;
    private final HashMap<String, CacheLocation> mKnownLocationMap = new HashMap<>();
    private final HashMap<UUID, CacheLocation> mVolumeIdMap = new HashMap<>();
    private final HashMap<CacheLocation, StorageMetadata> mLocationMetadataMap = new HashMap<>();
    private final HashSet<CacheLocation> mUnusableLocations = new HashSet<>();
    private final StatFs sStatFs = new StatFs("/");
    private final ReadWriteLock mLock = new ReentrantReadWriteLock();

    static {
        IntentFilter intentFilter = new IntentFilter();
        MEDIA_STORAGE_FILTER = intentFilter;
        intentFilter.addAction("android.intent.action.MEDIA_BAD_REMOVAL");
        MEDIA_STORAGE_FILTER.addAction("android.intent.action.MEDIA_REMOVED");
        MEDIA_STORAGE_FILTER.addAction("android.intent.action.MEDIA_MOUNTED");
        MEDIA_STORAGE_FILTER.addAction("android.intent.action.MEDIA_UNMOUNTED");
        MEDIA_STORAGE_FILTER.addDataScheme("file");
        sInstance = null;
    }

    private CacheLocationManager(Context context, Provider<TrackCacheManager> trackCacheManager) {
        LifecycleLoggedBroadcastReceiver lifecycleLoggedBroadcastReceiver = new LifecycleLoggedBroadcastReceiver() { // from class: com.google.android.music.download.cache.CacheLocationManager.1
            @Override // com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver, android.content.BroadcastReceiver
            public void onReceive(final Context context2, Intent intent) {
                super.onReceive(context2, intent);
                final String action = intent.getAction();
                final Uri data = intent.getData();
                AsyncWorkers.runAsync(AsyncWorkers.getBackendServiceWorker(), new Runnable() { // from class: com.google.android.music.download.cache.CacheLocationManager.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (MusicUtils.isMainProcess(CacheLocationManager.this.mApplicationContext)) {
                            CacheLocationManager.this.mainProcessInitialize(action, data);
                            Factory.getArtCacheManager(CacheLocationManager.this.mApplicationContext).clearOrphanedFiles();
                        } else {
                            CacheLocationManager.this.initialize();
                        }
                        Factory.getArtResolver(context2).clearFileDescriptorCache();
                    }
                });
            }
        };
        this.mStorageReceiver = lifecycleLoggedBroadcastReceiver;
        context.registerReceiver(lifecycleLoggedBroadcastReceiver, MEDIA_STORAGE_FILTER);
        this.mApplicationContext = context.getApplicationContext();
        this.mTrackCacheManager = trackCacheManager;
    }

    public static CacheLocationManager getInstance(Context context) {
        Provider<TrackCacheManager> provider;
        if (sInstance == null) {
            synchronized (CacheLocationManager.class) {
                if (sInstance == null) {
                    if (MusicUtils.isMainProcess(context)) {
                        provider = Factory.getTrackCacheManagerProvider(context);
                    } else {
                        provider = null;
                    }
                    sInstance = new CacheLocationManager(context, provider);
                    sInstance.initialize();
                }
            }
        }
        return sInstance;
    }

    public static CacheLocationManager getInstanceNoContext() {
        if (sInstance == null) {
            throw new IllegalStateException("Can't access CacheLocationManager before it has been initialized with a context");
        }
        return sInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mainProcessInitialize(String action, Uri mountPoint) {
        Object obj = new Object();
        try {
            UUID selectedStorageVolumeId = MusicPreferences.getMusicPreferences(this.mApplicationContext, obj).getSelectedStorageVolumeId();
            MusicPreferences.releaseMusicPreferences(obj);
            CacheLocation knownLocationByID = getKnownLocationByID(selectedStorageVolumeId);
            StorageMetadata storageMetadata = getStorageMetadata(knownLocationByID);
            initialize();
            if (selectedStorageVolumeId != null) {
                CacheLocation knownLocationByID2 = getKnownLocationByID(selectedStorageVolumeId);
                if (knownLocationByID2 != null && knownLocationByID == null) {
                    String mountPoint2 = getStorageMetadata(knownLocationByID2).getMountPoint();
                    if (checkMountPointsMatch(mountPoint, mountPoint2)) {
                        Log.i("CacheLocationMgr", String.format("Music storage %s at %s now available", selectedStorageVolumeId, mountPoint2));
                        this.mTrackCacheManager.get().clearOrphanedFiles();
                    }
                }
                if (knownLocationByID2 == null && knownLocationByID != null) {
                    String mountPoint3 = storageMetadata.getMountPoint();
                    if (checkMountPointsMatch(mountPoint, mountPoint3)) {
                        Log.i("CacheLocationMgr", String.format("Music storage %s at %s now unavailable", selectedStorageVolumeId, mountPoint3));
                    }
                }
            }
        } catch (Throwable th) {
            MusicPreferences.releaseMusicPreferences(obj);
            // removed redundant rethrow: throw th;
        }
    }

    private boolean checkMountPointsMatch(Uri intentMountPoint, String metaMountPoint) {
        if (new Uri.Builder().scheme("file").authority("").path(metaMountPoint).build().equals(intentMountPoint)) {
            this.mApplicationContext.getContentResolver().notifyChange(MusicContent.CONTENT_URI, (ContentObserver) null, false);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initialize() {
        if (LOGV) {
            Log.v("CacheLocationMgr", "initializing CacheLocation manager");
        }
        Collection<StorageProbeUtils.DiscoveredLocation> findAllLocations = StorageProbeUtils.findAllLocations(this.mApplicationContext);
        this.mLock.writeLock().lock();
        try {
            this.mKnownLocationMap.clear();
            this.mLocationMetadataMap.clear();
            this.mVolumeIdMap.clear();
            this.mUnusableLocations.clear();
            for (StorageProbeUtils.DiscoveredLocation discoveredLocation : findAllLocations) {
                addKnownLocationNoLock(discoveredLocation.location.getPath(), discoveredLocation.mountPoint, discoveredLocation.descriptionId, discoveredLocation.description, discoveredLocation.discoveryMethod, discoveredLocation.location.getStorageType(), discoveredLocation.isEmulated, discoveredLocation.isUsable, discoveredLocation.isRemovable);
            }
            this.mLock.writeLock().unlock();
            this.mApplicationContext.sendBroadcast(new Intent("com.google.android.music.download.cache.CacheLocationManager.LocationsChanged"));
        } catch (Throwable th) {
            this.mLock.writeLock().unlock();
            // removed redundant rethrow: throw th;
        }
    }

    public VolumeInformation getVolumeInformation(CacheLocation loc) {
        if (loc == null) {
            return null;
        }
        File absoluteFile = loc.getPath().getAbsoluteFile();
        if (!absoluteFile.exists() && !absoluteFile.mkdirs()) {
            return null;
        }
        VolumeInformation volumeInformation = new VolumeInformation();
        this.sStatFs.restat(loc.getPath().getAbsolutePath());
        volumeInformation.mFreeSpace = this.sStatFs.getAvailableBlocks() * this.sStatFs.getBlockSize();
        volumeInformation.mTotalSpace = this.sStatFs.getBlockCount() * this.sStatFs.getBlockSize();
        volumeInformation.mVolumeId = loc.getVolumeId();
        return volumeInformation;
    }

    public StorageMetadata getStorageMetadata(CacheLocation loc) {
        if (loc == null) {
            return null;
        }
        this.mLock.readLock().lock();
        try {
            return this.mLocationMetadataMap.get(loc);
        } finally {
            this.mLock.readLock().unlock();
        }
    }

    public CacheLocation getInternal(Context context) {
        File internalCacheDirectory = CacheUtils.getInternalCacheDirectory(context, null);
        if (internalCacheDirectory == null) {
            return null;
        }
        return new CacheLocation(internalCacheDirectory, CacheUtils.StorageType.INTERNAL);
    }

    private void addKnownLocationNoLock(File path, File mountPoint, int descriptionId, String description, StorageProbeUtils.ProbeMethod discoveryMethod, CacheUtils.StorageType storageType, boolean emulated, boolean usable, boolean removable) throws Throwable {
        if (LOGV) {
            Log.d("CacheLocationMgr", String.format("addKnownLocationNoLock: path: %s, mountPoint: %s, descriptionId: %d, description: %s, discoveryMethod: %s, storageType: %s", path, mountPoint, Integer.valueOf(descriptionId), description, discoveryMethod, storageType));
        }
        CacheLocation cacheLocation = this.mKnownLocationMap.get(path.getAbsolutePath());
        if (cacheLocation == null) {
            if (LOGV) {
                Log.v("CacheLocationMgr", "addKnownLocationNoLock: Creating new location as path is unknown");
            }
            cacheLocation = new CacheLocation(path, storageType);
            this.mKnownLocationMap.put(path.getAbsolutePath(), cacheLocation);
            if (usable) {
                try {
                    this.mVolumeIdMap.put(cacheLocation.createVolumeIdIfMissing(), cacheLocation);
                } catch (UnsupportedOperationException e) {
                    Log.e("CacheLocationMgr", String.format("Unable to create volume ID, %s path at %s is missing. Skipping.", cacheLocation.getStorageType(), cacheLocation.getPath()));
                    return;
                }
            }
        } else if (cacheLocation.getStorageType() != storageType){

            if (LOGV) {
                Log.v("CacheLocationMgr", "addKnownLocationNoLock: Known path exists, reconciling storage types");
            }
            if (storageType == CacheUtils.StorageType.EXTERNAL) {
                if (LOGV) {
                    Log.v("CacheLocationMgr", "addKnownLocationNoLock: new type is EXTERNAL, replacing old known location with new one");
                }
                StorageMetadata remove = this.mLocationMetadataMap.remove(cacheLocation);
                CacheLocation cacheLocation2 = new CacheLocation(path, storageType);
                this.mKnownLocationMap.put(path.getAbsolutePath(), cacheLocation2);
                if (remove != null) {
                    this.mLocationMetadataMap.put(cacheLocation2, remove);
                    if (remove.mEmulated) {
                        emulated = true;
                    }
                }
                UUID createVolumeIdIfMissing = cacheLocation2.createVolumeIdIfMissing();
                this.mVolumeIdMap.remove(createVolumeIdIfMissing);
                this.mVolumeIdMap.put(createVolumeIdIfMissing, cacheLocation2);
                cacheLocation = cacheLocation2;
            }
        }
        if (!usable) {
            this.mUnusableLocations.add(cacheLocation);
        }
        StorageMetadata storageMetadata = this.mLocationMetadataMap.get(cacheLocation);
        if (storageMetadata == null) {
            if (LOGV) {
                Log.d("CacheLocationMgr", "addKnownLocationNoLock: storageMetadata is null, creating new");
            }
            storageMetadata = new StorageMetadata();
            this.mLocationMetadataMap.put(cacheLocation, storageMetadata);
        }
        if (mountPoint != null) {
            storageMetadata.mMountPoint = mountPoint.getAbsolutePath();
        }
        if (descriptionId != 0) {
            storageMetadata.mDescriptionId = descriptionId;
        }
        if (description != null) {
            storageMetadata.mDescription = description;
        }
        if (discoveryMethod != null) {
            storageMetadata.mDiscoveryMethods.add(discoveryMethod);
        }
        storageMetadata.mEmulated = emulated;
        storageMetadata.mUsable = usable;
        storageMetadata.mRemovable = removable;
    }

    public CacheLocation getKnownLocationByID(UUID volumeId) {
        this.mLock.readLock().lock();
        try {
            return this.mVolumeIdMap.get(volumeId);
        } finally {
            this.mLock.readLock().unlock();
        }
    }

    public Collection<CacheLocation> getKnownUsableLocations() {
        this.mLock.readLock().lock();
        try {
            Collection<CacheLocation> values = this.mKnownLocationMap.values();
            HashSet hashSet = new HashSet();
            for (CacheLocation cacheLocation : values) {
                if (!this.mUnusableLocations.contains(cacheLocation) && (!isLocationEmulated(cacheLocation) || isLocationRemovable(cacheLocation))) {
                    hashSet.add(cacheLocation);
                }
            }
            return hashSet;
        } finally {
            this.mLock.readLock().unlock();
        }
    }

    public Map<String, StorageMetadata> getKnownUsableUuidStringsWithStorageMetadata() {
        this.mLock.readLock().lock();
        try {
            Collection<CacheLocation> knownUsableLocations = getKnownUsableLocations();
            ArrayMap arrayMap = new ArrayMap();
            for (CacheLocation cacheLocation : knownUsableLocations) {
                UUID volumeId = cacheLocation.getVolumeId();
                if (volumeId != null) {
                    arrayMap.put(volumeId.toString(), this.mLocationMetadataMap.get(cacheLocation));
                }
            }
            return arrayMap;
        } finally {
            this.mLock.readLock().unlock();
        }
    }

    private boolean isLocationEmulated(CacheLocation location) {
        StorageMetadata storageMetadata = this.mLocationMetadataMap.get(location);
        return storageMetadata != null && storageMetadata.isEmulated();
    }

    private boolean isLocationRemovable(CacheLocation location) {
        StorageMetadata storageMetadata = this.mLocationMetadataMap.get(location);
        return storageMetadata != null && storageMetadata.isRemovable();
    }

    public void dump(PrintWriter writer) {
        writer.println("CacheLocation Manager known locations information:");
        for (CacheLocation cacheLocation : this.mKnownLocationMap.values()) {
            String valueOf = String.valueOf(cacheLocation);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 10);
            sb.append("Location: ");
            sb.append(valueOf);
            writer.println(sb.toString());
            writer.println(this.mLocationMetadataMap.get(cacheLocation));
            try {
                writer.println(getVolumeInformation(cacheLocation));
            } catch (IllegalArgumentException e) {
                String valueOf2 = String.valueOf(cacheLocation);
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 60);
                sb2.append("Unable to get volume information for location ");
                sb2.append(valueOf2);
                sb2.append(", invalid path");
                writer.println(sb2.toString());
            }
        }
        writer.println("End CacheLocation Manager known locations information");
    }

    public CacheLocation asMusicCacheLocation(CacheLocation location) {
        return asCacheLocation(location, "music");
    }

    public CacheLocation asArtCacheLocation(CacheLocation location) {
        return asCacheLocation(location, "artwork");
    }

    public CacheLocation asCacheLocation(CacheLocation location, String subDir) {
        if (this.mKnownLocationMap.containsKey(location.getPath().getAbsolutePath())) {
            return new CacheLocation(new File(location.getPath(), subDir), location.getStorageType());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CacheLocation getDefaultLocation() {
        File externalCacheDirectory = CacheUtils.getExternalCacheDirectory(this.mApplicationContext, null);
        File internalCacheDirectory = CacheUtils.getInternalCacheDirectory(this.mApplicationContext, null);
        if (Environment.isExternalStorageEmulated()) {
            return new CacheLocation(internalCacheDirectory, CacheUtils.StorageType.INTERNAL);
        }
        if (externalCacheDirectory != null) {
            return new CacheLocation(externalCacheDirectory, CacheUtils.StorageType.EXTERNAL);
        }
        return new CacheLocation(internalCacheDirectory, CacheUtils.StorageType.INTERNAL);
    }

    public long calculateMusicUsedSpace(CacheLocation location) {
        CacheLocation asMusicCacheLocation = asMusicCacheLocation(location);
        if (asMusicCacheLocation != null) {
            location = asMusicCacheLocation;
        }
        return calculateSpace(location.getPath());
    }

    private long calculateSpace(File file) {
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            long j = 0;
            if (listFiles == null) {
                return 0L;
            }
            for (File file2 : listFiles) {
                j += calculateSpace(file2);
            }
            return j;
        }
        return file.length();
    }

    public boolean deviceHasExternalStorage() {
        this.mLock.readLock().lock();
        try {
            if (this.mUnusableLocations.isEmpty()) {
                boolean z = false;
                for (CacheLocation cacheLocation : this.mKnownLocationMap.values()) {
                    if (cacheLocation == null) {
                        Log.e("CacheLocationMgr", "mKnownLocationMap has a null value. This shouldn't happen. Skipping this entry, and debugging info will be printed below");
                        z = true;
                    } else {
                        StorageMetadata storageMetadata = this.mLocationMetadataMap.get(cacheLocation);
                        if (storageMetadata == null) {
                            String valueOf = String.valueOf(cacheLocation);
                            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 114);
                            sb.append("mLocationMetadataMap does not have a value for location ");
                            sb.append(valueOf);
                            sb.append(". This should never happen. Debugging info will be printed");
                            Log.e("CacheLocationMgr", sb.toString());
                            z = true;
                        } else if (cacheLocation.getStorageType() != CacheUtils.StorageType.EXTERNAL) {
                            continue;
                        } else if (!storageMetadata.isEmulated()) {
                            return true;
                        } else {
                            if (storageMetadata.isRemovable()) {
                                return true;
                            }
                        }
                    }
                }
                if (Build.VERSION.SDK_INT >= 19) {
                    for (File file : this.mApplicationContext.getExternalFilesDirs(null)) {
                        if (file == null) {
                            return true;
                        }
                    }
                }
                if (z) {
                    Log.d("CacheLocationMgr", "========================================");
                    Log.d("CacheLocationMgr", "mKnownLocationMap contents:");
                    Log.d("CacheLocationMgr", "========================================");
                    for (Map.Entry<String, CacheLocation> entry : this.mKnownLocationMap.entrySet()) {
                        String valueOf2 = String.valueOf(entry.getKey());
                        String valueOf3 = String.valueOf(entry.getValue());
                        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 6 + String.valueOf(valueOf3).length());
                        sb2.append("  ");
                        sb2.append(valueOf2);
                        sb2.append(" => ");
                        sb2.append(valueOf3);
                        Log.d("CacheLocationMgr", sb2.toString());
                    }
                    Log.d("CacheLocationMgr", "========================================");
                    Log.d("CacheLocationMgr", "mLocationMetadataMap contents:");
                    Log.d("CacheLocationMgr", "========================================");
                    for (Map.Entry<CacheLocation, StorageMetadata> entry2 : this.mLocationMetadataMap.entrySet()) {
                        String valueOf4 = String.valueOf(entry2.getKey());
                        String valueOf5 = String.valueOf(entry2.getValue());
                        StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf4).length() + 6 + String.valueOf(valueOf5).length());
                        sb3.append("  ");
                        sb3.append(valueOf4);
                        sb3.append(" => ");
                        sb3.append(valueOf5);
                        Log.d("CacheLocationMgr", sb3.toString());
                    }
                }
                return false;
            }
            return true;
        } finally {
            this.mLock.readLock().unlock();
        }
    }

    public UuidAndRelativePath getUuidAndRelativePath(String absolutePath) {
        UUID volumeId;
        Preconditions.checkArgument(!TextUtils.isEmpty(absolutePath));
        for (CacheLocation cacheLocation : getKnownUsableLocations()) {
            StorageMetadata storageMetadata = getStorageMetadata(cacheLocation);
            if (storageMetadata != null) {
                String concat = String.valueOf(storageMetadata.getMountPoint()).concat("/");
                if (absolutePath.startsWith(concat) && (volumeId = getVolumeInformation(cacheLocation).getVolumeId()) != null) {
                    return UuidAndRelativePath.create(volumeId, absolutePath.substring(concat.length()));
                }
            }
        }
        return null;
    }

    public boolean isFilePathEmulated(String path) {
        try {
            String canonicalPath = new File(path).getCanonicalPath();
            this.mLock.readLock().lock();
            try {
                try {
                    for (Map.Entry<String, CacheLocation> entry : this.mKnownLocationMap.entrySet()) {
                        if (canonicalPath.startsWith(new File(entry.getKey()).getCanonicalPath())) {
                            return this.mLocationMetadataMap.get(entry.getValue()).isEmulated();
                        }
                    }
                } catch (IOException e) {
                    Log.e("CacheLocationMgr", "Got IOException when getting canonical path ", e);
                }
                try {
                    if (Environment.isExternalStorageEmulated()) {
                        return canonicalPath.startsWith(Environment.getExternalStorageDirectory().getCanonicalPath());
                    }
                    return false;
                } catch (IOException e2) {
                    Log.e("CacheLocationMgr", "Got IOException when getting canonical path ", e2);
                    return false;
                }
            } finally {
                this.mLock.readLock().unlock();
            }
        } catch (IOException e3) {
            Log.e("CacheLocationMgr", "Got IOException when getting canonical path ", e3);
            return false;
        }
    }

    public Map<CacheLocation, StorageMetadata> getStorageMetadataForKnownUsableLocations() {
        this.mLock.readLock().lock();
        try {
            HashMap hashMap = new HashMap();
            for (CacheLocation cacheLocation : getKnownUsableLocations()) {
                StorageMetadata storageMetadata = getStorageMetadata(cacheLocation);
                if (storageMetadata != null) {
                    hashMap.put(cacheLocation, storageMetadata);
                } else {
                    String valueOf = String.valueOf(cacheLocation);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 40);
                    sb.append("Got null storage metadata for location: ");
                    sb.append(valueOf);
                    Log.wtf("CacheLocationMgr", sb.toString(), new Throwable());
                }
            }
            return hashMap;
        } finally {
            this.mLock.readLock().unlock();
        }
    }

    /* loaded from: classes.dex */
    public class StorageMetadata {
        private String mDescription;
        private int mDescriptionId;
        private String mMountPoint;
        private EnumSet<StorageProbeUtils.ProbeMethod> mDiscoveryMethods = EnumSet.noneOf(StorageProbeUtils.ProbeMethod.class);
        private boolean mEmulated = false;
        private boolean mUsable = false;
        private boolean mRemovable = false;

        public StorageMetadata() {
        }

        public String toString() {
            int i = this.mDescriptionId;
            String str = this.mDescription;
            if (str == null) {
                str = "";
            }
            String valueOf = String.valueOf(this.mDiscoveryMethods);
            String str2 = this.mMountPoint;
            boolean z = this.mEmulated;
            boolean z2 = this.mUsable;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 127 + String.valueOf(valueOf).length() + String.valueOf(str2).length());
            sb.append("StorageMetadata{mDescriptionId='");
            sb.append(i);
            sb.append("mDescription='");
            sb.append(str);
            sb.append("', mDiscoveryMethods=");
            sb.append(valueOf);
            sb.append(", mMountPoint='");
            sb.append(str2);
            sb.append("', mEmulated=");
            sb.append(z);
            sb.append(", mUsable=");
            sb.append(z2);
            sb.append('}');
            return sb.toString();
        }

        public String getDescription(Context context, boolean debug, CacheLocation location) {
            String str = this.mDescription;
            String str2 = "";
            if (str == null) {
                int i = this.mDescriptionId;
                str = i != 0 ? context.getString(i) : "";
            }
            if (location.getStorageType() == CacheUtils.StorageType.EXTERNAL) {
                VolumeInformation volumeInformation = CacheLocationManager.this.getVolumeInformation(location);
                if (volumeInformation != null) {
                    Pair<String, String> readableFileSize = IOUtils.readableFileSize(volumeInformation.getTotalSpace(), IOUtils.getSizeUnitStrings(CacheLocationManager.this.mApplicationContext));
                    str2 = CacheLocationManager.this.mApplicationContext.getString(R.string.sdcard_external_storage, readableFileSize.first, readableFileSize.second);
                }
                if (!debug) {
                    return str2;
                }
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 20);
                sb.append(" (Discovered name: ");
                sb.append(str);
                sb.append(")");
                String sb2 = sb.toString();
                String valueOf = String.valueOf(str2);
                String valueOf2 = String.valueOf(sb2);
                return valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
            }
            return str;
        }

        public EnumSet<StorageProbeUtils.ProbeMethod> getDiscoveryMethods() {
            return this.mDiscoveryMethods;
        }

        public String getMountPoint() {
            return this.mMountPoint;
        }

        public boolean isEmulated() {
            return this.mEmulated;
        }

        public boolean isRemovable() {
            return this.mRemovable;
        }
    }

    /* loaded from: classes.dex */
    public static final class VolumeInformation {
        private long mFreeSpace;
        private long mTotalSpace;
        private UUID mVolumeId;

        public String toString() {
            long j = this.mFreeSpace;
            long j2 = this.mTotalSpace;
            String valueOf = String.valueOf(this.mVolumeId);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 96);
            sb.append("VolumeInformation{mFreeSpace=");
            sb.append(j);
            sb.append(", mTotalSpace=");
            sb.append(j2);
            sb.append(", mVolumeId=");
            sb.append(valueOf);
            sb.append('}');
            return sb.toString();
        }

        public long getFreeSpace() {
            return this.mFreeSpace;
        }

        public long getFreeSpaceInMegaBytes() {
            return this.mFreeSpace >> 20;
        }

        public long getTotalSpace() {
            return this.mTotalSpace;
        }

        public UUID getVolumeId() {
            return this.mVolumeId;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class UuidAndRelativePath {
        public abstract String getRelativePath();

        public abstract UUID getUuid();

        public static UuidAndRelativePath create(UUID uuid, String relativePath) {
            return new AutoValue_CacheLocationManager_UuidAndRelativePath(uuid, relativePath);
        }
    }
}
