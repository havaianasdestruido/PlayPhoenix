package com.google.android.gms.analytics.internal;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Pair;
import java.util.UUID;

/* loaded from: classes.dex */
public class zzai extends zzd {
    private SharedPreferences zzafw;
    private long zzafx;
    private long zzafy;
    private final zza zzafz;

    /* loaded from: classes.dex */
    public final class zza {
        private final String mName;
        private final long zzafA;

        private zza(String str, long j) {
            com.google.android.gms.common.internal.zzac.zzdc(str);
            com.google.android.gms.common.internal.zzac.zzaw(j > 0);
            this.mName = str;
            this.zzafA = j;
        }

        private long getStartTimeMillis() {
            return zzai.this.zzafw.getLong(zzpL(), 0L);
        }

        private void zzpI() {
            long currentTimeMillis = zzai.this.zznq().currentTimeMillis();
            SharedPreferences.Editor edit = zzai.this.zzafw.edit();
            edit.remove(zzpM());
            edit.remove(zzpN());
            edit.putLong(zzpL(), currentTimeMillis);
            edit.commit();
        }

        private long zzpJ() {
            long startTimeMillis = getStartTimeMillis();
            if (startTimeMillis == 0) {
                return 0L;
            }
            return Math.abs(startTimeMillis - zzai.this.zznq().currentTimeMillis());
        }

        private String zzpL() {
            return String.valueOf(this.mName).concat(":start");
        }

        private String zzpM() {
            return String.valueOf(this.mName).concat(":count");
        }

        public void zzbE(String str) {
            if (getStartTimeMillis() == 0) {
                zzpI();
            }
            if (str == null) {
                str = "";
            }
            synchronized (this) {
                long j = zzai.this.zzafw.getLong(zzpM(), 0L);
                if (j <= 0) {
                    SharedPreferences.Editor edit = zzai.this.zzafw.edit();
                    edit.putString(zzpN(), str);
                    edit.putLong(zzpM(), 1L);
                    edit.apply();
                    return;
                }
                long j2 = j + 1;
                boolean z = (UUID.randomUUID().getLeastSignificantBits() & Long.MAX_VALUE) < Long.MAX_VALUE / j2;
                SharedPreferences.Editor edit2 = zzai.this.zzafw.edit();
                if (z) {
                    edit2.putString(zzpN(), str);
                }
                edit2.putLong(zzpM(), j2);
                edit2.apply();
            }
        }

        public Pair<String, Long> zzpK() {
            long zzpJ = zzpJ();
            long j = this.zzafA;
            if (zzpJ < j) {
                return null;
            }
            if (zzpJ > j * 2) {
                zzpI();
                return null;
            }
            String string = zzai.this.zzafw.getString(zzpN(), null);
            long j2 = zzai.this.zzafw.getLong(zzpM(), 0L);
            zzpI();
            if (string == null || j2 <= 0) {
                return null;
            }
            return new Pair<>(string, Long.valueOf(j2));
        }

        protected String zzpN() {
            return String.valueOf(this.mName).concat(":value");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public zzai(zzf zzfVar) {
        super(zzfVar);
        this.zzafy = -1L;
        this.zzafz = new zza("monitoring", zzns().zzoY());
    }

    @Override // com.google.android.gms.analytics.internal.zzd
    protected void onInitialize() {
        this.zzafw = getContext().getSharedPreferences("com.google.android.gms.analytics.prefs", 0);
    }

    public void zzbD(String str) {
        zzmW();
        zznA();
        SharedPreferences.Editor edit = this.zzafw.edit();
        if (TextUtils.isEmpty(str)) {
            edit.remove("installation_campaign");
        } else {
            edit.putString("installation_campaign", str);
        }
        if (edit.commit()) {
            return;
        }
        zzbu("Failed to commit campaign data");
    }

    public long zzpC() {
        zzmW();
        zznA();
        if (this.zzafx == 0) {
            long j = this.zzafw.getLong("first_run", 0L);
            if (j != 0) {
                this.zzafx = j;
            } else {
                long currentTimeMillis = zznq().currentTimeMillis();
                SharedPreferences.Editor edit = this.zzafw.edit();
                edit.putLong("first_run", currentTimeMillis);
                if (!edit.commit()) {
                    zzbu("Failed to commit first run time");
                }
                this.zzafx = currentTimeMillis;
            }
        }
        return this.zzafx;
    }

    public zzal zzpD() {
        return new zzal(zznq(), zzpC());
    }

    public long zzpE() {
        zzmW();
        zznA();
        if (this.zzafy == -1) {
            this.zzafy = this.zzafw.getLong("last_dispatch", 0L);
        }
        return this.zzafy;
    }

    public void zzpF() {
        zzmW();
        zznA();
        long currentTimeMillis = zznq().currentTimeMillis();
        SharedPreferences.Editor edit = this.zzafw.edit();
        edit.putLong("last_dispatch", currentTimeMillis);
        edit.apply();
        this.zzafy = currentTimeMillis;
    }

    public String zzpG() {
        zzmW();
        zznA();
        String string = this.zzafw.getString("installation_campaign", null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return string;
    }

    public zza zzpH() {
        return this.zzafz;
    }
}
