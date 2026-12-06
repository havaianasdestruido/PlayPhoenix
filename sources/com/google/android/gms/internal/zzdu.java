package com.google.android.gms.internal;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.Looper;
import com.google.android.gms.common.internal.zzf;
import com.google.android.gms.internal.zzdy;

@zzlz
/* loaded from: classes.dex */
public class zzdu extends com.google.android.gms.common.internal.zzf<zzdy> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzdu(Context context, Looper looper, zzf.zzb zzbVar, zzf.zzc zzcVar) {
        super(context, looper, 123, zzbVar, zzcVar, null);
    }

    @Override // com.google.android.gms.common.internal.zzf
    protected String zzeJ() {
        return "com.google.android.gms.ads.service.CACHE";
    }

    @Override // com.google.android.gms.common.internal.zzf
    protected String zzeK() {
        return "com.google.android.gms.ads.internal.cache.ICacheService";
    }

    public zzdy zzeL() throws DeadObjectException {
        return (zzdy) super.zzzw();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.zzf
    /* renamed from: zzg */
    public zzdy zzh(IBinder iBinder) {
        return zzdy.zza.zzi(iBinder);
    }
}
