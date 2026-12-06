package com.google.common.base;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class Objects extends ExtraObjectsMethodsForWeb {
    public static boolean equal(Object a2, Object b) {
        return a2 == b || (a2 != null && a2.equals(b));
    }

    public static int hashCode(Object... objects) {
        return Arrays.hashCode(objects);
    }
}
