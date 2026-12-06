package com.google.android.gms.internal;

import com.google.android.gms.internal.zzay;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class zzbz {
    protected static final String TAG = zzbz.class.getSimpleName();
    private final String className;
    private final zzbd zzpy;
    private final String zzrb;
    private List<Class> zzre;
    private final int zzrc = 2;
    private volatile Method zzrd = null;
    private CountDownLatch zzrf = new CountDownLatch(1);

    public zzbz(zzbd zzbdVar, String str, String str2, List<Class> list) {
        this.zzpy = zzbdVar;
        this.className = str;
        this.zzrb = str2;
        this.zzre = new ArrayList(list);
        this.zzpy.zzaH().submit(new Runnable() { // from class: com.google.android.gms.internal.zzbz.1
            @Override // java.lang.Runnable
            public void run() {
                zzbz.this.zzbk();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0042, code lost:
        if (r4.zzrd == null) goto L4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void zzbk() {
        /*
            r4 = this;
            com.google.android.gms.internal.zzbd r0 = r4.zzpy     // Catch: java.lang.Throwable -> L45 java.lang.NullPointerException -> L4c java.lang.NoSuchMethodException -> L4e java.lang.ClassNotFoundException -> L50 java.io.UnsupportedEncodingException -> L52 com.google.android.gms.internal.zzay.zza -> L54
            dalvik.system.DexClassLoader r0 = r0.zzaI()     // Catch: java.lang.Throwable -> L45 java.lang.NullPointerException -> L4c java.lang.NoSuchMethodException -> L4e java.lang.ClassNotFoundException -> L50 java.io.UnsupportedEncodingException -> L52 com.google.android.gms.internal.zzay.zza -> L54
            com.google.android.gms.internal.zzbd r1 = r4.zzpy     // Catch: java.lang.Throwable -> L45 java.lang.NullPointerException -> L4c java.lang.NoSuchMethodException -> L4e java.lang.ClassNotFoundException -> L50 java.io.UnsupportedEncodingException -> L52 com.google.android.gms.internal.zzay.zza -> L54
            byte[] r1 = r1.zzaK()     // Catch: java.lang.Throwable -> L45 java.lang.NullPointerException -> L4c java.lang.NoSuchMethodException -> L4e java.lang.ClassNotFoundException -> L50 java.io.UnsupportedEncodingException -> L52 com.google.android.gms.internal.zzay.zza -> L54
            java.lang.String r2 = r4.className     // Catch: java.lang.Throwable -> L45 java.lang.NullPointerException -> L4c java.lang.NoSuchMethodException -> L4e java.lang.ClassNotFoundException -> L50 java.io.UnsupportedEncodingException -> L52 com.google.android.gms.internal.zzay.zza -> L54
            java.lang.String r1 = r4.zzd(r1, r2)     // Catch: java.lang.Throwable -> L45 java.lang.NullPointerException -> L4c java.lang.NoSuchMethodException -> L4e java.lang.ClassNotFoundException -> L50 java.io.UnsupportedEncodingException -> L52 com.google.android.gms.internal.zzay.zza -> L54
            java.lang.Class r0 = r0.loadClass(r1)     // Catch: java.lang.Throwable -> L45 java.lang.NullPointerException -> L4c java.lang.NoSuchMethodException -> L4e java.lang.ClassNotFoundException -> L50 java.io.UnsupportedEncodingException -> L52 com.google.android.gms.internal.zzay.zza -> L54
            if (r0 != 0) goto L1e
        L18:
            java.util.concurrent.CountDownLatch r0 = r4.zzrf
            r0.countDown()
            return
        L1e:
            com.google.android.gms.internal.zzbd r1 = r4.zzpy     // Catch: java.lang.Throwable -> L45 java.lang.NullPointerException -> L4c java.lang.NoSuchMethodException -> L4e java.lang.ClassNotFoundException -> L50 java.io.UnsupportedEncodingException -> L52 com.google.android.gms.internal.zzay.zza -> L54
            byte[] r1 = r1.zzaK()     // Catch: java.lang.Throwable -> L45 java.lang.NullPointerException -> L4c java.lang.NoSuchMethodException -> L4e java.lang.ClassNotFoundException -> L50 java.io.UnsupportedEncodingException -> L52 com.google.android.gms.internal.zzay.zza -> L54
            java.lang.String r2 = r4.zzrb     // Catch: java.lang.Throwable -> L45 java.lang.NullPointerException -> L4c java.lang.NoSuchMethodException -> L4e java.lang.ClassNotFoundException -> L50 java.io.UnsupportedEncodingException -> L52 com.google.android.gms.internal.zzay.zza -> L54
            java.lang.String r1 = r4.zzd(r1, r2)     // Catch: java.lang.Throwable -> L45 java.lang.NullPointerException -> L4c java.lang.NoSuchMethodException -> L4e java.lang.ClassNotFoundException -> L50 java.io.UnsupportedEncodingException -> L52 com.google.android.gms.internal.zzay.zza -> L54
            java.util.List<java.lang.Class> r2 = r4.zzre     // Catch: java.lang.Throwable -> L45 java.lang.NullPointerException -> L4c java.lang.NoSuchMethodException -> L4e java.lang.ClassNotFoundException -> L50 java.io.UnsupportedEncodingException -> L52 com.google.android.gms.internal.zzay.zza -> L54
            java.util.List<java.lang.Class> r3 = r4.zzre     // Catch: java.lang.Throwable -> L45 java.lang.NullPointerException -> L4c java.lang.NoSuchMethodException -> L4e java.lang.ClassNotFoundException -> L50 java.io.UnsupportedEncodingException -> L52 com.google.android.gms.internal.zzay.zza -> L54
            int r3 = r3.size()     // Catch: java.lang.Throwable -> L45 java.lang.NullPointerException -> L4c java.lang.NoSuchMethodException -> L4e java.lang.ClassNotFoundException -> L50 java.io.UnsupportedEncodingException -> L52 com.google.android.gms.internal.zzay.zza -> L54
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch: java.lang.Throwable -> L45 java.lang.NullPointerException -> L4c java.lang.NoSuchMethodException -> L4e java.lang.ClassNotFoundException -> L50 java.io.UnsupportedEncodingException -> L52 com.google.android.gms.internal.zzay.zza -> L54
            java.lang.Object[] r2 = r2.toArray(r3)     // Catch: java.lang.Throwable -> L45 java.lang.NullPointerException -> L4c java.lang.NoSuchMethodException -> L4e java.lang.ClassNotFoundException -> L50 java.io.UnsupportedEncodingException -> L52 com.google.android.gms.internal.zzay.zza -> L54
            java.lang.Class[] r2 = (java.lang.Class[]) r2     // Catch: java.lang.Throwable -> L45 java.lang.NullPointerException -> L4c java.lang.NoSuchMethodException -> L4e java.lang.ClassNotFoundException -> L50 java.io.UnsupportedEncodingException -> L52 com.google.android.gms.internal.zzay.zza -> L54
            java.lang.reflect.Method r0 = r0.getMethod(r1, r2)     // Catch: java.lang.Throwable -> L45 java.lang.NullPointerException -> L4c java.lang.NoSuchMethodException -> L4e java.lang.ClassNotFoundException -> L50 java.io.UnsupportedEncodingException -> L52 com.google.android.gms.internal.zzay.zza -> L54
            r4.zzrd = r0     // Catch: java.lang.Throwable -> L45 java.lang.NullPointerException -> L4c java.lang.NoSuchMethodException -> L4e java.lang.ClassNotFoundException -> L50 java.io.UnsupportedEncodingException -> L52 com.google.android.gms.internal.zzay.zza -> L54
            java.lang.reflect.Method r0 = r4.zzrd     // Catch: java.lang.Throwable -> L45 java.lang.NullPointerException -> L4c java.lang.NoSuchMethodException -> L4e java.lang.ClassNotFoundException -> L50 java.io.UnsupportedEncodingException -> L52 com.google.android.gms.internal.zzay.zza -> L54
            if (r0 != 0) goto L55
            goto L18
        L45:
            r0 = move-exception
            java.util.concurrent.CountDownLatch r1 = r4.zzrf
            r1.countDown()
            throw r0
        L4c:
            r0 = move-exception
            goto L55
        L4e:
            r0 = move-exception
            goto L55
        L50:
            r0 = move-exception
            goto L55
        L52:
            r0 = move-exception
            goto L55
        L54:
            r0 = move-exception
        L55:
            java.util.concurrent.CountDownLatch r0 = r4.zzrf
            r0.countDown()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.zzbz.zzbk():void");
    }

    private String zzd(byte[] bArr, String str) throws zzay.zza, UnsupportedEncodingException {
        return new String(this.zzpy.zzaJ().zzc(bArr, str), "UTF-8");
    }

    public Method zzbl() {
        if (this.zzrd != null) {
            return this.zzrd;
        }
        try {
            if (this.zzrf.await(2L, TimeUnit.SECONDS)) {
                return this.zzrd;
            }
            return null;
        } catch (InterruptedException e) {
            return null;
        }
    }
}
