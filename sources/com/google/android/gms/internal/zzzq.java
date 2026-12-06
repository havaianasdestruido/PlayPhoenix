package com.google.android.gms.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.internal.zzyr;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public interface zzzq {

    /* loaded from: classes.dex */
    public interface zza {
        void zzc(ConnectionResult connectionResult);

        void zzf(int i, boolean z);

        void zzu(Bundle bundle);
    }

    ConnectionResult blockingConnect();

    ConnectionResult blockingConnect(long j, TimeUnit timeUnit);

    void connect();

    void disconnect();

    void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    boolean isConnected();

    boolean isConnecting();

    <A extends Api.zzb, R extends Result, T extends zzyr.zza<R, A>> T zza(T t);

    boolean zza(zzaah zzaahVar);

    <A extends Api.zzb, T extends zzyr.zza<? extends Result, A>> T zzb(T t);

    void zzxa();

    void zzxy();
}
