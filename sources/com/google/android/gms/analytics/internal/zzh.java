package com.google.android.gms.analytics.internal;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class zzh {
    private final Map<String, String> zzFE;
    private final String zzacQ;
    private final long zzadQ;
    private final String zzadR;
    private final boolean zzadS;
    private long zzadT;

    public zzh(long j, String str, String str2, boolean z, long j2, Map<String, String> map) {
        com.google.android.gms.common.internal.zzac.zzdc(str);
        com.google.android.gms.common.internal.zzac.zzdc(str2);
        this.zzadQ = j;
        this.zzacQ = str;
        this.zzadR = str2;
        this.zzadS = z;
        this.zzadT = j2;
        this.zzFE = map != null ? new HashMap<>(map) : Collections.emptyMap();
    }

    public String getClientId() {
        return this.zzacQ;
    }

    public Map<String, String> zzfN() {
        return this.zzFE;
    }

    public long zznI() {
        return this.zzadQ;
    }

    public String zznJ() {
        return this.zzadR;
    }

    public boolean zznK() {
        return this.zzadS;
    }

    public long zznL() {
        return this.zzadT;
    }

    public void zzw(long j) {
        this.zzadT = j;
    }
}
