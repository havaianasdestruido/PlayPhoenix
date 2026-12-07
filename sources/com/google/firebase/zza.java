package com.google.firebase;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzaak;

/* loaded from: classes2.dex */
public class zza implements zzaak {
    @Override // com.google.android.gms.internal.zzaak
    public Exception zzO(Status status) {
        return status.getStatusCode() == 8 ? new FirebaseException(status.zzxh()) : new FirebaseApiNotAvailableException(status.zzxh());
    }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class zzc extends ExtendableMessageNano<zzc> {
        public zzc clear() {
            return this;
        }

        @Override
        public zzc mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class C0019zza extends ExtendableMessageNano<C0019zza> {
        public C0019zza clear() {
            return this;
        }

        @Override
        public C0019zza mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
}
