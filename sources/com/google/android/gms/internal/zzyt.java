package com.google.android.gms.internal;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzaar;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public abstract class zzyt<R extends Result> extends PendingResult<R> {
    static final ThreadLocal<Boolean> zzaLK = new ThreadLocal<Boolean>() { // from class: com.google.android.gms.internal.zzyt.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* renamed from: zzxv */
        public Boolean initialValue() {
            return false;
        }
    };
    private boolean zzJ;
    protected final WeakReference<GoogleApiClient> zzaAq;
    private R zzaKY;
    private final Object zzaLL;
    protected final zza<R> zzaLM;
    private final ArrayList<PendingResult.zza> zzaLN;
    private ResultCallback<? super R> zzaLO;
    private final AtomicReference<zzaar.zzb> zzaLP;
    private zzb zzaLQ;
    private volatile boolean zzaLR;
    private boolean zzaLS;
    private com.google.android.gms.common.internal.zzs zzaLT;
    private Integer zzaLU;
    private volatile zzaaq<R> zzaLV;
    private boolean zzaLW;
    private Status zzaiT;
    private final CountDownLatch zztC;

    /* loaded from: classes.dex */
    public static class zza<R extends Result> extends Handler {
        public zza() {
            this(Looper.getMainLooper());
        }

        public zza(Looper looper) {
            super(looper);
        }

        /* Phase01: Result-callback ctor used by wearable/reporting result wrappers */
        public zza(com.google.android.gms.common.api.Status status, Object data) {
            this(Looper.getMainLooper());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                Pair pair = (Pair) message.obj;
                zzb((ResultCallback) pair.first, (Result) pair.second);
            } else if (i == 2) {
                ((zzyt) message.obj).zzQ(Status.zzaLf);
            } else {
                int i2 = message.what;
                StringBuilder sb = new StringBuilder(45);
                sb.append("Don't know how to handle message: ");
                sb.append(i2);
                Log.wtf("BasePendingResult", sb.toString(), new Exception());
            }
        }

        public void zza(ResultCallback<? super R> resultCallback, R r) {
            sendMessage(obtainMessage(1, new Pair(resultCallback, r)));
        }

        public void zza(zzyt<R> zzytVar, long j) {
            sendMessageDelayed(obtainMessage(2, zzytVar), j);
        }

        protected void zzb(ResultCallback<? super R> resultCallback, R r) {
            try {
                resultCallback.onResult(r);
            } catch (RuntimeException e) {
                zzyt.zzd(r);
                throw e;
            }
        }

        public void zzxw() {
            removeMessages(2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class zzb {
        private zzb() {
        }

        protected void finalize() throws Throwable {
            zzyt.zzd(zzyt.this.zzaKY);
            super.finalize();
        }
    }

    @Deprecated
    zzyt() {
        this.zzaLL = new Object();
        this.zztC = new CountDownLatch(1);
        this.zzaLN = new ArrayList<>();
        this.zzaLP = new AtomicReference<>();
        this.zzaLW = false;
        this.zzaLM = new zza<>(Looper.getMainLooper());
        this.zzaAq = new WeakReference<>(null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Deprecated
    public zzyt(Looper looper) {
        this.zzaLL = new Object();
        this.zztC = new CountDownLatch(1);
        this.zzaLN = new ArrayList<>();
        this.zzaLP = new AtomicReference<>();
        this.zzaLW = false;
        this.zzaLM = new zza<>(looper);
        this.zzaAq = new WeakReference<>(null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public zzyt(GoogleApiClient googleApiClient) {
        this.zzaLL = new Object();
        this.zztC = new CountDownLatch(1);
        this.zzaLN = new ArrayList<>();
        this.zzaLP = new AtomicReference<>();
        this.zzaLW = false;
        this.zzaLM = new zza<>(googleApiClient != null ? googleApiClient.getLooper() : Looper.getMainLooper());
        this.zzaAq = new WeakReference<>(googleApiClient);
    }

    private R get() {
        R r;
        synchronized (this.zzaLL) {
            com.google.android.gms.common.internal.zzac.zza(!this.zzaLR, "Result has already been consumed.");
            com.google.android.gms.common.internal.zzac.zza(isReady(), "Result is not ready.");
            r = this.zzaKY;
            this.zzaKY = null;
            this.zzaLO = null;
            this.zzaLR = true;
        }
        zzxs();
        return r;
    }

    private void zzc(R r) {
        this.zzaKY = r;
        this.zzaLT = null;
        this.zztC.countDown();
        this.zzaiT = this.zzaKY.getStatus();
        if (this.zzJ) {
            this.zzaLO = null;
        } else if (this.zzaLO != null) {
            this.zzaLM.zzxw();
            this.zzaLM.zza((ResultCallback<? super ResultCallback<? super R>>) this.zzaLO, (ResultCallback<? super R>) get());
        } else if (this.zzaKY instanceof Releasable) {
            this.zzaLQ = new zzb();
        }
        Iterator<PendingResult.zza> it = this.zzaLN.iterator();
        while (it.hasNext()) {
            it.next().zzM(this.zzaiT);
        }
        this.zzaLN.clear();
    }

    public static void zzd(Result result) {
        if (result instanceof Releasable) {
            try {
                ((Releasable) result).release();
            } catch (RuntimeException e) {
                String valueOf = String.valueOf(result);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 18);
                sb.append("Unable to release ");
                sb.append(valueOf);
                Log.w("BasePendingResult", sb.toString(), e);
            }
        }
    }

    private void zzxs() {
        zzaar.zzb andSet = this.zzaLP.getAndSet(null);
        if (andSet != null) {
            andSet.zzc(this);
        }
    }

    @Override // com.google.android.gms.common.api.PendingResult
    public final R await() {
        com.google.android.gms.common.internal.zzac.zza(Looper.myLooper() != Looper.getMainLooper(), "await must not be called on the UI thread");
        com.google.android.gms.common.internal.zzac.zza(!this.zzaLR, "Result has already been consumed");
        com.google.android.gms.common.internal.zzac.zza(this.zzaLV == null, "Cannot await if then() has been called.");
        try {
            this.zztC.await();
        } catch (InterruptedException e) {
            zzQ(Status.zzaLd);
        }
        com.google.android.gms.common.internal.zzac.zza(isReady(), "Result is not ready.");
        return get();
    }

    @Override // com.google.android.gms.common.api.PendingResult
    public final R await(long j, TimeUnit timeUnit) {
        com.google.android.gms.common.internal.zzac.zza(j <= 0 || Looper.myLooper() != Looper.getMainLooper(), "await must not be called on the UI thread when time is greater than zero.");
        com.google.android.gms.common.internal.zzac.zza(!this.zzaLR, "Result has already been consumed.");
        com.google.android.gms.common.internal.zzac.zza(this.zzaLV == null, "Cannot await if then() has been called.");
        try {
            if (!this.zztC.await(j, timeUnit)) {
                zzQ(Status.zzaLf);
            }
        } catch (InterruptedException e) {
            zzQ(Status.zzaLd);
        }
        com.google.android.gms.common.internal.zzac.zza(isReady(), "Result is not ready.");
        return get();
    }

    public void cancel() {
        synchronized (this.zzaLL) {
            if (!this.zzJ && !this.zzaLR) {
                if (this.zzaLT != null) {
                    try {
                        this.zzaLT.cancel();
                    } catch (RemoteException e) {
                    }
                }
                zzd(this.zzaKY);
                this.zzJ = true;
                zzc(zzbS(Status.zzaLg));
            }
        }
    }

    public boolean isCanceled() {
        boolean z;
        synchronized (this.zzaLL) {
            z = this.zzJ;
        }
        return z;
    }

    public final boolean isReady() {
        return this.zztC.getCount() == 0;
    }

    @Override // com.google.android.gms.common.api.PendingResult
    public final void setResultCallback(ResultCallback<? super R> resultCallback) {
        synchronized (this.zzaLL) {
            if (resultCallback == null) {
                this.zzaLO = null;
                return;
            }
            boolean z = true;
            com.google.android.gms.common.internal.zzac.zza(!this.zzaLR, "Result has already been consumed.");
            if (this.zzaLV != null) {
                z = false;
            }
            com.google.android.gms.common.internal.zzac.zza(z, "Cannot set callbacks if then() has been called.");
            if (isCanceled()) {
                return;
            }
            if (isReady()) {
                this.zzaLM.zza((ResultCallback<? super ResultCallback<? super R>>) resultCallback, (ResultCallback<? super R>) get());
            } else {
                this.zzaLO = resultCallback;
            }
        }
    }

    @Override // com.google.android.gms.common.api.PendingResult
    public final void setResultCallback(ResultCallback<? super R> resultCallback, long j, TimeUnit timeUnit) {
        synchronized (this.zzaLL) {
            if (resultCallback == null) {
                this.zzaLO = null;
                return;
            }
            boolean z = true;
            com.google.android.gms.common.internal.zzac.zza(!this.zzaLR, "Result has already been consumed.");
            if (this.zzaLV != null) {
                z = false;
            }
            com.google.android.gms.common.internal.zzac.zza(z, "Cannot set callbacks if then() has been called.");
            if (isCanceled()) {
                return;
            }
            if (isReady()) {
                this.zzaLM.zza((ResultCallback<? super ResultCallback<? super R>>) resultCallback, (ResultCallback<? super R>) get());
            } else {
                this.zzaLO = resultCallback;
                this.zzaLM.zza(this, timeUnit.toMillis(j));
            }
        }
    }

    public final void zzQ(Status status) {
        synchronized (this.zzaLL) {
            if (!isReady()) {
                zzb((zzyt<R>) zzbS(status));
                this.zzaLS = true;
            }
        }
    }

    @Override // com.google.android.gms.common.api.PendingResult
    public final void zza(PendingResult.zza zzaVar) {
        com.google.android.gms.common.internal.zzac.zzb(zzaVar != null, "Callback cannot be null.");
        synchronized (this.zzaLL) {
            if (isReady()) {
                zzaVar.zzM(this.zzaiT);
            } else {
                this.zzaLN.add(zzaVar);
            }
        }
    }

    public void zza(zzaar.zzb zzbVar) {
        this.zzaLP.set(zzbVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public R zzbS(Status status) {
        return null;
    }

    public final void zzb(R r) {
        synchronized (this.zzaLL) {
            if (this.zzaLS || this.zzJ) {
                zzd(r);
                return;
            }
            isReady();
            boolean z = true;
            com.google.android.gms.common.internal.zzac.zza(!isReady(), "Results have already been set");
            if (this.zzaLR) {
                z = false;
            }
            com.google.android.gms.common.internal.zzac.zza(z, "Result has already been consumed");
            zzc(r);
        }
    }

    @Override // com.google.android.gms.common.api.PendingResult
    public Integer zzxe() {
        return this.zzaLU;
    }

    public boolean zzxr() {
        boolean isCanceled;
        synchronized (this.zzaLL) {
            if (this.zzaAq.get() == null || !this.zzaLW) {
                cancel();
            }
            isCanceled = isCanceled();
        }
        return isCanceled;
    }

    public void zzxt() {
        setResultCallback(null);
    }

    public void zzxu() {
        this.zzaLW = this.zzaLW || zzaLK.get().booleanValue();
    }
}
