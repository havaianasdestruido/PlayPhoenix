package com.google.android.gms.internal;

import com.google.android.gms.internal.zzmc;
import com.google.android.gms.internal.zzmp;
import java.lang.ref.WeakReference;

@zzlz
/* loaded from: classes.dex */
public final class zzmh extends zzmp.zza {
    private final WeakReference<zzmc.zza> zzRX;

    public zzmh(zzmc.zza zzaVar) {
        this.zzRX = new WeakReference<>(zzaVar);
    }

    @Override // com.google.android.gms.internal.zzmp
    public void zza(zzmi zzmiVar) {
        zzmc.zza zzaVar = this.zzRX.get();
        if (zzaVar != null) {
            zzaVar.zza(zzmiVar);
        }
    }
}
