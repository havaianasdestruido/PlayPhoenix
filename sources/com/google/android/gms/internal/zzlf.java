package com.google.android.gms.internal;

import android.app.Activity;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.dynamic.zzf;
import com.google.android.gms.internal.zzla;
import com.google.android.gms.internal.zzlb;

@zzlz
/* loaded from: classes.dex */
public final class zzlf extends com.google.android.gms.dynamic.zzf<zzlb> {
    public zzlf() {
        super("com.google.android.gms.ads.InAppPurchaseManagerCreatorImpl");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.dynamic.zzf
    /* renamed from: zzac */
    public zzlb zzc(IBinder iBinder) {
        return zzlb.zza.zzZ(iBinder);
    }

    public zzla zzg(Activity activity) {
        try {
            return zzla.zza.zzY(zzbs(activity).zzq(com.google.android.gms.dynamic.zzd.zzJ(activity)));
        } catch (RemoteException e) {
            zzqa.w("Could not create remote InAppPurchaseManager.", e);
            return null;
        } catch (zzf.zza e2) {
            zzqa.w("Could not create remote InAppPurchaseManager.", e2);
            return null;
        }
    }
}
