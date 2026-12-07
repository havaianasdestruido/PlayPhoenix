package com.google.android.gms.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.zzm;
import com.google.android.gms.internal.zzaar;
import com.google.android.gms.internal.zzyr;
import com.google.android.gms.internal.zzzn;
import com.google.android.gms.internal.zzzq;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;

/* loaded from: classes.dex */
public final class zzzh extends GoogleApiClient implements zzzq.zza {
    private final Context mContext;
    private final int zzaKQ;
    private final GoogleApiAvailability zzaKS;
    final Api.zza<? extends zzbgc, zzbgd> zzaKT;
    private boolean zzaKW;
    private final Lock zzaMk;
    final com.google.android.gms.common.internal.zzg zzaMp;
    final Map<Api<?>, Boolean> zzaMs;
    private final com.google.android.gms.common.internal.zzm zzaNm;
    private volatile boolean zzaNo;
    private final zza zzaNr;
    zzzn zzaNs;
    final Map<Api.zzc<?>, Api.zze> zzaNt;
    private final ArrayList<zzyu> zzaNw;
    private Integer zzaNx;
    final zzaar zzaNz;
    private final Looper zzrD;
    private zzzq zzaNn = null;
    final Queue<zzyr.zza<?, ?>> zzaMy = new LinkedList();
    private long zzaNp = 120000;
    private long zzaNq = 5000;
    Set<Scope> zzaNu = new HashSet();
    private final zzzx zzaNv = new zzzx();
    Set<zzaaq> zzaNy = null;
    private final zzm.zza zzaNA = new zzm.zza() { // from class: com.google.android.gms.internal.zzzh.1
        @Override // com.google.android.gms.common.internal.zzm.zza
        public boolean isConnected() {
            return zzzh.this.isConnected();
        }

        @Override // com.google.android.gms.common.internal.zzm.zza
        public Bundle zzwi() {
            return null;
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class zza extends Handler {
        zza(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                zzzh.this.zzxZ();
            } else if (i == 2) {
                zzzh.this.resume();
            } else {
                int i2 = message.what;
                StringBuilder sb = new StringBuilder(31);
                sb.append("Unknown message id: ");
                sb.append(i2);
                Log.w("GoogleApiClientImpl", sb.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class zzb extends zzzn.zza {
        private WeakReference<zzzh> zzaNF;

        zzb(zzzh zzzhVar) {
            this.zzaNF = new WeakReference<>(zzzhVar);
        }

        @Override // com.google.android.gms.internal.zzzn.zza
        public void zzxq() {
            zzzh zzzhVar = this.zzaNF.get();
            if (zzzhVar == null) {
                return;
            }
            zzzhVar.resume();
        }
    }

    public zzzh(Context context, Lock lock, Looper looper, com.google.android.gms.common.internal.zzg zzgVar, GoogleApiAvailability googleApiAvailability, Api.zza<? extends zzbgc, zzbgd> zzaVar, Map<Api<?>, Boolean> map, List<GoogleApiClient.ConnectionCallbacks> list, List<GoogleApiClient.OnConnectionFailedListener> list2, Map<Api.zzc<?>, Api.zze> map2, int i, int i2, ArrayList<zzyu> arrayList, boolean z) {
        this.zzaNx = null;
        this.mContext = context;
        this.zzaMk = lock;
        this.zzaKW = z;
        this.zzaNm = new com.google.android.gms.common.internal.zzm(looper, this.zzaNA);
        this.zzrD = looper;
        this.zzaNr = new zza(looper);
        this.zzaKS = googleApiAvailability;
        this.zzaKQ = i;
        if (i >= 0) {
            this.zzaNx = Integer.valueOf(i2);
        }
        this.zzaMs = map;
        this.zzaNt = map2;
        this.zzaNw = arrayList;
        this.zzaNz = new zzaar(this.zzaNt);
        for (GoogleApiClient.ConnectionCallbacks connectionCallbacks : list) {
            this.zzaNm.registerConnectionCallbacks(connectionCallbacks);
        }
        for (GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener : list2) {
            this.zzaNm.registerConnectionFailedListener(onConnectionFailedListener);
        }
        this.zzaMp = zzgVar;
        this.zzaKT = zzaVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resume() {
        this.zzaMk.lock();
        try {
            if (isResuming()) {
                zzxY();
            }
        } finally {
            this.zzaMk.unlock();
        }
    }

    public static int zza(Iterable<Api.zze> iterable, boolean z) {
        boolean z2 = false;
        boolean z3 = false;
        for (Api.zze zzeVar : iterable) {
            if (zzeVar.zzqB()) {
                z2 = true;
            }
            if (zzeVar.zzqP()) {
                z3 = true;
            }
        }
        if (z2) {
            return (z3 && z) ? 2 : 1;
        }
        return 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zza(final GoogleApiClient googleApiClient, final zzaal zzaalVar, final boolean z) {
        zzabf.zzaSO.zzi(googleApiClient).setResultCallback(new ResultCallback<Status>() { // from class: com.google.android.gms.internal.zzzh.4
            @Override // com.google.android.gms.common.api.ResultCallback
            /* renamed from: zzx */
            public void onResult(Status status) {
                com.google.android.gms.auth.api.signin.internal.zzn.zzaw(zzzh.this.mContext).zzrb();
                if (status.isSuccess() && zzzh.this.isConnected()) {
                    zzzh.this.reconnect();
                }
                zzaalVar.zzb((zzaal) status);
                if (z) {
                    googleApiClient.disconnect();
                }
            }
        });
    }

    private void zzfH(int i) {
        Integer num = this.zzaNx;
        if (num == null) {
            this.zzaNx = Integer.valueOf(i);
        } else if (num.intValue() != i) {
            String valueOf = String.valueOf(zzfI(i));
            String valueOf2 = String.valueOf(zzfI(this.zzaNx.intValue()));
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 51 + String.valueOf(valueOf2).length());
            sb.append("Cannot use sign-in mode: ");
            sb.append(valueOf);
            sb.append(". Mode was already set to ");
            sb.append(valueOf2);
            throw new IllegalStateException(sb.toString());
        }
        if (this.zzaNn != null) {
            return;
        }
        boolean z = false;
        boolean z2 = false;
        for (Api.zze zzeVar : this.zzaNt.values()) {
            if (zzeVar.zzqB()) {
                z = true;
            }
            if (zzeVar.zzqP()) {
                z2 = true;
            }
        }
        int intValue = this.zzaNx.intValue();
        if (intValue != 1) {
            if (intValue == 2 && z) {
                if (this.zzaKW) {
                    this.zzaNn = new zzyy(this.mContext, this.zzaMk, this.zzrD, this.zzaKS, this.zzaNt, this.zzaMp, this.zzaMs, this.zzaKT, this.zzaNw, this, true);
                    return;
                } else {
                    this.zzaNn = zzyw.zza(this.mContext, this, this.zzaMk, this.zzrD, this.zzaKS, this.zzaNt, this.zzaMp, this.zzaMs, this.zzaKT, this.zzaNw);
                    return;
                }
            }
        } else if (!z) {
            throw new IllegalStateException("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
        } else {
            if (z2) {
                throw new IllegalStateException("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
        }
        this.zzaNn = (!this.zzaKW || z2) ? new zzzj(this.mContext, this, this.zzaMk, this.zzrD, this.zzaKS, this.zzaNt, this.zzaMp, this.zzaMs, this.zzaKT, this.zzaNw, this) : new zzyy(this.mContext, this.zzaMk, this.zzrD, this.zzaKS, this.zzaNt, this.zzaMp, this.zzaMs, this.zzaKT, this.zzaNw, this, false);
    }

    static String zzfI(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "UNKNOWN" : "SIGN_IN_MODE_NONE" : "SIGN_IN_MODE_OPTIONAL" : "SIGN_IN_MODE_REQUIRED";
    }

    private void zzxY() {
        this.zzaNm.zzzS();
        this.zzaNn.connect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzxZ() {
        this.zzaMk.lock();
        try {
            if (zzyb()) {
                zzxY();
            }
        } finally {
            this.zzaMk.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public ConnectionResult blockingConnect() {
        boolean z = true;
        com.google.android.gms.common.internal.zzac.zza(Looper.myLooper() != Looper.getMainLooper(), "blockingConnect must not be called on the UI thread");
        this.zzaMk.lock();
        try {
            if (this.zzaKQ >= 0) {
                if (this.zzaNx == null) {
                    z = false;
                }
                com.google.android.gms.common.internal.zzac.zza(z, "Sign-in mode should have been set explicitly by auto-manage.");
            } else if (this.zzaNx == null) {
                this.zzaNx = Integer.valueOf(zza(this.zzaNt.values(), false));
            } else if (this.zzaNx.intValue() == 2) {
                throw new IllegalStateException("Cannot call blockingConnect() when sign-in mode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            zzfH(this.zzaNx.intValue());
            this.zzaNm.zzzS();
            return this.zzaNn.blockingConnect();
        } finally {
            this.zzaMk.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public ConnectionResult blockingConnect(long j, TimeUnit timeUnit) {
        com.google.android.gms.common.internal.zzac.zza(Looper.myLooper() != Looper.getMainLooper(), "blockingConnect must not be called on the UI thread");
        com.google.android.gms.common.internal.zzac.zzb(timeUnit, "TimeUnit must not be null");
        this.zzaMk.lock();
        try {
            if (this.zzaNx == null) {
                this.zzaNx = Integer.valueOf(zza(this.zzaNt.values(), false));
            } else if (this.zzaNx.intValue() == 2) {
                throw new IllegalStateException("Cannot call blockingConnect() when sign-in mode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            zzfH(this.zzaNx.intValue());
            this.zzaNm.zzzS();
            return this.zzaNn.blockingConnect(j, timeUnit);
        } finally {
            this.zzaMk.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public PendingResult<Status> clearDefaultAccountAndReconnect() {
        com.google.android.gms.common.internal.zzac.zza(isConnected(), "GoogleApiClient is not connected yet.");
        com.google.android.gms.common.internal.zzac.zza(this.zzaNx.intValue() != 2, "Cannot use clearDefaultAccountAndReconnect with GOOGLE_SIGN_IN_API");
        final zzaal zzaalVar = new zzaal(this);
        if (this.zzaNt.containsKey(zzabf.zzaiF)) {
            zza(this, zzaalVar, false);
        } else {
            final AtomicReference atomicReference = new AtomicReference();
            GoogleApiClient build = new GoogleApiClient.Builder(this.mContext).addApi(zzabf.API).addConnectionCallbacks(new GoogleApiClient.ConnectionCallbacks() { // from class: com.google.android.gms.internal.zzzh.2
                @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
                public void onConnected(Bundle bundle) {
                    zzzh.this.zza((GoogleApiClient) atomicReference.get(), zzaalVar, true);
                }

                @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
                public void onConnectionSuspended(int i) {
                }
            }).addOnConnectionFailedListener(new GoogleApiClient.OnConnectionFailedListener() { // from class: com.google.android.gms.internal.zzzh.3
                @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
                public void onConnectionFailed(ConnectionResult connectionResult) {
                    zzaalVar.zzb((zzaal) new Status(8));
                }
            }).setHandler(this.zzaNr).build();
            atomicReference.set(build);
            build.connect();
        }
        return zzaalVar;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void connect() {
        this.zzaMk.lock();
        try {
            if (this.zzaKQ >= 0) {
                com.google.android.gms.common.internal.zzac.zza(this.zzaNx != null, "Sign-in mode should have been set explicitly by auto-manage.");
            } else if (this.zzaNx == null) {
                this.zzaNx = Integer.valueOf(zza(this.zzaNt.values(), false));
            } else if (this.zzaNx.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            connect(this.zzaNx.intValue());
        } finally {
            this.zzaMk.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void connect(int i) {
        this.zzaMk.lock();
        boolean z = true;
        if (i != 3 && i != 1 && i != 2) {
            z = false;
        }
        try {
            StringBuilder sb = new StringBuilder(33);
            sb.append("Illegal sign-in mode: ");
            sb.append(i);
            com.google.android.gms.common.internal.zzac.zzb(z, sb.toString());
            zzfH(i);
            zzxY();
        } finally {
            this.zzaMk.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void disconnect() {
        this.zzaMk.lock();
        try {
            this.zzaNz.release();
            if (this.zzaNn != null) {
                this.zzaNn.disconnect();
            }
            this.zzaNv.release();
            for (zzyr.zza<?, ?> zzaVar : this.zzaMy) {
                zzaVar.zza((zzaar.zzb) null);
                zzaVar.cancel();
            }
            this.zzaMy.clear();
            if (this.zzaNn == null) {
                return;
            }
            zzyb();
            this.zzaNm.zzzR();
        } finally {
            this.zzaMk.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mContext=").println(this.mContext);
        printWriter.append((CharSequence) str).append("mResuming=").print(this.zzaNo);
        printWriter.append(" mWorkQueue.size()=").print(this.zzaMy.size());
        this.zzaNz.dump(printWriter);
        zzzq zzzqVar = this.zzaNn;
        if (zzzqVar != null) {
            zzzqVar.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public Context getContext() {
        return this.mContext;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public Looper getLooper() {
        return this.zzrD;
    }

    public int getSessionId() {
        return System.identityHashCode(this);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public boolean isConnected() {
        zzzq zzzqVar = this.zzaNn;
        return zzzqVar != null && zzzqVar.isConnected();
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public boolean isConnecting() {
        zzzq zzzqVar = this.zzaNn;
        return zzzqVar != null && zzzqVar.isConnecting();
    }

    boolean isResuming() {
        return this.zzaNo;
    }

    public void reconnect() {
        disconnect();
        connect();
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void registerConnectionCallbacks(GoogleApiClient.ConnectionCallbacks connectionCallbacks) {
        this.zzaNm.registerConnectionCallbacks(connectionCallbacks);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void registerConnectionFailedListener(GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        this.zzaNm.registerConnectionFailedListener(onConnectionFailedListener);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void unregisterConnectionCallbacks(GoogleApiClient.ConnectionCallbacks connectionCallbacks) {
        this.zzaNm.unregisterConnectionCallbacks(connectionCallbacks);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void unregisterConnectionFailedListener(GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        this.zzaNm.unregisterConnectionFailedListener(onConnectionFailedListener);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public <C extends Api.zze> C zza(Api.zzc<C> zzcVar) {
        C c = (C) this.zzaNt.get(zzcVar);
        com.google.android.gms.common.internal.zzac.zzb(c, "Appropriate Api was not requested.");
        return c;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public <A extends Api.zzb, R extends Result, T extends zzyr.zza<R, A>> T zza(T t) {
        com.google.android.gms.common.internal.zzac.zzb(t.zzwS() != null, "This task can not be enqueued (it's probably a Batch or malformed)");
        boolean containsKey = this.zzaNt.containsKey(t.zzwS());
        String name = t.getApi() != null ? t.getApi().getName() : "the API";
        StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 65);
        sb.append("GoogleApiClient is not configured to use ");
        sb.append(name);
        sb.append(" required for this call.");
        com.google.android.gms.common.internal.zzac.zzb(containsKey, sb.toString());
        this.zzaMk.lock();
        try {
            if (this.zzaNn == null) {
                this.zzaMy.add(t);
            } else {
                t = (T) this.zzaNn.zza((zzzq) t);
            }
            return t;
        } finally {
            this.zzaMk.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void zza(zzaaq zzaaqVar) {
        this.zzaMk.lock();
        try {
            if (this.zzaNy == null) {
                this.zzaNy = new HashSet();
            }
            this.zzaNy.add(zzaaqVar);
        } finally {
            this.zzaMk.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public boolean zza(zzaah zzaahVar) {
        zzzq zzzqVar = this.zzaNn;
        return zzzqVar != null && zzzqVar.zza(zzaahVar);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public <A extends Api.zzb, T extends zzyr.zza<? extends Result, A>> T zzb(T t) {
        com.google.android.gms.common.internal.zzac.zzb(t.zzwS() != null, "This task can not be executed (it's probably a Batch or malformed)");
        boolean containsKey = this.zzaNt.containsKey(t.zzwS());
        String name = t.getApi() != null ? t.getApi().getName() : "the API";
        StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 65);
        sb.append("GoogleApiClient is not configured to use ");
        sb.append(name);
        sb.append(" required for this call.");
        com.google.android.gms.common.internal.zzac.zzb(containsKey, sb.toString());
        this.zzaMk.lock();
        try {
            if (this.zzaNn != null) {
                if (isResuming()) {
                    this.zzaMy.add(t);
                    while (!this.zzaMy.isEmpty()) {
                        zzyr.zza<?, ?> remove = this.zzaMy.remove();
                        this.zzaNz.zzb(remove);
                        remove.zzP(Status.zzaLe);
                    }
                } else {
                    t = (T) this.zzaNn.zzb(t);
                }
                return t;
            }
            throw new IllegalStateException("GoogleApiClient is not connected yet.");
        } finally {
            this.zzaMk.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void zzb(zzaaq zzaaqVar) {
        String str = null;
        Exception exc = null;
        this.zzaMk.lock();
        try {
            if (this.zzaNy == null) {
                str = "Attempted to remove pending transform when no transforms are registered.";
                exc = new Exception();
            } else if (this.zzaNy.remove(zzaaqVar)) {
                if (!zzyc()) {
                    this.zzaNn.zzxy();
                }
            } else {
                str = "Failed to remove pending transform - this may lead to memory leaks!";
                exc = new Exception();
            }
            Log.wtf("GoogleApiClientImpl", str, exc);
        } finally {
            this.zzaMk.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <C extends Api.zze> C zzc(Api.zzc<?> zzcVar) {
        C c = (C) this.zzaNt.get(zzcVar);
        com.google.android.gms.common.internal.zzac.zzb(c, "Appropriate Api was not requested.");
        return c;
    }

    @Override // com.google.android.gms.internal.zzzq.zza
    public void zzc(ConnectionResult connectionResult) {
        if (!this.zzaKS.isPlayServicesPossiblyUpdating(this.mContext, connectionResult.getErrorCode())) {
            zzyb();
        }
        if (isResuming()) {
            return;
        }
        this.zzaNm.zzn(connectionResult);
        this.zzaNm.zzzR();
    }

    @Override // com.google.android.gms.internal.zzzq.zza
    public void zzf(int i, boolean z) {
        if (i == 1 && !z) {
            zzya();
        }
        this.zzaNz.zzyS();
        this.zzaNm.zzfZ(i);
        this.zzaNm.zzzR();
        if (i == 2) {
            zzxY();
        }
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public <L> zzzw<L> zzu(L l) {
        this.zzaMk.lock();
        try {
            return this.zzaNv.zzb(l, this.zzrD);
        } finally {
            this.zzaMk.unlock();
        }
    }

    @Override // com.google.android.gms.internal.zzzq.zza
    public void zzu(Bundle bundle) {
        while (!this.zzaMy.isEmpty()) {
            zzb((zzzh) this.zzaMy.remove());
        }
        this.zzaNm.zzw(bundle);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public void zzxa() {
        zzzq zzzqVar = this.zzaNn;
        if (zzzqVar != null) {
            zzzqVar.zzxa();
        }
    }

    void zzya() {
        if (isResuming()) {
            return;
        }
        this.zzaNo = true;
        if (this.zzaNs == null) {
            this.zzaNs = this.zzaKS.zza(this.mContext.getApplicationContext(), new zzb(this));
        }
        zza zzaVar = this.zzaNr;
        zzaVar.sendMessageDelayed(zzaVar.obtainMessage(1), this.zzaNp);
        zza zzaVar2 = this.zzaNr;
        zzaVar2.sendMessageDelayed(zzaVar2.obtainMessage(2), this.zzaNq);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean zzyb() {
        if (isResuming()) {
            this.zzaNo = false;
            this.zzaNr.removeMessages(2);
            this.zzaNr.removeMessages(1);
            zzzn zzznVar = this.zzaNs;
            if (zzznVar != null) {
                zzznVar.unregister();
                this.zzaNs = null;
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean zzyc() {
        this.zzaMk.lock();
        try {
            if (this.zzaNy != null) {
                return !this.zzaNy.isEmpty();
            }
            this.zzaMk.unlock();
            return false;
        } finally {
            this.zzaMk.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String zzyd() {
        StringWriter stringWriter = new StringWriter();
        dump("", null, new PrintWriter(stringWriter), null);
        return stringWriter.toString();
    }
}
