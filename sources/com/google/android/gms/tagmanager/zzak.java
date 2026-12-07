package com.google.android.gms.tagmanager;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import com.google.android.gms.internal.zzak;
import java.util.Map;

/* loaded from: classes.dex */
class zzak extends FunctionCallImplementation {
    private static final String ID = com.google.android.gms.internal.zzah.GTM_VERSION.toString();

    public zzak() {
        super(ID, new String[0]);
    }

    @Override // com.google.android.gms.tagmanager.FunctionCallImplementation
    public zzak.zza evaluate(Map<String, zzak.zza> map) {
        return zzcw.zzab("4.00");
    }

    @Override // com.google.android.gms.tagmanager.FunctionCallImplementation
    public boolean isCacheable() {
        return true;
    }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class zza extends ExtendableMessageNano<zza> {
        public zza clear() {
            return this;
        }

        @Override
        public zza mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
}
