package com.google.android.gms.internal;

import com.google.android.gms.ads.purchase.PlayStorePurchaseListener;
import com.google.android.gms.internal.zzld;

@zzlz
/* loaded from: classes.dex */
public final class zzli extends zzld.zza {
    private final PlayStorePurchaseListener zzAK;

    public zzli(PlayStorePurchaseListener playStorePurchaseListener) {
        this.zzAK = playStorePurchaseListener;
    }

    @Override // com.google.android.gms.internal.zzld
    public boolean isValidPurchase(String str) {
        return this.zzAK.isValidPurchase(str);
    }

    @Override // com.google.android.gms.internal.zzld
    public void zza(zzlc zzlcVar) {
        this.zzAK.onInAppPurchaseFinished(new zzlg(zzlcVar));
    }
}
