package com.google.android.gms.internal;

import com.google.android.gms.internal.zzag;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public class zzbu extends zzca {
    private final StackTraceElement[] zzqY;

    public zzbu(zzbd zzbdVar, String str, String str2, zzag.zza zzaVar, int i, int i2, StackTraceElement[] stackTraceElementArr) {
        super(zzbdVar, str, str2, zzaVar, i, i2);
        this.zzqY = stackTraceElementArr;
    }

    @Override // com.google.android.gms.internal.zzca
    protected void zzbc() throws IllegalAccessException, InvocationTargetException {
        if (this.zzqY != null) {
            zzbb zzbbVar = new zzbb((String) this.zzrd.invoke(null, this.zzqY));
            synchronized (this.zzqU) {
                this.zzqU.zzbI = zzbbVar.zzqh;
                if (zzbbVar.zzqi.booleanValue()) {
                    this.zzqU.zzbQ = Integer.valueOf(zzbbVar.zzqj.booleanValue() ? 0 : 1);
                }
            }
        }
    }
}
