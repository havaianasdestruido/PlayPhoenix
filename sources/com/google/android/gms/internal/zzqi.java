package com.google.android.gms.internal;

import java.util.ArrayList;
import java.util.List;

@zzlz
/* loaded from: classes.dex */
class zzqi {
    private final Object zzYS = new Object();
    private final List<Runnable> zzYT = new ArrayList();
    private final List<Runnable> zzYU = new ArrayList();
    private boolean zzYV = false;

    private void zze(Runnable runnable) {
        zzpi.zza(runnable);
    }

    private void zzf(Runnable runnable) {
        zzpz.zzYx.post(runnable);
    }

    public void zzc(Runnable runnable) {
        synchronized (this.zzYS) {
            if (this.zzYV) {
                zze(runnable);
            } else {
                this.zzYT.add(runnable);
            }
        }
    }

    public void zzd(Runnable runnable) {
        synchronized (this.zzYS) {
            if (this.zzYV) {
                zzf(runnable);
            } else {
                this.zzYU.add(runnable);
            }
        }
    }

    public void zzlr() {
        synchronized (this.zzYS) {
            if (this.zzYV) {
                return;
            }
            for (Runnable runnable : this.zzYT) {
                zze(runnable);
            }
            for (Runnable runnable2 : this.zzYU) {
                zzf(runnable2);
            }
            this.zzYT.clear();
            this.zzYU.clear();
            this.zzYV = true;
        }
    }
}
