package com.google.android.gms.ads.internal.config;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.ConditionVariable;
import com.google.android.gms.ads.internal.zzw;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.internal.zzlz;
import com.google.android.gms.internal.zzpw;
import java.util.concurrent.Callable;

@zzlz
/* loaded from: classes.dex */
public class zzf {
    private final Object zzrU = new Object();
    private final ConditionVariable zzBu = new ConditionVariable();
    private volatile boolean zzus = false;
    private SharedPreferences zzBv = null;

    public void initialize(Context context) {
        if (this.zzus) {
            return;
        }
        synchronized (this.zzrU) {
            if (this.zzus) {
                return;
            }
            Context remoteContext = GooglePlayServicesUtilLight.getRemoteContext(context);
            if (remoteContext == null) {
                this.zzBu.open();
                return;
            }
            this.zzBv = zzw.zzdh().zzn(remoteContext);
            this.zzus = true;
            this.zzBu.open();
        }
    }

    public <T> T zzd(final Flag<T> flag) {
        if (this.zzBu.block(5000L)) {
            if (!this.zzus) {
                synchronized (this.zzrU) {
                    if (!this.zzus) {
                        return flag.getDefault();
                    }
                }
            }
            return (T) zzpw.zzb(new Callable<T>() { // from class: com.google.android.gms.ads.internal.config.zzf.1
                @Override // java.util.concurrent.Callable
                public T call() {
                    return (T) flag.zza(zzf.this.zzBv);
                }
            });
        }
        throw new IllegalStateException("Flags.initialize() was not called!");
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
