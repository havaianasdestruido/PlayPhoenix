package com.google.android.gms.internal;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class zzm {
    private AtomicInteger zzW;
    private final Map<String, Queue<zzl<?>>> zzX;
    private final Set<zzl<?>> zzY;
    private final PriorityBlockingQueue<zzl<?>> zzZ;
    private final PriorityBlockingQueue<zzl<?>> zzaa;
    private zzh[] zzab;
    private zzc zzac;
    private List<Object> zzad;
    private final zzb zzi;
    private final zzo zzj;
    private final zzg zzy;

    public zzm(zzb zzbVar, zzg zzgVar) {
        this(zzbVar, zzgVar, 4);
    }

    public zzm(zzb zzbVar, zzg zzgVar, int i) {
        this(zzbVar, zzgVar, i, new zzf(new Handler(Looper.getMainLooper())));
    }

    public zzm(zzb zzbVar, zzg zzgVar, int i, zzo zzoVar) {
        this.zzW = new AtomicInteger();
        this.zzX = new HashMap();
        this.zzY = new HashSet();
        this.zzZ = new PriorityBlockingQueue<>();
        this.zzaa = new PriorityBlockingQueue<>();
        this.zzad = new ArrayList();
        this.zzi = zzbVar;
        this.zzy = zzgVar;
        this.zzab = new zzh[i];
        this.zzj = zzoVar;
    }

    public int getSequenceNumber() {
        return this.zzW.incrementAndGet();
    }

    public void start() {
        stop();
        zzc zzcVar = new zzc(this.zzZ, this.zzaa, this.zzi, this.zzj);
        this.zzac = zzcVar;
        zzcVar.start();
        for (int i = 0; i < this.zzab.length; i++) {
            zzh zzhVar = new zzh(this.zzaa, this.zzy, this.zzi, this.zzj);
            this.zzab[i] = zzhVar;
            zzhVar.start();
        }
    }

    public void stop() {
        zzc zzcVar = this.zzac;
        if (zzcVar != null) {
            zzcVar.quit();
        }
        int i = 0;
        while (true) {
            zzh[] zzhVarArr = this.zzab;
            if (i >= zzhVarArr.length) {
                return;
            }
            if (zzhVarArr[i] != null) {
                zzhVarArr[i].quit();
            }
            i++;
        }
    }

    public <T> zzl<T> zze(zzl<T> zzlVar) {
        zzlVar.zza(this);
        synchronized (this.zzY) {
            this.zzY.add(zzlVar);
        }
        zzlVar.zza(getSequenceNumber());
        zzlVar.zzc("add-to-queue");
        if (!zzlVar.zzn()) {
            this.zzaa.add(zzlVar);
            return zzlVar;
        }
        synchronized (this.zzX) {
            String zzg = zzlVar.zzg();
            if (this.zzX.containsKey(zzg)) {
                Queue<zzl<?>> queue = this.zzX.get(zzg);
                if (queue == null) {
                    queue = new LinkedList<>();
                }
                queue.add(zzlVar);
                this.zzX.put(zzg, queue);
                if (zzt.DEBUG) {
                    zzt.zza("Request for cacheKey=%s is in flight, putting on hold.", zzg);
                }
            } else {
                this.zzX.put(zzg, null);
                this.zzZ.add(zzlVar);
            }
        }
        return zzlVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <T> void zzf(zzl<T> zzlVar) {
        synchronized (this.zzY) {
            this.zzY.remove(zzlVar);
        }
        synchronized (this.zzad) {
            Iterator<Object> it = this.zzad.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
        if (zzlVar.zzn()) {
            synchronized (this.zzX) {
                String zzg = zzlVar.zzg();
                Queue<zzl<?>> remove = this.zzX.remove(zzg);
                if (remove != null) {
                    if (zzt.DEBUG) {
                        zzt.zza("Releasing %d waiting requests for cacheKey=%s.", Integer.valueOf(remove.size()), zzg);
                    }
                    this.zzZ.addAll(remove);
                }
            }
        }
    }
}
