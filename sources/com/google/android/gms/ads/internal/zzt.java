package com.google.android.gms.ads.internal;

import android.os.Handler;
import com.google.android.gms.internal.zzef;
import com.google.android.gms.internal.zzlz;
import com.google.android.gms.internal.zzpf;
import com.google.android.gms.internal.zzpj;
import java.lang.ref.WeakReference;

@zzlz
/* loaded from: classes.dex */
public class zzt {
    private final zza zzuE;
    private zzef zzuF;
    private boolean zzuG;
    private boolean zzuH;
    private long zzuI;
    private final Runnable zzw;

    /* loaded from: classes.dex */
    public static class zza {
        private final Handler mHandler;

        public zza(Handler handler) {
            this.mHandler = handler;
        }

        public boolean postDelayed(Runnable runnable, long j) {
            return this.mHandler.postDelayed(runnable, j);
        }

        public void removeCallbacks(Runnable runnable) {
            this.mHandler.removeCallbacks(runnable);
        }
    }

    public zzt(com.google.android.gms.ads.internal.zza zzaVar) {
        this(zzaVar, new zza(zzpj.zzXk));
    }

    zzt(com.google.android.gms.ads.internal.zza zzaVar, zza zzaVar2) {
        this.zzuG = false;
        this.zzuH = false;
        this.zzuI = 0L;
        this.zzuE = zzaVar2;
        final WeakReference weakReference = new WeakReference(zzaVar);
        this.zzw = new Runnable() { // from class: com.google.android.gms.ads.internal.zzt.1
            @Override // java.lang.Runnable
            public void run() {
                zzt.this.zzuG = false;
                com.google.android.gms.ads.internal.zza zzaVar3 = (com.google.android.gms.ads.internal.zza) weakReference.get();
                if (zzaVar3 != null) {
                    zzaVar3.zzd(zzt.this.zzuF);
                }
            }
        };
    }

    public void cancel() {
        this.zzuG = false;
        this.zzuE.removeCallbacks(this.zzw);
    }

    public void pause() {
        this.zzuH = true;
        if (this.zzuG) {
            this.zzuE.removeCallbacks(this.zzw);
        }
    }

    public void resume() {
        this.zzuH = false;
        if (this.zzuG) {
            this.zzuG = false;
            zza(this.zzuF, this.zzuI);
        }
    }

    public void zza(zzef zzefVar, long j) {
        if (this.zzuG) {
            zzpf.w("An ad refresh is already scheduled.");
            return;
        }
        this.zzuF = zzefVar;
        this.zzuG = true;
        this.zzuI = j;
        if (this.zzuH) {
            return;
        }
        StringBuilder sb = new StringBuilder(65);
        sb.append("Scheduling ad refresh ");
        sb.append(j);
        sb.append(" milliseconds from now.");
        zzpf.i(sb.toString());
        this.zzuE.postDelayed(this.zzw, j);
    }

    public boolean zzcJ() {
        return this.zzuG;
    }

    public void zzg(zzef zzefVar) {
        this.zzuF = zzefVar;
    }

    public void zzh(zzef zzefVar) {
        zza(zzefVar, 60000L);
    }
}
