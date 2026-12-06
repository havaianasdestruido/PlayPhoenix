package com.google.android.gms.analytics.internal;

import com.google.android.gms.analytics.internal.zzr;

/* loaded from: classes.dex */
public class zzz extends zzr<zzaa> {

    /* loaded from: classes.dex */
    private static class zza implements zzr.zza<zzaa> {
        private final zzf zzadx;
        private final zzaa zzaeV = new zzaa();

        public zza(zzf zzfVar) {
            this.zzadx = zzfVar;
        }

        @Override // com.google.android.gms.analytics.internal.zzr.zza
        public void zzd(String str, int i) {
            if ("ga_dispatchPeriod".equals(str)) {
                this.zzaeV.zzaeX = i;
            } else {
                this.zzadx.zznr().zzd("Int xml configuration name not recognized", str);
            }
        }

        @Override // com.google.android.gms.analytics.internal.zzr.zza
        public void zze(String str, boolean z) {
            if (!"ga_dryRun".equals(str)) {
                this.zzadx.zznr().zzd("Bool xml configuration name not recognized", str);
                return;
            }
            this.zzaeV.zzaeY = z ? 1 : 0;
        }

        @Override // com.google.android.gms.analytics.internal.zzr.zza
        public void zzp(String str, String str2) {
        }

        @Override // com.google.android.gms.analytics.internal.zzr.zza
        /* renamed from: zzpe */
        public zzaa zzou() {
            return this.zzaeV;
        }

        @Override // com.google.android.gms.analytics.internal.zzr.zza
        public void zzq(String str, String str2) {
            if ("ga_appName".equals(str)) {
                this.zzaeV.zzacB = str2;
            } else if ("ga_appVersion".equals(str)) {
                this.zzaeV.zzacC = str2;
            } else if ("ga_logLevel".equals(str)) {
                this.zzaeV.zzaeW = str2;
            } else {
                this.zzadx.zznr().zzd("String xml configuration name not recognized", str);
            }
        }
    }

    public zzz(zzf zzfVar) {
        super(zzfVar, new zza(zzfVar));
    }
}
