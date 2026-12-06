package com.google.android.gms.analytics.internal;

import com.google.android.gms.analytics.data.AppInfo;

/* loaded from: classes.dex */
public class zzk extends zzd {
    private final AppInfo zzabW;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzk(zzf zzfVar) {
        super(zzfVar);
        this.zzabW = new AppInfo();
    }

    @Override // com.google.android.gms.analytics.internal.zzd
    protected void onInitialize() {
        zznt().zzmU().zzb(this.zzabW);
        zzmC();
    }

    public void zzmC() {
        zzap zzmG = zzmG();
        String appName = zzmG.getAppName();
        if (appName != null) {
            this.zzabW.setAppName(appName);
        }
        String appVersion = zzmG.getAppVersion();
        if (appVersion != null) {
            this.zzabW.setAppVersion(appVersion);
        }
    }

    public AppInfo zznX() {
        zznA();
        return this.zzabW;
    }
}
