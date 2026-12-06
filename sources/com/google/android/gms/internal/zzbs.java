package com.google.android.gms.internal;

import com.google.android.gms.internal.zzag;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public class zzbs extends zzca {
    private static volatile String zzba = null;
    private static final Object zzqR = new Object();

    public zzbs(zzbd zzbdVar, String str, String str2, zzag.zza zzaVar, int i, int i2) {
        super(zzbdVar, str, str2, zzaVar, i, i2);
    }

    @Override // com.google.android.gms.internal.zzca
    protected void zzbc() throws IllegalAccessException, InvocationTargetException {
        this.zzqU.zzba = "E";
        if (zzba == null) {
            synchronized (zzqR) {
                if (zzba == null) {
                    zzba = (String) this.zzrd.invoke(null, new Object[0]);
                }
            }
        }
        synchronized (this.zzqU) {
            this.zzqU.zzba = zzba;
        }
    }
}
