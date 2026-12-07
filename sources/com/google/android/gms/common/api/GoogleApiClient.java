package com.google.android.gms.common.api;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.util.ArrayMap;
import android.view.View;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.common.internal.zzg;
import com.google.android.gms.internal.zzaah;
import com.google.android.gms.internal.zzaaq;
import com.google.android.gms.internal.zzbgb;
import com.google.android.gms.internal.zzbgc;
import com.google.android.gms.internal.zzbgd;
import com.google.android.gms.internal.zzyo;
import com.google.android.gms.internal.zzyr;
import com.google.android.gms.internal.zzyu;
import com.google.android.gms.internal.zzzh;
import com.google.android.gms.internal.zzzr;
import com.google.android.gms.internal.zzzw;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes.dex */
public abstract class GoogleApiClient {
    private static final Set<GoogleApiClient> zzaKH = Collections.newSetFromMap(new WeakHashMap());

    /* loaded from: classes.dex */
    public static final class Builder {
        private final Context mContext;
        private int zzaKK;
        private View zzaKL;
        private String zzaKM;
        private zzzr zzaKP;
        private OnConnectionFailedListener zzaKR;
        private Account zzagc;
        private String zzaiS;
        private Looper zzrD;
        private final Set<Scope> zzaKI = new HashSet();
        private final Set<Scope> zzaKJ = new HashSet();
        private final Map<Api<?>, zzg.zza> zzaKN = new ArrayMap();
        private final Map<Api<?>, Api.ApiOptions> zzaKO = new ArrayMap();
        private int zzaKQ = -1;
        private GoogleApiAvailability zzaKS = GoogleApiAvailability.getInstance();
        private Api.zza<? extends zzbgc, zzbgd> zzaKT = zzbgb.zzaiG;
        private final ArrayList<ConnectionCallbacks> zzaKU = new ArrayList<>();
        private final ArrayList<OnConnectionFailedListener> zzaKV = new ArrayList<>();
        private boolean zzaKW = false;

        public Builder(Context context) {
            this.mContext = context;
            this.zzrD = context.getMainLooper();
            this.zzaiS = context.getPackageName();
            this.zzaKM = context.getClass().getName();
        }

        /* JADX WARN: Multi-variable type inference failed */
        private static <C extends Api.zze, O> C zza(Api.zza<C, O> zzaVar, Object obj, Context context, Looper looper, com.google.android.gms.common.internal.zzg zzgVar, ConnectionCallbacks connectionCallbacks, OnConnectionFailedListener onConnectionFailedListener) {
            return (O) (zzaVar.zza(context, looper, zzgVar, obj, connectionCallbacks, onConnectionFailedListener));
        }

        private void zzh(GoogleApiClient googleApiClient) {
            zzyo.zza(this.zzaKP).zza(this.zzaKQ, googleApiClient, this.zzaKR);
        }

