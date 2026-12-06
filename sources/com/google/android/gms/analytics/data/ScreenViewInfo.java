package com.google.android.gms.analytics.data;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.analytics.zzf;
import com.google.android.gms.common.internal.zzac;
import java.util.HashMap;
import java.util.UUID;

/* loaded from: classes.dex */
public final class ScreenViewInfo extends zzf<ScreenViewInfo> {
    private String zzacX;
    private int zzacY;
    private int zzacZ;
    private String zzada;
    private String zzadb;
    private boolean zzadc;
    private boolean zzadd;
    private boolean zzade;

    public ScreenViewInfo() {
        this(false);
    }

    public ScreenViewInfo(boolean z) {
        this(z, zznd());
    }

    public ScreenViewInfo(boolean z, int i) {
        zzac.zzgb(i);
        this.zzacY = i;
        this.zzadd = z;
    }

    static int zznd() {
        UUID randomUUID = UUID.randomUUID();
        int leastSignificantBits = (int) (randomUUID.getLeastSignificantBits() & 2147483647L);
        if (leastSignificantBits != 0) {
            return leastSignificantBits;
        }
        int mostSignificantBits = (int) (randomUUID.getMostSignificantBits() & 2147483647L);
        if (mostSignificantBits != 0) {
            return mostSignificantBits;
        }
        Log.e("GAv4", "UUID.randomUUID() returned 0.");
        return Integer.MAX_VALUE;
    }

    private void zzne() {
        if (this.zzade) {
            throw new IllegalStateException("ScreenViewInfo is immutable");
        }
    }

    public String getReferrerUri() {
        return this.zzadb;
    }

    public int getScreenId() {
        return this.zzacY;
    }

    public String getScreenName() {
        return this.zzacX;
    }

    @Override // com.google.android.gms.analytics.zzf
    /* renamed from: mergeTo */
    public void zzb(ScreenViewInfo screenViewInfo) {
        if (!TextUtils.isEmpty(this.zzacX)) {
            screenViewInfo.setScreenName(this.zzacX);
        }
        int i = this.zzacY;
        if (i != 0) {
            screenViewInfo.setScreenId(i);
        }
        int i2 = this.zzacZ;
        if (i2 != 0) {
            screenViewInfo.setReferrerScreenId(i2);
        }
        if (!TextUtils.isEmpty(this.zzada)) {
            screenViewInfo.setReferrerScreenName(this.zzada);
        }
        if (!TextUtils.isEmpty(this.zzadb)) {
            screenViewInfo.setReferrerUri(this.zzadb);
        }
        boolean z = this.zzadc;
        if (z) {
            screenViewInfo.setInterstitial(z);
        }
        boolean z2 = this.zzadd;
        if (z2) {
            screenViewInfo.setAutomatic(z2);
        }
    }

    public void setAutomatic(boolean z) {
        zzne();
        this.zzadd = z;
    }

    public void setInterstitial(boolean z) {
        zzne();
        this.zzadc = z;
    }

    public void setReferrerScreenId(int i) {
        zzne();
        this.zzacZ = i;
    }

    public void setReferrerScreenName(String str) {
        zzne();
        this.zzada = str;
    }

    public void setReferrerUri(String str) {
        zzne();
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.zzadb = str;
    }

    public void setScreenId(int i) {
        zzne();
        this.zzacY = i;
    }

    public void setScreenName(String str) {
        zzne();
        this.zzacX = str;
    }

    public String toString() {
        HashMap hashMap = new HashMap();
        hashMap.put("screenName", this.zzacX);
        hashMap.put("interstitial", Boolean.valueOf(this.zzadc));
        hashMap.put("automatic", Boolean.valueOf(this.zzadd));
        hashMap.put("screenId", Integer.valueOf(this.zzacY));
        hashMap.put("referrerScreenId", Integer.valueOf(this.zzacZ));
        hashMap.put("referrerScreenName", this.zzada);
        hashMap.put("referrerUri", this.zzadb);
        return zzk(hashMap);
    }
}
