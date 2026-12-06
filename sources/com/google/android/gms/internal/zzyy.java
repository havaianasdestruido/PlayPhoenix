package com.google.android.gms.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.support.v4.util.ArrayMap;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.zzg;
import com.google.android.gms.internal.zzaar;
import com.google.android.gms.internal.zzyr;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

/* loaded from: classes.dex */
public class zzyy implements zzzq {
    private final zzzl zzaKC;
    private Map<zzyn<?>, ConnectionResult> zzaMA;
    private Map<zzyn<?>, ConnectionResult> zzaMB;
    private zzb zzaMC;
    private ConnectionResult zzaMD;
    private final Lock zzaMk;
    private final com.google.android.gms.common.internal.zzg zzaMp;
    private final Map<Api<?>, Boolean> zzaMs;
    private final zzzh zzaMt;
    private final GoogleApiAvailabilityLight zzaMu;
    private final Condition zzaMv;
    private final boolean zzaMw;
    private final boolean zzaMx;
    private boolean zzaMz;
    private final Looper zzrD;
    private final Map<Api.zzc<?>, zzyx<?>> zzaMq = new HashMap();
    private final Map<Api.zzc<?>, zzyx<?>> zzaMr = new HashMap();
    private final Queue<zzyr.zza<?, ?>> zzaMy = new LinkedList();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class zza implements OnCompleteListener<Void> {
        private zza() {
        }

        @Override // com.google.android.gms.tasks.OnCompleteListener
        public void onComplete(Task<Void> task) {
            zzyy zzyyVar;
            ConnectionResult connectionResult;
            Map map;
            zzyy.this.zzaMk.lock();
            try {
                if (zzyy.this.zzaMz) {
                    if (task.isSuccessful()) {
                        zzyy.this.zzaMA = new ArrayMap(zzyy.this.zzaMq.size());
                        for (zzyx zzyxVar : zzyy.this.zzaMq.values()) {
                            zzyy.this.zzaMA.put(zzyxVar.getApiKey(), ConnectionResult.zzaJO);
                        }
                    } else {
                        if (task.getException() instanceof com.google.android.gms.common.api.zzb) {
                            com.google.android.gms.common.api.zzb zzbVar = (com.google.android.gms.common.api.zzb) task.getException();
                            if (zzyy.this.zzaMx) {
                                zzyy.this.zzaMA = new ArrayMap(zzyy.this.zzaMq.size());
                                for (zzyx zzyxVar2 : zzyy.this.zzaMq.values()) {
                                    Object apiKey = zzyxVar2.getApiKey();
                                    ConnectionResult zza = zzbVar.zza(zzyxVar2);
                                    if (zzyy.this.zza(zzyxVar2, zza)) {
                                        map = zzyy.this.zzaMA;
                                        zza = new ConnectionResult(16);
                                    } else {
                                        map = zzyy.this.zzaMA;
                                    }
                                    map.put(apiKey, zza);
                                }
                            } else {
                                zzyy.this.zzaMA = zzbVar.zzwV();
                            }
                            zzyyVar = zzyy.this;
                            connectionResult = zzyy.this.zzxJ();
                        } else {
                            Log.e("ConnectionlessGAC", "Unexpected availability exception", task.getException());
                            zzyy.this.zzaMA = Collections.emptyMap();
                            zzyyVar = zzyy.this;
                            connectionResult = new ConnectionResult(8);
                        }
                        zzyyVar.zzaMD = connectionResult;
                    }
                    if (zzyy.this.zzaMB != null) {
                        zzyy.this.zzaMA.putAll(zzyy.this.zzaMB);
                        zzyy.this.zzaMD = zzyy.this.zzxJ();
                    }
                    if (zzyy.this.zzaMD == null) {
                        zzyy.this.zzxH();
                        zzyy.this.zzxI();
                    } else {
                        zzyy.this.zzaMz = false;
                        zzyy.this.zzaMt.zzc(zzyy.this.zzaMD);
                    }
                    zzyy.this.zzaMv.signalAll();
                }
            } finally {
                zzyy.this.zzaMk.unlock();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class zzb implements OnCompleteListener<Void> {
        private zzaah zzaMF;

        zzb(zzaah zzaahVar) {
            this.zzaMF = zzaahVar;
        }

        void cancel() {
            this.zzaMF.zzqO();
        }

        @Override // com.google.android.gms.tasks.OnCompleteListener
        public void onComplete(Task<Void> task) {
            Map map;
            zzyy.this.zzaMk.lock();
            try {
                if (!zzyy.this.zzaMz) {
                    this.zzaMF.zzqO();
                    return;
                }
                if (task.isSuccessful()) {
                    zzyy.this.zzaMB = new ArrayMap(zzyy.this.zzaMr.size());
                    for (zzyx zzyxVar : zzyy.this.zzaMr.values()) {
                        zzyy.this.zzaMB.put(zzyxVar.getApiKey(), ConnectionResult.zzaJO);
                    }
                } else if (task.getException() instanceof com.google.android.gms.common.api.zzb) {
                    com.google.android.gms.common.api.zzb zzbVar = (com.google.android.gms.common.api.zzb) task.getException();
                    if (zzyy.this.zzaMx) {
                        zzyy.this.zzaMB = new ArrayMap(zzyy.this.zzaMr.size());
                        for (zzyx zzyxVar2 : zzyy.this.zzaMr.values()) {
                            Object apiKey = zzyxVar2.getApiKey();
                            ConnectionResult zza = zzbVar.zza(zzyxVar2);
                            if (zzyy.this.zza(zzyxVar2, zza)) {
                                map = zzyy.this.zzaMB;
                                zza = new ConnectionResult(16);
                            } else {
                                map = zzyy.this.zzaMB;
                            }
                            map.put(apiKey, zza);
                        }
                    } else {
                        zzyy.this.zzaMB = zzbVar.zzwV();
                    }
                } else {
                    Log.e("ConnectionlessGAC", "Unexpected availability exception", task.getException());
                    zzyy.this.zzaMB = Collections.emptyMap();
                }
                if (zzyy.this.isConnected()) {
                    zzyy.this.zzaMA.putAll(zzyy.this.zzaMB);
                    if (zzyy.this.zzxJ() == null) {
                        zzyy.this.zzxH();
                        zzyy.this.zzxI();
                        zzyy.this.zzaMv.signalAll();
                    }
                }
                this.zzaMF.zzqO();
            } finally {
                zzyy.this.zzaMk.unlock();
            }
        }
    }

    public zzyy(Context context, Lock lock, Looper looper, GoogleApiAvailabilityLight googleApiAvailabilityLight, Map<Api.zzc<?>, Api.zze> map, com.google.android.gms.common.internal.zzg zzgVar, Map<Api<?>, Boolean> map2, Api.zza<? extends zzbgc, zzbgd> zzaVar, ArrayList<zzyu> arrayList, zzzh zzzhVar, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        this.zzaMk = lock;
        this.zzrD = looper;
        this.zzaMv = lock.newCondition();
        this.zzaMu = googleApiAvailabilityLight;
        this.zzaMt = zzzhVar;
        this.zzaMs = map2;
        this.zzaMp = zzgVar;
        this.zzaMw = z;
        HashMap hashMap = new HashMap();
        for (Api<?> api : map2.keySet()) {
            hashMap.put(api.zzwS(), api);
        }
        HashMap hashMap2 = new HashMap();
        Iterator<zzyu> it = arrayList.iterator();
        while (it.hasNext()) {
            zzyu next = it.next();
            hashMap2.put(next.zzaHI, next);
        }
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = true;
        boolean z8 = false;
        for (Map.Entry<Api.zzc<?>, Api.zze> entry : map.entrySet()) {
            Api api2 = (Api) hashMap.get(entry.getKey());
            Api.zze value = entry.getValue();
            if (value.zzwT()) {
                z4 = z7;
                if (this.zzaMs.get(api2).booleanValue()) {
                    z3 = z8;
                    z2 = true;
                } else {
                    z2 = true;
                    z3 = true;
                }
            } else {
                z2 = z6;
                z3 = z8;
                z4 = false;
            }
            zzyx<?> zzyxVar = new zzyx<>(context, api2, looper, value, (zzyu) hashMap2.get(api2), zzgVar, zzaVar);
            this.zzaMq.put(entry.getKey(), zzyxVar);
            if (value.zzqB()) {
                this.zzaMr.put(entry.getKey(), zzyxVar);
            }
            z6 = z2;
            z8 = z3;
            z7 = z4;
        }
        if (z6 && !z7 && !z8) {
            z5 = true;
        }
        this.zzaMx = z5;
        this.zzaKC = zzzl.zzyi();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean zza(zzyx<?> zzyxVar, ConnectionResult connectionResult) {
        return !connectionResult.isSuccess() && !connectionResult.hasResolution() && this.zzaMs.get(zzyxVar.getApi()).booleanValue() && zzyxVar.zzxG().zzwT() && this.zzaMu.isUserResolvableError(connectionResult.getErrorCode());
    }

    private ConnectionResult zzb(Api.zzc<?> zzcVar) {
        this.zzaMk.lock();
        try {
            zzyx<?> zzyxVar = this.zzaMq.get(zzcVar);
            if (this.zzaMA == null || zzyxVar == null) {
                this.zzaMk.unlock();
                return null;
            }
            return this.zzaMA.get(zzyxVar.getApiKey());
        } finally {
            this.zzaMk.unlock();
        }
    }

    private <T extends zzyr.zza<? extends Result, ? extends Api.zzb>> boolean zzd(T t) {
        Api.zzc<?> zzwS = t.zzwS();
        ConnectionResult zzb2 = zzb(zzwS);
        if (zzb2 == null || zzb2.getErrorCode() != 4) {
            return false;
        }
        t.zzP(new Status(4, null, this.zzaKC.zza(this.zzaMq.get(zzwS).getApiKey(), this.zzaMt.getSessionId())));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzxH() {
        if (this.zzaMp == null) {
            this.zzaMt.zzaNu = Collections.emptySet();
            return;
        }
        HashSet hashSet = new HashSet(this.zzaMp.zzzF());
        Map<Api<?>, zzg.zza> zzzH = this.zzaMp.zzzH();
        for (Api<?> api : zzzH.keySet()) {
            ConnectionResult connectionResult = getConnectionResult(api);
            if (connectionResult != null && connectionResult.isSuccess()) {
                hashSet.addAll(zzzH.get(api).zzamH);
            }
        }
        this.zzaMt.zzaNu = hashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzxI() {
        while (!this.zzaMy.isEmpty()) {
            zzb((zzyy) this.zzaMy.remove());
        }
        this.zzaMt.zzu((Bundle) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ConnectionResult zzxJ() {
        ConnectionResult connectionResult = null;
        ConnectionResult connectionResult2 = null;
        int i = 0;
        int i2 = 0;
        for (zzyx<?> zzyxVar : this.zzaMq.values()) {
            Api<?> api = zzyxVar.getApi();
            ConnectionResult connectionResult3 = this.zzaMA.get(zzyxVar.getApiKey());
            if (!connectionResult3.isSuccess() && (!this.zzaMs.get(api).booleanValue() || connectionResult3.hasResolution() || this.zzaMu.isUserResolvableError(connectionResult3.getErrorCode()))) {
                if (connectionResult3.getErrorCode() == 4 && this.zzaMw) {
                    int priority = api.zzwQ().getPriority();
                    if (connectionResult2 == null || i2 > priority) {
                        connectionResult2 = connectionResult3;
                        i2 = priority;
                    }
                } else {
                    int priority2 = api.zzwQ().getPriority();
                    if (connectionResult == null || i > priority2) {
                        connectionResult = connectionResult3;
                        i = priority2;
                    }
                }
            }
        }
        return (connectionResult == null || connectionResult2 == null || i <= i2) ? connectionResult : connectionResult2;
    }

    @Override // com.google.android.gms.internal.zzzq
    public ConnectionResult blockingConnect() {
        connect();
        while (isConnecting()) {
            try {
                this.zzaMv.await();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return new ConnectionResult(15, null);
            }
        }
        if (isConnected()) {
            return ConnectionResult.zzaJO;
        }
        ConnectionResult connectionResult = this.zzaMD;
        return connectionResult != null ? connectionResult : new ConnectionResult(13, null);
    }

    @Override // com.google.android.gms.internal.zzzq
    public ConnectionResult blockingConnect(long j, TimeUnit timeUnit) {
        connect();
        long nanos = timeUnit.toNanos(j);
        while (isConnecting()) {
            if (nanos <= 0) {
                disconnect();
                return new ConnectionResult(14, null);
            }
            try {
                nanos = this.zzaMv.awaitNanos(nanos);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return new ConnectionResult(15, null);
            }
            Thread.currentThread().interrupt();
            return new ConnectionResult(15, null);
        }
        if (isConnected()) {
            return ConnectionResult.zzaJO;
        }
        ConnectionResult connectionResult = this.zzaMD;
        return connectionResult != null ? connectionResult : new ConnectionResult(13, null);
    }

    @Override // com.google.android.gms.internal.zzzq
    public void connect() {
        this.zzaMk.lock();
        try {
            if (this.zzaMz) {
                return;
            }
            this.zzaMz = true;
            this.zzaMA = null;
            this.zzaMB = null;
            this.zzaMC = null;
            this.zzaMD = null;
            this.zzaKC.zzxj();
            this.zzaKC.zza(this.zzaMq.values()).addOnCompleteListener(new zzabv(this.zzrD), new zza());
        } finally {
            this.zzaMk.unlock();
        }
    }

    @Override // com.google.android.gms.internal.zzzq
    public void disconnect() {
        this.zzaMk.lock();
        try {
            this.zzaMz = false;
            this.zzaMA = null;
            this.zzaMB = null;
            if (this.zzaMC != null) {
                this.zzaMC.cancel();
                this.zzaMC = null;
            }
            this.zzaMD = null;
            while (!this.zzaMy.isEmpty()) {
                zzyr.zza<?, ?> remove = this.zzaMy.remove();
                remove.zza((zzaar.zzb) null);
                remove.cancel();
            }
            this.zzaMv.signalAll();
        } finally {
            this.zzaMk.unlock();
        }
    }

    @Override // com.google.android.gms.internal.zzzq
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    public ConnectionResult getConnectionResult(Api<?> api) {
        return zzb(api.zzwS());
    }

    @Override // com.google.android.gms.internal.zzzq
    public boolean isConnected() {
        boolean z;
        this.zzaMk.lock();
        try {
            if (this.zzaMA != null) {
                if (this.zzaMD == null) {
                    z = true;
                    return z;
                }
            }
            z = false;
            return z;
        } finally {
            this.zzaMk.unlock();
        }
    }

    @Override // com.google.android.gms.internal.zzzq
    public boolean isConnecting() {
        boolean z;
        this.zzaMk.lock();
        try {
            if (this.zzaMA == null) {
                if (this.zzaMz) {
                    z = true;
                    return z;
                }
            }
            z = false;
            return z;
        } finally {
            this.zzaMk.unlock();
        }
    }

    @Override // com.google.android.gms.internal.zzzq
    public <A extends Api.zzb, R extends Result, T extends zzyr.zza<R, A>> T zza(T t) {
        if (this.zzaMw && zzd((zzyy) t)) {
            return t;
        }
        if (isConnected()) {
            this.zzaMt.zzaNz.zzb(t);
            return (T) this.zzaMq.get(t.zzwS()).doRead(t);
        }
        this.zzaMy.add(t);
        return t;
    }

    @Override // com.google.android.gms.internal.zzzq
    public boolean zza(zzaah zzaahVar) {
        this.zzaMk.lock();
        try {
            if (!this.zzaMz || zzxz()) {
                this.zzaMk.unlock();
                return false;
            }
            this.zzaKC.zzxj();
            this.zzaMC = new zzb(zzaahVar);
            this.zzaKC.zza(this.zzaMr.values()).addOnCompleteListener(new zzabv(this.zzrD), this.zzaMC);
            this.zzaMk.unlock();
            return true;
        } catch (Throwable th) {
            this.zzaMk.unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.zzzq
    public <A extends Api.zzb, T extends zzyr.zza<? extends Result, A>> T zzb(T t) {
        Api.zzc<A> zzwS = t.zzwS();
        if (this.zzaMw && zzd((zzyy) t)) {
            return t;
        }
        this.zzaMt.zzaNz.zzb(t);
        return (T) this.zzaMq.get(zzwS).doWrite((zzyx<?>) t);
    }

    @Override // com.google.android.gms.internal.zzzq
    public void zzxa() {
        this.zzaMk.lock();
        try {
            this.zzaKC.zzxa();
            if (this.zzaMC != null) {
                this.zzaMC.cancel();
                this.zzaMC = null;
            }
            if (this.zzaMB == null) {
                this.zzaMB = new ArrayMap(this.zzaMr.size());
            }
            ConnectionResult connectionResult = new ConnectionResult(4);
            for (zzyx<?> zzyxVar : this.zzaMr.values()) {
                this.zzaMB.put(zzyxVar.getApiKey(), connectionResult);
            }
            if (this.zzaMA != null) {
                this.zzaMA.putAll(this.zzaMB);
            }
        } finally {
            this.zzaMk.unlock();
        }
    }

    @Override // com.google.android.gms.internal.zzzq
    public void zzxy() {
    }

    public boolean zzxz() {
        this.zzaMk.lock();
        try {
            if (this.zzaMz && this.zzaMw) {
                for (Api.zzc<?> zzcVar : this.zzaMr.keySet()) {
                    ConnectionResult zzb2 = zzb(zzcVar);
                    if (zzb2 != null) {
                        if (!zzb2.isSuccess()) {
                        }
                    }
                }
                this.zzaMk.unlock();
                return true;
            }
            return false;
        } finally {
            this.zzaMk.unlock();
        }
    }
}
