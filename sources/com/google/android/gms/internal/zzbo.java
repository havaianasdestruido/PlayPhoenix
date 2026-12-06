package com.google.android.gms.internal;

import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.internal.zzag;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public class zzbo extends zzca {
    public zzbo(zzbd zzbdVar, String str, String str2, zzag.zza zzaVar, int i, int i2) {
        super(zzbdVar, str, str2, zzaVar, i, i2);
    }

    private void zzbh() throws IllegalAccessException, InvocationTargetException {
        synchronized (this.zzqU) {
            this.zzqU.zzbV = (String) this.zzrd.invoke(null, this.zzpy.getApplicationContext());
        }
    }

    private void zzbi() {
        AdvertisingIdClient zzaX = this.zzpy.zzaX();
        if (zzaX == null) {
            return;
        }
        try {
            AdvertisingIdClient.Info info = zzaX.getInfo();
            String zzq = zzbf.zzq(info.getId());
            if (zzq != null) {
                synchronized (this.zzqU) {
                    this.zzqU.zzbV = zzq;
                    this.zzqU.zzbX = Boolean.valueOf(info.isLimitAdTrackingEnabled());
                    this.zzqU.zzbW = 5;
                }
            }
        } catch (IOException e) {
        }
    }

    @Override // com.google.android.gms.internal.zzca
    protected void zzbc() throws IllegalAccessException, InvocationTargetException {
        if (this.zzpy.zzaM()) {
            zzbi();
        } else {
            zzbh();
        }
    }
}
