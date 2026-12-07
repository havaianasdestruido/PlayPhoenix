package com.google.a.a;

import java.io.IOException;

import com.google.protobuf.nano.ExtendableMessageNano;

import com.google.protobuf.nano.CodedInputByteBufferNano;

import android.content.Context;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public interface c {
    String a(Context context);

    String a(Context context, String str);
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class a extends ExtendableMessageNano<a> {
        public a clear() {
            return this;
        }

        @Override
        public a mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
}
