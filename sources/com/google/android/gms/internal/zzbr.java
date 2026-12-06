package com.google.android.gms.internal;

import com.google.android.gms.internal.zzag;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public class zzbr extends zzca {
    private long zzqW;

    public zzbr(zzbd zzbdVar, String str, String str2, zzag.zza zzaVar, int i, int i2) {
        super(zzbdVar, str, str2, zzaVar, i, i2);
        this.zzqW = -1L;
    }

    @Override // com.google.android.gms.internal.zzca
    protected void zzbc() throws IllegalAccessException, InvocationTargetException {
        this.zzqU.zzbk = -1L;
        if (this.zzqW == -1) {
            this.zzqW = ((Integer) this.zzrd.invoke(null, this.zzpy.getContext())).intValue();
        }
        synchronized (this.zzqU) {
            this.zzqU.zzbk = Long.valueOf(this.zzqW);
        }
    }
}
