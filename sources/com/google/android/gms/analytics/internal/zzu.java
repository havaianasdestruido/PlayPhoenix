package com.google.android.gms.analytics.internal;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import android.os.Handler;
import android.os.Looper;

/* loaded from: classes.dex */
abstract class zzu {
    private static volatile Handler zzaeM;
    private final zzf zzadx;
    private volatile long zzaeN;
    private final Runnable zzw;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzu(zzf zzfVar) {
        com.google.android.gms.common.internal.zzac.zzC(zzfVar);
        this.zzadx = zzfVar;
        this.zzw = new Runnable() { // from class: com.google.android.gms.analytics.internal.zzu.1
            @Override // java.lang.Runnable
            public void run() {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    zzu.this.zzadx.zznt().zzg(this);
                    return;
                }
                boolean zzcJ = zzu.this.zzcJ();
                zzu.this.zzaeN = 0L;
                if (zzcJ) {
                    zzu.this.run();
                }
            }
        };
    }

    private Handler getHandler() {
        Handler handler;
        if (zzaeM != null) {
            return zzaeM;
        }
        synchronized (zzu.class) {
            if (zzaeM == null) {
                zzaeM = new Handler(this.zzadx.getContext().getMainLooper());
            }
            handler = zzaeM;
        }
        return handler;
    }

    public void cancel() {
        this.zzaeN = 0L;
        getHandler().removeCallbacks(this.zzw);
    }

    public abstract void run();

    public void zzC(long j) {
        cancel();
        if (j >= 0) {
            this.zzaeN = this.zzadx.zznq().currentTimeMillis();
            if (getHandler().postDelayed(this.zzw, j)) {
                return;
            }
            this.zzadx.zznr().zze("Failed to schedule delayed post. time", Long.valueOf(j));
        }
    }

    public void zzD(long j) {
        if (zzcJ()) {
            if (j < 0) {
                cancel();
                return;
            }
            long abs = j - Math.abs(this.zzadx.zznq().currentTimeMillis() - this.zzaeN);
            if (abs < 0) {
                abs = 0;
            }
            getHandler().removeCallbacks(this.zzw);
            if (getHandler().postDelayed(this.zzw, abs)) {
                return;
            }
            this.zzadx.zznr().zze("Failed to adjust delayed post. time", Long.valueOf(abs));
        }
    }

    public boolean zzcJ() {
        return this.zzaeN != 0;
    }

    public long zzoZ() {
        if (this.zzaeN == 0) {
            return 0L;
        }
        return Math.abs(this.zzadx.zznq().currentTimeMillis() - this.zzaeN);
    }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class zzb extends ExtendableMessageNano<zzb> {
        public zzb clear() {
            return this;
        }

        @Override
        public zzb mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
}
