package com.google.android.libraries.bind.data;

import com.google.android.libraries.bind.util.StringUtil;

/* loaded from: classes.dex */
public class AdapterHelper {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static long objectToLong(Object value) {
        if (value instanceof Long) {
            return ((Long) value).longValue();
        }
        if (value instanceof Integer) {
            return ((Integer) value).intValue();
        }
        if (value != null) {
            return StringUtil.getLongHash(value.toString());
        }
        return 0L;
    }
}
