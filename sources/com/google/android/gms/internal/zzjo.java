package com.google.android.gms.internal;

import com.google.android.gms.internal.zzjq;
import com.google.android.gms.internal.zzjx;

@zzlz
/* loaded from: classes.dex */
public final class zzjo extends zzjx.zza {
    private zzjq.zza zzKJ;
    private zzjn zzKK;
    private final Object zzrU = new Object();

    @Override // com.google.android.gms.internal.zzjx
    public void onAdClicked() {
        synchronized (this.zzrU) {
            if (this.zzKK != null) {
                this.zzKK.zzca();
            }
        }
    }

    @Override // com.google.android.gms.internal.zzjx
    public void onAdClosed() {
        synchronized (this.zzrU) {
            if (this.zzKK != null) {
                this.zzKK.zzcb();
            }
        }
    }

    @Override // com.google.android.gms.internal.zzjx
    public void onAdFailedToLoad(int i) {
        synchronized (this.zzrU) {
            if (this.zzKJ != null) {
                this.zzKJ.zzJ(i == 3 ? 1 : 2);
                this.zzKJ = null;
            }
        }
    }

    @Override // com.google.android.gms.internal.zzjx
    public void onAdImpression() {
        synchronized (this.zzrU) {
            if (this.zzKK != null) {
                this.zzKK.zzcf();
            }
        }
    }

    @Override // com.google.android.gms.internal.zzjx
    public void onAdLeftApplication() {
        synchronized (this.zzrU) {
            if (this.zzKK != null) {
                this.zzKK.zzcc();
            }
        }
    }

    @Override // com.google.android.gms.internal.zzjx
    public void onAdLoaded() {
        synchronized (this.zzrU) {
            if (this.zzKJ != null) {
                this.zzKJ.zzJ(0);
                this.zzKJ = null;
                return;
            }
            if (this.zzKK != null) {
                this.zzKK.zzce();
            }
        }
    }

    @Override // com.google.android.gms.internal.zzjx
    public void onAdOpened() {
        synchronized (this.zzrU) {
            if (this.zzKK != null) {
                this.zzKK.zzcd();
            }
        }
    }

    public void zza(zzjn zzjnVar) {
        synchronized (this.zzrU) {
            this.zzKK = zzjnVar;
        }
    }

    public void zza(zzjq.zza zzaVar) {
        synchronized (this.zzrU) {
            this.zzKJ = zzaVar;
        }
    }

    @Override // com.google.android.gms.internal.zzjx
    public void zza(zzjy zzjyVar) {
        synchronized (this.zzrU) {
            if (this.zzKJ != null) {
                this.zzKJ.zza(0, zzjyVar);
                this.zzKJ = null;
                return;
            }
            if (this.zzKK != null) {
                this.zzKK.zzce();
            }
        }
    }
}
