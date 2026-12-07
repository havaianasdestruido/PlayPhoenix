package com.google.android.gms.common.api;

import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.ApiOptions;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.internal.zzaai;
import com.google.android.gms.internal.zzaak;
import com.google.android.gms.internal.zzaao;
import com.google.android.gms.internal.zzym;
import com.google.android.gms.internal.zzyn;
import com.google.android.gms.internal.zzyr;
import com.google.android.gms.internal.zzzl;
import com.google.android.gms.internal.zzzm;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: classes.dex */
public abstract class zzd<O extends Api.ApiOptions> {
    private final Context mContext;
    private final int mId;
    private final Api<O> zzaHI;
    private final GoogleApiClient zzaKA;
    private final zzaak zzaKB;
    protected final zzzl zzaKC;
    private final O zzaKy;
    private final zzyn<O> zzaKz;
    private final Account zzagc;
    private final Looper zzrD;

    /* loaded from: classes.dex */
    public static class zza {
        public static final zza zzaKD = new C0018zza().zzwX();
        public final Account account;
        public final zzaak zzaKE;
        public final Looper zzaKF;

        /* renamed from: com.google.android.gms.common.api.zzd$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0018zza {
            private zzaak zzaKB;
            private Looper zzrD;

            public C0018zza zza(zzaak zzaakVar) {
                zzac.zzb(zzaakVar, "StatusExceptionMapper must not be null.");
                this.zzaKB = zzaakVar;
                return this;
            }

            public C0018zza zzb(Looper looper) {
                zzac.zzb(looper, "Looper must not be null.");
                this.zzrD = looper;
                return this;
            }

            public zza zzwX() {
                if (this.zzaKB == null) {
                    this.zzaKB = new zzym();
                }
                if (this.zzrD == null) {
                    this.zzrD = Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper();
                }
                return new zza(this.zzaKB, null, this.zzrD);
            }
        }

        private zza(zzaak zzaakVar, Account account, Looper looper) {
            this.zzaKE = zzaakVar;
            this.account = account;
            this.zzaKF = looper;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public zzd(Context context, Api<O> api, Looper looper) {
        zzac.zzb(context, "Null context is not permitted.");
        zzac.zzb(api, "Api must not be null.");
        zzac.zzb(looper, "Looper must not be null.");
        this.mContext = context.getApplicationContext();
        this.zzaHI = api;
        this.zzaKy = null;
        this.zzrD = looper;
        this.zzaKz = zzyn.zzb(api);
        this.zzaKA = new zzzm(this);
        zzzl zzaV = zzzl.zzaV(this.mContext);
        this.zzaKC = zzaV;
        this.mId = zzaV.zzyl();
        this.zzaKB = new zzym();
        this.zzagc = null;
    }

    @Deprecated
    public zzd(Context context, Api<O> api, O o, Looper looper, zzaak zzaakVar) {
        this(context, api, o, new zza.C0018zza().zzb(looper).zza(zzaakVar).zzwX());
    }

    public zzd(Context context, Api<O> api, O o, zza zzaVar) {
        zzac.zzb(context, "Null context is not permitted.");
        zzac.zzb(api, "Api must not be null.");
        zzac.zzb(zzaVar, "Settings must not be null; use Settings.createDefault() instead.");
        this.mContext = context.getApplicationContext();
        this.zzaHI = api;
        this.zzaKy = o;
        this.zzrD = zzaVar.zzaKF;
        this.zzaKz = zzyn.zza(this.zzaHI, this.zzaKy);
        this.zzaKA = new zzzm(this);
        zzzl zzaV = zzzl.zzaV(this.mContext);
        this.zzaKC = zzaV;
        this.mId = zzaV.zzyl();
        this.zzaKB = zzaVar.zzaKE;
        this.zzagc = zzaVar.account;
        this.zzaKC.zzb((zzd<?>) this);
    }

    @Deprecated
    public zzd(Context context, Api<O> api, O o, zzaak zzaakVar) {
        this(context, api, o, new zza.C0018zza().zza(zzaakVar).zzwX());
    }

    private <A extends Api.zzb, T extends zzyr.zza<? extends Result, A>> T zza(int i, T t) {
        t.zzxu();
        this.zzaKC.zza(this, i, (zzyr.zza<? extends Result, Api.zzb>) t);
        return t;
    }

    private <TResult, A extends Api.zzb> Task<TResult> zza(int i, zzaao<A, TResult> zzaaoVar) {
        TaskCompletionSource<TResult> taskCompletionSource = new TaskCompletionSource<>();
        this.zzaKC.zza(this, i, (zzaao<Api.zzb, TResult>) zzaaoVar, taskCompletionSource, this.zzaKB);
        return taskCompletionSource.getTask();
    }

    public GoogleApiClient asGoogleApiClient() {
        return this.zzaKA;
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [com.google.android.gms.common.api.Api$zze] */
    public Api.zze buildApiClient(Looper looper, zzzl.zza<O> zzaVar) {
        return this.zzaHI.zzwR().zza(this.mContext, looper, new GoogleApiClient.Builder(this.mContext).setAccount(this.zzagc).zzxc(), this.zzaKy, zzaVar, zzaVar);
    }

    public zzaai createSignInCoordinator(Context context, Handler handler) {
        return new zzaai(context, handler);
    }

    public <A extends Api.zzb, T extends zzyr.zza<? extends Result, A>> T doBestEffortWrite(T t) {
        return (T) zza(2, t);
    }

    public <A extends Api.zzb, T extends zzyr.zza<? extends Result, A>> T doRead(T t) {
        return (T) zza(0, t);
    }

    public <A extends Api.zzb, T extends zzyr.zza<? extends Result, A>> T doWrite(T t) {
        return (T) zza(1, t);
    }

    public <TResult, A extends Api.zzb> Task<TResult> doWrite(zzaao<A, TResult> zzaaoVar) {
        return zza(1, zzaaoVar);
    }

    public Api<O> getApi() {
        return this.zzaHI;
    }

    public zzyn<O> getApiKey() {
        return this.zzaKz;
    }

    public Context getApplicationContext() {
        return this.mContext;
    }

    public int getInstanceId() {
        return this.mId;
    }

    public Looper getLooper() {
        return this.zzrD;
    }
}
