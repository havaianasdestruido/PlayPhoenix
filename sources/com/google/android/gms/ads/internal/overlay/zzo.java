package com.google.android.gms.ads.internal.overlay;

import android.content.Context;
import com.google.android.gms.internal.zzgg;
import com.google.android.gms.internal.zzlz;
import com.google.android.gms.internal.zzqr;

@zzlz
/* loaded from: classes.dex */
public class zzo extends zzk {
    @Override // com.google.android.gms.ads.internal.overlay.zzk
    public zzj zza(Context context, zzqr zzqrVar, int i, boolean z, zzgg zzggVar) {
        if (zzs(context)) {
            return new zzd(context, z, zzh(zzqrVar), new zzz(context, zzqrVar.zzlD(), zzqrVar.getRequestId(), zzggVar, zzqrVar.zzlJ()));
        }
        return null;
    }
}
