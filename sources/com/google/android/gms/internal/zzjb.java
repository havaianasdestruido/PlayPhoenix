package com.google.android.gms.internal;

import android.content.Context;
import com.google.android.gms.internal.zzja;
import java.util.concurrent.Future;

@zzlz
/* loaded from: classes.dex */
public class zzjb {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class zza<JavascriptEngine> extends zzqe<JavascriptEngine> {
        JavascriptEngine zzJs;

        private zza() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.zzja, JavascriptEngine, com.google.android.gms.internal.zzjc] */
    public zzja zza(Context context, zzqc zzqcVar, final zza<zzja> zzaVar, zzaw zzawVar, com.google.android.gms.ads.internal.zze zzeVar) {
        zzjc zzjcVar = new zzjc(context, zzqcVar, zzawVar, zzeVar);
        zzaVar.zzJs = zzjcVar;
        zzjcVar.zza(new zzja.zza(this) { // from class: com.google.android.gms.internal.zzjb.2
            @Override // com.google.android.gms.internal.zzja.zza
            public void zzgW() {
                zza zzaVar2 = zzaVar;
                zzaVar2.zzi((zzja) zzaVar2.zzJs);
            }
        });
        return zzjcVar;
    }

    public Future<zzja> zza(final Context context, final zzqc zzqcVar, final String str, final zzaw zzawVar, final com.google.android.gms.ads.internal.zze zzeVar) {
        final zza zzaVar = new zza();
        zzpj.zzXk.post(new Runnable() { // from class: com.google.android.gms.internal.zzjb.1
            @Override // java.lang.Runnable
            public void run() {
                zzjb.this.zza(context, zzqcVar, zzaVar, zzawVar, zzeVar).zzam(str);
            }
        });
        return zzaVar;
    }
}
