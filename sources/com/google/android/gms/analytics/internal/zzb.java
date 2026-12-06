package com.google.android.gms.analytics.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes.dex */
public class zzb extends zzd {
    private final zzl zzadp;

    public zzb(zzf zzfVar, zzg zzgVar) {
        super(zzfVar);
        com.google.android.gms.common.internal.zzac.zzC(zzgVar);
        this.zzadp = zzgVar.zzj(zzfVar);
    }

    @Override // com.google.android.gms.analytics.internal.zzd
    protected void onInitialize() {
        this.zzadp.initialize();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onServiceConnected() {
        zzmW();
        this.zzadp.onServiceConnected();
    }

    public void start() {
        this.zzadp.start();
    }

    public void zzR(final boolean z) {
        zza("Network connectivity status changed", Boolean.valueOf(z));
        zznt().zzg(new Runnable() { // from class: com.google.android.gms.analytics.internal.zzb.2
            @Override // java.lang.Runnable
            public void run() {
                zzb.this.zzadp.zzR(z);
            }
        });
    }

    public long zza(zzh zzhVar) {
        zznA();
        com.google.android.gms.common.internal.zzac.zzC(zzhVar);
        zzmW();
        long zza = this.zzadp.zza(zzhVar, true);
        if (zza == 0) {
            this.zzadp.zzc(zzhVar);
        }
        return zza;
    }

    public void zza(final zzab zzabVar) {
        com.google.android.gms.common.internal.zzac.zzC(zzabVar);
        zznA();
        zzb("Hit delivery requested", zzabVar);
        zznt().zzg(new Runnable() { // from class: com.google.android.gms.analytics.internal.zzb.4
            @Override // java.lang.Runnable
            public void run() {
                zzb.this.zzadp.zza(zzabVar);
            }
        });
    }

    public void zza(final zzx zzxVar) {
        zznA();
        zznt().zzg(new Runnable() { // from class: com.google.android.gms.analytics.internal.zzb.6
            @Override // java.lang.Runnable
            public void run() {
                zzb.this.zzadp.zzb(zzxVar);
            }
        });
    }

    public void zza(final String str, final Runnable runnable) {
        com.google.android.gms.common.internal.zzac.zzi(str, "campaign param can't be empty");
        zznt().zzg(new Runnable() { // from class: com.google.android.gms.analytics.internal.zzb.3
            @Override // java.lang.Runnable
            public void run() {
                zzb.this.zzadp.zzbz(str);
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
    }

    public void zznk() {
        zznA();
        Context context = getContext();
        if (!zzaj.zzao(context) || !zzak.zzap(context)) {
            zza((zzx) null);
            return;
        }
        Intent intent = new Intent("com.google.android.gms.analytics.ANALYTICS_DISPATCH");
        intent.setComponent(new ComponentName(context, "com.google.android.gms.analytics.AnalyticsService"));
        context.startService(intent);
    }

    public void zznm() {
        zznA();
        com.google.android.gms.analytics.zzh.zzmW();
        this.zzadp.zznm();
    }

    public void zznn() {
        zzbr("Radio powered up");
        zznk();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void zzno() {
        zzmW();
        this.zzadp.zzno();
    }
}
