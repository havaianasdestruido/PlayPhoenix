package com.google.android.music.utils;

import java.util.Collection;

/* loaded from: classes2.dex */
public class CollectionUtils {
    public static <T> boolean isEmpty(Collection<T> collection) {
        return collection == null || collection.isEmpty();
    }
}
