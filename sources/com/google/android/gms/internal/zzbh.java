package com.google.android.gms.internal;

import com.google.android.gms.internal.zzag;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public class zzbh extends zzca {
    public zzbh(zzbd zzbdVar, String str, String str2, zzag.zza zzaVar, int i, int i2) {
        super(zzbdVar, str, str2, zzaVar, i, i2);
    }

    @Override // com.google.android.gms.internal.zzca
    protected void zzbc() throws IllegalAccessException, InvocationTargetException {
        synchronized (this.zzqU) {
            this.zzqU.zzbb = -1L;
            this.zzqU.zzbb = (Long) this.zzrd.invoke(null, this.zzpy.getContext());
        }
    }
}
