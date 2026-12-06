package com.google.android.gms.internal;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import java.io.IOException;

@zzlz
/* loaded from: classes.dex */
public final class zzou implements zzov {
    @Override // com.google.android.gms.internal.zzov
    public zzqh<AdvertisingIdClient.Info> zzG(final Context context) {
        final zzqe zzqeVar = new zzqe();
        if (zzeo.zzfd().zzag(context)) {
            zzpi.zza(new Runnable(this) { // from class: com.google.android.gms.internal.zzou.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        zzqeVar.zzi(AdvertisingIdClient.getAdvertisingIdInfo(context));
                    } catch (GooglePlayServicesNotAvailableException | GooglePlayServicesRepairableException | IOException | IllegalStateException e) {
                        zzqeVar.zze(e);
                        zzqa.e("Exception while getting advertising Id info", e);
                    }
                }
            });
        }
        return zzqeVar;
    }

    @Override // com.google.android.gms.internal.zzov
    public zzqh<String> zzg(zzmf zzmfVar) {
        return new zzqf(zzmfVar.zzRm);
    }
}
