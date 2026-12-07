package com.google.android.gms.internal;

import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.zzf;
import com.google.android.gms.internal.zzaai;
import com.google.android.gms.internal.zzyl;
import com.google.android.gms.internal.zzyq;
import com.google.android.gms.internal.zzyr;
import com.google.android.gms.internal.zzzw;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class zzzl implements Handler.Callback {
    private static zzzl zzaNT;
    private final Context mContext;
    private final Handler mHandler;
    private final GoogleApiAvailability zzaKS;
    public static final Status zzaNQ = new Status(4, "Sign-out occurred while this API call was in progress.");
    private static final Status zzaNR = new Status(4, "The user must be signed in to make this API call.");
    private static final Object zzuq = new Object();
    private long zzaNq = 5000;
    private long zzaNp = 120000;
    private long zzaNS = 10000;
    private int zzaNU = -1;
    private final AtomicInteger zzaNV = new AtomicInteger(1);
    private final AtomicInteger zzaNW = new AtomicInteger(0);
    private final Map<zzyn<?>, zza<?>> zzaMq = new ConcurrentHashMap(5, 0.75f, 1);
    private zzza zzaNX = null;
    private final Set<zzyn<?>> zzaNY = new com.google.android.gms.common.util.zza();
    private final Set<zzyn<?>> zzaNZ = new com.google.android.gms.common.util.zza();

    /* loaded from: classes.dex */
    public class zza<O extends Api.ApiOptions> implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener, zzyv {
        private final zzyn<O> zzaKz;
        private final Api.zze zzaMn;
        private boolean zzaNo;
        private final Api.zzb zzaOc;
        private final zzyz zzaOd;
        private final int zzaOg;
        private final zzaai zzaOh;
        private final Queue<zzyl> zzaOb = new LinkedList();
        private final Set<zzyp> zzaOe = new HashSet();
        private final Map<zzzw.zzb<?>, zzaad> zzaOf = new HashMap();
        private ConnectionResult zzaOi = null;

        public zza(com.google.android.gms.common.api.zzd<O> zzdVar) {
            Api.zze buildApiClient = zzdVar.buildApiClient(zzzl.this.mHandler.getLooper(), this);
            this.zzaMn = buildApiClient;
            this.zzaOc = buildApiClient instanceof com.google.android.gms.common.internal.zzal ? ((com.google.android.gms.common.internal.zzal) buildApiClient).zzAh() : buildApiClient;
            this.zzaKz = zzdVar.getApiKey();
            this.zzaOd = new zzyz();
            this.zzaOg = zzdVar.getInstanceId();
            if (this.zzaMn.zzqB()) {
                this.zzaOh = zzdVar.createSignInCoordinator(zzzl.this.mContext, zzzl.this.mHandler);
            } else {
                this.zzaOh = null;
            }
        }

        private void zzb(zzyl zzylVar) {
            zzylVar.zza(this.zzaOd, zzqB());
            try {
                zzylVar.zza(this);
            } catch (DeadObjectException e) {
                onConnectionSuspended(1);
                this.zzaMn.disconnect();
            }
        }

        private void zzj(ConnectionResult connectionResult) {
            for (zzyp zzypVar : this.zzaOe) {
                zzypVar.zza(this.zzaKz, connectionResult);
            }
            this.zzaOe.clear();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void zzyr() {
            zzyv();
            zzj(ConnectionResult.zzaJO);
            zzyx();
            for (zzaad zzaadVar : this.zzaOf.values()) {
                try {
                    zzaadVar.zzaLk.zzb(this.zzaOc, new TaskCompletionSource<>());
                } catch (DeadObjectException e) {
                    onConnectionSuspended(1);
                    this.zzaMn.disconnect();
                } catch (RemoteException e2) {
                }
            }
            zzyt();
            zzyy();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void zzys() {
            zzyv();
            this.zzaNo = true;
            this.zzaOd.zzxM();
            zzzl.this.mHandler.sendMessageDelayed(Message.obtain(zzzl.this.mHandler, 9, this.zzaKz), zzzl.this.zzaNq);
            zzzl.this.mHandler.sendMessageDelayed(Message.obtain(zzzl.this.mHandler, 11, this.zzaKz), zzzl.this.zzaNp);
            zzzl.this.zzaNU = -1;
        }

        private void zzyt() {
            while (this.zzaMn.isConnected() && !this.zzaOb.isEmpty()) {
                zzb(this.zzaOb.remove());
            }
        }

        private void zzyx() {
            if (this.zzaNo) {
                zzzl.this.mHandler.removeMessages(11, this.zzaKz);
                zzzl.this.mHandler.removeMessages(9, this.zzaKz);
                this.zzaNo = false;
            }
        }

        private void zzyy() {
            zzzl.this.mHandler.removeMessages(12, this.zzaKz);
            zzzl.this.mHandler.sendMessageDelayed(zzzl.this.mHandler.obtainMessage(12, this.zzaKz), zzzl.this.zzaNS);
        }

        public void connect() {
            com.google.android.gms.common.internal.zzac.zza(zzzl.this.mHandler);
            if (this.zzaMn.isConnected() || this.zzaMn.isConnecting()) {
                return;
            }
            if (this.zzaMn.zzwT() && zzzl.this.zzaNU != 0) {
                zzzl zzzlVar = zzzl.this;
                zzzlVar.zzaNU = zzzlVar.zzaKS.isGooglePlayServicesAvailable(zzzl.this.mContext);
                if (zzzl.this.zzaNU != 0) {
                    onConnectionFailed(new ConnectionResult(zzzl.this.zzaNU, null));
                    return;
                }
            }
            zzb zzbVar = new zzb(this.zzaMn, this.zzaKz);
            if (this.zzaMn.zzqB()) {
                this.zzaOh.zza(zzbVar);
            }
            this.zzaMn.zza(zzbVar);
        }

        public int getInstanceId() {
            return this.zzaOg;
        }

        boolean isConnected() {
            return this.zzaMn.isConnected();
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
        public void onConnected(Bundle bundle) {
            if (Looper.myLooper() == zzzl.this.mHandler.getLooper()) {
                zzyr();
            } else {
                zzzl.this.mHandler.post(new Runnable() { // from class: com.google.android.gms.internal.zzzl.zza.1
                    @Override // java.lang.Runnable
                    public void run() {
                        zza.this.zzyr();
                    }
                });
            }
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
        public void onConnectionFailed(ConnectionResult connectionResult) {
            com.google.android.gms.common.internal.zzac.zza(zzzl.this.mHandler);
            zzaai zzaaiVar = this.zzaOh;
            if (zzaaiVar != null) {
                zzaaiVar.zzyN();
            }
            zzyv();
            zzzl.this.zzaNU = -1;
            zzj(connectionResult);
            if (connectionResult.getErrorCode() == 4) {
                zzR(zzzl.zzaNR);
            } else if (this.zzaOb.isEmpty()) {
                this.zzaOi = connectionResult;
            } else {
                synchronized (zzzl.zzuq) {
                    if (zzzl.this.zzaNX != null && zzzl.this.zzaNY.contains(this.zzaKz)) {
                        zzzl.this.zzaNX.zzb(connectionResult, this.zzaOg);
                    } else if (zzzl.this.zzc(connectionResult, this.zzaOg)) {
                    } else {
                        if (connectionResult.getErrorCode() == 18) {
                            this.zzaNo = true;
                        }
                        if (this.zzaNo) {
                            zzzl.this.mHandler.sendMessageDelayed(Message.obtain(zzzl.this.mHandler, 9, this.zzaKz), zzzl.this.zzaNq);
                            return;
                        }
                        String valueOf = String.valueOf(this.zzaKz.zzxi());
                        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 38);
                        sb.append("API: ");
                        sb.append(valueOf);
                        sb.append(" is not available on this device.");
                        zzR(new Status(17, sb.toString()));
                    }
                }
            }
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
        public void onConnectionSuspended(int i) {
            if (Looper.myLooper() == zzzl.this.mHandler.getLooper()) {
                zzys();
            } else {
                zzzl.this.mHandler.post(new Runnable() { // from class: com.google.android.gms.internal.zzzl.zza.2
                    @Override // java.lang.Runnable
                    public void run() {
                        zza.this.zzys();
                    }
                });
            }
        }

        public void resume() {
            com.google.android.gms.common.internal.zzac.zza(zzzl.this.mHandler);
            if (this.zzaNo) {
                connect();
            }
        }

        public void signOut() {
            com.google.android.gms.common.internal.zzac.zza(zzzl.this.mHandler);
            zzR(zzzl.zzaNQ);
            this.zzaOd.zzxL();
            for (zzzw.zzb<?> zzbVar : this.zzaOf.keySet()) {
                zza(new zzyl.zze(zzbVar, new TaskCompletionSource()));
            }
            zzj(new ConnectionResult(4));
            this.zzaMn.disconnect();
        }

        public void zzR(Status status) {
            com.google.android.gms.common.internal.zzac.zza(zzzl.this.mHandler);
            for (zzyl zzylVar : this.zzaOb) {
                zzylVar.zzN(status);
            }
            this.zzaOb.clear();
        }

        @Override // com.google.android.gms.internal.zzyv
        public void zza(final ConnectionResult connectionResult, Api<?> api, boolean z) {
            if (Looper.myLooper() == zzzl.this.mHandler.getLooper()) {
                onConnectionFailed(connectionResult);
            } else {
                zzzl.this.mHandler.post(new Runnable() { // from class: com.google.android.gms.internal.zzzl.zza.3
                    @Override // java.lang.Runnable
                    public void run() {
                        zza.this.onConnectionFailed(connectionResult);
                    }
                });
            }
        }

        public void zza(zzyl zzylVar) {
            com.google.android.gms.common.internal.zzac.zza(zzzl.this.mHandler);
            if (this.zzaMn.isConnected()) {
                zzb(zzylVar);
                zzyy();
                return;
            }
            this.zzaOb.add(zzylVar);
            ConnectionResult connectionResult = this.zzaOi;
            if (connectionResult == null || !connectionResult.hasResolution()) {
                connect();
            } else {
                onConnectionFailed(this.zzaOi);
            }
        }

        public void zzb(zzyp zzypVar) {
            com.google.android.gms.common.internal.zzac.zza(zzzl.this.mHandler);
            this.zzaOe.add(zzypVar);
        }

        public void zzi(ConnectionResult connectionResult) {
            com.google.android.gms.common.internal.zzac.zza(zzzl.this.mHandler);
            this.zzaMn.disconnect();
            onConnectionFailed(connectionResult);
        }

        public boolean zzqB() {
            return this.zzaMn.zzqB();
        }

        public Api.zze zzxG() {
            return this.zzaMn;
        }

        public void zzxZ() {
            com.google.android.gms.common.internal.zzac.zza(zzzl.this.mHandler);
            if (this.zzaNo) {
                zzyx();
                zzR(zzzl.this.zzaKS.isGooglePlayServicesAvailable(zzzl.this.mContext) == 18 ? new Status(8, "Connection timed out while waiting for Google Play services update to complete.") : new Status(8, "API failed to connect while resuming due to an unknown error."));
                this.zzaMn.disconnect();
            }
        }

        zzbgc zzyA() {
            zzaai zzaaiVar = this.zzaOh;
            if (zzaaiVar == null) {
                return null;
            }
            return zzaaiVar.zzyA();
        }

        public Map<zzzw.zzb<?>, zzaad> zzyu() {
            return this.zzaOf;
        }

        public void zzyv() {
            com.google.android.gms.common.internal.zzac.zza(zzzl.this.mHandler);
            this.zzaOi = null;
        }

        public ConnectionResult zzyw() {
            com.google.android.gms.common.internal.zzac.zza(zzzl.this.mHandler);
            return this.zzaOi;
        }

        public void zzyz() {
            com.google.android.gms.common.internal.zzac.zza(zzzl.this.mHandler);
            if (this.zzaMn.isConnected() && this.zzaOf.size() == 0) {
                if (this.zzaOd.zzxK()) {
                    zzyy();
                } else {
                    this.zzaMn.disconnect();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class zzb implements zzf.InterfaceC0020zzf, zzaai.zza {
        private final zzyn<?> zzaKz;
        private final Api.zze zzaMn;
        private com.google.android.gms.common.internal.zzr zzaMZ = null;
        private Set<Scope> zzamH = null;
        private boolean zzaOl = false;

        public zzb(Api.zze zzeVar, zzyn<?> zzynVar) {
            this.zzaMn = zzeVar;
            this.zzaKz = zzynVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void zzyB() {
            com.google.android.gms.common.internal.zzr zzrVar;
            if (!this.zzaOl || (zzrVar = this.zzaMZ) == null) {
                return;
            }
            this.zzaMn.zza(zzrVar, this.zzamH);
        }

        @Override // com.google.android.gms.internal.zzaai.zza
        public void zzb(com.google.android.gms.common.internal.zzr zzrVar, Set<Scope> set) {
            if (zzrVar == null || set == null) {
                Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                zzi(new ConnectionResult(4));
                return;
            }
            this.zzaMZ = zzrVar;
            this.zzamH = set;
            zzyB();
        }

        @Override // com.google.android.gms.common.internal.zzf.InterfaceC0020zzf
        public void zzg(final ConnectionResult connectionResult) {
            zzzl.this.mHandler.post(new Runnable() { // from class: com.google.android.gms.internal.zzzl.zzb.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!connectionResult.isSuccess()) {
                        ((zza) zzzl.this.zzaMq.get(zzb.this.zzaKz)).onConnectionFailed(connectionResult);
                        return;
                    }
                    zzb.this.zzaOl = true;
                    if (zzb.this.zzaMn.zzqB()) {
                        zzb.this.zzyB();
                    } else {
                        zzb.this.zzaMn.zza(null, Collections.emptySet());
                    }
                }
            });
        }

        @Override // com.google.android.gms.internal.zzaai.zza
        public void zzi(ConnectionResult connectionResult) {
            ((zza) zzzl.this.zzaMq.get(this.zzaKz)).zzi(connectionResult);
        }
    }

    private zzzl(Context context, Looper looper, GoogleApiAvailability googleApiAvailability) {
        this.mContext = context;
        Handler handler = new Handler(looper, this);
        this.mHandler = handler;
        this.zzaKS = googleApiAvailability;
        handler.sendMessage(handler.obtainMessage(6));
    }

    private void zza(int i, ConnectionResult connectionResult) {
        zza<?> zzaVar;
        Iterator<zza<?>> it = this.zzaMq.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                zzaVar = null;
                break;
            }
            zzaVar = it.next();
            if (zzaVar.getInstanceId() == i) {
                break;
            }
        }
        if (zzaVar == null) {
            StringBuilder sb = new StringBuilder(76);
            sb.append("Could not find API instance ");
            sb.append(i);
            sb.append(" while trying to fail enqueued calls.");
            Log.wtf("GoogleApiManager", sb.toString(), new Exception());
            return;
        }
        String valueOf = String.valueOf(this.zzaKS.getErrorString(connectionResult.getErrorCode()));
        String valueOf2 = String.valueOf(connectionResult.getErrorMessage());
        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 69 + String.valueOf(valueOf2).length());
        sb2.append("Error resolution was canceled by the user, original error message: ");
        sb2.append(valueOf);
        sb2.append(": ");
        sb2.append(valueOf2);
        zzaVar.zzR(new Status(17, sb2.toString()));
    }

    private void zza(zzaab zzaabVar) {
        zza<?> zzaVar = this.zzaMq.get(zzaabVar.zzaOK.getApiKey());
        if (zzaVar == null) {
            zzc(zzaabVar.zzaOK);
            zzaVar = this.zzaMq.get(zzaabVar.zzaOK.getApiKey());
        }
        if (!zzaVar.zzqB() || this.zzaNW.get() == zzaabVar.zzaOJ) {
            zzaVar.zza(zzaabVar.zzaOI);
            return;
        }
        zzaabVar.zzaOI.zzN(zzaNQ);
        zzaVar.signOut();
    }

    private void zza(zzyp zzypVar) {
        ConnectionResult connectionResult = null;
        for (zzyn<?> zzynVar : zzypVar.zzxl()) {
            zza<?> zzaVar = this.zzaMq.get(zzynVar);
            if (zzaVar == null) {
                zzypVar.zza(zzynVar, new ConnectionResult(13));
                return;
            }
            if (zzaVar.isConnected()) {
                connectionResult = ConnectionResult.zzaJO;
            } else if (zzaVar.zzyw() != null) {
                connectionResult = zzaVar.zzyw();
            } else {
                zzaVar.zzb(zzypVar);
            }
            zzypVar.zza(zzynVar, connectionResult);
        }
    }

    public static zzzl zzaV(Context context) {
        zzzl zzzlVar;
        synchronized (zzuq) {
            if (zzaNT == null) {
                zzaNT = new zzzl(context.getApplicationContext(), zzyk(), GoogleApiAvailability.getInstance());
            }
            zzzlVar = zzaNT;
        }
        return zzzlVar;
    }

    private void zzau(boolean z) {
        this.zzaNS = z ? 10000L : 300000L;
        this.mHandler.removeMessages(12);
        for (zzyn<?> zzynVar : this.zzaMq.keySet()) {
            Handler handler = this.mHandler;
            handler.sendMessageDelayed(handler.obtainMessage(12, zzynVar), this.zzaNS);
        }
    }

    private void zzc(com.google.android.gms.common.api.zzd<?> zzdVar) {
        zzyn<?> apiKey = zzdVar.getApiKey();
        zza<?> zzaVar = this.zzaMq.get(apiKey);
        if (zzaVar == null) {
            zzaVar = new zza<>(zzdVar);
            this.zzaMq.put(apiKey, zzaVar);
        }
        if (zzaVar.zzqB()) {
            this.zzaNZ.add(apiKey);
        }
        zzaVar.connect();
    }

    public static zzzl zzyi() {
        zzzl zzzlVar;
        synchronized (zzuq) {
            com.google.android.gms.common.internal.zzac.zzb(zzaNT, "Must guarantee manager is non-null before using getInstance");
            zzzlVar = zzaNT;
        }
        return zzzlVar;
    }

    public static void zzyj() {
        synchronized (zzuq) {
            if (zzaNT != null) {
                zzaNT.signOut();
            }
        }
    }

    private static Looper zzyk() {
        HandlerThread handlerThread = new HandlerThread("GoogleApiHandler", 9);
        handlerThread.start();
        return handlerThread.getLooper();
    }

    private void zzym() {
        com.google.android.gms.common.util.zzt.zzAR();
        if (this.mContext.getApplicationContext() instanceof Application) {
            zzyq.zza((Application) this.mContext.getApplicationContext());
            zzyq.zzxn().zza(new zzyq.zza() { // from class: com.google.android.gms.internal.zzzl.1
                @Override // com.google.android.gms.internal.zzyq.zza
                public void zzas(boolean z) {
                    zzzl.this.mHandler.sendMessage(zzzl.this.mHandler.obtainMessage(1, Boolean.valueOf(z)));
                }
            });
            if (zzyq.zzxn().zzar(true)) {
                return;
            }
            this.zzaNS = 300000L;
        }
    }

    private void zzyn() {
        for (zza<?> zzaVar : this.zzaMq.values()) {
            zzaVar.zzyv();
            zzaVar.connect();
        }
    }

    private void zzyo() {
        for (zzyn<?> zzynVar : this.zzaNZ) {
            this.zzaMq.remove(zzynVar).signOut();
        }
        this.zzaNZ.clear();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        switch (message.what) {
            case 1:
                zzau(((Boolean) message.obj).booleanValue());
                return true;
            case 2:
                zza((zzyp) message.obj);
                return true;
            case 3:
                zzyn();
                return true;
            case 4:
            case 8:
            case 13:
                zza((zzaab) message.obj);
                return true;
            case 5:
                zza(message.arg1, (ConnectionResult) message.obj);
                return true;
            case 6:
                zzym();
                return true;
            case 7:
                zzc((com.google.android.gms.common.api.zzd) message.obj);
                return true;
            case 9:
                if (this.zzaMq.containsKey(message.obj)) {
                    this.zzaMq.get(message.obj).resume();
                    return true;
                }
                return true;
            case 10:
                zzyo();
                return true;
            case 11:
                if (this.zzaMq.containsKey(message.obj)) {
                    this.zzaMq.get(message.obj).zzxZ();
                    return true;
                }
                return true;
            case 12:
                if (this.zzaMq.containsKey(message.obj)) {
                    this.zzaMq.get(message.obj).zzyz();
                    return true;
                }
                return true;
            default:
                int i = message.what;
                StringBuilder sb = new StringBuilder(31);
                sb.append("Unknown message id: ");
                sb.append(i);
                Log.w("GoogleApiManager", sb.toString());
                return false;
        }
    }

    public void signOut() {
        this.zzaNW.incrementAndGet();
        Handler handler = this.mHandler;
        handler.sendMessageAtFrontOfQueue(handler.obtainMessage(10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PendingIntent zza(zzyn<?> zzynVar, int i) {
        zzbgc zzyA;
        if (this.zzaMq.get(zzynVar) == null || (zzyA = this.zzaMq.get(zzynVar).zzyA()) == null) {
            return null;
        }
        return PendingIntent.getActivity(this.mContext, i, zzyA.zzqQ(), 134217728);
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.android.gms.tasks.Task<java.lang.Void> zza(java.lang.Iterable<? extends com.google.android.gms.common.api.zzd<?>> r4) {
        /*
            r3 = this;
            com.google.android.gms.internal.zzyp r0 = new com.google.android.gms.internal.zzyp
            r0.<init>(r4)
            java.util.Iterator r4 = r4.iterator()
        L9:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L38
            java.lang.Object r1 = r4.next()
            com.google.android.gms.common.api.zzd r1 = (com.google.android.gms.common.api.zzd) r1
            java.util.Map<com.google.android.gms.internal.zzyn<?>, com.google.android.gms.internal.zzzl$zza<?>> r2 = r3.zzaMq
            com.google.android.gms.internal.zzyn r1 = r1.getApiKey()
            java.lang.Object r1 = r2.get(r1)
            com.google.android.gms.internal.zzzl$zza r1 = (com.google.android.gms.internal.zzzl.zza) r1
            if (r1 == 0) goto L29
            boolean r1 = r1.isConnected()
            if (r1 != 0) goto L9
        L29:
            android.os.Handler r4 = r3.mHandler
            r1 = 2
            android.os.Message r1 = r4.obtainMessage(r1, r0)
            r4.sendMessage(r1)
        L33:
            com.google.android.gms.tasks.Task r4 = r0.getTask()
            return r4
        L38:
            r0.zzxm()
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.zzzl.zza(java.lang.Iterable):com.google.android.gms.tasks.Task");
    }

    public void zza(ConnectionResult connectionResult, int i) {
        if (zzc(connectionResult, i)) {
            return;
        }
        Handler handler = this.mHandler;
        handler.sendMessage(handler.obtainMessage(5, i, 0, connectionResult));
    }

    public <O extends Api.ApiOptions, TResult> void zza(com.google.android.gms.common.api.zzd<O> zzdVar, int i, zzaao<Api.zzb, TResult> zzaaoVar, TaskCompletionSource<TResult> taskCompletionSource, zzaak zzaakVar) {
        zzyl.zzd zzdVar2 = new zzyl.zzd(i, zzaaoVar, taskCompletionSource, zzaakVar);
        Handler handler = this.mHandler;
        handler.sendMessage(handler.obtainMessage(4, new zzaab(zzdVar2, this.zzaNW.get(), zzdVar)));
    }

    public <O extends Api.ApiOptions> void zza(com.google.android.gms.common.api.zzd<O> zzdVar, int i, zzyr.zza<? extends Result, Api.zzb> zzaVar) {
        zzyl.zzb zzbVar = new zzyl.zzb(i, zzaVar);
        Handler handler = this.mHandler;
        handler.sendMessage(handler.obtainMessage(4, new zzaab(zzbVar, this.zzaNW.get(), zzdVar)));
    }

    public void zza(zzza zzzaVar) {
        synchronized (zzuq) {
            if (this.zzaNX != zzzaVar) {
                this.zzaNX = zzzaVar;
                this.zzaNY.clear();
                this.zzaNY.addAll(zzzaVar.zzxN());
            }
        }
    }

    public void zzb(com.google.android.gms.common.api.zzd<?> zzdVar) {
        Handler handler = this.mHandler;
        handler.sendMessage(handler.obtainMessage(7, zzdVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void zzb(zzza zzzaVar) {
        synchronized (zzuq) {
            if (this.zzaNX == zzzaVar) {
                this.zzaNX = null;
                this.zzaNY.clear();
            }
        }
    }

    boolean zzc(ConnectionResult connectionResult, int i) {
        return this.zzaKS.zza(this.mContext, connectionResult, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void zzxa() {
        this.zzaNW.incrementAndGet();
        Handler handler = this.mHandler;
        handler.sendMessage(handler.obtainMessage(10));
    }

    public void zzxj() {
        Handler handler = this.mHandler;
        handler.sendMessage(handler.obtainMessage(3));
    }

    public int zzyl() {
        return this.zzaNV.getAndIncrement();
    }
}
