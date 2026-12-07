package com.google.ads.interactivemedia.v3.impl;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.api.AdErrorEvent;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public class c implements AdErrorEvent {

    /* renamed from: a  reason: collision with root package name */
    private final AdError f140a;
    private final Object b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(AdError adError) {
        this.f140a = adError;
        this.b = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(AdError adError, Object obj) {
        this.f140a = adError;
        this.b = obj;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdErrorEvent
    public AdError getError() {
        return this.f140a;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdErrorEvent
    public Object getUserRequestContext() {
        return this.b;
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
