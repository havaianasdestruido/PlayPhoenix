package com.google.android.gms.auth.api.signin.internal;

/* loaded from: classes.dex */
public class zzh {
    static int zzamU = 31;
    private int zzamV = 1;

    public zzh zzV(boolean z) {
        this.zzamV = (zzamU * this.zzamV) + (z ? 1 : 0);
        return this;
    }

    public int zzqS() {
        return this.zzamV;
    }

    public zzh zzt(Object obj) {
        this.zzamV = (zzamU * this.zzamV) + (obj == null ? 0 : obj.hashCode());
        return this;
    }
}
