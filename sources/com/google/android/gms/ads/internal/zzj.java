package com.google.android.gms.ads.internal;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.gms.ads.internal.config.Flags;
import com.google.android.gms.internal.zzar;
import com.google.android.gms.internal.zzav;
import com.google.android.gms.internal.zzeo;
import com.google.android.gms.internal.zzlz;
import com.google.android.gms.internal.zzpf;
import com.google.android.gms.internal.zzpi;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
@zzlz
/* loaded from: classes.dex */
public class zzj implements zzar, Runnable {
    private zzx zzsL;
    private final List<Object[]> zztA = new Vector();
    private final AtomicReference<zzar> zztB = new AtomicReference<>();
    CountDownLatch zztC = new CountDownLatch(1);

    public zzj(zzx zzxVar) {
        this.zzsL = zzxVar;
        if (zzeo.zzfd().zzlo()) {
            zzpi.zza(this);
        } else {
            run();
        }
    }

    private void zzcs() {
        if (this.zztA.isEmpty()) {
            return;
        }
        for (Object[] objArr : this.zztA) {
            if (objArr.length == 1) {
                this.zztB.get().addTouchEvent((MotionEvent) objArr[0]);
            } else if (objArr.length == 3) {
                this.zztB.get().zza(((Integer) objArr[0]).intValue(), ((Integer) objArr[1]).intValue(), ((Integer) objArr[2]).intValue());
            }
        }
        this.zztA.clear();
    }

    private Context zzg(Context context) {
        Context applicationContext;
        return (Flags.zzBK.get().booleanValue() && (applicationContext = context.getApplicationContext()) != null) ? applicationContext : context;
    }

    @Override // com.google.android.gms.internal.zzar
    public void addTouchEvent(MotionEvent motionEvent) {
        zzar zzarVar = this.zztB.get();
        if (zzarVar == null) {
            this.zztA.add(new Object[]{motionEvent});
            return;
        }
        zzcs();
        zzarVar.addTouchEvent(motionEvent);
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z;
        try {
            boolean z2 = true;
            if (!this.zzsL.zzvG.zzYG && Flags.zzCg.get().booleanValue()) {
                z = false;
                if (!Flags.zzDh.get().booleanValue() || !z) {
                    z2 = false;
                }
                zza(zzd(this.zzsL.zzvG.zzaZ, zzg(this.zzsL.zzqm), z2));
            }
            z = true;
            if (!Flags.zzDh.get().booleanValue()) {
            }
            z2 = false;
            zza(zzd(this.zzsL.zzvG.zzaZ, zzg(this.zzsL.zzqm), z2));
        } finally {
            this.zztC.countDown();
            this.zzsL = null;
        }
    }

    @Override // com.google.android.gms.internal.zzar
    public String zza(Context context, String str, View view) {
        zzar zzarVar;
        if (!zzcr() || (zzarVar = this.zztB.get()) == null) {
            return "";
        }
        zzcs();
        return zzarVar.zza(zzg(context), str, view);
    }

    public String zza(Context context, byte[] bArr) {
        zzar zzarVar;
        if (!zzcr() || (zzarVar = this.zztB.get()) == null) {
            return "";
        }
        zzcs();
        return zzarVar.zzb(zzg(context));
    }

    @Override // com.google.android.gms.internal.zzar
    public void zza(int i, int i2, int i3) {
        zzar zzarVar = this.zztB.get();
        if (zzarVar == null) {
            this.zztA.add(new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            return;
        }
        zzcs();
        zzarVar.zza(i, i2, i3);
    }

    protected void zza(zzar zzarVar) {
        this.zztB.set(zzarVar);
    }

    @Override // com.google.android.gms.internal.zzar
    public String zzb(Context context) {
        return zza(context, null);
    }

    protected boolean zzcr() {
        try {
            this.zztC.await();
            return true;
        } catch (InterruptedException e) {
            zzpf.w("Interrupted during GADSignals creation.", e);
            return false;
        }
    }

    protected zzar zzd(String str, Context context, boolean z) {
        return zzav.zza(str, context, z);
    }
}
