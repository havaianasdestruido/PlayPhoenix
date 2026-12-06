package com.google.android.gms.ads.internal.overlay;

import android.graphics.SurfaceTexture;
import com.google.android.gms.ads.internal.config.Flags;
import com.google.android.gms.internal.zzlz;
import com.google.android.gms.internal.zzpj;
import java.util.concurrent.TimeUnit;

@zzlz
/* loaded from: classes.dex */
public class zzw {
    private long zzNY;
    private final long zzNX = TimeUnit.MILLISECONDS.toNanos(Flags.zzBZ.get().longValue());
    private boolean zzNZ = true;

    public void zza(SurfaceTexture surfaceTexture, final zzi zziVar) {
        if (zziVar == null) {
            return;
        }
        long timestamp = surfaceTexture.getTimestamp();
        if (this.zzNZ || Math.abs(timestamp - this.zzNY) >= this.zzNX) {
            this.zzNZ = false;
            this.zzNY = timestamp;
            zzpj.zzXk.post(new Runnable(this) { // from class: com.google.android.gms.ads.internal.overlay.zzw.1
                @Override // java.lang.Runnable
                public void run() {
                    zziVar.zzig();
                }
            });
        }
    }

    public void zzie() {
        this.zzNZ = true;
    }
}
