package com.google.common.hash;

/* loaded from: classes2.dex */
public interface HashFunction {
    HashCode hashBytes(byte[] input);

    Hasher newHasher();
}
