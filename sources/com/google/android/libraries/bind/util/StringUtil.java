package com.google.android.libraries.bind.util;

/* loaded from: classes.dex */
public class StringUtil {
    public static long getLongHash(String str) {
        int length = str.length();
        long j = 0;
        for (int i = 0; i < length; i++) {
            j = (j * 63) + str.charAt(i);
        }
        return j;
    }
}
