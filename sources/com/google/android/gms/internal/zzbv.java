package com.google.android.gms.internal;

import com.google.android.gms.internal.zzag;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public class zzbv extends zzca {
    public zzbv(zzbd zzbdVar, String str, String str2, zzag.zza zzaVar, int i, int i2) {
        super(zzbdVar, str, str2, zzaVar, i, i2);
    }

    @Override // com.google.android.gms.internal.zzca
    protected void zzbc() throws IllegalAccessException, InvocationTargetException {
        synchronized (this.zzqU) {
            zzbc zzbcVar = new zzbc((String) this.zzrd.invoke(null, new Object[0]));
            this.zzqU.zzbL = zzbcVar.zzqk;
            this.zzqU.zzbM = zzbcVar.zzql;
        }
    }
}
