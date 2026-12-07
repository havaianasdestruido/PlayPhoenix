package com.google.android.gms.ads.internal.purchase;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import com.google.android.gms.internal.zzlz;

@zzlz
/* loaded from: classes.dex */
public final class zzf {
    public long zzPt;
    public final String zzPu;
    public final String zzPv;

    public zzf(long j, String str, String str2) {
        this.zzPt = j;
        this.zzPv = str;
        this.zzPu = str2;
    }

    public zzf(String str, String str2) {
        this(-1L, str, str2);
    }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class InterfaceC0020zzf extends ExtendableMessageNano<InterfaceC0020zzf> {
        public InterfaceC0020zzf clear() {
            return this;
        }

        @Override
        public InterfaceC0020zzf mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
}
