package com.google.android.gms.internal;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@zzlz
/* loaded from: classes.dex */
public class zzjt implements zzjk {
    private final Context mContext;
    private final zzjm zzKN;
    private final boolean zzKP;
    private final zzmf zzLd;
    private final long zzLe;
    private final long zzLf;
    private zzjp zzLn;
    private final zzgg zzsG;
    private final zzjv zzsS;
    private final boolean zzwy;
    private final Object zzrU = new Object();
    private boolean zzLh = false;
    private List<zzjq> zzLj = new ArrayList();

    public zzjt(Context context, zzmf zzmfVar, zzjv zzjvVar, zzjm zzjmVar, boolean z, boolean z2, long j, long j2, zzgg zzggVar) {
        this.mContext = context;
        this.zzLd = zzmfVar;
        this.zzsS = zzjvVar;
        this.zzKN = zzjmVar;
        this.zzwy = z;
        this.zzKP = z2;
        this.zzLe = j;
        this.zzLf = j2;
        this.zzsG = zzggVar;
    }

    @Override // com.google.android.gms.internal.zzjk
    public void cancel() {
        synchronized (this.zzrU) {
            this.zzLh = true;
            if (this.zzLn != null) {
                this.zzLn.cancel();
            }
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0129 -> B:36:0x0127). Please submit an issue!!! */
    @Override // com.google.android.gms.internal.zzjk
    public zzjq zzd(List<zzjl> list) {
        Object obj;
        zzjq zzjqVar = null;
        zzpf.d("Starting mediation.");
        ArrayList arrayList = new ArrayList();
        zzge zzfK = this.zzsG.zzfK();
        Iterator<zzjl> it = list.iterator();
        while (it.hasNext()) {
            zzjl next = it.next();
            String valueOf = String.valueOf(next.zzKd);
            zzpf.i(valueOf.length() != 0 ? "Trying mediation network: ".concat(valueOf) : new String("Trying mediation network: "));
            for (String str : next.zzKe) {
                zzge zzfK2 = this.zzsG.zzfK();
                Object obj2 = this.zzrU;
                synchronized (obj2) {
                    try {
                        if (this.zzLh) {
                            zzjqVar = new zzjq(-1);
                        } else {
                            Iterator<zzjl> it2 = it;
                            zzjl zzjlVar = next;
                            obj = obj2;
                            zzge zzgeVar = zzfK;
                            try {
                                zzjp zzjpVar = new zzjp(this.mContext, str, this.zzsS, this.zzKN, next, this.zzLd.zzRk, this.zzLd.zzvK, this.zzLd.zzvG, this.zzwy, this.zzKP, this.zzLd.zzvY, this.zzLd.zzwd);
                                this.zzLn = zzjpVar;
                                final zzjq zza = zzjpVar.zza(this.zzLe, this.zzLf);
                                this.zzLj.add(zza);
                                if (zza.zzKW == 0) {
                                    zzpf.d("Adapter succeeded.");
                                    this.zzsG.zzh("mediation_network_succeed", str);
                                    if (!arrayList.isEmpty()) {
                                        this.zzsG.zzh("mediation_networks_fail", TextUtils.join(",", arrayList));
                                    }
                                    this.zzsG.zza(zzfK2, "mls");
                                    this.zzsG.zza(zzgeVar, "ttm");
                                    return zza;
                                }
                                arrayList.add(str);
                                this.zzsG.zza(zzfK2, "mlf");
                                if (zza.zzKY != null) {
                                    zzpj.zzXk.post(new Runnable() { // from class: com.google.android.gms.internal.zzjt.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            try {
                                                zza.zzKY.destroy();
                                            } catch (RemoteException e) {
                                                zzpf.w("Could not destroy mediation adapter.", e);
                                            }
                                        }
                                    });
                                }
                                zzfK = zzgeVar;
                                it = it2;
                                next = zzjlVar;
                            } catch (Throwable th) {
                                th = th;
                                throw th;
                            }
                        }
                    } catch (Throwable th) {
                        obj = obj2;
                        if (th instanceof RuntimeException) { throw (RuntimeException) th; } if (th instanceof Error) { throw (Error) th; } throw new RuntimeException(th);
                    }
                }
                return zzjqVar;
            }
        }
        if (!arrayList.isEmpty()) {
            this.zzsG.zzh("mediation_networks_fail", TextUtils.join(",", arrayList));
        }
        return new zzjq(1);
    }

    @Override // com.google.android.gms.internal.zzjk
    public List<zzjq> zzhd() {
        return this.zzLj;
    }
}
