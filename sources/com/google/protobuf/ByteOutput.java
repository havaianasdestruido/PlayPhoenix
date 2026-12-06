package com.google.protobuf;

import java.io.IOException;

/* loaded from: classes2.dex */
public abstract class ByteOutput {
    public abstract void writeLazy(byte[] value, int offset, int length) throws IOException;
}
