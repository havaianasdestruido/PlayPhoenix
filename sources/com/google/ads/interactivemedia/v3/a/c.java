package com.google.ads.interactivemedia.v3.a;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import java.lang.reflect.Field;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final Field f89a;

    public c(Field field) {
        com.google.ads.interactivemedia.v3.a.b2.a.a(field);
        this.f89a = field;
    }

    public Class<?> a() {
        return this.f89a.getDeclaringClass();
    }

    public String b() {
        return this.f89a.getName();
    }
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
