package com.google.android.gms.internal;

import com.google.android.gms.internal.zzag;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public class zzbn extends zzca {
    private long startTime;

    public zzbn(zzbd zzbdVar, String str, String str2, zzag.zza zzaVar, long j, int i, int i2) {
        super(zzbdVar, str, str2, zzaVar, i, i2);
        this.startTime = j;
    }

    @Override // com.google.android.gms.internal.zzca
    protected void zzbc() throws IllegalAccessException, InvocationTargetException {
        long longValue = ((Long) this.zzrd.invoke(null, new Object[0])).longValue();
        synchronized (this.zzqU) {
            this.zzqU.zzbZ = Long.valueOf(longValue);
            if (this.startTime != 0) {
                this.zzqU.zzbp = Long.valueOf(longValue - this.startTime);
                this.zzqU.zzbu = Long.valueOf(this.startTime);
            }
        }
    }
}
