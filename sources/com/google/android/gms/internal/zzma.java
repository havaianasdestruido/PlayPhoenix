package com.google.android.gms.internal;

import android.content.Context;
import com.google.android.gms.internal.zzmf;
import com.google.android.gms.internal.zzow;

@zzlz
/* loaded from: classes.dex */
public class zzma {

    /* loaded from: classes.dex */
    public interface zza {
        void zza(zzow.zza zzaVar);
    }

    public zzpe zza(Context context, zzmf.zza zzaVar, zza zzaVar2) {
        zzpe zzmsVar = zzaVar.zzRk.extras.getBundle("sdk_less_server_data") != null ? new zzms(context, zzaVar, zzaVar2) : new zzmb(context, zzaVar, zzaVar2);
        zzmsVar.zziV();
        return zzmsVar;
    }
}
