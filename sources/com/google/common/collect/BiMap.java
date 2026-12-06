package com.google.common.collect;

import java.util.Map;

/* loaded from: classes2.dex */
public interface BiMap<K, V> extends Map<K, V> {
    BiMap<V, K> inverse();

    @Override // java.util.Map
    V put(K key, V value);
}
