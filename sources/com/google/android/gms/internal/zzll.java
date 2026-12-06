package com.google.android.gms.internal;

import android.content.Context;
import com.google.android.gms.ads.internal.config.Flags;
import com.google.android.gms.internal.zzow;

@zzlz
/* loaded from: classes.dex */
public class zzll {

    /* loaded from: classes.dex */
    public interface zza {
        void zzb(zzow zzowVar);
    }

    public zzpl zza(Context context, com.google.android.gms.ads.internal.zza zzaVar, zzow.zza zzaVar2, zzaw zzawVar, zzqr zzqrVar, zzjv zzjvVar, zza zzaVar3, zzgg zzggVar) {
        zzmi zzmiVar = zzaVar2.zzVU;
        zzpl zzlpVar = zzmiVar.zzRZ ? new zzlp(context, zzaVar2, zzjvVar, zzaVar3, zzggVar, zzqrVar) : (zzmiVar.zzzU || (zzaVar instanceof com.google.android.gms.ads.internal.zzs)) ? (zzmiVar.zzzU && (zzaVar instanceof com.google.android.gms.ads.internal.zzs)) ? new zzlq(context, (com.google.android.gms.ads.internal.zzs) zzaVar, zzaVar2, zzawVar, zzaVar3, zzggVar) : new zzln(zzaVar2, zzaVar3) : (Flags.zzCK.get().booleanValue() && com.google.android.gms.common.util.zzt.zzAW() && !com.google.android.gms.common.util.zzt.zzAY() && zzqrVar != null && zzqrVar.zzbN().zzzS) ? new zzlo(context, zzaVar2, zzqrVar, zzaVar3) : new zzlm(context, zzaVar2, zzqrVar, zzaVar3);
        String valueOf = String.valueOf(zzlpVar.getClass().getName());
        zzpf.d(valueOf.length() != 0 ? "AdRenderer: ".concat(valueOf) : new String("AdRenderer: "));
        zzlpVar.zziV();
        return zzlpVar;
    }

    public zzpl zza(Context context, zzow.zza zzaVar, zznn zznnVar) {
        zzof zzofVar = new zzof(context, zzaVar, zznnVar);
        String valueOf = String.valueOf(zzofVar.getClass().getName());
        zzpf.d(valueOf.length() != 0 ? "AdRenderer: ".concat(valueOf) : new String("AdRenderer: "));
        zzofVar.zziV();
        return zzofVar;
    }
}
