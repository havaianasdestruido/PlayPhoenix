package com.google.android.libraries.directboot;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.UserManager;
import android.support.v4.app.NotificationCompat;
import java.util.List;

/* loaded from: classes.dex */
public class DirectBootUtils {
    private static volatile boolean isUserUnlocked = !supportsDirectBoot();
    private static boolean useNewUserUnlocked = false;
    private static UserManager userManager;

    private DirectBootUtils() {
    }

    public static boolean supportsDirectBoot() {
        return Build.VERSION.SDK_INT >= 24;
    }

    public static boolean isUserUnlocked(Context context) {
        return !supportsDirectBoot() || checkUserUnlocked(context);
    }

    private static boolean computeUserUnlockedWithPackageManager(Context context) {
        List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(new Intent().setClassName(context, DirectBootHelperService.class.getName()), NotificationCompat.FLAG_GROUP_SUMMARY);
        return (queryIntentServices == null || queryIntentServices.isEmpty()) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001f, code lost:
        if (r2.isUserRunning(android.os.Process.myUserHandle()) == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0021, code lost:
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
        if (r4 == false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
        com.google.android.libraries.directboot.DirectBootUtils.userManager = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0034, code lost:
        return r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean computeUserUnlockedWithUserManager(android.content.Context r6) {
        /*
            r0 = 1
            r1 = 1
        L3:
            r2 = 2
            r3 = 0
            r4 = 0
            if (r1 > r2) goto L30
            android.os.UserManager r2 = getUserManager(r6)
            if (r2 != 0) goto L10
        Lf:
            return r0
        L10:
            boolean r5 = r2.isUserUnlocked()     // Catch: java.lang.NullPointerException -> L23
            if (r5 != 0) goto L21
            android.os.UserHandle r5 = android.os.Process.myUserHandle()     // Catch: java.lang.NullPointerException -> L23
            boolean r6 = r2.isUserRunning(r5)     // Catch: java.lang.NullPointerException -> L23
            if (r6 != 0) goto L22
        L21:
            r4 = 1
        L22:
            goto L30
        L23:
            r2 = move-exception
            java.lang.String r4 = "DirectBootUtils"
            java.lang.String r5 = "Failed to check if user is unlocked."
            android.util.Log.w(r4, r5, r2)
            com.google.android.libraries.directboot.DirectBootUtils.userManager = r3
            int r1 = r1 + 1
            goto L3
        L30:
            if (r4 == 0) goto L34
            com.google.android.libraries.directboot.DirectBootUtils.userManager = r3
        L34:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.directboot.DirectBootUtils.computeUserUnlockedWithUserManager(android.content.Context):boolean");
    }

    private static boolean checkUserUnlocked(Context context) {
        boolean computeUserUnlockedWithUserManager;
        if (isUserUnlocked) {
            return true;
        }
        synchronized (DirectBootUtils.class) {
            if (isUserUnlocked) {
                return true;
            }
            if (useNewUserUnlocked) {
                computeUserUnlockedWithUserManager = computeUserUnlockedWithPackageManager(context);
            } else {
                computeUserUnlockedWithUserManager = computeUserUnlockedWithUserManager(context);
            }
            if (computeUserUnlockedWithUserManager) {
                isUserUnlocked = computeUserUnlockedWithUserManager;
            }
            return computeUserUnlockedWithUserManager;
        }
    }

    static UserManager getUserManager(Context context) {
        if (userManager == null) {
            userManager = (UserManager) context.getSystemService(UserManager.class);
        }
        return userManager;
    }

    public static Context getDeviceProtectedStorageContext(Context context) {
        if (context.isDeviceProtectedStorage()) {
            return context;
        }
        return context.createDeviceProtectedStorageContext();
    }

    public static Context getDeviceProtectedStorageContextOrFallback(Context context) {
        if (!supportsDirectBoot()) {
            return context;
        }
        return getDeviceProtectedStorageContext(context);
    }
}
