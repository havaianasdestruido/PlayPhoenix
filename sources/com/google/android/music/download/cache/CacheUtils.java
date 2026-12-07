package com.google.android.music.download.cache;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.google.android.music.log.Log;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.MusicFile;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.MusicUtils;
import java.io.File;
import java.util.UUID;

/* loaded from: classes.dex */
public class CacheUtils {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.DOWNLOAD);
    private static final boolean LOGV_CACHE = DebugUtils.isLoggable(DebugUtils.MusicTag.CACHE);

    /* loaded from: classes.dex */
    public enum StorageType {
        INTERNAL,
        EXTERNAL,
        SECONDARY_EXTERNAL
    }

    public static boolean isExternalStorageMounted() {
        if (!"mounted".equals(Environment.getExternalStorageState())) {
            if (LOGV) {
                Log.i("CacheUtils", "External storage is not mounted");
                return false;
            }
            return false;
        }
        return true;
    }

    public static File resolveArtPath(Context context, String localCopyPath, int localCopyStorageType, UUID volumeId) {
        return resolvePath(context, localCopyPath, localCopyStorageType, volumeId, "artwork");
    }

    public static File resolveMusicPath(Context context, String localCopyPath, int localCopyStorageType, UUID volumeId) {
        return resolvePath(context, localCopyPath, localCopyStorageType, volumeId, "music");
    }

    public static File resolvePath(Context context, String localCopyPath, int localCopyStorageType, UUID volumeId, String subDir) {
        File file;
        if (TextUtils.isEmpty(localCopyPath)) {
            return null;
        }
        if (volumeId != null) {
            file = getCacheDirectoryById(context, volumeId, subDir);
        } else {
            if (localCopyStorageType != 0) {
                if (localCopyStorageType == 1) {
                    file = getInternalCacheDirectory(context, subDir);
                } else if (localCopyStorageType == 2) {
                    file = getExternalCacheDirectory(context, subDir);
                } else if (localCopyStorageType == 3) {
                    file = getSelectedVolumeCacheDirectory(context, subDir);
                } else {
                    StringBuilder sb = new StringBuilder(42);
                    sb.append("Unexpected storage type value: ");
                    sb.append(localCopyStorageType);
                    Log.wtf("CacheUtils", sb.toString());
                }
            }
            file = null;
        }
        if (file == null) {
            return null;
        }
        if (LOGV_CACHE) {
            String valueOf = String.valueOf(new File(file, localCopyPath).getAbsolutePath());
            Log.v("CacheUtils", valueOf.length() != 0 ? "Path resolved to ".concat(valueOf) : new String("Path resolved to "));
        }
        return new File(file, localCopyPath);
    }

    public static File resolveMusicPath(Context context, MusicFile file) {
        return resolvePath(context, file.getLocalCopyPath(), file.getLocalCopyStorageType(), MusicUtils.getUUIDFromString(file.getLocalCopyStorageVolumeId()), "music");
    }

    @Deprecated
    /* loaded from: classes.dex */
    public static class ArtworkPathResolver {
        private final File mExternalCacheDirectory;
        private final File mInternalCacheDirectory;

        public ArtworkPathResolver(Context context) {
            this.mExternalCacheDirectory = CacheUtils.getExternalCacheDirectory(context, null);
            this.mInternalCacheDirectory = CacheUtils.getInternalCacheDirectory(context, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
        /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.io.File resolveArtworkPath(java.lang.String r4, int r5) {
            /*
                r3 = this;
                r0 = 0
                if (r5 == 0) goto L29
                r1 = 1
                if (r5 == r1) goto L26
                r1 = 2
                if (r5 == r1) goto L23
                r1 = 42
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>(r1)
                java.lang.String r1 = "Unexpected storage type value: "
                r2.append(r1)
                r2.append(r5)
                java.lang.String r5 = r2.toString()
                java.lang.String r1 = "CacheUtils"
                com.google.android.music.log.Log.wtf(r1, r5)
                goto L2a
            L23:
                java.io.File r5 = r3.mExternalCacheDirectory
                goto L2b
            L26:
                java.io.File r5 = r3.mInternalCacheDirectory
                goto L2b
            L29:
            L2a:
                r5 = r0
            L2b:
                if (r5 != 0) goto L2e
                goto L33
            L2e:
                java.io.File r0 = new java.io.File
                r0.<init>(r5, r4)
            L33:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.download.cache.CacheUtils.ArtworkPathResolver.resolveArtworkPath(java.lang.String, int):java.io.File");
        }
    }

    public static File getExternalMusicCacheDirectory(Context context) {
        return getExternalCacheDirectory(context, "music");
    }

    public static File getInternalMusicCacheDirectory(Context context) {
        return getInternalCacheDirectory(context, "music");
    }

    public static File getInternalRequestCacheDirectory(Context context) {
        return getInternalCacheDirectory(context, "requests");
    }

    public static File getSelectedVolumeCacheDirectory(Context context, String subDir) {
        CacheLocation selectedVolume = getSelectedVolume(context);
        if (selectedVolume == null) {
            return null;
        }
        return new File(selectedVolume.getPath(), subDir);
    }

    private static File getCacheDirectoryById(Context context, UUID volumeId, String subDir) {
        File file;
        CacheLocation knownLocationByID = CacheLocationManager.getInstance(context).getKnownLocationByID(volumeId);
        if (knownLocationByID == null) {
            file = getInternalCacheDirectory(context, subDir);
        } else {
            file = new File(knownLocationByID.getPath(), subDir);
        }
        if (LOGV_CACHE) {
            String valueOf = String.valueOf(file.getAbsolutePath());
            Log.v("CacheUtils", valueOf.length() != 0 ? "getMusicCacheDirectoryById resolved to: ".concat(valueOf) : new String("getMusicCacheDirectoryById resolved to: "));
        }
        return file;
    }

    public static boolean isVolumeMounted(UUID volumeId, Context context) {
        return CacheLocationManager.getInstance(context).getKnownLocationByID(volumeId) != null;
    }

    public static File getInternalCacheDirectory(Context context, String subDir) {
        File filesDir = context.getFilesDir();
        if (filesDir != null) {
            return subDir != null ? new File(filesDir, subDir) : filesDir;
        }
        Log.w("CacheUtils", "Context.getFilesDir() returned null. Check if a bad context was provided.");
        return null;
    }

    public static File getExternalCacheDirectory(Context context, String subDir) {
        File file;
        if (isExternalStorageMounted()) {
            try {
                file = context.getExternalFilesDir(null);
            } catch (RuntimeException e) {
                Log.e("CacheUtils", "Context.getExternalFilesDir exploded.", e);
                file = null;
            }
            if (file == null) {
                return null;
            }
            return subDir != null ? new File(file, subDir) : file;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static CacheLocation getSelectedVolume(Context context) {
        Object obj = new Object();
        try {
            try {
                return CacheLocationManager.getInstance(context).getKnownLocationByID(MusicPreferences.getMusicPreferences(context, obj).getSelectedStorageVolumeId());
            } catch (Throwable e2) {
            }
            return null;
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }

    public static boolean cleanUpDirectory(File dir) {
        if (dir.isDirectory()) {
            File[] listFiles = dir.listFiles();
            if (listFiles == null) {
                return dir.delete();
            }
            boolean z = true;
            for (File file : listFiles) {
                z = file.delete() && z;
            }
            return dir.delete() && z;
        }
        return false;
    }

    @Deprecated
    public static File getExternalMusicCacheDirectory_Old(Context context) {
        return getExternalCacheDirectory_Old(context, "music");
    }

    @Deprecated
    public static File getInternalMusicCacheDirectory_Old(Context context) {
        return getInternalCacheDirectory_Old(context, "music");
    }

    @Deprecated
    public static File getInternalArtworkCacheDirectory_Old(Context context) {
        return getInternalCacheDirectory_Old(context, "artwork");
    }

    @Deprecated
    private static File getInternalCacheDirectory_Old(Context context, String dir) {
        File cacheDir = context.getCacheDir();
        if (cacheDir != null) {
            return new File(cacheDir, dir);
        }
        return null;
    }

    @Deprecated
    private static File getExternalCacheDirectory_Old(Context context, String dir) {
        File externalCacheDir;
        if (isExternalStorageMounted() && (externalCacheDir = context.getExternalCacheDir()) != null) {
            return new File(externalCacheDir, dir);
        }
        return null;
    }

    public static int getSchemaValueForStorageType(StorageType type) {
        if (type == StorageType.INTERNAL) {
            return 1;
        }
        if (type != StorageType.SECONDARY_EXTERNAL) {
            return 2;
        }
        return 3;
    }

    public static StorageType getStorageTypeForSchemaValue(int value) {
        if (value != 1) {
            if (value != 2) {
                if (value == 3) {
                    return StorageType.SECONDARY_EXTERNAL;
                }
                StringBuilder sb = new StringBuilder(26);
                sb.append("invalid value: ");
                sb.append(value);
                throw new IllegalArgumentException(sb.toString());
            }
            return StorageType.EXTERNAL;
        }
        return StorageType.INTERNAL;
    }

    public static boolean setupSecondaryStorageLocation(CacheLocation loc) {
        File path = loc.getPath();
        if (path.exists()) {
            if (!path.isDirectory()) {
                String valueOf = String.valueOf(path.getAbsolutePath());
                Log.w("CacheUtils", valueOf.length() != 0 ? "Path given already exists and is not a folder: ".concat(valueOf) : new String("Path given already exists and is not a folder: "));
                return false;
            }
            return true;
        }
        return path.mkdirs();
    }

    public static boolean isRemoteLocationSideLoaded(String remoteLocation) {
        return remoteLocation.startsWith("mediastore:");
    }
}
