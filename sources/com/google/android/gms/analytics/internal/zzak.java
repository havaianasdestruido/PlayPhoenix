package com.google.android.gms.analytics.internal;

import java.io.IOException;

import com.google.protobuf.nano.ExtendableMessageNano;

import com.google.protobuf.nano.CodedInputByteBufferNano;

import android.content.Context;

/* loaded from: classes.dex */
public final class zzak {
    private static Boolean zzabj;

    public static boolean zzap(Context context) {
        com.google.android.gms.common.internal.zzac.zzC(context);
        Boolean bool = zzabj;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zzy = zzao.zzy(context, "com.google.android.gms.analytics.AnalyticsService");
        zzabj = Boolean.valueOf(zzy);
        return zzy;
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
