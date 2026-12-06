package com.google.android.gms.tagmanager;

import android.os.Build;

/* loaded from: classes.dex */
class zzm<K, V> {
    final zza<K, V> zzctc = new zza<K, V>(this) { // from class: com.google.android.gms.tagmanager.zzm.1
        @Override // com.google.android.gms.tagmanager.zzm.zza
        public int sizeOf(K k, V v) {
            return 1;
        }
    };

    /* loaded from: classes.dex */
    public interface zza<K, V> {
        int sizeOf(K k, V v);
    }

    int zzBk() {
        return Build.VERSION.SDK_INT;
    }

    public zzl<K, V> zza(int i, zza<K, V> zzaVar) {
        if (i > 0) {
            zzBk();
            return new zzba(i, zzaVar);
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }
}
