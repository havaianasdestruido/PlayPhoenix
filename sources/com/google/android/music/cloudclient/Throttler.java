package com.google.android.music.cloudclient;

import android.support.v4.util.LruCache;

/* loaded from: classes.dex */
public class Throttler {
    private final long mDelayMillis;
    private final LruCache<String, Long> mLruCache;

    public Throttler(long delayMillis, int maxNumberOfKeys) {
        this.mDelayMillis = delayMillis;
        this.mLruCache = new LruCache<>(maxNumberOfKeys);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024 A[Catch: all -> 0x003f, TryCatch #0 {, blocks: (B:3:0x0002, B:5:0x0012, B:11:0x0024, B:12:0x002e), top: B:18:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002e A[Catch: all -> 0x003f, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0002, B:5:0x0012, B:11:0x0024, B:12:0x002e), top: B:18:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean isAllowed(java.lang.String r10) {
        /*
            r9 = this;
            monitor-enter(r9)
            android.support.v4.util.LruCache<java.lang.String, java.lang.Long> r0 = r9.mLruCache     // Catch: java.lang.Throwable -> L3f
            java.lang.Object r0 = r0.get(r10)     // Catch: java.lang.Throwable -> L3f
            java.lang.Long r0 = (java.lang.Long) r0     // Catch: java.lang.Throwable -> L3f
            long r1 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L3f
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L21
            long r5 = r0.longValue()     // Catch: java.lang.Throwable -> L3f
            long r5 = r1 - r5
            long r7 = r9.mDelayMillis     // Catch: java.lang.Throwable -> L3f
            int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r0 <= 0) goto L1f
            goto L21
        L1f:
            r0 = 0
            goto L22
        L21:
            r0 = 1
        L22:
            if (r0 == 0) goto L2e
            android.support.v4.util.LruCache<java.lang.String, java.lang.Long> r3 = r9.mLruCache     // Catch: java.lang.Throwable -> L3f
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Throwable -> L3f
            r3.put(r10, r1)     // Catch: java.lang.Throwable -> L3f
            goto L3d
        L2e:
            java.lang.String r1 = "Throttler"
            java.lang.String r2 = "Throttling request for key=%s"
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L3f
            r3[r4] = r10     // Catch: java.lang.Throwable -> L3f
            java.lang.String r10 = java.lang.String.format(r2, r3)     // Catch: java.lang.Throwable -> L3f
            android.util.Log.w(r1, r10)     // Catch: java.lang.Throwable -> L3f
        L3d:
            monitor-exit(r9)
            return r0
        L3f:
            r10 = move-exception
            monitor-exit(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.cloudclient.Throttler.isAllowed(java.lang.String):boolean");
    }
}
