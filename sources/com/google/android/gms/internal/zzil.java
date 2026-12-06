package com.google.android.gms.internal;

@zzlz
/* loaded from: classes.dex */
public class zzil extends zzpe {
    final zzqr zzIh;
    final zzin zzIl;
    private final String zzIm;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzil(zzqr zzqrVar, zzin zzinVar, String str) {
        this.zzIh = zzqrVar;
        this.zzIl = zzinVar;
        this.zzIm = str;
        com.google.android.gms.ads.internal.zzw.zzdu().zza(this);
    }

    @Override // com.google.android.gms.internal.zzpe
    public void onStop() {
        this.zzIl.abort();
    }

    @Override // com.google.android.gms.internal.zzpe
    public void zzcz() {
        try {
            this.zzIl.zzac(this.zzIm);
        } finally {
            zzpj.zzXk.post(new Runnable() { // from class: com.google.android.gms.internal.zzil.1
                @Override // java.lang.Runnable
                public void run() {
                    com.google.android.gms.ads.internal.zzw.zzdu().zzb(zzil.this);
                }
            });
        }
    }
}
