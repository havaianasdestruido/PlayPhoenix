package com.google.android.gms.internal;

import android.os.Process;
import com.google.android.gms.internal.zzb;
import java.util.concurrent.BlockingQueue;

/* loaded from: classes.dex */
public class zzc extends Thread {
    private static final boolean DEBUG = zzt.DEBUG;
    private final BlockingQueue<zzl<?>> zzg;
    private final BlockingQueue<zzl<?>> zzh;
    private final zzb zzi;
    private final zzo zzj;
    private volatile boolean zzk = false;

    public zzc(BlockingQueue<zzl<?>> blockingQueue, BlockingQueue<zzl<?>> blockingQueue2, zzb zzbVar, zzo zzoVar) {
        this.zzg = blockingQueue;
        this.zzh = blockingQueue2;
        this.zzi = zzbVar;
        this.zzj = zzoVar;
    }

    public void quit() {
        this.zzk = true;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        zzl<?> take = null;
        zzb.zza zza = null;
        BlockingQueue<zzl<?>> blockingQueue = null;
        if (DEBUG) {
            zzt.zza("start new dispatcher", new Object[0]);
        }
        Process.setThreadPriority(10);
        this.zzi.initialize();
        while (true) {
            try {
                take = this.zzg.take();
                take.zzc("cache-queue-take");
                zza = this.zzi.zza(take.zzg());
            } catch (InterruptedException e) {
                if (this.zzk) {
                    return;
                }
            }
            if (zza == null) {
                take.zzc("cache-miss");
                blockingQueue = this.zzh;
            } else if (zza.zza()) {
                take.zzc("cache-hit-expired");
                take.zza(zza);
                blockingQueue = this.zzh;
            } else {
                take.zzc("cache-hit");
                zzn<?> zza2 = take.zza(new zzj(zza.data, zza.zzf));
                take.zzc("cache-hit-parsed");
                if (zza.zzb()) {
                    take.zzc("cache-hit-refresh-needed");
                    take.zza(zza);
                    zza2.zzag = true;
                    final zzl<?> finalTake = take;
                    this.zzj.zza(take, zza2, new Runnable() { // from class: com.google.android.gms.internal.zzc.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                zzc.this.zzh.put(finalTake);
                            } catch (InterruptedException e2) {
                            }
                        }
                    });
                } else {
                    this.zzj.zza(take, zza2);
                }
            }
            try {
                blockingQueue.put(take);
            } catch (InterruptedException e3) {
                if (this.zzk) {
                    return;
                }
            }
        }
    }
}
