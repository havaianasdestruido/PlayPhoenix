package com.google.android.gms.internal;

import android.os.Build;
import android.os.ConditionVariable;
import com.google.android.gms.ads.internal.config.Flags;
import com.google.android.gms.clearcut.ClearcutLogger;
import com.google.android.gms.internal.zzaf;
import java.io.IOException;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadLocalRandom;

/* loaded from: classes.dex */
public class zzaq {
    protected volatile Boolean zzpB;
    private zzbd zzpy;
    private static final ConditionVariable zzpz = new ConditionVariable();
    protected static volatile ClearcutLogger zzpA = null;
    private static volatile Random zzpC = null;

    public zzaq(zzbd zzbdVar) {
        this.zzpy = zzbdVar;
        zza(zzbdVar.zzaH());
    }

    private static Random zzQ() {
        if (zzpC == null) {
            synchronized (zzaq.class) {
                if (zzpC == null) {
                    zzpC = new Random();
                }
            }
        }
        return zzpC;
    }

    private void zza(Executor executor) {
        executor.execute(new Runnable() { // from class: com.google.android.gms.internal.zzaq.1
            @Override // java.lang.Runnable
            public void run() {
                if (zzaq.this.zzpB != null) {
                    return;
                }
                synchronized (zzaq.zzpz) {
                    if (zzaq.this.zzpB != null) {
                        return;
                    }
                    boolean booleanValue = Flags.adShieldInstrumentationEnabled.get().booleanValue();
                    if (booleanValue) {
                        try {
                            zzaq.zzpA = new ClearcutLogger(zzaq.this.zzpy.getContext(), "ADSHIELD", null);
                        } catch (Throwable th) {
                            booleanValue = false;
                        }
                    }
                    zzaq.this.zzpB = Boolean.valueOf(booleanValue);
                    zzaq.zzpz.open();
                }
            }
        });
    }

    public int zzP() {
        try {
            return Build.VERSION.SDK_INT >= 21 ? ThreadLocalRandom.current().nextInt() : zzQ().nextInt();
        } catch (RuntimeException e) {
            return zzQ().nextInt();
        }
    }

    public void zza(int i, int i2, long j) throws IOException {
        try {
            zzpz.block();
            if (this.zzpB.booleanValue() && zzpA != null && this.zzpy.zzaN()) {
                zzaf.zza zzaVar = new zzaf.zza();
                zzaVar.zzaR = this.zzpy.getContext().getPackageName();
                zzaVar.zzaS = Long.valueOf(j);
                ClearcutLogger.LogEventBuilder newEvent = zzpA.newEvent(zzcgg.zzf(zzaVar));
                newEvent.setEventFlowId(i2);
                newEvent.setEventCode(i);
                newEvent.logAsync(this.zzpy.zzaL());
            }
        } catch (Exception e) {
        }
    }
}
