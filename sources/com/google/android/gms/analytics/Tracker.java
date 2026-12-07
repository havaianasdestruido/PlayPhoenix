package com.google.android.gms.analytics;

import android.text.TextUtils;
import com.google.android.gms.analytics.data.AppInfo;
import com.google.android.gms.analytics.internal.zzab;
import com.google.android.gms.analytics.internal.zzad;
import com.google.android.gms.analytics.internal.zzao;
import com.google.android.gms.common.internal.zzac;
import com.google.android.music.cloudclient.TrackJson;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/* loaded from: classes.dex */
public class Tracker extends com.google.android.gms.analytics.internal.zzd {
    private final Map<String, String> zzFE;
    private boolean zzaci;
    private final Map<String, String> zzacj;
    private final zzad zzack;
    private final zza zzacl;

    /* loaded from: classes.dex */
    private class zza extends com.google.android.gms.analytics.internal.zzd {
        private long zzacy;
        private boolean zzacz;

        protected zza(com.google.android.gms.analytics.internal.zzf zzfVar) {
            super(zzfVar);
            this.zzacy = -1L;
        }

        @Override // com.google.android.gms.analytics.internal.zzd
        protected void onInitialize() {
        }

        public synchronized boolean zzna() {
            boolean z;
            z = this.zzacz;
            this.zzacz = false;
            return z;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Tracker(com.google.android.gms.analytics.internal.zzf zzfVar, String str, zzad zzadVar) {
        super(zzfVar);
        this.zzFE = new HashMap();
        this.zzacj = new HashMap();
        if (str != null) {
            this.zzFE.put("&tid", str);
        }
        this.zzFE.put("useSecure", TrackJson.MEDIA_TYPE_TRACK);
        this.zzFE.put("&a", Integer.toString(new Random().nextInt(Integer.MAX_VALUE) + 1));
        if (zzadVar == null) {
            this.zzack = new zzad("tracking", zznq());
        } else {
            this.zzack = zzadVar;
        }
        this.zzacl = new zza(zzfVar);
    }

    private static boolean zza(Map.Entry<String, String> entry) {
        String key = entry.getKey();
        entry.getValue();
        return key.startsWith("&") && key.length() >= 2;
    }

    private static String zzb(Map.Entry<String, String> entry) {
        if (zza(entry)) {
            return entry.getKey().substring(1);
        }
        return null;
    }

    private static void zzb(Map<String, String> map, Map<String, String> map2) {
        zzac.zzC(map2);
        if (map == null) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String zzb = zzb(entry);
            if (zzb != null) {
                map2.put(zzb, entry.getValue());
            }
        }
    }

    private static void zzc(Map<String, String> map, Map<String, String> map2) {
        zzac.zzC(map2);
        if (map == null) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String zzb = zzb(entry);
            if (zzb != null && !map2.containsKey(zzb)) {
                map2.put(zzb, entry.getValue());
            }
        }
    }

    public void enableAdvertisingIdCollection(boolean z) {
        this.zzaci = z;
    }

    @Override // com.google.android.gms.analytics.internal.zzd
    protected void onInitialize() {
        this.zzacl.initialize();
        String appName = zzmG().getAppName();
        if (appName != null) {
            set("&an", appName);
        }
        String appVersion = zzmG().getAppVersion();
        if (appVersion != null) {
            set("&av", appVersion);
        }
    }

