package com.google.android.gms.common.stats;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import java.io.IOException;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.util.Log;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class zza {
    private static final Object zzaSe = new Object();
    private static zza zzaUc;
    private final List<String> zzaUd = Collections.EMPTY_LIST;
    private final List<String> zzaUe = Collections.EMPTY_LIST;
    private final List<String> zzaUf = Collections.EMPTY_LIST;
    private final List<String> zzaUg = Collections.EMPTY_LIST;

    private zza() {
    }

    public static zza zzAu() {
        synchronized (zzaSe) {
            if (zzaUc == null) {
                zzaUc = new zza();
            }
        }
        return zzaUc;
    }

    private boolean zzc(Context context, Intent intent) {
        ComponentName component = intent.getComponent();
        if (component == null) {
            return false;
        }
        return com.google.android.gms.common.util.zzd.zzG(context, component.getPackageName());
    }

    public void zza(Context context, ServiceConnection serviceConnection) {
        context.unbindService(serviceConnection);
    }

    public void zza(Context context, ServiceConnection serviceConnection, String str, Intent intent) {
    }

    public boolean zza(Context context, Intent intent, ServiceConnection serviceConnection, int i) {
        return zza(context, context.getClass().getName(), intent, serviceConnection, i);
    }

    public boolean zza(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        if (zzc(context, intent)) {
            Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
            return false;
        }
        return context.bindService(intent, serviceConnection, i);
    }

    public void zzb(Context context, ServiceConnection serviceConnection) {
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
