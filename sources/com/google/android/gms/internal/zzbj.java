package com.google.android.gms.internal;

import com.google.android.gms.internal.zzag;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public class zzbj extends zzca {
    private static volatile String zzqQ = null;
    private static final Object zzqR = new Object();

    public zzbj(zzbd zzbdVar, String str, String str2, zzag.zza zzaVar, int i, int i2) {
        super(zzbdVar, str, str2, zzaVar, i, i2);
    }

    @Override // com.google.android.gms.internal.zzca
    protected void zzbc() throws IllegalAccessException, InvocationTargetException {
        this.zzqU.zzbv = "E";
        if (zzqQ == null) {
            synchronized (zzqR) {
                if (zzqQ == null) {
                    zzqQ = (String) this.zzrd.invoke(null, this.zzpy.getContext());
                }
            }
        }
        synchronized (this.zzqU) {
            this.zzqU.zzbv = zzam.zza(zzqQ.getBytes(), true);
        }
    }
}
