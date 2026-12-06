package com.google.android.gms.common.config;

/* loaded from: classes.dex */
public abstract class GservicesValue<T> {
    private static final Object lock = new Object();
    private static GservicesReader gservicesReader = null;
    private static int sharedUserId = 0;

    /* loaded from: classes.dex */
    interface GservicesReader {
    }

    public static int getSharedUserId() {
        return sharedUserId;
    }

    public static boolean isInitialized() {
        boolean z;
        synchronized (lock) {
            z = gservicesReader != null;
        }
        return z;
    }
}
