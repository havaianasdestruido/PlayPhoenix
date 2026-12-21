package com.google.android.music.store;

import android.util.Log;
import com.google.android.music.download.cache.CacheLocation;
import com.google.android.music.download.cache.CacheLocationManager;
import com.google.android.music.utils.DbUtils;
import java.util.ArrayList;
import java.util.UUID;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class Filters {
    private static final String[] FILTERS = {"Domain!=6", "Domain!=6 AND LocalCopyType IN (200,300)", "Domain!=6 AND LocalCopyType IN (100,200,300)", "Domain=0", "+Domain=0 AND LocalCopyType IN (200,300)", "+Domain=0 AND LocalCopyType IN (100,200,300)", "+Domain=0 AND LocalCopyType = 300"};

    public static String getFilter(int index) {
        String str = FILTERS[index];
        if (shouldApplyVolumeFilter(index)) {
            String currentVolumesFilter = getCurrentVolumesFilter();
            return DbUtils.addAndCondition(new StringBuilder(str), '(' + DbUtils.addOrCondition(new StringBuilder(currentVolumesFilter), "LocalCopyType=300").toString() + ')').toString();
        }
        return str;
    }

    public static String getFilterWithoutVolumeCondition(int index) {
        return FILTERS[index];
    }

    private static boolean shouldApplyVolumeFilter(int index) {
        if (index == 1 || index == 2 || index == 4 || index == 5) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int getMusicFilterIndex(android.content.Context context, boolean localOnly, boolean includeStreamable) {
        /*
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            com.google.android.music.preferences.MusicPreferences r4 = com.google.android.music.preferences.MusicPreferences.getMusicPreferences(r4, r0)
            boolean r1 = r4.isCachedStreamingMusicEnabled()     // Catch: java.lang.Throwable -> L35
            r2 = 0
            r3 = 1
            if (r5 == 0) goto L1b
            boolean r4 = r4.isDownloadedOnlyMode()     // Catch: java.lang.Throwable -> L35
            if (r4 != 0) goto L19
            goto L1b
        L19:
            r4 = 0
            goto L1c
        L1b:
            r4 = 1
        L1c:
            com.google.android.music.preferences.MusicPreferences.releaseMusicPreferences(r0)
            r5 = r6 ^ 1
            if (r4 != 0) goto L31
            if (r1 == 0) goto L2d
            if (r5 == 0) goto L2b
            r4 = 5
            goto L2c
        L2b:
            r4 = 2
        L2c:
            return r4
        L2d:
            if (r5 == 0) goto L30
            r3 = 4
        L30:
            return r3
        L31:
            if (r5 == 0) goto L34
            r2 = 3
        L34:
            return r2
        L35:
            r4 = move-exception
            com.google.android.music.preferences.MusicPreferences.releaseMusicPreferences(r0)
            throw r4
        */
        Object token = new Object();
        com.google.android.music.preferences.MusicPreferences preferences =
                com.google.android.music.preferences.MusicPreferences.getMusicPreferences(context, token);
        boolean cachedStreaming;
        boolean downloadedOnly;
        try {
            cachedStreaming = preferences.isCachedStreamingMusicEnabled();
            downloadedOnly = preferences.isDownloadedOnlyMode();
        } finally {
            com.google.android.music.preferences.MusicPreferences.releaseMusicPreferences(token);
        }
        return getMusicFilterIndex(localOnly, downloadedOnly, cachedStreaming, includeStreamable);
    }

    static int getMusicFilterIndex(boolean localOnly, boolean downloadedOnly,
            boolean cachedStreaming, boolean includeStreamable) {
        boolean includeLocalCopies = !includeStreamable;
        if (!(localOnly && downloadedOnly)) {
            return includeLocalCopies ? 3 : 0;
        }
        if (cachedStreaming) {
            return includeLocalCopies ? 5 : 2;
        }
        return includeLocalCopies ? 4 : 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int setExternalFiltering(int filterIndex, boolean allowExternal) {
        if (!allowExternal) {
            switch (filterIndex) {
                case 0:
                    return 3;
                case 1:
                    return 4;
                case 2:
                    return 5;
                case 3:
                case 4:
                case 5:
                case 6:
                    return filterIndex;
            }
        } else if (filterIndex == 0 || filterIndex == 1 || filterIndex == 2) {
            return filterIndex;
        } else {
            if (filterIndex == 3) {
                return 0;
            }
            if (filterIndex == 4) {
                return 1;
            }
            if (filterIndex == 5) {
                return 2;
            }
        }
        StringBuilder sb = new StringBuilder(33);
        sb.append("Unknown filter value: ");
        sb.append(filterIndex);
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean doesExcludeOnlineMusic(int filterIndex) {
        switch (filterIndex) {
            case 0:
            case 3:
                return false;
            case 1:
            case 2:
            case 4:
            case 5:
            case 6:
                return true;
            default:
                StringBuilder sb = new StringBuilder(33);
                sb.append("Unknown filter value: ");
                sb.append(filterIndex);
                throw new IllegalArgumentException(sb.toString());
        }
    }

    static String getCurrentVolumesFilter() {
        CacheLocationManager instanceNoContext = CacheLocationManager.getInstanceNoContext();
        StringBuilder sb = new StringBuilder();
        if (instanceNoContext != null) {
            ArrayList arrayList = new ArrayList();
            for (CacheLocation cacheLocation : instanceNoContext.getKnownUsableLocations()) {
                UUID volumeId = cacheLocation.getVolumeId();
                if (volumeId != null) {
                    arrayList.add(volumeId.toString());
                }
            }
            if (!arrayList.isEmpty()) {
                sb.append("LocalCopyStorageVolumeId");
                DbUtils.stringAppendIN(sb, arrayList);
            } else {
                Log.wtf("MusicFilters", "Volume list is empty. This shouldn't ever happen.");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String appendUserAllFilter(boolean suppressDomainIndex) {
        if (suppressDomainIndex) {
            return "+Domain=0";
        }
        return "Domain=0";
    }
}
