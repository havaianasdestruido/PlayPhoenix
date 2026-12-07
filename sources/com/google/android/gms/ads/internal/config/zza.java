package com.google.android.gms.ads.internal.config;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import android.text.TextUtils;
import com.google.android.gms.internal.zzlz;

@zzlz
/* loaded from: classes.dex */
public final class zza {
    private String zzBn;

    public zza() {
        this(Flags.zzBz.getDefault());
    }

    public zza(String str) {
        this.zzBn = TextUtils.isEmpty(str) ? Flags.zzBz.getDefault() : str;
    }

    public String zzfA() {
        return this.zzBn;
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
