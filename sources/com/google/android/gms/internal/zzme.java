package com.google.android.gms.internal;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.Looper;
import com.google.android.gms.common.internal.zzf;
import com.google.android.gms.internal.zzmo;

@zzlz
/* loaded from: classes.dex */
public class zzme extends com.google.android.gms.common.internal.zzf<zzmo> {
    final int zzRi;

    public zzme(Context context, Looper looper, zzf.zzb zzbVar, zzf.zzc zzcVar, int i) {
        super(context, looper, 8, zzbVar, zzcVar, null);
        this.zzRi = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.common.internal.zzf
    /* renamed from: zzad */
    public zzmo zzh(IBinder iBinder) {
        return zzmo.zza.zzae(iBinder);
    }

    @Override // com.google.android.gms.common.internal.zzf
    protected String zzeJ() {
        return "com.google.android.gms.ads.service.START";
    }

    @Override // com.google.android.gms.common.internal.zzf
    protected String zzeK() {
        return "com.google.android.gms.ads.internal.request.IAdRequestService";
    }

    public zzmo zzjw() throws DeadObjectException {
        return (zzmo) super.zzzw();
    }
}
