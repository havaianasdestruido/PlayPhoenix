package com.google.android.gms.wearable.internal;

import com.google.android.gms.wearable.internal.zzbt;

/* loaded from: classes.dex */
public final class zzac extends zzbt.zza {
    private zzr dA;
    private zzad dE;
    private final Object zzrU = new Object();

    @Override // com.google.android.gms.wearable.internal.zzbt
    public void zzV(int i, int i2) {
        zzad zzadVar;
        zzr zzrVar;
        synchronized (this.zzrU) {
            zzadVar = this.dE;
            zzrVar = new zzr(i, i2);
            this.dA = zzrVar;
        }
        if (zzadVar != null) {
            zzadVar.zzb(zzrVar);
        }
    }

    public void zza(zzad zzadVar) {
        zzr zzrVar;
        synchronized (this.zzrU) {
            this.dE = (zzad) com.google.android.gms.common.internal.zzac.zzC(zzadVar);
            zzrVar = this.dA;
        }
        if (zzrVar != null) {
            zzadVar.zzb(zzrVar);
        }
    }
}
