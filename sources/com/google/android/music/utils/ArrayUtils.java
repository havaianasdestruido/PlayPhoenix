package com.google.android.music.utils;

import java.lang.reflect.Array;

/* loaded from: classes2.dex */
public class ArrayUtils<T> {
    public static <T> T[] combine(T[]... arrays) {
        if (arrays == null || arrays.length == 0) {
            return null;
        }
        Class<?> cls = null;
        int i = 0;
        for (T[] tArr : arrays) {
            if (tArr != null) {
                i += tArr.length;
                cls = tArr.getClass().getComponentType();
            }
        }
        if (i == 0 || cls == null) {
            return null;
        }
        T[] tArr2 = (T[]) ((Object[]) Array.newInstance(cls, i));
        int i2 = 0;
        for (T[] tArr3 : arrays) {
            if (tArr3 != null) {
                System.arraycopy(tArr3, 0, tArr2, i2, tArr3.length);
                i2 += tArr3.length;
            }
        }
        return tArr2;
    }
}
