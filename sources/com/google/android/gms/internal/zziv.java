package com.google.android.gms.internal;

import com.google.android.gms.ads.internal.config.Flags;
import java.util.Arrays;

@zzlz
/* loaded from: classes.dex */
class zziv {
    private final Object[] mParams;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zziv(zzef zzefVar, String str, int i) {
        this.mParams = com.google.android.gms.ads.internal.zzd.zza(Flags.zzDr.get(), zzefVar, str, i, null);
    }

    public boolean equals(Object obj) {
        if (obj instanceof zziv) {
            return Arrays.equals(this.mParams, ((zziv) obj).mParams);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.mParams);
    }

    public String toString() {
        String valueOf = String.valueOf(Arrays.toString(this.mParams));
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 24);
        sb.append("[InterstitialAdPoolKey ");
        sb.append(valueOf);
        sb.append("]");
        return sb.toString();
    }
}
