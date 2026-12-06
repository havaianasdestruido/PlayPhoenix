package com.google.android.gms.awareness.fence;

import android.app.PendingIntent;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.internal.zzada;
import com.google.android.gms.internal.zzadk;
import com.google.android.gms.internal.zzadz;
import java.util.ArrayList;

/* loaded from: classes.dex */
public interface FenceUpdateRequest {

    /* loaded from: classes.dex */
    public static class Builder {
        private final ArrayList<zzadz> zzapV = new ArrayList<>();

        public Builder addFence(String str, long j, AwarenessFence awarenessFence, PendingIntent pendingIntent) {
            zzac.zzdc(str);
            zzac.zzC(awarenessFence);
            zzac.zzC(pendingIntent);
            this.zzapV.add(zzadz.zza(str, j, (zzada) awarenessFence, pendingIntent));
            return this;
        }

        public Builder addFence(String str, AwarenessFence awarenessFence, PendingIntent pendingIntent) {
            return addFence(str, 0L, awarenessFence, pendingIntent);
        }

        public FenceUpdateRequest build() {
            return new zzadk(this.zzapV);
        }

        public Builder removeFence(String str) {
            zzac.zzdc(str);
            this.zzapV.add(zzadz.zzdp(str));
            return this;
        }
    }
}
