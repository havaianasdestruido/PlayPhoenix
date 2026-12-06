package com.google.android.gms.tagmanager;

import android.util.LruCache;
import com.google.android.gms.tagmanager.zzm;

/* loaded from: classes.dex */
class zzba<K, V> implements zzl<K, V> {
    private LruCache<K, V> zzcuR;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzba(int i, final zzm.zza<K, V> zzaVar) {
        this.zzcuR = new LruCache<K, V>(this, i) { // from class: com.google.android.gms.tagmanager.zzba.1
            @Override // android.util.LruCache
            protected int sizeOf(K k, V v) {
                return zzaVar.sizeOf(k, v);
            }
        };
    }

    @Override // com.google.android.gms.tagmanager.zzl
    public V get(K k) {
        return this.zzcuR.get(k);
    }

    @Override // com.google.android.gms.tagmanager.zzl
    public void zzh(K k, V v) {
        this.zzcuR.put(k, v);
    }
}
