package com.google.android.gms.common.util;

import android.support.v4.util.ArrayMap;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class zze {
    public static <T> Set<T> zzAJ() {
        return Collections.emptySet();
    }

    public static <T> List<T> zzD(T t) {
        return Collections.singletonList(t);
    }

    public static <T> Set<T> zzE(T t) {
        return Collections.singleton(t);
    }

    public static <K, V> Map<K, V> zza(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5, K k6, V v6) {
        ArrayMap arrayMap = new ArrayMap(6);
        arrayMap.put(k, v);
        arrayMap.put(k2, v2);
        arrayMap.put(k3, v3);
        arrayMap.put(k4, v4);
        arrayMap.put(k5, v5);
        arrayMap.put(k6, v6);
        return Collections.unmodifiableMap(arrayMap);
    }

    public static <T> Set<T> zza(T t, T t2, T t3) {
        zza zzaVar = new zza(3);
        zzaVar.add(t);
        zzaVar.add(t2);
        zzaVar.add(t3);
        return Collections.unmodifiableSet(zzaVar);
    }

    public static <T> Set<T> zza(T t, T t2, T t3, T t4) {
        zza zzaVar = new zza(4);
        zzaVar.add(t);
        zzaVar.add(t2);
        zzaVar.add(t3);
        zzaVar.add(t4);
        return Collections.unmodifiableSet(zzaVar);
    }

    public static <T> Set<T> zzc(T t, T t2) {
        zza zzaVar = new zza(2);
        zzaVar.add(t);
        zzaVar.add(t2);
        return Collections.unmodifiableSet(zzaVar);
    }

    public static <T> Set<T> zzc(T... tArr) {
        int length = tArr.length;
        if (length != 0) {
            if (length != 1) {
                if (length != 2) {
                    if (length != 3) {
                        if (length != 4) {
                            return Collections.unmodifiableSet(tArr.length <= 32 ? new zza(Arrays.asList(tArr)) : new HashSet(Arrays.asList(tArr)));
                        }
                        return zza(tArr[0], tArr[1], tArr[2], tArr[3]);
                    }
                    return zza(tArr[0], tArr[1], tArr[2]);
                }
                return zzc(tArr[0], tArr[1]);
            }
            return zzE(tArr[0]);
        }
        return zzAJ();
    }

    public static <K, V> Map<K, V> zzd(K k, V v) {
        return Collections.singletonMap(k, v);
    }
}
