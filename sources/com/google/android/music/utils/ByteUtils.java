package com.google.android.music.utils;

/* loaded from: classes2.dex */
public class ByteUtils {
    public static boolean bytesEqual(byte[] a2, int aOffset, byte[] b, int bOffset, int length) {
        boolean z = true;
        for (int i = 0; i < length; i++) {
            z &= a2[aOffset + i] == b[bOffset + i];
        }
        return z;
    }
}
