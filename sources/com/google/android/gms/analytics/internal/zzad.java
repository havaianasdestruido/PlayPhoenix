package com.google.android.gms.analytics.internal;

import com.google.android.gms.common.util.Clock;

/* loaded from: classes.dex */
public class zzad {
    private final String mAction;
    private final long zzaff;
    private final int zzafg;
    private double zzafh;
    private long zzafi;
    private final Object zzafj;
    private final Clock zzvi;

    public zzad(int i, long j, String str, Clock clock) {
        this.zzafj = new Object();
        this.zzafg = i;
        this.zzafh = i;
        this.zzaff = j;
        this.mAction = str;
        this.zzvi = clock;
    }

    public zzad(String str, Clock clock) {
        this(60, 2000L, str, clock);
    }

    public boolean zzpu() {
        synchronized (this.zzafj) {
            long currentTimeMillis = this.zzvi.currentTimeMillis();
            if (this.zzafh < this.zzafg) {
                double d = currentTimeMillis - this.zzafi;
                double d2 = this.zzaff;
                Double.isNaN(d);
                Double.isNaN(d2);
                double d3 = d / d2;
                if (d3 > 0.0d) {
                    this.zzafh = Math.min(this.zzafg, this.zzafh + d3);
                }
            }
            this.zzafi = currentTimeMillis;
            if (this.zzafh >= 1.0d) {
                this.zzafh -= 1.0d;
                return true;
            }
            String str = this.mAction;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 34);
            sb.append("Excessive ");
            sb.append(str);
            sb.append(" detected; call ignored.");
            zzae.w(sb.toString());
            return false;
        }
    }
}
