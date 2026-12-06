package com.google.android.gms.internal;

import com.google.android.gms.internal.zzag;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public class zzbl extends zzca {
    public zzbl(zzbd zzbdVar, String str, String str2, zzag.zza zzaVar, int i, int i2) {
        super(zzbdVar, str, str2, zzaVar, i, i2);
    }

    @Override // com.google.android.gms.internal.zzca
    protected void zzbc() throws IllegalAccessException, InvocationTargetException {
        this.zzqU.zzbd = -1L;
        this.zzqU.zzbe = -1L;
        int[] iArr = (int[]) this.zzrd.invoke(null, this.zzpy.getContext());
        synchronized (this.zzqU) {
            this.zzqU.zzbd = Long.valueOf(iArr[0]);
            this.zzqU.zzbe = Long.valueOf(iArr[1]);
        }
    }
}
