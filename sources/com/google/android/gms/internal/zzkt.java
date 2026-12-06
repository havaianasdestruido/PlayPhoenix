package com.google.android.gms.internal;

import android.app.Activity;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.dynamic.zzf;
import com.google.android.gms.internal.zzku;
import com.google.android.gms.internal.zzkv;

@zzlz
/* loaded from: classes.dex */
public final class zzkt extends com.google.android.gms.dynamic.zzf<zzkv> {
    public zzkt() {
        super("com.google.android.gms.ads.AdOverlayCreatorImpl");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.dynamic.zzf
    /* renamed from: zzS */
    public zzkv zzc(IBinder iBinder) {
        return zzkv.zza.zzU(iBinder);
    }

    public zzku zzf(Activity activity) {
        try {
            return zzku.zza.zzT(zzbs(activity).zzp(com.google.android.gms.dynamic.zzd.zzJ(activity)));
        } catch (RemoteException e) {
            zzqa.w("Could not create remote AdOverlay.", e);
            return null;
        } catch (zzf.zza e2) {
            zzqa.w("Could not create remote AdOverlay.", e2);
            return null;
        }
    }
}
