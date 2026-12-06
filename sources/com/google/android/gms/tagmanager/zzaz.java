package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import com.google.android.gms.internal.zzbph;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
class zzaz {
    private static zzak.zza zzU(Object obj) throws JSONException {
        return zzcw.zzab(zzV(obj));
    }

    static Object zzV(Object obj) throws JSONException {
        if (obj instanceof JSONArray) {
            throw new RuntimeException("JSONArrays are not supported");
        }
        if (JSONObject.NULL.equals(obj)) {
            throw new RuntimeException("JSON nulls are not supported");
        }
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            HashMap hashMap = new HashMap();
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                hashMap.put(next, zzV(jSONObject.get(next)));
            }
            return hashMap;
        }
        return obj;
    }

    public static zzbph.zzc zzjQ(String str) throws JSONException {
        zzak.zza zzU = zzU(new JSONObject(str));
        zzbph.zzd zzaav = zzbph.zzc.zzaav();
        for (int i = 0; i < zzU.zzlu.length; i++) {
            zzaav.zzc(zzbph.zza.zzaat().zzb(com.google.android.gms.internal.zzai.INSTANCE_NAME.toString(), zzU.zzlu[i]).zzb(com.google.android.gms.internal.zzai.FUNCTION.toString(), zzcw.zzka(zzn.getFunctionId())).zzb(zzn.zzXi(), zzU.zzlv[i]).zzaau());
        }
        return zzaav.zzaax();
    }
}
