package com.google.android.gms.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.dynamic.zzf;
import com.google.android.gms.internal.zzeu;
import com.google.android.gms.internal.zzev;

@zzlz
/* loaded from: classes.dex */
public final class zzed extends com.google.android.gms.dynamic.zzf<zzev> {
    public zzed() {
        super("com.google.android.gms.ads.AdLoaderBuilderCreatorImpl");
    }

    public zzeu zza(Context context, String str, zzjv zzjvVar) {
        try {
            return zzeu.zza.zzo(zzbs(context).zza(com.google.android.gms.dynamic.zzd.zzJ(context), str, zzjvVar, 10298000));
        } catch (RemoteException | zzf.zza e) {
            zzqa.w("Could not create remote builder for AdLoader.", e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.dynamic.zzf
    /* renamed from: zzj */
    public zzev zzc(IBinder iBinder) {
        return zzev.zza.zzp(iBinder);
    }
}
