package com.google.android.gms.internal;

import android.os.Bundle;
import com.google.android.gms.internal.zzls;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import org.json.JSONException;
import org.json.JSONObject;

@zzlz
/* loaded from: classes.dex */
public class zzlv implements zzls.zza<zzgr> {
    private final boolean zzQP;
    private final boolean zzQQ;

    public zzlv(boolean z, boolean z2) {
        this.zzQP = z;
        this.zzQQ = z2;
    }

    @Override // com.google.android.gms.internal.zzls.zza
    /* renamed from: zzc */
    public zzgr zza(zzls zzlsVar, JSONObject jSONObject) throws JSONException, InterruptedException, ExecutionException {
        List<zzqh<zzgp>> zza = zzlsVar.zza(jSONObject, "images", true, this.zzQP, this.zzQQ);
        zzqh<zzgp> zza2 = zzlsVar.zza(jSONObject, "secondary_image", false, this.zzQP);
        zzqh<zzgn> zzd = zzlsVar.zzd(jSONObject);
        zzqh<zzqr> zzc = zzlsVar.zzc(jSONObject, "video");
        ArrayList arrayList = new ArrayList();
        for (zzqh<zzgp> zzqhVar : zza) {
            arrayList.add(zzqhVar.get());
        }
        zzqr zzb = zzls.zzb(zzc);
        return new zzgr(jSONObject.getString("headline"), arrayList, jSONObject.getString("body"), zza2.get(), jSONObject.getString("call_to_action"), jSONObject.getString("advertiser"), zzd.get(), new Bundle(), zzb != null ? zzb.zzlL() : null, zzb != null ? zzb.getView() : null);
    }
}
