package com.google.android.gms.analytics;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.analytics.data.AppInfo;
import com.google.android.gms.analytics.data.CampaignInfo;
import com.google.android.gms.analytics.data.CustomDimensions;
import com.google.android.gms.analytics.data.CustomMetrics;
import com.google.android.gms.analytics.data.CustomParams;
import com.google.android.gms.analytics.data.DeviceInfo;
import com.google.android.gms.analytics.data.EcommerceInfo;
import com.google.android.gms.analytics.data.EventInfo;
import com.google.android.gms.analytics.data.ExceptionInfo;
import com.google.android.gms.analytics.data.HitParams;
import com.google.android.gms.analytics.data.ScreenViewInfo;
import com.google.android.gms.analytics.data.SocialInfo;
import com.google.android.gms.analytics.data.TimingInfo;
import com.google.android.gms.analytics.ecommerce.Product;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.gms.analytics.internal.zzab;
import com.google.android.gms.analytics.internal.zzao;
import com.google.android.gms.common.internal.zzac;
import com.google.android.music.cloudclient.TrackJson;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class zzb extends com.google.android.gms.analytics.internal.zzc implements zzi {
    private static DecimalFormat zzabc;
    private final com.google.android.gms.analytics.internal.zzf zzaaY;
    private final String zzabd;
    private final Uri zzabe;
    private final boolean zzabf;
    private final boolean zzabg;

    public zzb(com.google.android.gms.analytics.internal.zzf zzfVar, String str) {
        this(zzfVar, str, true, false);
    }

    public zzb(com.google.android.gms.analytics.internal.zzf zzfVar, String str, boolean z, boolean z2) {
        super(zzfVar);
        zzac.zzdc(str);
        this.zzaaY = zzfVar;
        this.zzabd = str;
        this.zzabf = z;
        this.zzabg = z2;
        this.zzabe = zzbm(str);
    }

    private static String zzR(Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (sb.length() != 0) {
                sb.append(", ");
            }
            sb.append(entry.getKey());
            sb.append("=");
            sb.append(entry.getValue());
        }
        return sb.toString();
    }

    private static void zza(Map<String, String> map, String str, double d) {
        if (d != 0.0d) {
            map.put(str, zzb(d));
        }
    }

    private static void zza(Map<String, String> map, String str, int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(23);
        sb.append(i);
        sb.append("x");
        sb.append(i2);
        map.put(str, sb.toString());
    }

    private static void zza(Map<String, String> map, String str, boolean z) {
        if (z) {
            map.put(str, TrackJson.MEDIA_TYPE_TRACK);
        }
    }

    static String zzb(double d) {
        if (zzabc == null) {
            zzabc = new DecimalFormat("0.######");
        }
        return zzabc.format(d);
    }

    private static void zzb(Map<String, String> map, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        map.put(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Uri zzbm(String str) {
        zzac.zzdc(str);
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("uri");
        builder.authority("google-analytics.com");
        builder.path(str);
        return builder.build();
    }

    public static Map<String, String> zzc(zze zzeVar) {
        HashMap hashMap = new HashMap();
        CustomParams customParams = (CustomParams) zzeVar.zza(CustomParams.class);
        if (customParams != null) {
            for (Map.Entry<String, Object> entry : customParams.params().entrySet()) {
                String zzj = zzj(entry.getValue());
                if (zzj != null) {
                    hashMap.put(entry.getKey(), zzj);
                }
            }
        }
        HitParams hitParams = (HitParams) zzeVar.zza(HitParams.class);
        if (hitParams != null) {
            zzb(hashMap, "t", hitParams.getHitType());
            zzb(hashMap, "cid", hitParams.getClientId());
            zzb(hashMap, "uid", hitParams.getUserId());
            zzb(hashMap, "sc", hitParams.getSessionControl());
            zza(hashMap, "sf", hitParams.getSampleRate());
            zza(hashMap, "ni", hitParams.isNonInteraction());
            zzb(hashMap, "adid", hitParams.getAndroidAdId());
            zza(hashMap, "ate", hitParams.isAdTargetingEnabled());
        }
        ScreenViewInfo screenViewInfo = (ScreenViewInfo) zzeVar.zza(ScreenViewInfo.class);
        if (screenViewInfo != null) {
            zzb(hashMap, "cd", screenViewInfo.getScreenName());
            zza(hashMap, "a", screenViewInfo.getScreenId());
            zzb(hashMap, "dr", screenViewInfo.getReferrerUri());
        }
        EventInfo eventInfo = (EventInfo) zzeVar.zza(EventInfo.class);
        if (eventInfo != null) {
            zzb(hashMap, "ec", eventInfo.getCategory());
            zzb(hashMap, "ea", eventInfo.getAction());
            zzb(hashMap, "el", eventInfo.getLabel());
            zza(hashMap, "ev", eventInfo.getValue());
        }
        CampaignInfo campaignInfo = (CampaignInfo) zzeVar.zza(CampaignInfo.class);
        if (campaignInfo != null) {
            zzb(hashMap, "cn", campaignInfo.getName());
            zzb(hashMap, "cs", campaignInfo.getSource());
            zzb(hashMap, "cm", campaignInfo.getMedium());
            zzb(hashMap, "ck", campaignInfo.getKeyword());
            zzb(hashMap, "cc", campaignInfo.getContent());
            zzb(hashMap, "ci", campaignInfo.getId());
            zzb(hashMap, "anid", campaignInfo.getAdNetworkId());
            zzb(hashMap, "gclid", campaignInfo.getGclid());
            zzb(hashMap, "dclid", campaignInfo.getDclid());
            zzb(hashMap, "aclid", campaignInfo.getAclid());
        }
        ExceptionInfo exceptionInfo = (ExceptionInfo) zzeVar.zza(ExceptionInfo.class);
        if (exceptionInfo != null) {
            zzb(hashMap, "exd", exceptionInfo.getDescription());
            zza(hashMap, "exf", exceptionInfo.isFatal());
        }
        SocialInfo socialInfo = (SocialInfo) zzeVar.zza(SocialInfo.class);
        if (socialInfo != null) {
            zzb(hashMap, "sn", socialInfo.getNetwork());
            zzb(hashMap, "sa", socialInfo.getAction());
            zzb(hashMap, "st", socialInfo.getTarget());
        }
        TimingInfo timingInfo = (TimingInfo) zzeVar.zza(TimingInfo.class);
        if (timingInfo != null) {
            zzb(hashMap, "utv", timingInfo.getVariableName());
            zza(hashMap, "utt", timingInfo.getTimeInMillis());
            zzb(hashMap, "utc", timingInfo.getCategory());
            zzb(hashMap, "utl", timingInfo.getLabel());
        }
        CustomDimensions customDimensions = (CustomDimensions) zzeVar.zza(CustomDimensions.class);
        if (customDimensions != null) {
            for (Map.Entry<Integer, String> entry2 : customDimensions.getDimensionsSet().entrySet()) {
                String zzas = zzc.zzas(entry2.getKey().intValue());
                if (!TextUtils.isEmpty(zzas)) {
                    hashMap.put(zzas, entry2.getValue());
                }
            }
        }
        CustomMetrics customMetrics = (CustomMetrics) zzeVar.zza(CustomMetrics.class);
        if (customMetrics != null) {
            for (Map.Entry<Integer, Double> entry3 : customMetrics.getMetricsSet().entrySet()) {
                String zzau = zzc.zzau(entry3.getKey().intValue());
                if (!TextUtils.isEmpty(zzau)) {
                    hashMap.put(zzau, zzb(entry3.getValue().doubleValue()));
                }
            }
        }
        EcommerceInfo ecommerceInfo = (EcommerceInfo) zzeVar.zza(EcommerceInfo.class);
        if (ecommerceInfo != null) {
            ProductAction productAction = ecommerceInfo.getProductAction();
            if (productAction != null) {
                for (Map.Entry<String, String> entry4 : productAction.build().entrySet()) {
                    hashMap.put(entry4.getKey().startsWith("&") ? entry4.getKey().substring(1) : entry4.getKey(), entry4.getValue());
                }
            }
            int i = 1;
            for (Promotion promotion : ecommerceInfo.getPromotions()) {
                hashMap.putAll(promotion.zzbo(zzc.zzaw(i)));
                i++;
            }
            int i2 = 1;
            for (Product product : ecommerceInfo.getProducts()) {
                hashMap.putAll(product.zzbo(zzc.zzav(i2)));
                i2++;
            }
            int i3 = 1;
            for (Map.Entry<String, List<Product>> entry5 : ecommerceInfo.getImpressions().entrySet()) {
                String zzax = zzc.zzax(i3);
                int i4 = 1;
                for (Product product2 : entry5.getValue()) {
                    String valueOf = String.valueOf(zzax);
                    String valueOf2 = String.valueOf(zzc.impressionPrefix(i4));
                    hashMap.putAll(product2.zzbo(valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf)));
                    i4++;
                }
                if (!TextUtils.isEmpty(entry5.getKey())) {
                    String valueOf3 = String.valueOf(zzax);
                    String valueOf4 = String.valueOf("nm");
                    hashMap.put(valueOf4.length() != 0 ? valueOf3.concat(valueOf4) : new String(valueOf3), entry5.getKey());
                }
                i3++;
            }
        }
        DeviceInfo deviceInfo = (DeviceInfo) zzeVar.zza(DeviceInfo.class);
        if (deviceInfo != null) {
            zzb(hashMap, "ul", deviceInfo.getLanguage());
            zza(hashMap, "sd", deviceInfo.getScreenColors());
            zza(hashMap, "sr", deviceInfo.getScreenWidth(), deviceInfo.getScreenHeight());
            zza(hashMap, "vp", deviceInfo.getViewportWidth(), deviceInfo.getViewportHeight());
        }
        AppInfo appInfo = (AppInfo) zzeVar.zza(AppInfo.class);
        if (appInfo != null) {
            zzb(hashMap, "an", appInfo.getAppName());
            zzb(hashMap, "aid", appInfo.getAppId());
            zzb(hashMap, "aiid", appInfo.getAppInstallerId());
            zzb(hashMap, "av", appInfo.getAppVersion());
        }
        return hashMap;
    }

    private static String zzj(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return str;
        } else if (obj instanceof Double) {
            Double d = (Double) obj;
            if (d.doubleValue() != 0.0d) {
                return zzb(d.doubleValue());
            }
            return null;
        } else if (obj instanceof Boolean) {
            if (obj != Boolean.FALSE) {
                return TrackJson.MEDIA_TYPE_TRACK;
            }
            return null;
        } else {
            return String.valueOf(obj);
        }
    }

    @Override // com.google.android.gms.analytics.zzi
    public void zzb(zze zzeVar) {
        zzac.zzC(zzeVar);
        zzac.zzb(zzeVar.zzmM(), "Can't deliver not submitted measurement");
        zzac.zzcV("deliver should be called on worker thread");
        zze zzmH = zzeVar.zzmH();
        HitParams hitParams = (HitParams) zzmH.zzb(HitParams.class);
        if (TextUtils.isEmpty(hitParams.getHitType())) {
            zznr().zzg(zzc(zzmH), "Ignoring measurement without type");
        } else if (TextUtils.isEmpty(hitParams.getClientId())) {
            zznr().zzg(zzc(zzmH), "Ignoring measurement without client id");
        } else if (this.zzaaY.zznE().getAppOptOut()) {
        } else {
            double sampleRate = hitParams.getSampleRate();
            if (zzao.zza(sampleRate, hitParams.getClientId())) {
                zzb("Sampling enabled. Hit sampled out. sampling rate", Double.valueOf(sampleRate));
                return;
            }
            Map<String, String> zzc = zzc(zzmH);
            zzc.put("v", TrackJson.MEDIA_TYPE_TRACK);
            zzc.put("_v", com.google.android.gms.analytics.internal.zze.zzadz);
            zzc.put("tid", this.zzabd);
            if (this.zzaaY.zznE().isDryRunEnabled()) {
                zzc("Dry run is enabled. GoogleAnalytics would have sent", zzR(zzc));
                return;
            }
            HashMap hashMap = new HashMap();
            zzao.zzc(hashMap, "uid", hitParams.getUserId());
            AppInfo appInfo = (AppInfo) zzeVar.zza(AppInfo.class);
            if (appInfo != null) {
                zzao.zzc(hashMap, "an", appInfo.getAppName());
                zzao.zzc(hashMap, "aid", appInfo.getAppId());
                zzao.zzc(hashMap, "av", appInfo.getAppVersion());
                zzao.zzc(hashMap, "aiid", appInfo.getAppInstallerId());
            }
            zzc.put("_s", String.valueOf(zzmF().zza(new com.google.android.gms.analytics.internal.zzh(0L, hitParams.getClientId(), this.zzabd, !TextUtils.isEmpty(hitParams.getAndroidAdId()), 0L, hashMap))));
            zzmF().zza(new zzab(zznr(), zzc, zzeVar.zzmK(), true));
        }
    }

    @Override // com.google.android.gms.analytics.zzi
    public Uri zzmx() {
        return this.zzabe;
    }
}
