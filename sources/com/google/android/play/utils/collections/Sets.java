package com.google.android.play.utils.collections;

import java.util.HashSet;
import java.util.Set;

@Deprecated
/* loaded from: classes2.dex */
public class Sets {
    @Deprecated
    public static <T> HashSet<T> newHashSet() {
        return new HashSet<>();
    }

    @Deprecated
    public static <T> Set<T> newHashSet(T... items) {
        HashSet hashSet = new HashSet(items.length);
        for (T t : items) {
            hashSet.add(t);
        }
        return hashSet;
    }
}
