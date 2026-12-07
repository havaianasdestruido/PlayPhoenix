package com.google.ads.interactivemedia.v3.a.a2;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

/* renamed from: com.google.ads.interactivemedia.v3.a.a.e reason: Phase01 Java package rename for package/type collision */

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* compiled from: IMASDK */
@Target({ElementType.FIELD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes.dex */
public @interface e {
    double a();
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
