// Standard AOSP hidden AIDL interface required at compile time by
// com.google.android.libraries.performance.primes.metriccapture.PackageStatsCapture.
package android.content.pm;

import android.content.pm.PackageStats;

oneway interface IPackageStatsObserver {
    void onGetStatsCompleted(in PackageStats pStats, boolean succeeded);
}
