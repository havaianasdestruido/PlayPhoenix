package com.google.android.libraries.performance.primes.metriccapture;

import android.content.Context;
import android.content.pm.IPackageStatsObserver;
import android.content.pm.PackageManager;
import android.content.pm.PackageStats;
import android.os.Build;
import android.os.Process;
import com.google.android.libraries.performance.primes.PrimesLog;
import com.google.android.libraries.stitch.util.ThreadUtil;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class PackageStatsCapture {
    static final PackageStatsInvocation[] GETTER_INVOCATIONS = {new PackageStatsInvocation("getPackageSizeInfo", new Class[]{String.class, IPackageStatsObserver.class}), new PackageStatsInvocation("getPackageSizeInfo", new Class[]{String.class, Integer.TYPE, IPackageStatsObserver.class}), new PackageStatsInvocation("getPackageSizeInfoAsUser", new Class[]{String.class, Integer.TYPE, IPackageStatsObserver.class})};

    private PackageStatsCapture() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class PackageStatsCallback extends IPackageStatsObserver.Stub {
        private volatile PackageStats packageStats;
        private final Semaphore semaphore;

        private PackageStatsCallback() {
            this.semaphore = new Semaphore(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void acquireLock() throws InterruptedException {
            this.semaphore.acquire();
        }

        public void onGetStatsCompleted(PackageStats stats, boolean success) {
            if (success) {
                String valueOf = String.valueOf(stats);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 30);
                sb.append("Success getting PackageStats: ");
                sb.append(valueOf);
                PrimesLog.d("PackageStatsCapture", sb.toString(), new Object[0]);
                this.packageStats = stats;
            } else {
                PrimesLog.w("PackageStatsCapture", "Failure getting PackageStats", new Object[0]);
            }
            this.semaphore.release();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public PackageStats waitForStats(long timeoutMs) throws InterruptedException {
            if (this.semaphore.tryAcquire(timeoutMs, TimeUnit.MILLISECONDS)) {
                return this.packageStats;
            }
            PrimesLog.w("PackageStatsCapture", "Timeout while waiting for PackageStats callback", new Object[0]);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class PackageStatsInvocation {
        private final String methodName;
        private final Class<?>[] paramTypes;

        PackageStatsInvocation(String methodName, Class<?>[] paramTypes) {
            this.methodName = methodName;
            this.paramTypes = paramTypes;
        }

        Object[] params(String packageName, int uid, IPackageStatsObserver callback) {
            Class<?>[] clsArr = this.paramTypes;
            if (clsArr.length == 2 && clsArr[0] == String.class && clsArr[1] == IPackageStatsObserver.class) {
                return new Object[]{packageName, callback};
            }
            Class<?>[] clsArr2 = this.paramTypes;
            if (clsArr2.length == 3 && clsArr2[0] == String.class && clsArr2[1] == Integer.TYPE && this.paramTypes[2] == IPackageStatsObserver.class) {
                return new Object[]{packageName, Integer.valueOf(uid), callback};
            }
            throw new IllegalArgumentException("Invalid parameter for PackageStatsInvocation.");
        }

        boolean invoke(PackageManager packageManager, String packageName, int uid, IPackageStatsObserver callback) {
            try {
                packageManager.getClass().getMethod(this.methodName, this.paramTypes).invoke(packageManager, params(packageName, uid, callback));
                return true;
            } catch (Error e) {
                e = e;
                PrimesLog.i("PackageStatsCapture", e.getClass().getSimpleName() + " for " + this.methodName + '(' + Arrays.asList(this.paramTypes) + ") invocation", new Object[0]);
                return false;
            } catch (NoSuchMethodException e2) {
                PrimesLog.d("PackageStatsCapture", "PackageStats getter not found", e2, new Object[0]);
                return false;
            } catch (Exception e3) {
                e = e3;
                PrimesLog.i("PackageStatsCapture", e.getClass().getSimpleName() + " for " + this.methodName + '(' + Arrays.asList(this.paramTypes) + ") invocation", new Object[0]);
                return false;
            }
        }
    }

    private static boolean isCallbackPresent() {
        try {
            return !Modifier.isAbstract(PackageStatsCallback.class.getMethod("onGetStatsCompleted", PackageStats.class, Boolean.TYPE).getModifiers());
        } catch (Error | Exception e) {
            PrimesLog.d("PackageStatsCapture", "failure", e, new Object[0]);
            return false;
        }
    }

    static PackageStats getPackageStatsUsingInternalAPI(Context context, long callbackTimeoutMs, PackageStatsInvocation... getterInvocations) {
        if (!isCallbackPresent()) {
            PrimesLog.w("PackageStatsCapture", "Callback implementation stripped by proguard.", new Object[0]);
            return null;
        }
        PackageStatsCallback packageStatsCallback = new PackageStatsCallback();
        try {
            packageStatsCallback.acquireLock();
            PackageManager packageManager = context.getPackageManager();
            String packageName = context.getPackageName();
            int myUid = Process.myUid();
            for (PackageStatsInvocation packageStatsInvocation : getterInvocations) {
                if (packageStatsInvocation.invoke(packageManager, packageName, myUid, packageStatsCallback)) {
                    PrimesLog.i("PackageStatsCapture", "Success invoking PackageStats capture.", new Object[0]);
                    return packageStatsCallback.waitForStats(callbackTimeoutMs);
                }
            }
            PrimesLog.w("PackageStatsCapture", "Couldn't capture PackageStats.", new Object[0]);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return null;
    }

    private static boolean hasPkgPermission(Context context) {
        return context.getPackageManager().checkPermission("android.permission.GET_PACKAGE_SIZE", context.getPackageName()) == 0 || context.checkCallingOrSelfPermission("android.permission.GET_PACKAGE_SIZE") == 0;
    }

    public static PackageStats getPackageStats(Context context) {
        ThreadUtil.ensureBackgroundThread();
        if (Build.VERSION.SDK_INT >= 26) {
            return PackageStatsCaptureO.getPackageStats(context);
        }
        if (hasPkgPermission(context)) {
            return getPackageStatsUsingInternalAPI(context, 15000L, GETTER_INVOCATIONS);
        }
        PrimesLog.w("PackageStatsCapture", "android.permission.GET_PACKAGE_SIZE required", new Object[0]);
        return null;
    }
}
