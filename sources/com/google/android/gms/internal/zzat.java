package com.google.android.gms.internal;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.internal.zzae;
import com.google.android.gms.internal.zzag;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public class zzat extends zzau {
    private static final String TAG = zzat.class.getSimpleName();
    private AdvertisingIdClient.Info zzpQ;

    protected zzat(Context context) {
        super(context, "");
    }

    public static zzat zzc(Context context) {
        zza(context, true);
        return new zzat(context);
    }

    public void setAdvertisingIdInfo(AdvertisingIdClient.Info info) {
        this.zzpQ = info;
    }

    @Override // com.google.android.gms.internal.zzau, com.google.android.gms.internal.zzas
    protected zzag.zza zza(Context context, View view) {
        return null;
    }

    public String zza(String str, String str2) {
        return zzao.zza(str, str2, true);
    }

    @Override // com.google.android.gms.internal.zzau
    protected void zza(zzbd zzbdVar, zzag.zza zzaVar, zzae.zza zzaVar2) {
        if (!zzbdVar.zzaM()) {
            zza(zzb(zzbdVar, zzaVar, zzaVar2));
            return;
        }
        AdvertisingIdClient.Info info = this.zzpQ;
        if (info != null) {
            String id = info.getId();
            if (!TextUtils.isEmpty(id)) {
                zzaVar.zzbV = zzbf.zzq(id);
                zzaVar.zzbW = 5;
                zzaVar.zzbX = Boolean.valueOf(this.zzpQ.isLimitAdTrackingEnabled());
            }
            this.zzpQ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzau
    public List<Callable<Void>> zzb(zzbd zzbdVar, zzag.zza zzaVar, zzae.zza zzaVar2) {
        ArrayList arrayList = new ArrayList();
        if (zzbdVar.zzaH() == null) {
            return arrayList;
        }
        arrayList.add(new zzbo(zzbdVar, zzaz.zzah(), zzaz.zzai(), zzaVar, zzbdVar.zzP(), 24));
        return arrayList;
    }
}
