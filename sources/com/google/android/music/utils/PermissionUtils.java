package com.google.android.music.utils;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import com.google.android.music.store.MediaStoreImportHelper;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class PermissionUtils {
    public static final String[] DEFAULT_REQUESTED_PERMISSIONS = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};

    /** Returns the audio permission appropriate for this Android release. */
    public static String getReadAudioPermission(int sdkInt) {
        return sdkInt >= 33 ? "android.permission.READ_MEDIA_AUDIO" : "android.permission.READ_EXTERNAL_STORAGE";
    }

    public static boolean showPermissionsRequestIfNeeded(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            if (!checkReadStoragePermission(context) || !checkWriteStoragePermission(context)) {
                return requestDefaultMusicPermissions((Activity) context);
            }
            return false;
        }
        return false;
    }

    public static boolean checkSelfPermission(Context context, String permissionName) {
        return context.checkPermission(permissionName, Process.myPid(), Process.myUid()) == 0;
    }

    public static boolean checkReadStoragePermission(Context context) {
        return checkSelfPermission(context, getReadAudioPermission(Build.VERSION.SDK_INT));
    }

    public static boolean checkWriteStoragePermission(Context context) {
        return checkSelfPermission(context, "android.permission.WRITE_EXTERNAL_STORAGE");
    }

    public static boolean checkFineLocationPermission(Context context) {
        return checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION");
    }

    public static boolean requestFineLocationPermission(final Activity activity) {
        return requestRuntimePermissions(activity, new String[]{"android.permission.ACCESS_FINE_LOCATION"}, 2);
    }

    public static boolean requestDefaultMusicPermissions(final Activity activity) {
        ArrayList arrayList = new ArrayList();
        if (!checkReadStoragePermission(activity)) {
            arrayList.add(getReadAudioPermission(Build.VERSION.SDK_INT));
        }
        if (!checkWriteStoragePermission(activity)) {
            arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        return requestRuntimePermissions(activity, (String[]) arrayList.toArray(new String[arrayList.size()]), 1);
    }

    private static boolean requestRuntimePermissions(final Activity activity, final String[] permissions, int permissionsRequestId) {
        if (Build.VERSION.SDK_INT < 23 || !MusicUtils.isContextValid(activity)) {
            return false;
        }
        activity.requestPermissions(permissions, permissionsRequestId);
        return true;
    }

    public static void onRequestPermissionsResult(Context context) {
        if (checkReadStoragePermission(context)) {
            MediaStoreImportHelper.requestDifferentialImport(context);
        }
    }
}
