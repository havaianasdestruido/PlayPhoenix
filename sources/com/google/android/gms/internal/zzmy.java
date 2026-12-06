package com.google.android.gms.internal;

import android.content.Context;
import android.graphics.Color;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Debug;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.config.Flags;
import com.google.android.gms.internal.zznh;
import com.google.android.music.cloudclient.TrackJson;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzlz
/* loaded from: classes.dex */
public final class zzmy {
    private static final SimpleDateFormat zzTv = new SimpleDateFormat("yyyyMMdd", Locale.US);

    private static Integer zzB(boolean z) {
        return Integer.valueOf(z ? 1 : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ce A[Catch: JSONException -> 0x0226, TryCatch #0 {JSONException -> 0x0226, blocks: (B:3:0x0007, B:5:0x002a, B:9:0x0033, B:11:0x003b, B:13:0x0043, B:14:0x0049, B:16:0x005d, B:18:0x006e, B:20:0x007d, B:26:0x009b, B:28:0x00a1, B:30:0x00a7, B:34:0x00ce, B:36:0x00d4, B:41:0x00e2, B:42:0x00e7, B:47:0x00f5, B:48:0x00fa, B:53:0x0108, B:56:0x0113, B:58:0x0117, B:59:0x011b, B:61:0x0123, B:63:0x0129, B:65:0x0137, B:67:0x0142, B:51:0x0104, B:45:0x00f1, B:39:0x00de, B:22:0x0088, B:24:0x0090), top: B:76:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d4 A[Catch: JSONException -> 0x0226, TryCatch #0 {JSONException -> 0x0226, blocks: (B:3:0x0007, B:5:0x002a, B:9:0x0033, B:11:0x003b, B:13:0x0043, B:14:0x0049, B:16:0x005d, B:18:0x006e, B:20:0x007d, B:26:0x009b, B:28:0x00a1, B:30:0x00a7, B:34:0x00ce, B:36:0x00d4, B:41:0x00e2, B:42:0x00e7, B:47:0x00f5, B:48:0x00fa, B:53:0x0108, B:56:0x0113, B:58:0x0117, B:59:0x011b, B:61:0x0123, B:63:0x0129, B:65:0x0137, B:67:0x0142, B:51:0x0104, B:45:0x00f1, B:39:0x00de, B:22:0x0088, B:24:0x0090), top: B:76:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0137 A[Catch: JSONException -> 0x0226, TryCatch #0 {JSONException -> 0x0226, blocks: (B:3:0x0007, B:5:0x002a, B:9:0x0033, B:11:0x003b, B:13:0x0043, B:14:0x0049, B:16:0x005d, B:18:0x006e, B:20:0x007d, B:26:0x009b, B:28:0x00a1, B:30:0x00a7, B:34:0x00ce, B:36:0x00d4, B:41:0x00e2, B:42:0x00e7, B:47:0x00f5, B:48:0x00fa, B:53:0x0108, B:56:0x0113, B:58:0x0117, B:59:0x011b, B:61:0x0123, B:63:0x0129, B:65:0x0137, B:67:0x0142, B:51:0x0104, B:45:0x00f1, B:39:0x00de, B:22:0x0088, B:24:0x0090), top: B:76:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.gms.internal.zzmi zza(android.content.Context r48, com.google.android.gms.internal.zzmf r49, java.lang.String r50) {
        /*
            Method dump skipped, instructions count: 587
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.zzmy.zza(android.content.Context, com.google.android.gms.internal.zzmf, java.lang.String):com.google.android.gms.internal.zzmi");
    }

    private static List<String> zza(JSONArray jSONArray, List<String> list) throws JSONException {
        if (jSONArray == null) {
            return null;
        }
        if (list == null) {
            list = new LinkedList<>();
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            list.add(jSONArray.getString(i));
        }
        return list;
    }

    public static JSONObject zza(Context context, zzmv zzmvVar) {
        zzej[] zzejVarArr;
        Integer valueOf;
        zzej[] zzejVarArr2;
        int i;
        zzmf zzmfVar = zzmvVar.zzSU;
        Location location = zzmvVar.zzzu;
        zznd zzndVar = zzmvVar.zzSV;
        Bundle bundle = zzmvVar.zzRr;
        JSONObject jSONObject = zzmvVar.zzSW;
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("extra_caps", Flags.zzEj.get());
            if (zzmvVar.zzRy.size() > 0) {
                hashMap.put("eid", TextUtils.join(",", zzmvVar.zzRy));
            }
            if (zzmfVar.zzRj != null) {
                hashMap.put("ad_pos", zzmfVar.zzRj);
            }
            zza(hashMap, zzmfVar.zzRk);
            if (zzmfVar.zzvK.zzzT != null) {
                boolean z = false;
                boolean z2 = false;
                for (zzej zzejVar : zzmfVar.zzvK.zzzT) {
                    if (!zzejVar.zzzV && !z) {
                        hashMap.put("format", zzejVar.zzzR);
                        z = true;
                    }
                    if (zzejVar.zzzV && !z2) {
                        hashMap.put("fluid", "height");
                        z2 = true;
                    }
                    if (z && z2) {
                        break;
                    }
                }
            } else {
                hashMap.put("format", zzmfVar.zzvK.zzzR);
                if (zzmfVar.zzvK.zzzV) {
                    hashMap.put("fluid", "height");
                }
            }
            if (zzmfVar.zzvK.width == -1) {
                hashMap.put("smart_w", "full");
            }
            if (zzmfVar.zzvK.height == -2) {
                hashMap.put("smart_h", "auto");
            }
            if (zzmfVar.zzvK.zzzT != null) {
                StringBuilder sb = new StringBuilder();
                boolean z3 = false;
                for (zzej zzejVar2 : zzmfVar.zzvK.zzzT) {
                    if (zzejVar2.zzzV) {
                        z3 = true;
                    } else {
                        if (sb.length() != 0) {
                            sb.append("|");
                        }
                        sb.append(zzejVar2.width == -1 ? (int) (zzejVar2.widthPixels / zzndVar.zzxD) : zzejVar2.width);
                        sb.append("x");
                        sb.append(zzejVar2.height == -2 ? (int) (zzejVar2.heightPixels / zzndVar.zzxD) : zzejVar2.height);
                    }
                }
                if (z3) {
                    if (sb.length() != 0) {
                        i = 0;
                        sb.insert(0, "|");
                    } else {
                        i = 0;
                    }
                    sb.insert(i, "320x50");
                }
                hashMap.put("sz", sb);
            }
            if (zzmfVar.zzRq != 0) {
                hashMap.put("native_version", Integer.valueOf(zzmfVar.zzRq));
                hashMap.put("native_templates", zzmfVar.zzwd);
                hashMap.put("native_image_orientation", zzc(zzmfVar.zzvY));
                if (!zzmfVar.zzRz.isEmpty()) {
                    hashMap.put("native_custom_templates", zzmfVar.zzRz);
                }
            }
            if (zzmfVar.zzvK.zzzW) {
                hashMap.put("ene", true);
            }
            if (zzmfVar.zzwa != null) {
                hashMap.put("is_icon_ad", true);
                hashMap.put("icon_ad_expansion_behavior", Integer.valueOf(zzmfVar.zzwa.zzAs));
            }
            hashMap.put("slotname", zzmfVar.zzvE);
            hashMap.put("pn", zzmfVar.applicationInfo.packageName);
            if (zzmfVar.zzRl != null) {
                hashMap.put("vc", Integer.valueOf(zzmfVar.zzRl.versionCode));
            }
            hashMap.put("ms", zzmvVar.zzRm);
            hashMap.put("seq_num", zzmfVar.zzRn);
            hashMap.put("session_id", zzmfVar.zzRo);
            hashMap.put("js", zzmfVar.zzvG.zzaZ);
            zza(hashMap, zzndVar, zzmvVar.zzSS, zzmfVar.zzRM, zzmvVar.zzSR);
            zza(hashMap, zzmvVar, context);
            hashMap.put("platform", Build.MANUFACTURER);
            hashMap.put("submodel", Build.MODEL);
            if (location != null) {
                zza(hashMap, location);
            } else if (zzmfVar.zzRk.versionCode >= 2 && zzmfVar.zzRk.zzzu != null) {
                zza(hashMap, zzmfVar.zzRk.zzzu);
            }
            if (zzmfVar.versionCode >= 2) {
                hashMap.put("quality_signals", zzmfVar.zzRp);
            }
            if (zzmfVar.versionCode >= 4 && zzmfVar.zzRs) {
                hashMap.put("forceHttps", Boolean.valueOf(zzmfVar.zzRs));
            }
            if (bundle != null) {
                hashMap.put("content_info", bundle);
            }
            if (zzmfVar.versionCode >= 5) {
                hashMap.put("u_sd", Float.valueOf(zzmfVar.zzxD));
                hashMap.put("sh", Integer.valueOf(zzmfVar.zzRu));
                valueOf = Integer.valueOf(zzmfVar.zzRt);
            } else {
                hashMap.put("u_sd", Float.valueOf(zzndVar.zzxD));
                hashMap.put("sh", Integer.valueOf(zzndVar.zzRu));
                valueOf = Integer.valueOf(zzndVar.zzRt);
            }
            hashMap.put("sw", valueOf);
            if (zzmfVar.versionCode >= 6) {
                if (!TextUtils.isEmpty(zzmfVar.zzRv)) {
                    try {
                        hashMap.put("view_hierarchy", new JSONObject(zzmfVar.zzRv));
                    } catch (JSONException e) {
                        zzpf.w("Problem serializing view hierarchy to JSON", e);
                    }
                }
                hashMap.put("correlation_id", Long.valueOf(zzmfVar.zzRw));
            }
            if (zzmfVar.versionCode >= 7) {
                hashMap.put("request_id", zzmfVar.zzRx);
            }
            if (zzmfVar.versionCode >= 11 && zzmfVar.zzRB != null) {
                hashMap.put("capability", zzmfVar.zzRB.toBundle());
            }
            if (zzmfVar.versionCode >= 12 && !TextUtils.isEmpty(zzmfVar.zzRC)) {
                hashMap.put("anchor", zzmfVar.zzRC);
            }
            if (zzmfVar.versionCode >= 13) {
                hashMap.put("android_app_volume", Float.valueOf(zzmfVar.zzRD));
            }
            if (zzmfVar.versionCode >= 18) {
                hashMap.put("android_app_muted", Boolean.valueOf(zzmfVar.zzRJ));
            }
            if (zzmfVar.versionCode >= 14 && zzmfVar.zzRE > 0) {
                hashMap.put("target_api", Integer.valueOf(zzmfVar.zzRE));
            }
            if (zzmfVar.versionCode >= 15) {
                int i2 = -1;
                if (zzmfVar.zzRF != -1) {
                    i2 = zzmfVar.zzRF;
                }
                hashMap.put("scroll_index", Integer.valueOf(i2));
            }
            if (zzmfVar.versionCode >= 16) {
                hashMap.put("_activity_context", Boolean.valueOf(zzmfVar.zzRG));
            }
            if (zzmfVar.versionCode >= 18) {
                if (!TextUtils.isEmpty(zzmfVar.zzRK)) {
                    try {
                        hashMap.put("app_settings", new JSONObject(zzmfVar.zzRK));
                    } catch (JSONException e2) {
                        zzpf.w("Problem creating json from app settings", e2);
                    }
                }
                hashMap.put("render_in_browser", Boolean.valueOf(zzmfVar.zzKy));
            }
            if (zzmfVar.versionCode >= 18) {
                hashMap.put("android_num_video_cache_tasks", Integer.valueOf(zzmfVar.zzRL));
            }
            zza(context, hashMap, zzmfVar.zzvG);
            hashMap.put("cache_state", jSONObject);
            if (zzmfVar.versionCode >= 19) {
                hashMap.put("gct", zzmfVar.zzRN);
            }
            if (zzmfVar.versionCode >= 21 && zzmfVar.zzRO) {
                hashMap.put("de", TrackJson.MEDIA_TYPE_TRACK);
            }
            if (Flags.zzDp.get().booleanValue()) {
                zza(hashMap, zzmfVar);
            }
            if (zzmfVar.versionCode >= 22 && com.google.android.gms.ads.internal.zzw.zzdw().zzjW()) {
                hashMap.put("gmp_app_id", zzmfVar.zzRQ);
                hashMap.put("fbs_aiid", zzmfVar.zzRR);
                hashMap.put("fbs_aeid", zzmfVar.zzRS);
            }
            if (zzpf.zzao(2)) {
                String valueOf2 = String.valueOf(com.google.android.gms.ads.internal.zzw.zzcX().zzQ(hashMap).toString(2));
                zzpf.v(valueOf2.length() != 0 ? "Ad Request JSON: ".concat(valueOf2) : new String("Ad Request JSON: "));
            }
            return com.google.android.gms.ads.internal.zzw.zzcX().zzQ(hashMap);
        } catch (JSONException e3) {
            String valueOf3 = String.valueOf(e3.getMessage());
            zzpf.w(valueOf3.length() != 0 ? "Problem serializing ad request to JSON: ".concat(valueOf3) : new String("Problem serializing ad request to JSON: "));
            return null;
        }
    }

    private static void zza(Context context, HashMap<String, Object> hashMap, zzqc zzqcVar) {
        Bundle bundle = new Bundle();
        Bundle bundle2 = new Bundle();
        bundle2.putString("cl", "149960398");
        bundle2.putString("rapid_rc", "dev");
        bundle2.putString("rapid_rollup", "HEAD");
        bundle.putBundle("build_meta", bundle2);
        bundle.putString("mf", Boolean.toString(Flags.zzEl.get().booleanValue()));
        bundle.putBoolean("instant_app", zzaca.zzbp(context).zzBj());
        bundle.putBoolean("lite", zzqcVar.zzYH);
        hashMap.put("sdk_env", bundle);
    }

    private static void zza(HashMap<String, Object> hashMap, Location location) {
        HashMap hashMap2 = new HashMap();
        Float valueOf = Float.valueOf(location.getAccuracy() * 1000.0f);
        Long valueOf2 = Long.valueOf(location.getTime() * 1000);
        Long valueOf3 = Long.valueOf((long) (location.getLatitude() * 1.0E7d));
        Long valueOf4 = Long.valueOf((long) (location.getLongitude() * 1.0E7d));
        hashMap2.put("radius", valueOf);
        hashMap2.put("lat", valueOf3);
        hashMap2.put("long", valueOf4);
        hashMap2.put("time", valueOf2);
        hashMap.put("uule", hashMap2);
    }

    private static void zza(HashMap<String, Object> hashMap, zzef zzefVar) {
        String zzkK = zzpd.zzkK();
        if (zzkK != null) {
            hashMap.put("abf", zzkK);
        }
        if (zzefVar.zzzm != -1) {
            hashMap.put("cust_age", zzTv.format(new Date(zzefVar.zzzm)));
        }
        if (zzefVar.extras != null) {
            hashMap.put("extras", zzefVar.extras);
        }
        if (zzefVar.zzzn != -1) {
            hashMap.put("cust_gender", Integer.valueOf(zzefVar.zzzn));
        }
        if (zzefVar.zzzo != null) {
            hashMap.put("kw", zzefVar.zzzo);
        }
        if (zzefVar.zzzq != -1) {
            hashMap.put("tag_for_child_directed_treatment", Integer.valueOf(zzefVar.zzzq));
        }
        if (zzefVar.zzzp) {
            hashMap.put("adtest", "on");
        }
        if (zzefVar.versionCode >= 2) {
            if (zzefVar.zzzr) {
                hashMap.put("d_imp_hdr", 1);
            }
            if (!TextUtils.isEmpty(zzefVar.zzzs)) {
                hashMap.put("ppid", zzefVar.zzzs);
            }
            if (zzefVar.zzzt != null) {
                zza(hashMap, zzefVar.zzzt);
            }
        }
        if (zzefVar.versionCode >= 3 && zzefVar.zzzv != null) {
            hashMap.put("url", zzefVar.zzzv);
        }
        if (zzefVar.versionCode >= 5) {
            if (zzefVar.zzzx != null) {
                hashMap.put("custom_targeting", zzefVar.zzzx);
            }
            if (zzefVar.zzzy != null) {
                hashMap.put("category_exclusions", zzefVar.zzzy);
            }
            if (zzefVar.zzzz != null) {
                hashMap.put("request_agent", zzefVar.zzzz);
            }
        }
        if (zzefVar.versionCode >= 6 && zzefVar.zzzA != null) {
            hashMap.put("request_pkg", zzefVar.zzzA);
        }
        if (zzefVar.versionCode >= 7) {
            hashMap.put("is_designed_for_families", Boolean.valueOf(zzefVar.zzzB));
        }
    }

    private static void zza(HashMap<String, Object> hashMap, zzfs zzfsVar) {
        if (Color.alpha(zzfsVar.zzBa) != 0) {
            hashMap.put("acolor", zzaf(zzfsVar.zzBa));
        }
        if (Color.alpha(zzfsVar.backgroundColor) != 0) {
            hashMap.put("bgcolor", zzaf(zzfsVar.backgroundColor));
        }
        if (Color.alpha(zzfsVar.zzBb) != 0 && Color.alpha(zzfsVar.zzBc) != 0) {
            hashMap.put("gradientto", zzaf(zzfsVar.zzBb));
            hashMap.put("gradientfrom", zzaf(zzfsVar.zzBc));
        }
        if (Color.alpha(zzfsVar.zzBd) != 0) {
            hashMap.put("bcolor", zzaf(zzfsVar.zzBd));
        }
        hashMap.put("bthick", Integer.toString(zzfsVar.zzBe));
        int i = zzfsVar.zzBf;
        String str = null;
        String str2 = i != 0 ? i != 1 ? i != 2 ? i != 3 ? null : "solid" : "dotted" : "dashed" : "none";
        if (str2 != null) {
            hashMap.put("btype", str2);
        }
        int i2 = zzfsVar.zzBg;
        if (i2 == 0) {
            str = "light";
        } else if (i2 == 1) {
            str = "medium";
        } else if (i2 == 2) {
            str = "dark";
        }
        if (str != null) {
            hashMap.put("callbuttoncolor", str);
        }
        if (zzfsVar.zzBh != null) {
            hashMap.put("channel", zzfsVar.zzBh);
        }
        if (Color.alpha(zzfsVar.zzBi) != 0) {
            hashMap.put("dcolor", zzaf(zzfsVar.zzBi));
        }
        if (zzfsVar.zzBj != null) {
            hashMap.put("font", zzfsVar.zzBj);
        }
        if (Color.alpha(zzfsVar.zzBk) != 0) {
            hashMap.put("hcolor", zzaf(zzfsVar.zzBk));
        }
        hashMap.put("headersize", Integer.toString(zzfsVar.zzBl));
        if (zzfsVar.query != null) {
            hashMap.put("q", zzfsVar.query);
        }
    }

    private static void zza(HashMap<String, Object> hashMap, zzmf zzmfVar) {
        String str = zzmfVar.zzvK.zzzR;
        boolean z = str.equals("interstitial_mb") || str.equals("reward_mb");
        Bundle bundle = zzmfVar.zzRP;
        boolean z2 = bundle != null;
        if (z && z2) {
            Bundle bundle2 = new Bundle();
            bundle2.putBundle("interstitial_pool", bundle);
            hashMap.put("counters", bundle2);
        }
    }

    private static void zza(HashMap<String, Object> hashMap, zzmv zzmvVar, Context context) {
        String str;
        String str2;
        Bundle bundle = new Bundle();
        bundle.putString("doritos", zzmvVar.zzST);
        if (Flags.zzDf.get().booleanValue()) {
            String str3 = null;
            boolean z = false;
            if (zzmvVar.zzpQ != null) {
                str3 = zzmvVar.zzpQ.getId();
                z = zzmvVar.zzpQ.isLimitAdTrackingEnabled();
            }
            if (TextUtils.isEmpty(str3)) {
                bundle.putString("pdid", zzeo.zzfd().zzae(context));
                str = "pdidtype";
                str2 = "ssaid";
            } else {
                bundle.putString("rdid", str3);
                bundle.putBoolean("is_lat", z);
                str = "idtype";
                str2 = "adid";
            }
            bundle.putString(str, str2);
        }
        hashMap.put("pii", bundle);
    }

    private static void zza(HashMap<String, Object> hashMap, zznd zzndVar, zznh.zza zzaVar, Bundle bundle, Bundle bundle2) {
        hashMap.put("am", Integer.valueOf(zzndVar.zzUq));
        hashMap.put("cog", zzB(zzndVar.zzUr));
        hashMap.put("coh", zzB(zzndVar.zzUs));
        if (!TextUtils.isEmpty(zzndVar.zzUt)) {
            hashMap.put("carrier", zzndVar.zzUt);
        }
        hashMap.put("gl", zzndVar.zzUu);
        if (zzndVar.zzUv) {
            hashMap.put("simulator", 1);
        }
        if (zzndVar.zzUw) {
            hashMap.put("is_sidewinder", 1);
        }
        hashMap.put("ma", zzB(zzndVar.zzUx));
        hashMap.put("sp", zzB(zzndVar.zzUy));
        hashMap.put("hl", zzndVar.zzUz);
        if (!TextUtils.isEmpty(zzndVar.zzUA)) {
            hashMap.put("mv", zzndVar.zzUA);
        }
        hashMap.put("muv", Integer.valueOf(zzndVar.zzUB));
        if (zzndVar.zzUC != -2) {
            hashMap.put("cnt", Integer.valueOf(zzndVar.zzUC));
        }
        hashMap.put("gnt", Integer.valueOf(zzndVar.zzUD));
        hashMap.put("pt", Integer.valueOf(zzndVar.phoneType));
        hashMap.put("rm", Integer.valueOf(zzndVar.zzUE));
        hashMap.put("riv", Integer.valueOf(zzndVar.zzUF));
        Bundle bundle3 = new Bundle();
        bundle3.putString("build", zzndVar.zzUK);
        Bundle bundle4 = new Bundle();
        bundle4.putBoolean("is_charging", zzndVar.zzUH);
        bundle4.putDouble("battery_level", zzndVar.zzUG);
        bundle3.putBundle("battery", bundle4);
        Bundle bundle5 = new Bundle();
        bundle5.putInt("active_network_state", zzndVar.zzUJ);
        bundle5.putBoolean("active_network_metered", zzndVar.zzUI);
        if (zzaVar != null) {
            Bundle bundle6 = new Bundle();
            bundle6.putInt("predicted_latency_micros", zzaVar.predictedLatencyMicros);
            bundle6.putLong("predicted_down_throughput_bps", zzaVar.predictedDownThroughputBps);
            bundle6.putLong("predicted_up_throughput_bps", zzaVar.predictedUpThroughputBps);
            bundle5.putBundle("predictions", bundle6);
        }
        bundle3.putBundle("network", bundle5);
        Bundle bundle7 = new Bundle();
        bundle7.putBoolean("is_browser_custom_tabs_capable", zzndVar.zzUL);
        bundle3.putBundle("browser", bundle7);
        if (bundle != null) {
            bundle3.putBundle("android_mem_info", zzh(bundle));
        }
        Bundle bundle8 = new Bundle();
        bundle8.putBundle("parental_controls", bundle2);
        bundle3.putBundle("play_store", bundle8);
        hashMap.put("device", bundle3);
    }

    private static String zzaf(int i) {
        return String.format(Locale.US, "#%06x", Integer.valueOf(i & 16777215));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static org.json.JSONObject zzb(com.google.android.gms.internal.zzmi r7) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 373
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.zzmy.zzb(com.google.android.gms.internal.zzmi):org.json.JSONObject");
    }

    private static String zzc(zzgx zzgxVar) {
        int i = zzgxVar != null ? zzgxVar.zzGQ : 0;
        return i != 1 ? i != 2 ? "any" : "landscape" : "portrait";
    }

    private static Bundle zzh(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putString("runtime_free", Long.toString(bundle.getLong("runtime_free_memory", -1L)));
        bundle2.putString("runtime_max", Long.toString(bundle.getLong("runtime_max_memory", -1L)));
        bundle2.putString("runtime_total", Long.toString(bundle.getLong("runtime_total_memory", -1L)));
        bundle2.putString("web_view_count", Integer.toString(bundle.getInt("web_view_count", 0)));
        Debug.MemoryInfo memoryInfo = (Debug.MemoryInfo) bundle.getParcelable("debug_memory_info");
        if (memoryInfo != null) {
            bundle2.putString("debug_info_dalvik_private_dirty", Integer.toString(memoryInfo.dalvikPrivateDirty));
            bundle2.putString("debug_info_dalvik_pss", Integer.toString(memoryInfo.dalvikPss));
            bundle2.putString("debug_info_dalvik_shared_dirty", Integer.toString(memoryInfo.dalvikSharedDirty));
            bundle2.putString("debug_info_native_private_dirty", Integer.toString(memoryInfo.nativePrivateDirty));
            bundle2.putString("debug_info_native_pss", Integer.toString(memoryInfo.nativePss));
            bundle2.putString("debug_info_native_shared_dirty", Integer.toString(memoryInfo.nativeSharedDirty));
            bundle2.putString("debug_info_other_private_dirty", Integer.toString(memoryInfo.otherPrivateDirty));
            bundle2.putString("debug_info_other_pss", Integer.toString(memoryInfo.otherPss));
            bundle2.putString("debug_info_other_shared_dirty", Integer.toString(memoryInfo.otherSharedDirty));
        }
        return bundle2;
    }

    static JSONArray zzl(List<String> list) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (String str : list) {
            jSONArray.put(str);
        }
        return jSONArray;
    }
}
