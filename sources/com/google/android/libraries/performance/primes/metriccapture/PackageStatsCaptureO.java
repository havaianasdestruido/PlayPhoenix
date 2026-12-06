package com.google.android.libraries.performance.primes.metriccapture;

import android.app.usage.StorageStats;
import android.app.usage.StorageStatsManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.PackageStats;
import android.os.Process;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import com.google.android.libraries.performance.primes.PrimesLog;
import com.google.android.libraries.stitch.util.ThreadUtil;
import java.io.IOException;
import java.util.UUID;

/* loaded from: classes.dex */
final class PackageStatsCaptureO {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static PackageStats getPackageStats(Context context) {
        UUID uuid;
        ThreadUtil.ensureBackgroundThread();
        StorageManager storageManager = (StorageManager) context.getSystemService(StorageManager.class);
        if (storageManager == null) {
            PrimesLog.e("PackageStatsO", "StorageManager is not available", new Object[0]);
            return null;
        }
        try {
            try {
                StorageStatsManager storageStatsManager = (StorageStatsManager) context.getSystemService(StorageStatsManager.class);
                String packageName = context.getPackageName();
                PackageStats packageStats = new PackageStats(packageName);
                for (StorageVolume storageVolume : storageManager.getStorageVolumes()) {
                    if (storageVolume.getState().equals("mounted") && (uuid = getUuid(storageVolume)) != null) {
                        try {
                            addStorageToPackageStats(packageStats, storageStatsManager.queryStatsForPackage(uuid, packageName, Process.myUserHandle()), StorageManager.UUID_DEFAULT.equals(uuid));
                        } catch (PackageManager.NameNotFoundException | IOException | RuntimeException e) {
                            PrimesLog.e("PackageStatsO", "queryStatsForPackage() call failed", e, new Object[0]);
                        }
                    }
                }
                return packageStats;
            } catch (RuntimeException e2) {
                e = e2;
                PrimesLog.w("PackageStatsO", "StorageStatsManager is not available", e, new Object[0]);
                return null;
            }
        } catch (Error e3) {
            e = e3;
            PrimesLog.w("PackageStatsO", "StorageStatsManager is not available", e, new Object[0]);
            return null;
        }
    }

    private static UUID getUuid(StorageVolume storageVolume) {
        String uuid = storageVolume.getUuid();
        try {
            PrimesLog.d("PackageStatsO", "UUID for %s", uuid);
            return uuid == null ? StorageManager.UUID_DEFAULT : UUID.fromString(uuid);
        } catch (IllegalArgumentException e) {
            PrimesLog.e("PackageStatsO", "Invalid UUID format: '%s'", uuid);
            return null;
        }
    }

    private static void addStorageToPackageStats(PackageStats packageStats, StorageStats storageStats, boolean internalStorage) {
        if (internalStorage) {
            packageStats.codeSize += storageStats.getAppBytes();
            packageStats.dataSize += storageStats.getDataBytes() - storageStats.getCacheBytes();
            packageStats.cacheSize += storageStats.getCacheBytes();
            return;
        }
        packageStats.externalCodeSize += storageStats.getAppBytes();
        packageStats.externalDataSize += storageStats.getDataBytes() - storageStats.getCacheBytes();
        packageStats.externalCacheSize += storageStats.getCacheBytes();
    }
}
