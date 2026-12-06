package com.google.android.gms.internal;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

@zzlz
/* loaded from: classes.dex */
public class zzqg {

    /* loaded from: classes.dex */
    public interface zza<D, R> {
        R apply(D d);
    }

    public static <A, B> zzqh<B> zza(final zzqh<A> zzqhVar, final zza<A, B> zzaVar) {
        final zzqe zzqeVar = new zzqe();
        zzqhVar.zzc(new Runnable() { // from class: com.google.android.gms.internal.zzqg.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    zzqe.this.zzi(zzaVar.apply(zzqhVar.get()));
                } catch (InterruptedException | CancellationException | ExecutionException e) {
                    zzqe.this.cancel(true);
                }
            }
        });
        return zzqeVar;
    }

    public static <T> T zza(Future<T> future, T t, int i, TimeUnit timeUnit) {
        try {
            return future.get(i, timeUnit);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return t;
        } catch (Exception e2) {
            return t;
        }
    }

    public static <V> zzqh<List<V>> zzo(final List<zzqh<V>> list) {
        final zzqe zzqeVar = new zzqe();
        final int size = list.size();
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        for (zzqh<V> zzqhVar : list) {
            zzqhVar.zzc(new Runnable() { // from class: com.google.android.gms.internal.zzqg.2
                @Override // java.lang.Runnable
                public void run() {
                    if (atomicInteger.incrementAndGet() >= size) {
                        try {
                            zzqeVar.zzi(zzqg.zzp(list));
                        } catch (InterruptedException | ExecutionException e) {
                            zzpf.w("Unable to convert list of futures to a future of list", e);
                        }
                    }
                }
            });
        }
        return zzqeVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <V> List<V> zzp(List<zzqh<V>> list) throws ExecutionException, InterruptedException {
        ArrayList arrayList = new ArrayList();
        for (zzqh<V> zzqhVar : list) {
            V v = zzqhVar.get();
            if (v != null) {
                arrayList.add(v);
            }
        }
        return arrayList;
    }
}
