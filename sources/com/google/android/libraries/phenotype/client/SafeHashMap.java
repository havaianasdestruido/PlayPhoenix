package com.google.android.libraries.phenotype.client;

import android.os.Build;
import com.google.common.collect.ForwardingMap;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class SafeHashMap<K, V> extends ForwardingMap<K, V> {
    private static final boolean IS_LOLLIPOP;
    private final Map<K, V> delegateMap;

    static {
        IS_LOLLIPOP = Build.VERSION.SDK_INT == 21 || Build.VERSION.SDK_INT == 22;
    }

    private SafeHashMap(Map<K, V> map) {
        this.delegateMap = map;
    }

    public static <K, V> SafeHashMap<K, V> newSafeHashMap() {
        return IS_LOLLIPOP ? new SafeHashMap<>(Collections.synchronizedMap(new HashMap())) : new SafeHashMap<>(new ConcurrentHashMap());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.common.collect.ForwardingMap, com.google.common.collect.ForwardingObject
    public Map<K, V> delegate() {
        return this.delegateMap;
    }

    @Override // java.util.Map
    public V putIfAbsent(K k, V v) {
        if (IS_LOLLIPOP) {
            synchronized (this.delegateMap) {
                if (this.delegateMap.containsKey(k)) {
                    return this.delegateMap.get(k);
                }
                return this.delegateMap.put(k, v);
            }
        }
        return (V) ((ConcurrentHashMap) this.delegateMap).putIfAbsent(k, v);
    }
}