        private GoogleApiClient zzxd() {
            com.google.android.gms.common.internal.zzg zzxc = zzxc();
            Map<Api<?>, zzg.zza> zzzH = zzxc.zzzH();
            ArrayMap arrayMap = new ArrayMap();
            ArrayMap arrayMap2 = new ArrayMap();
            ArrayList arrayList = new ArrayList();
            Api<?> api = null;
            boolean z = false;
            for (Api<?> api2 : this.zzaKO.keySet()) {
                Api.ApiOptions apiOptions = this.zzaKO.get(api2);
                boolean z2 = zzzH.get(api2) != null;
                arrayMap.put(api2, Boolean.valueOf(z2));
                zzyu zzyuVar = new zzyu(api2, z2);
                arrayList.add(zzyuVar);
                Api.zza<?, ?> zzwR = api2.zzwR();
                Api.zze zza = zza(zzwR, apiOptions, this.mContext, this.zzrD, zzxc, zzyuVar, zzyuVar);
                arrayMap2.put(api2.zzwS(), zza);
                if (zzwR.getPriority() == 1) {
                    z = apiOptions != null;
                }
                if (zza.zzqP()) {
                    if (api != null) {
                        String valueOf = String.valueOf(api2.getName());
                        String valueOf2 = String.valueOf(api.getName());
                        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 21 + String.valueOf(valueOf2).length());
                        sb.append(valueOf);
                        sb.append(" cannot be used with ");
                        sb.append(valueOf2);
                        throw new IllegalStateException(sb.toString());
                    }
                    api = api2;
                }
            }
            if (api != null) {
                if (z) {
                    String valueOf3 = String.valueOf(api.getName());
                    StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf3).length() + 82);
                    sb2.append("With using ");
                    sb2.append(valueOf3);
                    sb2.append(", GamesOptions can only be specified within GoogleSignInOptions.Builder");
                    throw new IllegalStateException(sb2.toString());
                }
                zzac.zza(this.zzagc == null, "Must not set an account in GoogleApiClient.Builder when using %s. Set account in GoogleSignInOptions.Builder instead", api.getName());
                zzac.zza(this.zzaKI.equals(this.zzaKJ), "Must not set scopes in GoogleApiClient.Builder when using %s. Set account in GoogleSignInOptions.Builder instead.", api.getName());
            }
            return new zzzh(this.mContext, new ReentrantLock(), this.zzrD, zzxc, this.zzaKS, this.zzaKT, arrayMap, this.zzaKU, this.zzaKV, arrayMap2, this.zzaKQ, zzzh.zza(arrayMap2.values(), true), arrayList, false);
        }

        public Builder addApi(Api<? extends Api.ApiOptions.NotRequiredOptions> api) {
            zzac.zzb(api, "Api must not be null");
            this.zzaKO.put(api, null);
            List<Scope> zzs = api.zzwQ().zzs(null);
            this.zzaKJ.addAll(zzs);
            this.zzaKI.addAll(zzs);
            return this;
        }

        public <O extends Api.ApiOptions.HasOptions> Builder addApi(Api<O> api, O o) {
            zzac.zzb(api, "Api must not be null");
            zzac.zzb(o, "Null options are not permitted for this Api");
            this.zzaKO.put(api, o);
            List<Scope> zzs = api.zzwQ().zzs(o);
            this.zzaKJ.addAll(zzs);
            this.zzaKI.addAll(zzs);
            return this;
        }

        public Builder addConnectionCallbacks(ConnectionCallbacks connectionCallbacks) {
            zzac.zzb(connectionCallbacks, "Listener must not be null");
            this.zzaKU.add(connectionCallbacks);
            return this;
        }

        public Builder addOnConnectionFailedListener(OnConnectionFailedListener onConnectionFailedListener) {
            zzac.zzb(onConnectionFailedListener, "Listener must not be null");
            this.zzaKV.add(onConnectionFailedListener);
            return this;
        }

        public GoogleApiClient build() {
            zzac.zzb(!this.zzaKO.isEmpty(), "must call addApi() to add at least one API");
            GoogleApiClient zzxd = zzxd();
            synchronized (GoogleApiClient.zzaKH) {
                GoogleApiClient.zzaKH.add(zzxd);
            }
            if (this.zzaKQ >= 0) {
                zzh(zzxd);
            }
            return zzxd;
        }

        public Builder setAccount(Account account) {
            this.zzagc = account;
            return this;
        }

        public Builder setAccountName(String str) {
            this.zzagc = str == null ? null : new Account(str, "com.google");
            return this;
        }

        public Builder setHandler(Handler handler) {
            zzac.zzb(handler, "Handler must not be null");
            this.zzrD = handler.getLooper();
            return this;
        }

        public com.google.android.gms.common.internal.zzg zzxc() {
            zzbgd zzbgdVar = zzbgd.zzcqy;
            if (this.zzaKO.containsKey(zzbgb.API)) {
                zzbgdVar = (zzbgd) this.zzaKO.get(zzbgb.API);
            }
            return new com.google.android.gms.common.internal.zzg(this.zzagc, this.zzaKI, this.zzaKN, this.zzaKK, this.zzaKL, this.zzaiS, this.zzaKM, zzbgdVar);
        }
    }

    /* loaded from: classes.dex */
    public interface ConnectionCallbacks {
        void onConnected(Bundle bundle);

        void onConnectionSuspended(int i);
    }

    /* loaded from: classes.dex */
    public interface OnConnectionFailedListener {
        void onConnectionFailed(ConnectionResult connectionResult);
    }

    public static Set<GoogleApiClient> zzwZ() {
        Set<GoogleApiClient> set;
        synchronized (zzaKH) {
            set = zzaKH;
        }
        return set;
    }

    public abstract ConnectionResult blockingConnect();

    public abstract ConnectionResult blockingConnect(long j, TimeUnit timeUnit);

    public abstract PendingResult<Status> clearDefaultAccountAndReconnect();

    public abstract void connect();

    public void connect(int i) {
        throw new UnsupportedOperationException();
    }

    public abstract void disconnect();

    public abstract void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public Context getContext() {
        throw new UnsupportedOperationException();
    }

    public Looper getLooper() {
        throw new UnsupportedOperationException();
    }

    public abstract boolean isConnected();

    public abstract boolean isConnecting();

    public abstract void registerConnectionCallbacks(ConnectionCallbacks connectionCallbacks);

    public abstract void registerConnectionFailedListener(OnConnectionFailedListener onConnectionFailedListener);

    public abstract void unregisterConnectionCallbacks(ConnectionCallbacks connectionCallbacks);

    public abstract void unregisterConnectionFailedListener(OnConnectionFailedListener onConnectionFailedListener);

    public <C extends Api.zze> C zza(Api.zzc<C> zzcVar) {
        throw new UnsupportedOperationException();
    }

    public <A extends Api.zzb, R extends Result, T extends zzyr.zza<R, A>> T zza(T t) {
        throw new UnsupportedOperationException();
    }

    public void zza(zzaaq zzaaqVar) {
        throw new UnsupportedOperationException();
    }

    public boolean zza(zzaah zzaahVar) {
        throw new UnsupportedOperationException();
    }

    public <A extends Api.zzb, T extends zzyr.zza<? extends Result, A>> T zzb(T t) {
        throw new UnsupportedOperationException();
    }

    public void zzb(zzaaq zzaaqVar) {
        throw new UnsupportedOperationException();
    }

    public <L> zzzw<L> zzu(L l) {
        throw new UnsupportedOperationException();
    }

    public void zzxa() {
        throw new UnsupportedOperationException();
    }
}
