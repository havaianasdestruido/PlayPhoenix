package com.google.android.gms.auth.api;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.zzg;
import com.google.android.gms.internal.zzti;

/* loaded from: classes.dex */
public final class zza {
    public static final Api.zzf<zzti> zzalq = new Api.zzf<>();
    private static final Api.zza<zzti, AuthProxyOptions> zzalr = new Api.zza<zzti, AuthProxyOptions>() { // from class: com.google.android.gms.auth.api.zza.1
        @Override // com.google.android.gms.common.api.Api.zza
        public zzti zza(Context context, Looper looper, zzg zzgVar, AuthProxyOptions authProxyOptions, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            return new zzti(context, looper, zzgVar, authProxyOptions, connectionCallbacks, onConnectionFailedListener);
        }
    };
    public static final Api<AuthProxyOptions> API = new Api<>("Auth.PROXY_API", zzalr, zzalq);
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
