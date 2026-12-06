package com.google.android.gms.internal;

import com.google.android.gms.ads.internal.config.Flags;
import com.google.android.gms.internal.zzae;
import com.google.android.gms.internal.zzag;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.ExecutionException;

/* loaded from: classes.dex */
public class zzbk extends zzca {
    private zzae.zza zzqT;
    private static volatile zzan zzqS = null;
    private static final Object zzqR = new Object();

    public zzbk(zzbd zzbdVar, String str, String str2, zzag.zza zzaVar, int i, int i2, zzae.zza zzaVar2) {
        super(zzbdVar, str, str2, zzaVar, i, i2);
        this.zzqT = null;
        this.zzqT = zzaVar2;
    }

    public static Boolean zza(zzae.zza zzaVar) {
        boolean z = false;
        if (zzbf.zzr(zzb(zzaVar))) {
            if (zzaVar != null && zzaVar.zzaJ != null && zzaVar.zzaJ.zzaL.intValue() == 3) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
        return false;
    }

    public static String zzb(zzae.zza zzaVar) {
        if (zzaVar == null || zzaVar.zzaK == null || zzbf.zzr(zzaVar.zzaK.zzaM)) {
            return null;
        }
        return zzaVar.zzaK.zzaM;
    }

    private boolean zzbd() {
        return zzqS == null || zzbf.zzr(zzqS.zzaM) || zzqS.zzaM.equals("E");
    }

    private int zzbe() {
        if (zzbf.zzr(zzb(this.zzqT))) {
            return (zza(this.zzqT).booleanValue() && zzbf()) ? 3 : 2;
        }
        return 4;
    }

    private boolean zzbf() {
        return this.zzpy.zzaP() && Flags.gassEnabled.get().booleanValue() && Flags.gassEnableIntSignal.get().booleanValue() && Flags.zzEc.get().booleanValue();
    }

    private String zzbg() {
        try {
            if (this.zzpy.zzaR() != null) {
                this.zzpy.zzaR().get();
            }
            zzag.zza zzaQ = this.zzpy.zzaQ();
            if (zzaQ == null || zzaQ.zzaM == null) {
                return null;
            }
            return zzaQ.zzaM;
        } catch (InterruptedException e) {
            return null;
        } catch (ExecutionException e2) {
            return null;
        }
    }

    private void zze(int i) throws IllegalAccessException, InvocationTargetException {
        Method method = this.zzrd;
        Object[] objArr = new Object[2];
        objArr[0] = this.zzpy.getContext();
        objArr[1] = Boolean.valueOf(i == 2);
        zzqS = new zzan((String) method.invoke(null, objArr));
        if (zzbf.zzr(zzqS.zzaM) || zzqS.zzaM.equals("E")) {
            if (i != 3) {
                if (i != 4) {
                    return;
                }
                zzqS.zzaM = this.zzqT.zzaK.zzaM;
                return;
            }
            String zzbg = zzbg();
            if (zzbf.zzr(zzbg)) {
                return;
            }
            zzqS.zzaM = zzbg;
        }
    }

    @Override // com.google.android.gms.internal.zzca
    protected void zzbc() throws IllegalAccessException, InvocationTargetException {
        if (zzbd()) {
            synchronized (zzqR) {
                int zzbe = zzbe();
                if (zzbe == 3) {
                    this.zzpy.zzaU();
                }
                zze(zzbe);
            }
        }
        synchronized (this.zzqU) {
            if (zzqS != null) {
                this.zzqU.zzaM = zzqS.zzaM;
                this.zzqU.zzbz = Long.valueOf(zzqS.zzlD);
                this.zzqU.zzaO = zzqS.zzaO;
                this.zzqU.zzaP = zzqS.zzaP;
                this.zzqU.zzaQ = zzqS.zzaQ;
            }
        }
    }
}
