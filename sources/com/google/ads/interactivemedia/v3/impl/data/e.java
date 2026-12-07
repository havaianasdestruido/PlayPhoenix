package com.google.ads.interactivemedia.v3.impl.data;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import com.google.ads.interactivemedia.v3.impl.data.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: IMASDK */
/* loaded from: classes.dex */
public final class e extends com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0008a {
    private final int height;
    private final int left;
    private final int top;
    private final int width;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(int i, int i2, int i3, int i4) {
        this.left = i;
        this.top = i2;
        this.height = i3;
        this.width = i4;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0008a
    public int left() {
        return this.left;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0008a
    public int top() {
        return this.top;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0008a
    public int height() {
        return this.height;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0008a
    public int width() {
        return this.width;
    }

    public String toString() {
        String valueOf = String.valueOf("BoundingRect{left=");
        int i = this.left;
        int i2 = this.top;
        int i3 = this.height;
        int i4 = this.width;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 68);
        sb.append(valueOf);
        sb.append(i);
        sb.append(", ");
        sb.append("top=");
        sb.append(i2);
        sb.append(", ");
        sb.append("height=");
        sb.append(i3);
        sb.append(", ");
        sb.append("width=");
        sb.append(i4);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0008a) {
            com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0008a abstractC0008a = (com.google.ads.interactivemedia.v3.impl.data.a.AbstractC0008a) obj;
            return this.left == abstractC0008a.left() && this.top == abstractC0008a.top() && this.height == abstractC0008a.height() && this.width == abstractC0008a.width();
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.left ^ 1000003) * 1000003) ^ this.top) * 1000003) ^ this.height) * 1000003) ^ this.width;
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
