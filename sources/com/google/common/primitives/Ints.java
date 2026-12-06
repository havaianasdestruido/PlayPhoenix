package com.google.common.primitives;

/* loaded from: classes.dex */
public final class Ints extends IntsMethodsForWeb {
    public static int fromBytes(byte b, byte b2, byte b3, byte b4) {
        return (b << 24) | ((b2 & 255) << 16) | ((b3 & 255) << 8) | (b4 & 255);
    }
}
