package com.google.android.gms.ads.internal;

import com.google.android.gms.internal.zzhv;
import com.google.android.gms.internal.zzip;
import com.google.android.gms.internal.zzlz;
import com.google.android.gms.internal.zzol;
import com.google.android.gms.internal.zzop;

@zzlz
/* loaded from: classes.dex */
public class zze {
    public final zzip zztf;
    public final com.google.android.gms.ads.internal.overlay.zzk zztg;
    public final com.google.android.gms.ads.internal.overlay.zzn zzth;
    public final zzop zzti;

    public zze(zzip zzipVar, com.google.android.gms.ads.internal.overlay.zzk zzkVar, com.google.android.gms.ads.internal.overlay.zzn zznVar, zzop zzopVar) {
        this.zztf = zzipVar;
        this.zztg = zzkVar;
        this.zzth = zznVar;
        this.zzti = zzopVar;
    }

    public static zze zzcn() {
        return new zze(new zzhv(), new com.google.android.gms.ads.internal.overlay.zzo(), new com.google.android.gms.ads.internal.overlay.zzu(), new zzol());
    }
}
