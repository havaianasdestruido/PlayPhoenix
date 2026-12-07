package com.google.android.gms.analytics.internal;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.analytics.CampaignTrackingReceiver;
import com.google.android.gms.analytics.CampaignTrackingService;
import com.google.android.gms.analytics.data.AppInfo;
import com.google.android.gms.analytics.data.CampaignInfo;
import com.google.android.gms.analytics.data.CustomParams;
import com.google.android.gms.analytics.data.HitParams;
import com.google.android.gms.internal.zzaca;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class zzl extends zzd {
    private boolean mStarted;
    private final zzj zzaej;
    private final zzah zzaek;
    private final zzag zzael;
    private final zzi zzaem;
    private long zzaen;
    private final zzu zzaeo;
    private final zzu zzaep;
    private final zzal zzaeq;
    private long zzaer;
    private boolean zzaes;

    /* JADX INFO: Access modifiers changed from: protected */
    public zzl(zzf zzfVar, zzg zzgVar) {
        super(zzfVar);
        com.google.android.gms.common.internal.zzac.zzC(zzgVar);
        this.zzaen = Long.MIN_VALUE;
        this.zzael = zzgVar.zzk(zzfVar);
        this.zzaej = zzgVar.zzm(zzfVar);
        this.zzaek = zzgVar.zzn(zzfVar);
        this.zzaem = zzgVar.zzo(zzfVar);
        this.zzaeq = new zzal(zznq());
        this.zzaeo = new zzu(zzfVar) { // from class: com.google.android.gms.analytics.internal.zzl.1
            @Override // com.google.android.gms.analytics.internal.zzu
            public void run() {
                zzl.this.zzoa();
            }
        };
        this.zzaep = new zzu(zzfVar) { // from class: com.google.android.gms.analytics.internal.zzl.2
            @Override // com.google.android.gms.analytics.internal.zzu
            public void run() {
                zzl.this.zzob();
            }
        };
    }

    private void zza(zzh zzhVar, CampaignInfo campaignInfo) {
        com.google.android.gms.common.internal.zzac.zzC(zzhVar);
        com.google.android.gms.common.internal.zzac.zzC(campaignInfo);
        com.google.android.gms.analytics.zza zzaVar = new com.google.android.gms.analytics.zza(zznp());
        zzaVar.zzbk(zzhVar.zznJ());
        zzaVar.enableAdvertisingIdCollection(zzhVar.zznK());
        com.google.android.gms.analytics.zze zzmu = zzaVar.zzmu();
        HitParams hitParams = (HitParams) zzmu.zzb(HitParams.class);
        hitParams.setHitType("data");
        hitParams.setNonInteraction(true);
        zzmu.zza(campaignInfo);
        CustomParams customParams = (CustomParams) zzmu.zzb(CustomParams.class);
        AppInfo appInfo = (AppInfo) zzmu.zzb(AppInfo.class);
        for (Map.Entry<String, String> entry : zzhVar.zzfN().entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if ("an".equals(key)) {
                appInfo.setAppName(value);
            } else if ("av".equals(key)) {
                appInfo.setAppVersion(value);
            } else if ("aid".equals(key)) {
                appInfo.setAppId(value);
            } else if ("aiid".equals(key)) {
                appInfo.setAppInstallerId(value);
            } else if ("uid".equals(key)) {
                hitParams.setUserId(value);
            } else {
                customParams.set(key, value);
            }
        }
        zzb("Sending installation campaign to", zzhVar.zznJ(), campaignInfo);
        zzmu.zzv(zznv().zzpC());
        zzmu.zzmL();
    }

    private boolean zzby(String str) {
        return zzaca.zzbp(getContext()).checkCallingOrSelfPermission(str) == 0;
    }

    private void zznY() {
        String str;
        zzmW();
        Context context = zznp().getContext();
        if (!zzaj.zzao(context)) {
            zzbu("AnalyticsReceiver is not registered or is disabled. Register the receiver for reliable dispatching on non-Google Play devices. See http://goo.gl/8Rd3yj for instructions.");
        } else if (!zzak.zzap(context)) {
            zzbv("AnalyticsService is not registered or is disabled. Analytics service at risk of not starting. See http://goo.gl/8Rd3yj for instructions.");
        }
        if (!CampaignTrackingReceiver.zzao(context)) {
            str = "CampaignTrackingReceiver is not registered, not exported or is disabled. Installation campaign tracking is not possible. See http://goo.gl/8Rd3yj for instructions.";
        } else if (CampaignTrackingService.zzap(context)) {
            return;
        } else {
            str = "CampaignTrackingService is not registered or is disabled. Installation campaign tracking is not possible. See http://goo.gl/8Rd3yj for instructions.";
        }
        zzbu(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzoa() {
        zzb(new zzx() { // from class: com.google.android.gms.analytics.internal.zzl.4
            @Override // com.google.android.gms.analytics.internal.zzx
            public void zzf(Throwable th) {
                zzl.this.zzog();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzob() {
        try {
            this.zzaej.zznS();
            zzog();
        } catch (SQLiteException e) {
            zzd("Failed to delete stale hits", e);
        }
        this.zzaep.zzC(86400000L);
    }

    private boolean zzoh() {
        return !this.zzaes && zzon() > 0;
    }

    private void zzoi() {
        zzw zznu = zznu();
        if (zznu.zzpc() && !zznu.zzcJ()) {
            long zznT = zznT();
            if (zznT == 0 || Math.abs(zznq().currentTimeMillis() - zznT) > zzns().zzoE()) {
                return;
            }
            zza("Dispatch alarm scheduled (ms)", Long.valueOf(zzns().zzoD()));
            zznu.schedule();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0026, code lost:
        if (r2 > 0) goto L5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void zzoj() {
        /*
            r8 = this;
            r8.zzoi()
            long r0 = r8.zzon()
            com.google.android.gms.analytics.internal.zzai r2 = r8.zznv()
            long r2 = r2.zzpE()
            r4 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 == 0) goto L29
            com.google.android.gms.common.util.Clock r6 = r8.zznq()
            long r6 = r6.currentTimeMillis()
            long r6 = r6 - r2
            long r2 = java.lang.Math.abs(r6)
            long r2 = r0 - r2
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 <= 0) goto L29
            goto L35
        L29:
            com.google.android.gms.analytics.internal.zzs r2 = r8.zzns()
            long r2 = r2.zzoB()
            long r2 = java.lang.Math.min(r2, r0)
        L35:
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            java.lang.String r1 = "Dispatch scheduled (ms)"
            r8.zza(r1, r0)
            com.google.android.gms.analytics.internal.zzu r0 = r8.zzaeo
            boolean r0 = r0.zzcJ()
            if (r0 == 0) goto L59
            r0 = 1
            com.google.android.gms.analytics.internal.zzu r4 = r8.zzaeo
            long r4 = r4.zzoZ()
            long r2 = r2 + r4
            long r0 = java.lang.Math.max(r0, r2)
            com.google.android.gms.analytics.internal.zzu r2 = r8.zzaeo
            r2.zzD(r0)
            goto L5e
        L59:
            com.google.android.gms.analytics.internal.zzu r0 = r8.zzaeo
            r0.zzC(r2)
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.analytics.internal.zzl.zzoj():void");
    }

    private void zzok() {
        zzol();
        zzom();
    }

    private void zzol() {
        if (this.zzaeo.zzcJ()) {
            zzbr("All hits dispatched or no network/service. Going to power save mode");
        }
        this.zzaeo.cancel();
    }

    private void zzom() {
        zzw zznu = zznu();
        if (zznu.zzcJ()) {
            zznu.cancel();
        }
    }

    @Override // com.google.android.gms.analytics.internal.zzd
    protected void onInitialize() {
        this.zzaej.initialize();
        this.zzaek.initialize();
        this.zzaem.initialize();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onServiceConnected() {
        zzmW();
        zzod();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void start() {
        zznA();
        com.google.android.gms.common.internal.zzac.zza(!this.mStarted, "Analytics backend already started");
        this.mStarted = true;
        zznt().zzg(new Runnable() { // from class: com.google.android.gms.analytics.internal.zzl.3
            @Override // java.lang.Runnable
            public void run() {
                zzl.this.zznZ();
            }
        });
    }

    public void zzR(boolean z) {
        zzog();
    }

    public long zza(zzh zzhVar, boolean z) {
        com.google.android.gms.common.internal.zzac.zzC(zzhVar);
        zznA();
        zzmW();
        try {
            try {
                this.zzaej.beginTransaction();
                this.zzaej.zza(zzhVar.zznI(), zzhVar.getClientId());
                long zza = this.zzaej.zza(zzhVar.zznI(), zzhVar.getClientId(), zzhVar.zznJ());
                if (z) {
                    zzhVar.zzw(1 + zza);
                } else {
                    zzhVar.zzw(zza);
                }
                this.zzaej.zzb(zzhVar);
                this.zzaej.setTransactionSuccessful();
                try {
                    this.zzaej.endTransaction();
                } catch (SQLiteException e) {
                    zze("Failed to end transaction", e);
                }
                return zza;
            } catch (SQLiteException e2) {
                zze("Failed to update Analytics property", e2);
                try {
                    this.zzaej.endTransaction();
                    return -1L;
                } catch (SQLiteException e3) {
                    zze("Failed to end transaction", e3);
                    return -1L;
                }
            }
        } catch (Throwable th) {
            try {
                this.zzaej.endTransaction();
            } catch (SQLiteException e4) {
                zze("Failed to end transaction", e4);
            }
            throw th;
        }
    }

    public void zza(zzab zzabVar) {
        com.google.android.gms.common.internal.zzac.zzC(zzabVar);
        com.google.android.gms.analytics.zzh.zzmW();
        zznA();
        if (this.zzaes) {
            zzbs("Hit delivery not possible. Missing network permissions. See http://goo.gl/8Rd3yj for instructions");
        } else {
            zza("Delivering hit", zzabVar);
        }
        zzab zzf = zzf(zzabVar);
        zzoc();
        if (this.zzaem.zzb(zzf)) {
            zzbs("Hit sent to the device AnalyticsService for delivery");
            return;
        }
        try {
            this.zzaej.zzc(zzf);
            zzog();
        } catch (SQLiteException e) {
            zze("Delivery failed to save hit to a database", e);
            zznr().zza(zzf, "deliver: failed to insert hit to database");
        }
    }

    public void zza(zzx zzxVar, long j) {
        com.google.android.gms.analytics.zzh.zzmW();
        zznA();
        long zzpE = zznv().zzpE();
        zzb("Dispatching local hits. Elapsed time since last dispatch (ms)", Long.valueOf(zzpE != 0 ? Math.abs(zznq().currentTimeMillis() - zzpE) : -1L));
        zzoc();
        try {
            zzoe();
            zznv().zzpF();
            zzog();
            if (zzxVar != null) {
                zzxVar.zzf(null);
            }
            if (this.zzaer != j) {
                this.zzael.zzpy();
            }
        } catch (Throwable th) {
            zze("Local dispatch failed", th);
            zznv().zzpF();
            zzog();
            if (zzxVar != null) {
                zzxVar.zzf(th);
            }
        }
    }

    public void zzb(zzx zzxVar) {
        zza(zzxVar, this.zzaer);
    }

    public void zzbz(String str) {
        com.google.android.gms.common.internal.zzac.zzdc(str);
        zzmW();
        CampaignInfo zza = zzao.zza(zznr(), str);
        if (zza == null) {
            zzd("Parsing failed. Ignoring invalid campaign data", str);
            return;
        }
        String zzpG = zznv().zzpG();
        if (str.equals(zzpG)) {
            zzbu("Ignoring duplicate install campaign");
        } else if (!TextUtils.isEmpty(zzpG)) {
            zzd("Ignoring multiple install campaigns. original, new", zzpG, str);
        } else {
            zznv().zzbD(str);
            if (zznv().zzpD().zzE(zzns().zzoX())) {
                zzd("Campaign received too late, ignoring", zza);
                return;
            }
            zzb("Received installation campaign", zza);
            for (zzh zzhVar : this.zzaej.zzA(0L)) {
                zza(zzhVar, zza);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void zzc(zzh zzhVar) {
        zzmW();
        zzb("Sending first hit to property", zzhVar.zznJ());
        if (zznv().zzpD().zzE(zzns().zzoX())) {
            return;
        }
        String zzpG = zznv().zzpG();
        if (TextUtils.isEmpty(zzpG)) {
            return;
        }
        CampaignInfo zza = zzao.zza(zznr(), zzpG);
        zzb("Found relevant installation campaign", zza);
        zza(zzhVar, zza);
    }

    zzab zzf(zzab zzabVar) {
        Pair<String, Long> zzpK;
        if (TextUtils.isEmpty(zzabVar.zzpt()) && (zzpK = zznv().zzpH().zzpK()) != null) {
            String str = (String) zzpK.first;
            String valueOf = String.valueOf((Long) zzpK.second);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 1 + String.valueOf(str).length());
            sb.append(valueOf);
            sb.append(":");
            sb.append(str);
            String sb2 = sb.toString();
            HashMap hashMap = new HashMap(zzabVar.zzfN());
            hashMap.put("_m", sb2);
            return zzab.zza(this, zzabVar, hashMap);
        }
        return zzabVar;
    }

    public long zznT() {
        com.google.android.gms.analytics.zzh.zzmW();
        zznA();
        try {
            return this.zzaej.zznT();
        } catch (SQLiteException e) {
            zze("Failed to get min/max hit times from local store", e);
            return 0L;
        }
    }

    protected void zznZ() {
        zznA();
        zznY();
        zznv().zzpC();
        if (!zzby("android.permission.ACCESS_NETWORK_STATE")) {
            zzbv("Missing required android.permission.ACCESS_NETWORK_STATE. Google Analytics disabled. See http://goo.gl/8Rd3yj for instructions");
            zzoo();
        }
        if (!zzby("android.permission.INTERNET")) {
            zzbv("Missing required android.permission.INTERNET. Google Analytics disabled. See http://goo.gl/8Rd3yj for instructions");
            zzoo();
        }
        if (zzak.zzap(getContext())) {
            zzbr("AnalyticsService registered in the app manifest and enabled");
        } else {
            zzbu("AnalyticsService not registered in the app manifest. Hits might not be delivered reliably. See http://goo.gl/8Rd3yj for instructions.");
        }
        if (!this.zzaes && !this.zzaej.isEmpty()) {
            zzoc();
        }
        zzog();
    }

    public void zznm() {
        com.google.android.gms.analytics.zzh.zzmW();
        zznA();
        zzbr("Service disconnected");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void zzno() {
        zzmW();
        this.zzaer = zznq().currentTimeMillis();
    }

    protected void zzoc() {
        if (this.zzaes || !zzns().zzow() || this.zzaem.isConnected()) {
            return;
        }
        if (this.zzaeq.zzE(zzns().zzoR())) {
            this.zzaeq.start();
            zzbr("Connecting to service");
            if (this.zzaem.connect()) {
                zzbr("Connected to service");
                this.zzaeq.clear();
                onServiceConnected();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004a A[LOOP:1: B:17:0x004a->B:24:0x0066, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0046 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void zzod() {
        /*
            r5 = this;
            com.google.android.gms.analytics.zzh.zzmW()
            r5.zznA()
            com.google.android.gms.analytics.internal.zzs r0 = r5.zzns()
            boolean r0 = r0.zzow()
            if (r0 != 0) goto L15
            java.lang.String r0 = "Service client disabled. Can't dispatch local hits to device AnalyticsService"
            r5.zzbu(r0)
        L15:
            com.google.android.gms.analytics.internal.zzi r0 = r5.zzaem
            boolean r0 = r0.isConnected()
            if (r0 != 0) goto L23
            java.lang.String r0 = "Service not connected"
            r5.zzbr(r0)
            return
        L23:
            com.google.android.gms.analytics.internal.zzj r0 = r5.zzaej
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L2c
            return
        L2c:
            java.lang.String r0 = "Dispatching local hits to device AnalyticsService"
            r5.zzbr(r0)
        L31:
            com.google.android.gms.analytics.internal.zzj r0 = r5.zzaej     // Catch: android.database.sqlite.SQLiteException -> L7a
            com.google.android.gms.analytics.internal.zzs r1 = r5.zzns()     // Catch: android.database.sqlite.SQLiteException -> L7a
            int r1 = r1.zzoF()     // Catch: android.database.sqlite.SQLiteException -> L7a
            long r1 = (long) r1     // Catch: android.database.sqlite.SQLiteException -> L7a
            java.util.List r0 = r0.zzy(r1)     // Catch: android.database.sqlite.SQLiteException -> L7a
            boolean r1 = r0.isEmpty()     // Catch: android.database.sqlite.SQLiteException -> L7a
            if (r1 == 0) goto L4a
            r5.zzog()     // Catch: android.database.sqlite.SQLiteException -> L7a
            return
        L4a:
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L31
            r1 = 0
            java.lang.Object r1 = r0.get(r1)
            com.google.android.gms.analytics.internal.zzab r1 = (com.google.android.gms.analytics.internal.zzab) r1
            com.google.android.gms.analytics.internal.zzi r2 = r5.zzaem
            boolean r2 = r2.zzb(r1)
            if (r2 != 0) goto L63
            r5.zzog()
            return
        L63:
            r0.remove(r1)
            com.google.android.gms.analytics.internal.zzj r2 = r5.zzaej     // Catch: android.database.sqlite.SQLiteException -> L70
            long r3 = r1.zzpo()     // Catch: android.database.sqlite.SQLiteException -> L70
            r2.zzz(r3)     // Catch: android.database.sqlite.SQLiteException -> L70
            goto L4a
        L70:
            r0 = move-exception
            java.lang.String r1 = "Failed to remove hit that was send for delivery"
            r5.zze(r1, r0)
            r5.zzok()
            return
        L7a:
            r0 = move-exception
            java.lang.String r1 = "Failed to read hits from store"
            r5.zze(r1, r0)
            r5.zzok()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.analytics.internal.zzl.zzod():void");
    }

    protected boolean zzoe()  throws Throwable {
        Throwable th = null;
        com.google.android.gms.analytics.zzh.zzmW();
        zznA();
        zzbr("Dispatching a batch of local hits");
        boolean z = !this.zzaem.isConnected();
        boolean z2 = !this.zzaek.isNetworkConnected();
        if (z && z2) {
            zzbr("No network or service available. Will retry later");
            return false;
        }
        long max = Math.max(zzns().zzoF(), zzns().zzoG());
        ArrayList arrayList = new ArrayList();
        long j = 0;
        while (true) {
            try {
                this.zzaej.beginTransaction();
                arrayList.clear();
                try {
                    List<zzab> zzy = this.zzaej.zzy(max);
                    if (zzy.isEmpty()) {
                        zzbr("Store is empty, nothing to dispatch");
                        zzok();
                        try {
                            this.zzaej.setTransactionSuccessful();
                            this.zzaej.endTransaction();
                            return false;
                        } catch (SQLiteException e) {
                            zze("Failed to commit local dispatch transaction", e);
                            zzok();
                            return false;
                        }
                    }
                    zza("Hits loaded from store. count", Integer.valueOf(zzy.size()));
                    Iterator<zzab> it = zzy.iterator();
                    while (it.hasNext()) {
                        if (it.next().zzpo() == j) {
                            zzd("Database contains successfully uploaded hit", Long.valueOf(j), Integer.valueOf(zzy.size()));
                            zzok();
                            try {
                                this.zzaej.setTransactionSuccessful();
                                this.zzaej.endTransaction();
                                return false;
                            } catch (SQLiteException e2) {
                                zze("Failed to commit local dispatch transaction", e2);
                                zzok();
                                return false;
                            }
                        }
                    }
                    if (this.zzaem.isConnected()) {
                        zzbr("Service connected, sending hits to the service");
                        while (!zzy.isEmpty()) {
                            zzab zzabVar = zzy.get(0);
                            if (!this.zzaem.zzb(zzabVar)) {
                                break;
                            }
                            j = Math.max(j, zzabVar.zzpo());
                            zzy.remove(zzabVar);
                            zzb("Hit sent do device AnalyticsService for delivery", zzabVar);
                            try {
                                this.zzaej.zzz(zzabVar.zzpo());
                                arrayList.add(Long.valueOf(zzabVar.zzpo()));
                            } catch (SQLiteException e3) {
                                zze("Failed to remove hit that was send for delivery", e3);
                                zzok();
                                try {
                                    this.zzaej.setTransactionSuccessful();
                                    this.zzaej.endTransaction();
                                    return false;
                                } catch (SQLiteException e4) {
                                    zze("Failed to commit local dispatch transaction", e4);
                                    zzok();
                                    return false;
                                }
                            }
                        }
                    }
                    if (this.zzaek.isNetworkConnected()) {
                        List<Long> zzt = this.zzaek.zzt(zzy);
                        for (Long l : zzt) {
                            j = Math.max(j, l.longValue());
                        }
                        try {
                            this.zzaej.zzr(zzt);
                            arrayList.addAll(zzt);
                        } catch (SQLiteException e5) {
                            zze("Failed to remove successfully uploaded hits", e5);
                            zzok();
                            try {
                                this.zzaej.setTransactionSuccessful();
                                this.zzaej.endTransaction();
                                return false;
                            } catch (SQLiteException e6) {
                                zze("Failed to commit local dispatch transaction", e6);
                                zzok();
                                return false;
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        try {
                            this.zzaej.setTransactionSuccessful();
                            this.zzaej.endTransaction();
                            return false;
                        } catch (SQLiteException e7) {
                            zze("Failed to commit local dispatch transaction", e7);
                            zzok();
                            return false;
                        }
                    }
                    try {
                        this.zzaej.setTransactionSuccessful();
                        this.zzaej.endTransaction();
                    } catch (SQLiteException e8) {
                        zze("Failed to commit local dispatch transaction", e8);
                        zzok();
                        return false;
                    }
                } catch (SQLiteException e9) {
                    zzd("Failed to read hits from persisted store", e9);
                    zzok();
                    try {
                        this.zzaej.setTransactionSuccessful();
                        this.zzaej.endTransaction();
                        return false;
                    } catch (SQLiteException e10) {
                        zze("Failed to commit local dispatch transaction", e10);
                        zzok();
                        return false;
                    }
                }
            } catch (Throwable th_caught) {
                this.zzaej.setTransactionSuccessful();
                this.zzaej.endTransaction();
                throw th_caught;
            }
            try {
                this.zzaej.setTransactionSuccessful();
                this.zzaej.endTransaction();
                throw th;
            } catch (SQLiteException e11) {
                zze("Failed to commit local dispatch transaction", e11);
                zzok();
                return false;
            }
        }
    }

    public void zzog() {
        boolean z;
        zznp().zzmW();
        zznA();
        if (!zzoh() || this.zzaej.isEmpty()) {
            this.zzael.unregister();
            zzok();
            return;
        }
        if (G.disableBroadcastReceiver.get().booleanValue()) {
            z = true;
        } else {
            this.zzael.zzpw();
            z = this.zzael.isConnected();
        }
        if (z) {
            zzoj();
            return;
        }
        zzok();
        zzoi();
    }

    public long zzon() {
        long j = this.zzaen;
        if (j != Long.MIN_VALUE) {
            return j;
        }
        return zzmG().zzpj() ? zzmG().zzpY() * 1000 : zzns().zzoC();
    }

    public void zzoo() {
        zznA();
        zzmW();
        this.zzaes = true;
        this.zzaem.disconnect();
        zzog();
    }
}
