package com.google.android.gms.internal;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.internal.zzjd;
import com.google.android.gms.internal.zzmo;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@zzlz
/* loaded from: classes.dex */
public final class zzmx extends zzmo.zza {
    private static zzmx zzTh;
    private static final Object zzuq = new Object();
    private final Context mContext;
    private final zzmw zzTi;
    private final com.google.android.gms.ads.internal.config.zza zzTj;
    private final zzjd zzTk;

    zzmx(Context context, com.google.android.gms.ads.internal.config.zza zzaVar, zzmw zzmwVar) {
        this.mContext = context;
        this.zzTi = zzmwVar;
        this.zzTj = zzaVar;
        this.zzTk = new zzjd(context.getApplicationContext() != null ? context.getApplicationContext() : context, zzqc.zzlp(), zzaVar.zzfA(), new zzpo<zzja>(this) { // from class: com.google.android.gms.internal.zzmx.4
            @Override // com.google.android.gms.internal.zzpo
            /* renamed from: zza */
            public void zze(zzja zzjaVar) {
                zzjaVar.zza("/log", zzhx.zzHA);
            }
        }, new zzjd.zzb());
    }

    /* JADX WARN: Can't wrap try/catch for region: R(33:1|(1:5)|6|(1:151)(1:10)|11|(1:14)|15|(1:17)|18|(1:150)(1:22)|23|(2:(1:30)|(7:32|33|(1:37)|38|(1:40)(1:148)|41|(13:48|(8:122|123|124|125|126|127|128|129)(1:50)|51|52|53|54|55|56|57|58|59|60|(2:62|63)(6:64|(2:108|109)|66|67|68|(3:70|71|72)(3:74|75|(3:77|78|79)(9:80|(1:82)|83|(1:85)(1:96)|(1:89)|(1:91)(1:95)|92|93|94))))(2:45|46)))|149|33|(2:35|37)|38|(0)(0)|41|(1:43)|48|(0)(0)|51|52|53|54|55|56|57|58|59|60|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01df, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01e0, code lost:
        com.google.android.gms.ads.internal.zzw.zzdb().zza(r0, "AdRequestServiceImpl.loadAdAsync.qs");
        com.google.android.gms.internal.zzpf.w("Error fetching qs signals. Continuing.", r0);
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01f7, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01f8, code lost:
        com.google.android.gms.ads.internal.zzw.zzdb().zza(r0, "AdRequestServiceImpl.loadAdAsync.ds");
        com.google.android.gms.internal.zzpf.w("Error fetching drt signals. Continuing.", r0);
        r13 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:153:0x014f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0251  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.google.android.gms.internal.zzmi zza(final android.content.Context r21, final com.google.android.gms.internal.zzjd r22, com.google.android.gms.ads.internal.config.zza r23, final com.google.android.gms.internal.zzmw r24, final com.google.android.gms.internal.zzmf r25) {
        /*
            Method dump skipped, instructions count: 884
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.zzmx.zza(android.content.Context, com.google.android.gms.internal.zzjd, com.google.android.gms.ads.internal.config.zza, com.google.android.gms.internal.zzmw, com.google.android.gms.internal.zzmf):com.google.android.gms.internal.zzmi");
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x014c, code lost:
        r1 = new java.lang.StringBuilder(46);
        r1.append("Received error HTTP response code: ");
        r1.append(r2);
        com.google.android.gms.internal.zzpf.w(r1.toString());
        r0 = new com.google.android.gms.internal.zzmi(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0166, code lost:
        r10.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0169, code lost:
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.gms.internal.zzmi zza(com.google.android.gms.internal.zzmf r17, android.content.Context r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, com.google.android.gms.internal.zznc r22, com.google.android.gms.internal.zzgg r23, com.google.android.gms.internal.zzmw r24) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.zzmx.zza(com.google.android.gms.internal.zzmf, android.content.Context, java.lang.String, java.lang.String, java.lang.String, com.google.android.gms.internal.zznc, com.google.android.gms.internal.zzgg, com.google.android.gms.internal.zzmw):com.google.android.gms.internal.zzmi");
    }

    public static zzmx zza(Context context, com.google.android.gms.ads.internal.config.zza zzaVar, zzmw zzmwVar) {
        zzmx zzmxVar;
        synchronized (zzuq) {
            if (zzTh == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                zzTh = new zzmx(context, zzaVar, zzmwVar);
            }
            zzmxVar = zzTh;
        }
        return zzmxVar;
    }

    private static <T> T zza(Future<T> future, Long l) {
        try {
            return future.get(l.longValue(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            zzpf.w("InterruptedException caught while resolving future.", e);
            Thread.currentThread().interrupt();
            return null;
        } catch (RuntimeException e2) {
            e = e2;
            zzpf.w("Exception caught while resolving future", e);
            return null;
        } catch (ExecutionException e3) {
            e = e3;
            zzpf.w("Exception caught while resolving future", e);
            return null;
        } catch (TimeoutException e4) {
            e = e4;
            zzpf.w("Exception caught while resolving future", e);
            return null;
        }
    }

    private static void zza(String str, Map<String, List<String>> map, String str2, int i) {
        if (zzpf.zzao(2)) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 39);
            sb.append("Http Response: {\n  URL:\n    ");
            sb.append(str);
            sb.append("\n  Headers:");
            zzpf.v(sb.toString());
            if (map != null) {
                for (String str3 : map.keySet()) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 5);
                    sb2.append("    ");
                    sb2.append(str3);
                    sb2.append(":");
                    zzpf.v(sb2.toString());
                    for (String str4 : map.get(str3)) {
                        String valueOf = String.valueOf(str4);
                        zzpf.v(valueOf.length() != 0 ? "      ".concat(valueOf) : new String("      "));
                    }
                }
            }
            zzpf.v("  Body:");
            if (str2 != null) {
                int i2 = 0;
                while (i2 < Math.min(str2.length(), 100000)) {
                    int i3 = i2 + 1000;
                    zzpf.v(str2.substring(i2, Math.min(str2.length(), i3)));
                    i2 = i3;
                }
            } else {
                zzpf.v("    null");
            }
            StringBuilder sb3 = new StringBuilder(34);
            sb3.append("  Response Code:\n    ");
            sb3.append(i);
            sb3.append("\n}");
            zzpf.v(sb3.toString());
        }
    }

    @Override // com.google.android.gms.internal.zzmo
    public void zza(final zzmf zzmfVar, final zzmp zzmpVar) {
        com.google.android.gms.ads.internal.zzw.zzdb().zzc(this.mContext, zzmfVar.zzvG);
        zzpi.zza(new Runnable() { // from class: com.google.android.gms.internal.zzmx.5
            @Override // java.lang.Runnable
            public void run() {
                zzmi zzmiVar;
                try {
                    zzmiVar = zzmx.this.zzd(zzmfVar);
                } catch (Exception e) {
                    com.google.android.gms.ads.internal.zzw.zzdb().zza(e, "AdRequestServiceImpl.loadAdAsync");
                    zzpf.w("Could not fetch ad response due to an Exception.", e);
                    zzmiVar = null;
                }
                if (zzmiVar == null) {
                    zzmiVar = new zzmi(0);
                }
                try {
                    zzmpVar.zza(zzmiVar);
                } catch (RemoteException e2) {
                    zzpf.w("Fail to forward ad response.", e2);
                }
            }
        });
    }

    @Override // com.google.android.gms.internal.zzmo
    public zzmi zzd(zzmf zzmfVar) {
        return zza(this.mContext, this.zzTk, this.zzTj, this.zzTi, zzmfVar);
    }
}
