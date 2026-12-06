package com.google.android.gms.ads.internal.overlay;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.internal.zzlz;

@zzlz
/* loaded from: classes.dex */
public class zzf {
    public void zza(Context context, AdOverlayInfoParcel adOverlayInfoParcel) {
        zza(context, adOverlayInfoParcel, true);
    }

    public void zza(Context context, AdOverlayInfoParcel adOverlayInfoParcel, boolean z) {
        if (adOverlayInfoParcel.zzNA == 4 && adOverlayInfoParcel.zzNt == null) {
            if (adOverlayInfoParcel.zzNs != null) {
                adOverlayInfoParcel.zzNs.onAdClicked();
            }
            com.google.android.gms.ads.internal.zzw.zzcU().zza(context, adOverlayInfoParcel.zzNr, adOverlayInfoParcel.zzNz);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName(context, "com.google.android.gms.ads.AdActivity");
        intent.putExtra("com.google.android.gms.ads.internal.overlay.useClientJar", adOverlayInfoParcel.zzvG.zzYG);
        intent.putExtra("shouldCallOnOverlayOpened", z);
        AdOverlayInfoParcel.zza(intent, adOverlayInfoParcel);
        if (!com.google.android.gms.common.util.zzt.zzAY()) {
            intent.addFlags(524288);
        }
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        com.google.android.gms.ads.internal.zzw.zzcX().zzb(context, intent);
    }
}
