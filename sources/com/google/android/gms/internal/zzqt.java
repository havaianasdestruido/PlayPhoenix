package com.google.android.gms.internal;

import android.content.Context;
import java.util.concurrent.Callable;

@zzlz
/* loaded from: classes.dex */
public class zzqt {
    public zzqr zza(final Context context, final zzej zzejVar, final boolean z, final boolean z2, final zzaw zzawVar, final zzqc zzqcVar) {
        return (zzqr) zzpw.zzb(new Callable<zzqr>() { // from class: com.google.android.gms.internal.zzqt.1
            @Override // java.util.concurrent.Callable
            /* renamed from: zzmf */
            public zzqr call() {
                return zzqt.this.zza(context, zzejVar, z, z2, zzawVar, zzqcVar, null, null, null);
            }
        });
    }

    public zzqr zza(final Context context, final zzej zzejVar, final boolean z, final boolean z2, final zzaw zzawVar, final zzqc zzqcVar, final zzgg zzggVar, final com.google.android.gms.ads.internal.zzu zzuVar, final com.google.android.gms.ads.internal.zze zzeVar) {
        return (zzqr) zzpw.zzb(new Callable<zzqr>(this) { // from class: com.google.android.gms.internal.zzqt.2
            @Override // java.util.concurrent.Callable
            /* renamed from: zzmf */
            public zzqr call() {
                zzqu zzquVar = new zzqu(zzqv.zzb(context, zzejVar, z, z2, zzawVar, zzqcVar, zzggVar, zzuVar, zzeVar));
                zzquVar.setWebViewClient(com.google.android.gms.ads.internal.zzw.zzcZ().zzb(zzquVar, z2));
                zzquVar.setWebChromeClient(com.google.android.gms.ads.internal.zzw.zzcZ().zzn(zzquVar));
                return zzquVar;
            }
        });
    }
}
