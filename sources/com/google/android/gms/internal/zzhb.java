package com.google.android.gms.internal;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.google.android.gms.ads.formats.NativeAd;

@zzlz
/* loaded from: classes.dex */
public class zzhb extends NativeAd.Image {
    private final Drawable mDrawable;
    private final Uri mUri;
    private final double zzGd;
    private final zzha zzHf;

    /* JADX WARN: Can't wrap try/catch for region: R(12:1|(2:2|3)|(9:5|6|7|8|9|10|11|12|13)|22|6|7|8|9|10|11|12|13) */
    /* JADX WARN: Can't wrap try/catch for region: R(13:1|2|3|(9:5|6|7|8|9|10|11|12|13)|22|6|7|8|9|10|11|12|13) */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0023, code lost:
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0024, code lost:
        com.google.android.gms.internal.zzqa.e("Failed to get uri.", r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0035, code lost:
        com.google.android.gms.internal.zzqa.e("Failed to get scale.", r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public zzhb(com.google.android.gms.internal.zzha r4) {
        /*
            r3 = this;
            r3.<init>()
            r3.zzHf = r4
            r0 = 0
            com.google.android.gms.dynamic.IObjectWrapper r4 = r4.zzfY()     // Catch: android.os.RemoteException -> L13
            if (r4 == 0) goto L19
            java.lang.Object r4 = com.google.android.gms.dynamic.zzd.zzI(r4)     // Catch: android.os.RemoteException -> L13
            android.graphics.drawable.Drawable r4 = (android.graphics.drawable.Drawable) r4     // Catch: android.os.RemoteException -> L13
            goto L1a
        L13:
            r4 = move-exception
            java.lang.String r1 = "Failed to get drawable."
            com.google.android.gms.internal.zzqa.e(r1, r4)
        L19:
            r4 = r0
        L1a:
            r3.mDrawable = r4
            com.google.android.gms.internal.zzha r4 = r3.zzHf     // Catch: android.os.RemoteException -> L23
            android.net.Uri r0 = r4.getUri()     // Catch: android.os.RemoteException -> L23
            goto L29
        L23:
            r4 = move-exception
            java.lang.String r1 = "Failed to get uri."
            com.google.android.gms.internal.zzqa.e(r1, r4)
        L29:
            r3.mUri = r0
            r0 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            com.google.android.gms.internal.zzha r4 = r3.zzHf     // Catch: android.os.RemoteException -> L34
            double r0 = r4.getScale()     // Catch: android.os.RemoteException -> L34
            goto L3a
        L34:
            r4 = move-exception
            java.lang.String r2 = "Failed to get scale."
            com.google.android.gms.internal.zzqa.e(r2, r4)
        L3a:
            r3.zzGd = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.zzhb.<init>(com.google.android.gms.internal.zzha):void");
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.Image
    public Drawable getDrawable() {
        return this.mDrawable;
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.Image
    public double getScale() {
        return this.zzGd;
    }

    @Override // com.google.android.gms.ads.formats.NativeAd.Image
    public Uri getUri() {
        return this.mUri;
    }
}
