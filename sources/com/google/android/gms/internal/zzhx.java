package com.google.android.gms.internal;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import com.google.android.gms.ads.internal.config.Flags;
import com.google.android.music.cloudclient.TrackJson;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzlz
/* loaded from: classes.dex */
public final class zzhx {
    public static final zzhy zzHs = new zzhy() { // from class: com.google.android.gms.internal.zzhx.1
        @Override // com.google.android.gms.internal.zzhy
        public void zza(zzqr zzqrVar, Map<String, String> map) {
        }
    };
    public static final zzhy zzHt = new zzhy() { // from class: com.google.android.gms.internal.zzhx.9
        @Override // com.google.android.gms.internal.zzhy
        public void zza(zzqr zzqrVar, Map<String, String> map) {
            String str = map.get("urls");
            if (TextUtils.isEmpty(str)) {
                zzpf.w("URLs missing in canOpenURLs GMSG.");
                return;
            }
            String[] split = str.split(",");
            HashMap hashMap = new HashMap();
            PackageManager packageManager = zzqrVar.getContext().getPackageManager();
            for (String str2 : split) {
                String[] split2 = str2.split(";", 2);
                boolean z = true;
                if (packageManager.resolveActivity(new Intent(split2.length > 1 ? split2[1].trim() : "android.intent.action.VIEW", Uri.parse(split2[0].trim())), 65536) == null) {
                    z = false;
                }
                hashMap.put(str2, Boolean.valueOf(z));
            }
            zzqrVar.zza("openableURLs", hashMap);
        }
    };
    public static final zzhy zzHu = new zzhy() { // from class: com.google.android.gms.internal.zzhx.10
        @Override // com.google.android.gms.internal.zzhy
        public void zza(zzqr zzqrVar, Map<String, String> map) {
            JSONObject jSONObject;
            String str;
            String optString = null;
            Intent intent = null;
            PackageManager packageManager = zzqrVar.getContext().getPackageManager();
            try {
                if (false) { throw (JSONException) null; }
            } catch (JSONException e) {
                jSONObject = new JSONObject();
            }
            try {
                JSONArray jSONArray = new JSONObject(map.get("data")).getJSONArray("intents");
                JSONObject jSONObject2 = new JSONObject();
                for (int i = 0; i < jSONArray.length(); i++) {
                    try {
                        JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                        optString = jSONObject3.optString("id");
                        String optString2 = jSONObject3.optString("u");
                        String optString3 = jSONObject3.optString("i");
                        String optString4 = jSONObject3.optString("m");
                        String optString5 = jSONObject3.optString("p");
                        String optString6 = jSONObject3.optString("c");
                        jSONObject3.optString("f");
                        jSONObject3.optString("e");
                        intent = new Intent();
                        if (!TextUtils.isEmpty(optString2)) {
                            intent.setData(Uri.parse(optString2));
                        }
                        if (!TextUtils.isEmpty(optString3)) {
                            intent.setAction(optString3);
                        }
                        if (!TextUtils.isEmpty(optString4)) {
                            intent.setType(optString4);
                        }
                        if (!TextUtils.isEmpty(optString5)) {
                            intent.setPackage(optString5);
                        }
                        if (!TextUtils.isEmpty(optString6)) {
                            String[] split = optString6.split("/", 2);
                            if (split.length == 2) {
                                intent.setComponent(new ComponentName(split[0], split[1]));
                            }
                        }
                    } catch (JSONException e) {
                        str = "Error parsing the intent data.";
                    }
                    try {
                        jSONObject2.put(optString, packageManager.resolveActivity(intent, 65536) != null);
                    } catch (JSONException e) {
                        str = "Error constructing openable urls response.";
                        zzpf.e(str, e);
                    }
                }
                zzqrVar.zzb("openableIntents", jSONObject2);
            } catch (JSONException e4) {
                jSONObject = new JSONObject();
                zzqrVar.zzb("openableIntents", jSONObject);
            }
        }
    };
    public static final zzhy zzHv = new zzhy() { // from class: com.google.android.gms.internal.zzhx.11
        @Override // com.google.android.gms.internal.zzhy
        public void zza(zzqr zzqrVar, Map<String, String> map) {
            String str = map.get("u");
            if (str == null) {
                zzpf.w("URL missing from click GMSG.");
                return;
            }
            Uri parse = Uri.parse(str);
            try {
                zzaw zzlC = zzqrVar.zzlC();
                if (zzlC != null && zzlC.isGoogleAdUrl(parse)) {
                    parse = zzlC.zza(parse, zzqrVar.getContext(), zzqrVar.getView());
                }
            } catch (zzax e) {
                String valueOf = String.valueOf(str);
                zzpf.w(valueOf.length() != 0 ? "Unable to append parameter to URL: ".concat(valueOf) : new String("Unable to append parameter to URL: "));
            }
            if (com.google.android.gms.ads.internal.zzw.zzdw().zzka() && TextUtils.isEmpty(parse.getQueryParameter("fbs_aeid"))) {
                String zzF = com.google.android.gms.ads.internal.zzw.zzdw().zzF(zzqrVar.getContext());
                parse = com.google.android.gms.ads.internal.zzw.zzcX().zza(parse, "fbs_aeid", zzF);
                com.google.android.gms.ads.internal.zzw.zzdw().zzf(zzqrVar.getContext(), zzF);
            }
            new zzpt(zzqrVar.getContext(), zzqrVar.zzlD().zzaZ, parse.toString()).zziV();
        }
    };
    public static final zzhy zzHw = new zzhy() { // from class: com.google.android.gms.internal.zzhx.12
        @Override // com.google.android.gms.internal.zzhy
        public void zza(zzqr zzqrVar, Map<String, String> map) {
            com.google.android.gms.ads.internal.overlay.zze zzly = zzqrVar.zzly();
            if (zzly != null) {
                zzly.close();
                return;
            }
            com.google.android.gms.ads.internal.overlay.zze zzlz = zzqrVar.zzlz();
            if (zzlz != null) {
                zzlz.close();
            } else {
                zzpf.w("A GMSG tried to close something that wasn't an overlay.");
            }
        }
    };
    public static final zzhy zzHx = new zzhy() { // from class: com.google.android.gms.internal.zzhx.13
        private void zzd(zzqr zzqrVar) {
            zzpf.i("Received support message, responding.");
            com.google.android.gms.ads.internal.zze zzbJ = zzqrVar.zzbJ();
            if (zzbJ != null && zzbJ.zzth != null) {
                zzqrVar.getContext();
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(NotificationCompat.CATEGORY_EVENT, "checkSupport");
                jSONObject.put("supports", false);
                zzqrVar.zzb("appStreaming", jSONObject);
            } catch (Throwable th) {
                com.google.android.gms.ads.internal.zzw.zzdb().zza(th, "DefaultGmsgHandlers.processCheckSupportsMessage");
            }
        }

        @Override // com.google.android.gms.internal.zzhy
        public void zza(zzqr zzqrVar, Map<String, String> map) {
            if ("checkSupport".equals(map.get("action"))) {
                zzd(zzqrVar);
                return;
            }
            com.google.android.gms.ads.internal.overlay.zze zzly = zzqrVar.zzly();
            if (zzly != null) {
                zzly.zzg(zzqrVar, map);
            }
        }
    };
    public static final zzhy zzHy = new zzhy() { // from class: com.google.android.gms.internal.zzhx.14
        @Override // com.google.android.gms.internal.zzhy
        public void zza(zzqr zzqrVar, Map<String, String> map) {
            zzqrVar.zzL(TrackJson.MEDIA_TYPE_TRACK.equals(map.get("custom_close")));
        }
    };
    public static final zzhy zzHz = new zzhy() { // from class: com.google.android.gms.internal.zzhx.15
        @Override // com.google.android.gms.internal.zzhy
        public void zza(zzqr zzqrVar, Map<String, String> map) {
            String str = map.get("u");
            if (str == null) {
                zzpf.w("URL missing from httpTrack GMSG.");
            } else {
                new zzpt(zzqrVar.getContext(), zzqrVar.zzlD().zzaZ, str).zziV();
            }
        }
    };
    public static final zzhy zzHA = new zzhy() { // from class: com.google.android.gms.internal.zzhx.16
        @Override // com.google.android.gms.internal.zzhy
        public void zza(zzqr zzqrVar, Map<String, String> map) {
            String valueOf = String.valueOf(map.get("string"));
            zzpf.i(valueOf.length() != 0 ? "Received log message: ".concat(valueOf) : new String("Received log message: "));
        }
    };
    public static final zzhy zzHB = new zzhy() { // from class: com.google.android.gms.internal.zzhx.2
        @Override // com.google.android.gms.internal.zzhy
        public void zza(zzqr zzqrVar, Map<String, String> map) {
            zzgt zzlQ = zzqrVar.zzlQ();
            if (zzlQ != null) {
                zzlQ.zzgg();
            }
        }
    };
    public static final zzhy zzHC = new zzhy() { // from class: com.google.android.gms.internal.zzhx.3
        @Override // com.google.android.gms.internal.zzhy
        public void zza(zzqr zzqrVar, Map<String, String> map) {
            String str = map.get("tx");
            String str2 = map.get("ty");
            String str3 = map.get("td");
            try {
                int parseInt = Integer.parseInt(str);
                int parseInt2 = Integer.parseInt(str2);
                int parseInt3 = Integer.parseInt(str3);
                zzaw zzlC = zzqrVar.zzlC();
                if (zzlC != null) {
                    zzlC.zzS().zza(parseInt, parseInt2, parseInt3);
                }
            } catch (NumberFormatException e) {
                zzpf.w("Could not parse touch parameters from gmsg.");
            }
        }
    };
    public static final zzhy zzHD = new zzhy() { // from class: com.google.android.gms.internal.zzhx.4
        @Override // com.google.android.gms.internal.zzhy
        public void zza(zzqr zzqrVar, Map<String, String> map) {
            if (Flags.zzDL.get().booleanValue()) {
                zzqrVar.zzM(!Boolean.parseBoolean(map.get("disabled")));
            }
        }
    };
    public static final zzhy zzHE = new zzhy() { // from class: com.google.android.gms.internal.zzhx.5
        @Override // com.google.android.gms.internal.zzhy
        public void zza(zzqr zzqrVar, Map<String, String> map) {
            String str = map.get("action");
            if ("pause".equals(str)) {
                zzqrVar.zzcg();
            } else if ("resume".equals(str)) {
                zzqrVar.zzch();
            }
        }
    };
    public static final zzhy zzHF = new zzij();
    public static final zzhy zzHG = new zzik();
    public static final zzhy zzHH = new zzie();
    public static final zzhy zzHI = new zzio();
    public static final zzhy zzHJ = new zzhw();
    public static final zzih zzHK = new zzih();
    public static final zzhy zzHL = new zzhy() { // from class: com.google.android.gms.internal.zzhx.6
        @Override // com.google.android.gms.internal.zzhy
        public void zza(zzqr zzqrVar, Map<String, String> map) {
            if (map.keySet().contains("start")) {
                zzqrVar.zzlA().zzlZ();
            } else if (map.keySet().contains("stop")) {
                zzqrVar.zzlA().zzma();
            } else if (map.keySet().contains("cancel")) {
                zzqrVar.zzlA().zzmb();
            }
        }
    };
    public static final zzhy zzHM = new zzhy() { // from class: com.google.android.gms.internal.zzhx.7
        @Override // com.google.android.gms.internal.zzhy
        public void zza(zzqr zzqrVar, Map<String, String> map) {
            if (map.keySet().contains("start")) {
                zzqrVar.zzN(true);
            }
            if (map.keySet().contains("stop")) {
                zzqrVar.zzN(false);
            }
        }
    };
    public static final zzhy zzHN = new zzhy() { // from class: com.google.android.gms.internal.zzhx.8
        @Override // com.google.android.gms.internal.zzhy
        public void zza(zzqr zzqrVar, Map<String, String> map) {
            zzqrVar.zza("locationReady", com.google.android.gms.ads.internal.zzw.zzcX().zza((View) zzqrVar, (WindowManager) zzqrVar.getContext().getSystemService("window")));
            zzpf.w("GET LOCATION COMPILED");
        }
    };
}
