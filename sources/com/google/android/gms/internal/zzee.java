package com.google.android.gms.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.dynamic.zzf;
import com.google.android.gms.internal.zzew;
import com.google.android.gms.internal.zzex;

@zzlz
/* loaded from: classes.dex */
public class zzee extends com.google.android.gms.dynamic.zzf<zzex> {
    public zzee() {
        super("com.google.android.gms.ads.AdManagerCreatorImpl");
    }

    public zzew zza(Context context, zzej zzejVar, String str, zzjv zzjvVar, int i) {
        try {
            return zzew.zza.zzq(zzbs(context).zza(com.google.android.gms.dynamic.zzd.zzJ(context), zzejVar, str, zzjvVar, 10298000, i));
        } catch (RemoteException | zzf.zza e) {
            zzqa.d("Could not create remote AdManager.", e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.dynamic.zzf
    /* renamed from: zzk */
    public zzex zzc(IBinder iBinder) {
        return zzex.zza.zzr(iBinder);
    }
}
