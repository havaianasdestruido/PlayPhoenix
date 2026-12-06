package com.google.android.gms.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.util.ArrayMap;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzyr;
import com.google.android.gms.internal.zzzq;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzyw implements zzzq {
    private final Context mContext;
    private final zzzh zzaMa;
    private final zzzj zzaMb;
    private final zzzj zzaMc;
    private final Map<Api.zzc<?>, zzzj> zzaMd;
    private final Api.zze zzaMf;
    private Bundle zzaMg;
    private final Lock zzaMk;
    private final Looper zzrD;
    private final Set<zzaah> zzaMe = Collections.newSetFromMap(new WeakHashMap());
    private ConnectionResult zzaMh = null;
    private ConnectionResult zzaMi = null;
    private boolean zzaMj = false;
    private int zzaMl = 0;

    /* loaded from: classes.dex */
    private class zza implements zzzq.zza {
        private zza() {
        }

        @Override // com.google.android.gms.internal.zzzq.zza
        public void zzc(ConnectionResult connectionResult) {
            zzyw.this.zzaMk.lock();
            try {
                zzyw.this.zzaMh = connectionResult;
                zzyw.this.zzxB();
            } finally {
                zzyw.this.zzaMk.unlock();
            }
        }

        @Override // com.google.android.gms.internal.zzzq.zza
        public void zzf(int i, boolean z) {
            zzyw.this.zzaMk.lock();
            try {
                if (!zzyw.this.zzaMj && zzyw.this.zzaMi != null && zzyw.this.zzaMi.isSuccess()) {
                    zzyw.this.zzaMj = true;
                    zzyw.this.zzaMc.onConnectionSuspended(i);
                    return;
                }
                zzyw.this.zzaMj = false;
                zzyw.this.zze(i, z);
            } finally {
                zzyw.this.zzaMk.unlock();
            }
        }

        @Override // com.google.android.gms.internal.zzzq.zza
        public void zzu(Bundle bundle) {
            zzyw.this.zzaMk.lock();
            try {
                zzyw.this.zzt(bundle);
                zzyw.this.zzaMh = ConnectionResult.zzaJO;
                zzyw.this.zzxB();
            } finally {
                zzyw.this.zzaMk.unlock();
            }
        }
    }

    /* loaded from: classes.dex */
    private class zzb implements zzzq.zza {
        private zzb() {
        }

        @Override // com.google.android.gms.internal.zzzq.zza
        public void zzc(ConnectionResult connectionResult) {
            zzyw.this.zzaMk.lock();
            try {
                zzyw.this.zzaMi = connectionResult;
                zzyw.this.zzxB();
            } finally {
                zzyw.this.zzaMk.unlock();
            }
        }

        @Override // com.google.android.gms.internal.zzzq.zza
        public void zzf(int i, boolean z) {
            zzyw.this.zzaMk.lock();
            try {
                if (zzyw.this.zzaMj) {
                    zzyw.this.zzaMj = false;
                    zzyw.this.zze(i, z);
                    return;
                }
                zzyw.this.zzaMj = true;
                zzyw.this.zzaMb.onConnectionSuspended(i);
            } finally {
                zzyw.this.zzaMk.unlock();
            }
        }

        @Override // com.google.android.gms.internal.zzzq.zza
        public void zzu(Bundle bundle) {
            zzyw.this.zzaMk.lock();
            try {
                zzyw.this.zzaMi = ConnectionResult.zzaJO;
                zzyw.this.zzxB();
            } finally {
                zzyw.this.zzaMk.unlock();
            }
        }
    }

    private zzyw(Context context, zzzh zzzhVar, Lock lock, Looper looper, GoogleApiAvailabilityLight googleApiAvailabilityLight, Map<Api.zzc<?>, Api.zze> map, Map<Api.zzc<?>, Api.zze> map2, com.google.android.gms.common.internal.zzg zzgVar, Api.zza<? extends zzbgc, zzbgd> zzaVar, Api.zze zzeVar, ArrayList<zzyu> arrayList, ArrayList<zzyu> arrayList2, Map<Api<?>, Boolean> map3, Map<Api<?>, Boolean> map4) {
        this.mContext = context;
        this.zzaMa = zzzhVar;
        this.zzaMk = lock;
        this.zzrD = looper;
        this.zzaMf = zzeVar;
        this.zzaMb = new zzzj(context, this.zzaMa, lock, looper, googleApiAvailabilityLight, map2, null, map4, null, arrayList2, new zza());
        this.zzaMc = new zzzj(context, this.zzaMa, lock, looper, googleApiAvailabilityLight, map, zzgVar, map3, zzaVar, arrayList, new zzb());
        ArrayMap arrayMap = new ArrayMap();
        for (Api.zzc<?> zzcVar : map2.keySet()) {
            arrayMap.put(zzcVar, this.zzaMb);
        }
        for (Api.zzc<?> zzcVar2 : map.keySet()) {
            arrayMap.put(zzcVar2, this.zzaMc);
        }
        this.zzaMd = Collections.unmodifiableMap(arrayMap);
    }

    public static zzyw zza(Context context, zzzh zzzhVar, Lock lock, Looper looper, GoogleApiAvailabilityLight googleApiAvailabilityLight, Map<Api.zzc<?>, Api.zze> map, com.google.android.gms.common.internal.zzg zzgVar, Map<Api<?>, Boolean> map2, Api.zza<? extends zzbgc, zzbgd> zzaVar, ArrayList<zzyu> arrayList) {
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = new ArrayMap();
        Api.zze zzeVar = null;
        for (Map.Entry<Api.zzc<?>, Api.zze> entry : map.entrySet()) {
            Api.zze value = entry.getValue();
            if (value.zzqP()) {
                zzeVar = value;
            }
            boolean zzqB = value.zzqB();
            Api.zzc<?> key = entry.getKey();
            if (zzqB) {
                arrayMap.put(key, value);
            } else {
                arrayMap2.put(key, value);
            }
        }
        com.google.android.gms.common.internal.zzac.zza(!arrayMap.isEmpty(), "CompositeGoogleApiClient should not be used without any APIs that require sign-in.");
        ArrayMap arrayMap3 = new ArrayMap();
        ArrayMap arrayMap4 = new ArrayMap();
        for (Api<?> api : map2.keySet()) {
            Api.zzc<?> zzwS = api.zzwS();
            if (arrayMap.containsKey(zzwS)) {
                arrayMap3.put(api, map2.get(api));
            } else if (!arrayMap2.containsKey(zzwS)) {
                throw new IllegalStateException("Each API in the isOptionalMap must have a corresponding client in the clients map.");
            } else {
                arrayMap4.put(api, map2.get(api));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator<zzyu> it = arrayList.iterator();
        while (it.hasNext()) {
            zzyu next = it.next();
            if (arrayMap3.containsKey(next.zzaHI)) {
                arrayList2.add(next);
            } else if (!arrayMap4.containsKey(next.zzaHI)) {
                throw new IllegalStateException("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
            } else {
                arrayList3.add(next);
            }
        }
        return new zzyw(context, zzzhVar, lock, looper, googleApiAvailabilityLight, arrayMap, arrayMap2, zzgVar, zzaVar, zzeVar, arrayList2, arrayList3, arrayMap3, arrayMap4);
    }

    private void zza(ConnectionResult connectionResult) {
        int i = this.zzaMl;
        if (i != 1) {
            if (i != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.zzaMl = 0;
            }
            this.zzaMa.zzc(connectionResult);
        }
        zzxD();
        this.zzaMl = 0;
    }

    private static boolean zzb(ConnectionResult connectionResult) {
        return connectionResult != null && connectionResult.isSuccess();
    }

    private boolean zzc(zzyr.zza<? extends Result, ? extends Api.zzb> zzaVar) {
        Api.zzc<? extends Api.zzb> zzwS = zzaVar.zzwS();
        com.google.android.gms.common.internal.zzac.zzb(this.zzaMd.containsKey(zzwS), "GoogleApiClient is not configured to use the API required for this call.");
        return this.zzaMd.get(zzwS).equals(this.zzaMc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zze(int i, boolean z) {
        this.zzaMa.zzf(i, z);
        this.zzaMi = null;
        this.zzaMh = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzt(Bundle bundle) {
        Bundle bundle2 = this.zzaMg;
        if (bundle2 == null) {
            this.zzaMg = bundle;
        } else if (bundle != null) {
            bundle2.putAll(bundle);
        }
    }

    private void zzxA() {
        this.zzaMi = null;
        this.zzaMh = null;
        this.zzaMb.connect();
        this.zzaMc.connect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzxB() {
        ConnectionResult connectionResult;
        if (!zzb(this.zzaMh)) {
            if (this.zzaMh == null || !zzb(this.zzaMi)) {
                connectionResult = this.zzaMh;
                if (connectionResult == null || this.zzaMi == null) {
                    return;
                }
                if (this.zzaMc.zzaNL < this.zzaMb.zzaNL) {
                    connectionResult = this.zzaMi;
                }
            } else {
                this.zzaMc.disconnect();
                connectionResult = this.zzaMh;
            }
            zza(connectionResult);
        } else if (zzb(this.zzaMi) || zzxE()) {
            zzxC();
        } else {
            ConnectionResult connectionResult2 = this.zzaMi;
            if (connectionResult2 != null) {
                if (this.zzaMl == 1) {
                    zzxD();
                    return;
                }
                zza(connectionResult2);
                this.zzaMb.disconnect();
            }
        }
    }

    private void zzxC() {
        int i = this.zzaMl;
        if (i != 1) {
            if (i != 2) {
                Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
                this.zzaMl = 0;
            }
            this.zzaMa.zzu(this.zzaMg);
        }
        zzxD();
        this.zzaMl = 0;
    }

    private void zzxD() {
        for (zzaah zzaahVar : this.zzaMe) {
            zzaahVar.zzqO();
        }
        this.zzaMe.clear();
    }

    private boolean zzxE() {
        ConnectionResult connectionResult = this.zzaMi;
        return connectionResult != null && connectionResult.getErrorCode() == 4;
    }

    private PendingIntent zzxF() {
        if (this.zzaMf == null) {
            return null;
        }
        return PendingIntent.getActivity(this.mContext, this.zzaMa.getSessionId(), this.zzaMf.zzqQ(), 134217728);
    }

    @Override // com.google.android.gms.internal.zzzq
    public ConnectionResult blockingConnect() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.zzzq
    public ConnectionResult blockingConnect(long j, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.zzzq
    public void connect() {
        this.zzaMl = 2;
        this.zzaMj = false;
        zzxA();
    }

    @Override // com.google.android.gms.internal.zzzq
    public void disconnect() {
        this.zzaMi = null;
        this.zzaMh = null;
        this.zzaMl = 0;
        this.zzaMb.disconnect();
        this.zzaMc.disconnect();
        zzxD();
    }

    @Override // com.google.android.gms.internal.zzzq
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.zzaMc.dump(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.zzaMb.dump(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
        if (r2.zzaMl == 1) goto L12;
     */
    @Override // com.google.android.gms.internal.zzzq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean isConnected() {
        /*
            r2 = this;
            java.util.concurrent.locks.Lock r0 = r2.zzaMk
            r0.lock()
            com.google.android.gms.internal.zzzj r0 = r2.zzaMb     // Catch: java.lang.Throwable -> L26
            boolean r0 = r0.isConnected()     // Catch: java.lang.Throwable -> L26
            r1 = 1
            if (r0 == 0) goto L1f
            boolean r0 = r2.zzxz()     // Catch: java.lang.Throwable -> L26
            if (r0 != 0) goto L20
            boolean r0 = r2.zzxE()     // Catch: java.lang.Throwable -> L26
            if (r0 != 0) goto L20
            int r0 = r2.zzaMl     // Catch: java.lang.Throwable -> L26
            if (r0 != r1) goto L1f
            goto L20
        L1f:
            r1 = 0
        L20:
            java.util.concurrent.locks.Lock r0 = r2.zzaMk
            r0.unlock()
            return r1
        L26:
            r0 = move-exception
            java.util.concurrent.locks.Lock r1 = r2.zzaMk
            r1.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.zzyw.isConnected():boolean");
    }

    @Override // com.google.android.gms.internal.zzzq
    public boolean isConnecting() {
        this.zzaMk.lock();
        try {
            return this.zzaMl == 2;
        } finally {
            this.zzaMk.unlock();
        }
    }

    @Override // com.google.android.gms.internal.zzzq
    public <A extends Api.zzb, R extends Result, T extends zzyr.zza<R, A>> T zza(T t) {
        if (zzc((zzyr.zza<? extends Result, ? extends Api.zzb>) t)) {
            if (zzxE()) {
                t.zzP(new Status(4, null, zzxF()));
                return t;
            }
            return (T) this.zzaMc.zza((zzzj) t);
        }
        return (T) this.zzaMb.zza((zzzj) t);
    }

    @Override // com.google.android.gms.internal.zzzq
    public boolean zza(zzaah zzaahVar) {
        this.zzaMk.lock();
        try {
            if ((!isConnecting() && !isConnected()) || zzxz()) {
                this.zzaMk.unlock();
                return false;
            }
            this.zzaMe.add(zzaahVar);
            if (this.zzaMl == 0) {
                this.zzaMl = 1;
            }
            this.zzaMi = null;
            this.zzaMc.connect();
            return true;
        } finally {
            this.zzaMk.unlock();
        }
    }

    @Override // com.google.android.gms.internal.zzzq
    public <A extends Api.zzb, T extends zzyr.zza<? extends Result, A>> T zzb(T t) {
        if (zzc((zzyr.zza<? extends Result, ? extends Api.zzb>) t)) {
            if (zzxE()) {
                t.zzP(new Status(4, null, zzxF()));
                return t;
            }
            return (T) this.zzaMc.zzb((zzzj) t);
        }
        return (T) this.zzaMb.zzb((zzzj) t);
    }

    @Override // com.google.android.gms.internal.zzzq
    public void zzxa() {
        this.zzaMk.lock();
        try {
            boolean isConnecting = isConnecting();
            this.zzaMc.disconnect();
            this.zzaMi = new ConnectionResult(4);
            if (isConnecting) {
                new Handler(this.zzrD).post(new Runnable() { // from class: com.google.android.gms.internal.zzyw.1
                    @Override // java.lang.Runnable
                    public void run() {
                        zzyw.this.zzaMk.lock();
                        try {
                            zzyw.this.zzxB();
                        } finally {
                            zzyw.this.zzaMk.unlock();
                        }
                    }
                });
            } else {
                zzxD();
            }
        } finally {
            this.zzaMk.unlock();
        }
    }

    @Override // com.google.android.gms.internal.zzzq
    public void zzxy() {
        this.zzaMb.zzxy();
        this.zzaMc.zzxy();
    }

    public boolean zzxz() {
        return this.zzaMc.isConnected();
    }
}
