package com.google.android.gms.analytics.internal;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;

/* loaded from: classes.dex */
public class zzap extends zzd {
    protected boolean zzabu;
    protected String zzacB;
    protected String zzacC;
    protected int zzaeL;
    protected int zzaeX;
    protected boolean zzafO;
    protected boolean zzafP;

    public zzap(zzf zzfVar) {
        super(zzfVar);
    }

    private static int zzbM(String str) {
        String lowerCase = str.toLowerCase();
        if ("verbose".equals(lowerCase)) {
            return 0;
        }
        if ("info".equals(lowerCase)) {
            return 1;
        }
        if ("warning".equals(lowerCase)) {
            return 2;
        }
        return "error".equals(lowerCase) ? 3 : -1;
    }

    public String getAppName() {
        zznA();
        return this.zzacB;
    }

    public String getAppVersion() {
        zznA();
        return this.zzacC;
    }

    @Override // com.google.android.gms.analytics.internal.zzd
    protected void onInitialize() {
        zzpZ();
    }

    void zza(zzaa zzaaVar) {
        int zzbM;
        zzbr("Loading global XML config values");
        if (zzaaVar.zzpf()) {
            String appName = zzaaVar.getAppName();
            this.zzacB = appName;
            zzb("XML config - app name", appName);
        }
        if (zzaaVar.zzpg()) {
            String appVersion = zzaaVar.getAppVersion();
            this.zzacC = appVersion;
            zzb("XML config - app version", appVersion);
        }
        if (zzaaVar.zzph() && (zzbM = zzbM(zzaaVar.zzpi())) >= 0) {
            this.zzaeL = zzbM;
            zza("XML config - log level", Integer.valueOf(zzbM));
        }
        if (zzaaVar.zzpj()) {
            int zzpk = zzaaVar.zzpk();
            this.zzaeX = zzpk;
            this.zzafO = true;
            zzb("XML config - dispatch period (sec)", Integer.valueOf(zzpk));
        }
        if (zzaaVar.zzpl()) {
            boolean zzpm = zzaaVar.zzpm();
            this.zzabu = zzpm;
            this.zzafP = true;
            zzb("XML config - dry run", Boolean.valueOf(zzpm));
        }
    }

    public int zzpY() {
        zznA();
        return this.zzaeX;
    }

    protected void zzpZ() {
        ApplicationInfo applicationInfo;
        int i;
        zzaa zzaB;
        Context context = getContext();
        try {
            applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 129);
        } catch (PackageManager.NameNotFoundException e) {
            zzd("PackageManager doesn't know about the app package", e);
            applicationInfo = null;
        }
        if (applicationInfo == null) {
            zzbu("Couldn't get ApplicationInfo to load global config");
            return;
        }
        Bundle bundle = applicationInfo.metaData;
        if (bundle == null || (i = bundle.getInt("com.google.android.gms.analytics.globalConfigResource")) <= 0 || (zzaB = new zzz(zznp()).zzaB(i)) == null) {
            return;
        }
        zza(zzaB);
    }

    public boolean zzph() {
        zznA();
        return false;
    }

    public boolean zzpj() {
        zznA();
        return this.zzafO;
    }

    public boolean zzpl() {
        zznA();
        return this.zzafP;
    }

    public boolean zzpm() {
        zznA();
        return this.zzabu;
    }
}
