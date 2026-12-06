package com.google.android.gms.contextmanager;

import com.google.android.gms.internal.zzaez;
import com.google.android.gms.internal.zzcf;
import java.util.ArrayList;

/* loaded from: classes.dex */
public interface TimeFilter {

    /* loaded from: classes.dex */
    public static class Builder {
        private final ArrayList<zzaez.zza> zzaWq = new ArrayList<>();
        private int[] zzaWr = null;

        public Builder addFromInterval(long j) {
            if (j < 0) {
                zzcf.zzc("TimeFilter.Builder", "startTimeMillis must be >= 0.  Clamping to 0.");
                j = 0;
            }
            this.zzaWq.add(new zzaez.zza(j, Long.MAX_VALUE));
            return this;
        }

        public TimeFilter build() {
            return new zzaez(this.zzaWq, this.zzaWr);
        }
    }
}
