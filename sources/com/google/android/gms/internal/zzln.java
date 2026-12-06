package com.google.android.gms.internal;

import com.google.android.gms.internal.zzll;
import com.google.android.gms.internal.zzow;

@zzlz
/* loaded from: classes.dex */
public class zzln extends zzpe {
    private final zzll.zza zzPD;
    private final zzow.zza zzPE;
    private final zzmi zzPF;

    public zzln(zzow.zza zzaVar, zzll.zza zzaVar2) {
        this.zzPE = zzaVar;
        this.zzPF = zzaVar.zzVU;
        this.zzPD = zzaVar2;
    }

    private zzow zzW(int i) {
        return new zzow(this.zzPE.zzSU.zzRk, null, null, i, null, null, this.zzPF.orientation, this.zzPF.zzKA, this.zzPE.zzSU.zzRn, false, null, null, null, null, null, this.zzPF.zzSa, this.zzPE.zzvK, this.zzPF.zzRY, this.zzPE.zzVO, this.zzPF.zzSd, this.zzPF.zzSe, this.zzPE.zzVI, null, null, null, null, this.zzPE.zzVU.zzSr, this.zzPE.zzVU.zzSs, null, null, null);
    }

    @Override // com.google.android.gms.internal.zzpe
    public void onStop() {
    }

    @Override // com.google.android.gms.internal.zzpe
    public void zzcz() {
        final zzow zzW = zzW(0);
        zzpj.zzXk.post(new Runnable() { // from class: com.google.android.gms.internal.zzln.1
            @Override // java.lang.Runnable
            public void run() {
                zzln.this.zzPD.zzb(zzW);
            }
        });
    }
}
