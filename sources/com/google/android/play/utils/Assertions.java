package com.google.android.play.utils;

/* loaded from: classes.dex */
public class Assertions {
    public static void checkArgument(boolean z, String str) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }
}
