package com.google.android.gms.analytics.internal;

import android.content.Context;
import com.google.android.gms.analytics.GoogleAnalytics;
import com.google.android.gms.common.util.Clock;

/* loaded from: classes.dex */
public class zzg {
    private final Context zzadP;
    private final Context zzwB;

    public zzg(Context context) {
        com.google.android.gms.common.internal.zzac.zzC(context);
        Context applicationContext = context.getApplicationContext();
        com.google.android.gms.common.internal.zzac.zzb(applicationContext, "Application context can't be null");
        this.zzwB = applicationContext;
        this.zzadP = applicationContext;
    }

    public Context getApplicationContext() {
        return this.zzwB;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public zzv zza(zzf zzfVar) {
        return new zzv(zzfVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public com.google.android.gms.analytics.zzh zzas(Context context) {
        return com.google.android.gms.analytics.zzh.zzaq(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public zzk zzb(zzf zzfVar) {
        return new zzk(zzfVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public zza zzc(zzf zzfVar) {
        return new zza(zzfVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public zzn zzd(zzf zzfVar) {
        return new zzn(zzfVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public zzap zze(zzf zzfVar) {
        return new zzap(zzfVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public zzaf zzf(zzf zzfVar) {
        return new zzaf(zzfVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public zzs zzg(zzf zzfVar) {
        return new zzs(zzfVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Clock zzh(zzf zzfVar) {
        return com.google.android.gms.common.util.zzh.zzAM();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public GoogleAnalytics zzi(zzf zzfVar) {
        return new GoogleAnalytics(zzfVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzl zzj(zzf zzfVar) {
        return new zzl(zzfVar, this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzag zzk(zzf zzfVar) {
        return new zzag(zzfVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public zzb zzl(zzf zzfVar) {
        return new zzb(zzfVar, this);
    }

    public zzj zzm(zzf zzfVar) {
        return new zzj(zzfVar);
    }

    public zzah zzn(zzf zzfVar) {
        return new zzah(zzfVar);
    }

    public Context zznC() {
        return this.zzadP;
    }

    public zzi zzo(zzf zzfVar) {
        return new zzi(zzfVar);
    }

    public zzw zzp(zzf zzfVar) {
        return new zzw(zzfVar);
    }

    public zzai zzq(zzf zzfVar) {
        return new zzai(zzfVar);
    }
}
