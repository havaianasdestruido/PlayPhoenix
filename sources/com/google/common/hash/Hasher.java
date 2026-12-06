package com.google.common.hash;

/* loaded from: classes2.dex */
public interface Hasher {
    HashCode hash();

    Hasher putByte(byte b);

    Hasher putBytes(byte[] bytes, int off, int len);
}