    public void send(Map<String, String> map) {
        final long currentTimeMillis = zznq().currentTimeMillis();
        if (zzmA().getAppOptOut()) {
            zzbs("AppOptOut is set to true. Not sending Google Analytics hit");
            return;
        }
        final boolean isDryRunEnabled = zzmA().isDryRunEnabled();
        final HashMap hashMap = new HashMap();
        zzb(this.zzFE, hashMap);
        zzb(map, hashMap);
        final boolean zzg = zzao.zzg(this.zzFE.get("useSecure"), true);
        zzc(this.zzacj, hashMap);
        this.zzacj.clear();
        final String str = (String) (hashMap.get("t"));
        if (TextUtils.isEmpty(str)) {
            zznr().zzg(hashMap, "Missing hit type parameter");
            return;
        }
        final String str2 = (String) (hashMap.get("tid"));
        if (TextUtils.isEmpty(str2)) {
            zznr().zzg(hashMap, "Missing tracking id parameter");
            return;
        }
        final boolean zzmZ = zzmZ();
        synchronized (this) {
            if ("screenview".equalsIgnoreCase(str) || "pageview".equalsIgnoreCase(str) || "appview".equalsIgnoreCase(str) || TextUtils.isEmpty(str)) {
                int parseInt = Integer.parseInt(this.zzFE.get("&a")) + 1;
                if (parseInt >= Integer.MAX_VALUE) {
                    parseInt = 1;
                }
                this.zzFE.put("&a", Integer.toString(parseInt));
            }
        }
        zznt().zzg(new Runnable() { // from class: com.google.android.gms.analytics.Tracker.1
            @Override // java.lang.Runnable
            public void run() {
                if (Tracker.this.zzacl.zzna()) {
                    hashMap.put("sc", "start");
                }
                zzao.zzd(hashMap, "cid", Tracker.this.zzmA().getClientId());
                String str3 = (String) hashMap.get("sf");
                if (str3 != null) {
                    double zza2 = zzao.zza(str3, 100.0d);
                    if (zzao.zza(zza2, (String) hashMap.get("cid"))) {
                        Tracker.this.zzb("Sampling enabled. Hit sampled out. sample rate", Double.valueOf(zza2));
                        return;
                    }
                }
                com.google.android.gms.analytics.internal.zza zznx = Tracker.this.zznx();
                if (zzmZ) {
                    zzao.zzb(hashMap, "ate", zznx.isAdTargetingEnabled());
                    zzao.zzc(hashMap, "adid", zznx.zznf());
                } else {
                    hashMap.remove("ate");
                    hashMap.remove("adid");
                }
                AppInfo zznX = Tracker.this.zzny().zznX();
                zzao.zzc(hashMap, "an", zznX.getAppName());
                zzao.zzc(hashMap, "av", zznX.getAppVersion());
                zzao.zzc(hashMap, "aid", zznX.getAppId());
                zzao.zzc(hashMap, "aiid", zznX.getAppInstallerId());
                hashMap.put("v", TrackJson.MEDIA_TYPE_TRACK);
                hashMap.put("_v", com.google.android.gms.analytics.internal.zze.zzadz);
                zzao.zzc(hashMap, "ul", Tracker.this.zznz().zzpa().getLanguage());
                zzao.zzc(hashMap, "sr", Tracker.this.zznz().zzpb());
                if (!(str.equals("transaction") || str.equals("item")) && !Tracker.this.zzack.zzpu()) {
                    Tracker.this.zznr().zzg(hashMap, "Too many hits sent too quickly, rate limiting invoked");
                    return;
                }
                long zzbH = zzao.zzbH((String) hashMap.get("ht"));
                if (zzbH == 0) {
                    zzbH = currentTimeMillis;
                }
                long j = zzbH;
                if (isDryRunEnabled) {
                    Tracker.this.zznr().zzc("Dry run enabled. Would have sent hit", new zzab(Tracker.this, hashMap, j, zzg));
                    return;
                }
                String str4 = (String) hashMap.get("cid");
                HashMap hashMap2 = new HashMap();
                zzao.zza(hashMap2, "uid", hashMap);
                zzao.zza(hashMap2, "an", hashMap);
                zzao.zza(hashMap2, "aid", hashMap);
                zzao.zza(hashMap2, "av", hashMap);
                zzao.zza(hashMap2, "aiid", hashMap);
                hashMap.put("_s", String.valueOf(Tracker.this.zzmF().zza(new com.google.android.gms.analytics.internal.zzh(0L, str4, str2, !TextUtils.isEmpty((CharSequence) hashMap.get("adid")), 0L, hashMap2))));
                Tracker.this.zzmF().zza(new zzab(Tracker.this, hashMap, j, zzg));
            }
        });
    }

    public void set(String str, String str2) {
        zzac.zzb(str, "Key should be non-null");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.zzFE.put(str, str2);
    }

    boolean zzmZ() {
        return this.zzaci;
    }
}
