package com.google.b;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import com.google.ads.interactivemedia.v3.a.f;
import com.google.ads.interactivemedia.v3.a.w;
import com.google.ads.interactivemedia.v3.a.x;

/* compiled from: IMASDK */
/* loaded from: classes2.dex */
public class c implements x {
    @Override // com.google.ads.interactivemedia.v3.a.x
    public <T> w<T> a(f fVar, com.google.ads.interactivemedia.v3.a.c2.a<T> aVar) {
        Class a2 = aVar.a();
        a aVar2 = (a) a2.getAnnotation(a.class);
        if (aVar2 == null || a2 == aVar2.a()) {
            return null;
        }
        return fVar.a(aVar2.a());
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
