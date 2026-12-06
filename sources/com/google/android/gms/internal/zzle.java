package com.google.android.gms.internal;

import com.google.android.gms.ads.purchase.InAppPurchaseListener;
import com.google.android.gms.internal.zzkz;

@zzlz
/* loaded from: classes.dex */
public final class zzle extends zzkz.zza {
    private final InAppPurchaseListener zzAI;

    public zzle(InAppPurchaseListener inAppPurchaseListener) {
        this.zzAI = inAppPurchaseListener;
    }

    @Override // com.google.android.gms.internal.zzkz
    public void zza(zzky zzkyVar) {
        this.zzAI.onInAppPurchaseRequested(new zzlh(zzkyVar));
    }
}
