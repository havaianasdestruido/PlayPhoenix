package com.google.android.libraries.performance.primes.metrics.storage;

import android.content.pm.IPackageStatsObserver;
import android.content.pm.PackageStats;
import com.google.common.flogger.GoogleLogger;
import java.util.concurrent.Semaphore;

/* loaded from: classes.dex */
final class PackageStatsCapture {
    private static final GoogleLogger logger = GoogleLogger.forInjectedClassName("com/google/android/libraries/performance/primes/metrics/storage/PackageStatsCapture");
    static final PackageStatsInvocation[] GETTER_INVOCATIONS = {new PackageStatsInvocation("getPackageSizeInfo", new Class[]{String.class, IPackageStatsObserver.class}), new PackageStatsInvocation("getPackageSizeInfo", new Class[]{String.class, Integer.TYPE, IPackageStatsObserver.class}), new PackageStatsInvocation("getPackageSizeInfoAsUser", new Class[]{String.class, Integer.TYPE, IPackageStatsObserver.class})};

    /* loaded from: classes.dex */
    final class PackageStatsCallback extends IPackageStatsObserver.Stub {
        private volatile PackageStats packageStats;
        private final Semaphore semaphore = new Semaphore(1);

        private PackageStatsCallback() {
        }

        public void onGetStatsCompleted(PackageStats packageStats, boolean z) {
            if (z) {
                PackageStatsCapture.logger.atConfig().withInjectedLogSite("com/google/android/libraries/performance/primes/metrics/storage/PackageStatsCapture$PackageStatsCallback", "onGetStatsCompleted", 48, "PackageStatsCapture.java").log("Success getting PackageStats: %s", packageStats);
                this.packageStats = packageStats;
            } else {
                PackageStatsCapture.logger.atWarning().withInjectedLogSite("com/google/android/libraries/performance/primes/metrics/storage/PackageStatsCapture$PackageStatsCallback", "onGetStatsCompleted", 51, "PackageStatsCapture.java").log("Failure getting PackageStats");
            }
            this.semaphore.release();
        }
    }

    /* loaded from: classes.dex */
    final class PackageStatsInvocation {
        private final String methodName;
        private final Class<?>[] paramTypes;

        PackageStatsInvocation(String str, Class<?>[] clsArr) {
            this.methodName = str;
            this.paramTypes = clsArr;
        }
    }
}
