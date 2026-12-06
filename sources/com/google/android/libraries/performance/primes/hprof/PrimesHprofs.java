package com.google.android.libraries.performance.primes.hprof;

import android.app.Application;
import android.app.admin.DevicePolicyManager;
import android.os.Build;

/* loaded from: classes.dex */
public final class PrimesHprofs {
    public static boolean isHeapDumpEligible(Application application) {
        return Build.VERSION.SDK_INT >= 23 && isDeviceEncrypted(application) && Build.FINGERPRINT.contains("userdebug");
    }

    private static boolean isDeviceEncrypted(Application application) {
        int storageEncryptionStatus;
        DevicePolicyManager devicePolicyManager = (DevicePolicyManager) application.getSystemService("device_policy");
        if (devicePolicyManager == null) {
            storageEncryptionStatus = 0;
        } else {
            storageEncryptionStatus = devicePolicyManager.getStorageEncryptionStatus();
        }
        return storageEncryptionStatus == 3 || storageEncryptionStatus == 4 || storageEncryptionStatus == 5;
    }
}
