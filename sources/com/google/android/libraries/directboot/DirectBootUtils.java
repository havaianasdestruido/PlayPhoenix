package com.google.android.libraries.directboot;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.UserManager;
import java.util.List;

/* loaded from: classes.dex */
public class DirectBootUtils {
    private static volatile boolean isUserUnlocked = !supportsDirectBoot();
    private static boolean useNewUserUnlocked = false;
    private static UserManager userManager;

    private DirectBootUtils() {
    }

    private static boolean checkUserUnlocked(Context context) {
        if (isUserUnlocked) {
            return true;
        }
        synchronized (DirectBootUtils.class) {
            if (isUserUnlocked) {
                return true;
            }
            boolean computeUserUnlockedWithPackageManager = useNewUserUnlocked ? computeUserUnlockedWithPackageManager(context) : computeUserUnlockedWithUserManager(context);
            if (computeUserUnlockedWithPackageManager) {
                isUserUnlocked = computeUserUnlockedWithPackageManager;
            }
            return computeUserUnlockedWithPackageManager;
        }
    }

    private static boolean computeUserUnlockedWithPackageManager(Context context) {
        List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(new Intent().setClassName(context, DirectBootHelperService.class.getName()), 268435968);
        return (queryIntentServices == null || queryIntentServices.isEmpty()) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
        if (r2.isUserRunning(android.os.Process.myUserHandle()) == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002c, code lost:
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
        if (r0 == false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002f, code lost:
        com.google.android.libraries.directboot.DirectBootUtils.userManager = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0031, code lost:
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean computeUserUnlockedWithUserManager(android.content.Context r6) {
        /*
            r0 = 1
            r1 = 1
        L2:
            r2 = 2
            r3 = 0
            r4 = 0
            if (r1 > r2) goto L2c
            android.os.UserManager r2 = getUserManager(r6)
            if (r2 != 0) goto Le
            return r0
        Le:
            boolean r5 = r2.isUserUnlocked()     // Catch: java.lang.NullPointerException -> L1f
            if (r5 != 0) goto L2d
            android.os.UserHandle r5 = android.os.Process.myUserHandle()     // Catch: java.lang.NullPointerException -> L1f
            boolean r6 = r2.isUserRunning(r5)     // Catch: java.lang.NullPointerException -> L1f
            if (r6 != 0) goto L2c
            goto L2d
        L1f:
            r2 = move-exception
            java.lang.String r4 = "DirectBootUtils"
            java.lang.String r5 = "Failed to check if user is unlocked."
            android.util.Log.w(r4, r5, r2)
            com.google.android.libraries.directboot.DirectBootUtils.userManager = r3
            int r1 = r1 + 1
            goto L2
        L2c:
            r0 = 0
        L2d:
            if (r0 == 0) goto L31
            com.google.android.libraries.directboot.DirectBootUtils.userManager = r3
        L31:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.directboot.DirectBootUtils.computeUserUnlockedWithUserManager(android.content.Context):boolean");
    }

    static UserManager getUserManager(Context context) {
        if (userManager == null) {
            userManager = (UserManager) context.getSystemService(UserManager.class);
        }
        return userManager;
    }

    public static boolean isUserUnlocked(Context context) {
        return !supportsDirectBoot() || checkUserUnlocked(context);
    }

    public static boolean supportsDirectBoot() {
        return Build.VERSION.SDK_INT >= 24;
    }
}
