package com.google.android.gms.internal;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.music.cloudclient.TrackJson;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzlz
/* loaded from: classes.dex */
public class zzjr {
    public List<String> zza(JSONObject jSONObject, String str) throws JSONException {
        JSONArray optJSONArray = jSONObject.optJSONArray(str);
        if (optJSONArray != null) {
            ArrayList arrayList = new ArrayList(optJSONArray.length());
            for (int i = 0; i < optJSONArray.length(); i++) {
                arrayList.add(optJSONArray.getString(i));
            }
            return Collections.unmodifiableList(arrayList);
        }
        return null;
    }

    public void zza(Context context, String str, zzow zzowVar, String str2, boolean z, List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        String str3 = z ? TrackJson.MEDIA_TYPE_TRACK : "0";
        for (String str4 : list) {
            String replaceAll = str4.replaceAll("@gw_adlocid@", str2).replaceAll("@gw_adnetrefresh@", str3).replaceAll("@gw_qdata@", zzowVar.zzVK.zzKz).replaceAll("@gw_sdkver@", str).replaceAll("@gw_sessid@", com.google.android.gms.ads.internal.zzw.zzdb().getSessionId()).replaceAll("@gw_seqnum@", zzowVar.zzRn);
            if (!TextUtils.isEmpty(zzowVar.zzVL)) {
                replaceAll = replaceAll.replaceAll("@gw_adnetstatus@", zzowVar.zzVL);
            }
            if (zzowVar.zzKX != null) {
                replaceAll = replaceAll.replaceAll("@gw_adnetid@", zzowVar.zzKX.zzKd).replaceAll("@gw_allocid@", zzowVar.zzKX.zzKf);
            }
            com.google.android.gms.ads.internal.zzw.zzcX().zzf(context, str, replaceAll);
        }
    }
}
