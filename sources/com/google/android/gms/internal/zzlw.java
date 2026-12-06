package com.google.android.gms.internal;

import android.support.v4.util.SimpleArrayMap;
import com.google.android.gms.internal.zzls;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzlz
/* loaded from: classes.dex */
public class zzlw implements zzls.zza<zzgs> {
    private final boolean zzQP;

    public zzlw(boolean z) {
        this.zzQP = z;
    }

    private void zza(zzls zzlsVar, JSONObject jSONObject, SimpleArrayMap<String, Future<zzgp>> simpleArrayMap) throws JSONException {
        simpleArrayMap.put(jSONObject.getString("name"), zzlsVar.zza(jSONObject, "image_value", this.zzQP));
    }

    private void zza(JSONObject jSONObject, SimpleArrayMap<String, String> simpleArrayMap) throws JSONException {
        simpleArrayMap.put(jSONObject.getString("name"), jSONObject.getString("string_value"));
    }

    private <K, V> SimpleArrayMap<K, V> zzc(SimpleArrayMap<K, Future<V>> simpleArrayMap) throws InterruptedException, ExecutionException {
        SimpleArrayMap<K, V> simpleArrayMap2 = new SimpleArrayMap<>();
        for (int i = 0; i < simpleArrayMap.size(); i++) {
            simpleArrayMap2.put(simpleArrayMap.keyAt(i), simpleArrayMap.valueAt(i).get());
        }
        return simpleArrayMap2;
    }

    @Override // com.google.android.gms.internal.zzls.zza
    /* renamed from: zzd */
    public zzgs zza(zzls zzlsVar, JSONObject jSONObject) throws JSONException, InterruptedException, ExecutionException {
        SimpleArrayMap<String, Future<zzgp>> simpleArrayMap = new SimpleArrayMap<>();
        SimpleArrayMap<String, String> simpleArrayMap2 = new SimpleArrayMap<>();
        zzqh<zzgn> zzd = zzlsVar.zzd(jSONObject);
        zzqh<zzqr> zzc = zzlsVar.zzc(jSONObject, "video");
        JSONArray jSONArray = jSONObject.getJSONArray("custom_assets");
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
            String string = jSONObject2.getString("type");
            if ("string".equals(string)) {
                zza(jSONObject2, simpleArrayMap2);
            } else if ("image".equals(string)) {
                zza(zzlsVar, jSONObject2, simpleArrayMap);
            } else {
                String valueOf = String.valueOf(string);
                zzpf.w(valueOf.length() != 0 ? "Unknown custom asset type: ".concat(valueOf) : new String("Unknown custom asset type: "));
            }
        }
        zzqr zzb = zzls.zzb(zzc);
        return new zzgs(jSONObject.getString("custom_template_id"), zzc(simpleArrayMap), simpleArrayMap2, zzd.get(), zzb != null ? zzb.zzlL() : null, zzb != null ? zzb.getView() : null);
    }
}
