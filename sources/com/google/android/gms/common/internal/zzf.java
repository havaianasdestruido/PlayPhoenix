package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.zzu;
import com.google.android.gms.common.internal.zzv;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class zzf<T extends IInterface> {
    public static final String[] GOOGLE_PLUS_REQUIRED_FEATURES = {"service_esmobile", "service_googleme"};
    private final Context mContext;
    final Handler mHandler;
    private final GoogleApiAvailabilityLight zzaMu;
    private int zzaRf;
    private long zzaRg;
    private long zzaRh;
    private int zzaRi;
    private long zzaRj;
    private final zzn zzaRk;
    private final Object zzaRl;
    private zzv zzaRm;
    protected InterfaceC0020zzf zzaRn;
    private T zzaRo;
    private final ArrayList<zze<?>> zzaRp;
    private zzh zzaRq;
    private int zzaRr;
    private final zzb zzaRs;
    private final zzc zzaRt;
    private final int zzaRu;
    private final String zzaRv;
    protected AtomicInteger zzaRw;
    private final Looper zzrD;
    private final Object zzrU;

    /* loaded from: classes.dex */
    private abstract class zza extends zze<Boolean> {
        public final int statusCode;
        public final Bundle zzaRx;

        protected zza(int i, Bundle bundle) {
            super(true);
            this.statusCode = i;
            this.zzaRx = bundle;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.common.internal.zzf.zze
        /* renamed from: zzc */
        public void zzA(Boolean bool) {
            ConnectionResult connectionResult;
            if (bool == null) {
                zzf.this.zza(1, null);
                return;
            }
            int i = this.statusCode;
            if (i != 0) {
                if (i == 10) {
                    zzf.this.zza(1, null);
                    throw new IllegalStateException("A fatal developer error has occurred. Check the logs for further information.");
                }
                zzf.this.zza(1, null);
                Bundle bundle = this.zzaRx;
                connectionResult = new ConnectionResult(this.statusCode, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null);
            } else if (zzzz()) {
                return;
            } else {
                zzf.this.zza(1, null);
                connectionResult = new ConnectionResult(8, null);
            }
            zzm(connectionResult);
        }

        protected abstract void zzm(ConnectionResult connectionResult);

        @Override // com.google.android.gms.common.internal.zzf.zze
        protected void zzzA() {
        }

        protected abstract boolean zzzz();
    }

    /* loaded from: classes.dex */
    public interface zzb {
        void onConnected(Bundle bundle);

        void onConnectionSuspended(int i);
    }

    /* loaded from: classes.dex */
    public interface zzc {
        void onConnectionFailed(ConnectionResult connectionResult);
    }

    /* loaded from: classes.dex */
    final class zzd extends Handler {
        public zzd(Looper looper) {
            super(looper);
        }

        private void zza(Message message) {
            zze zzeVar = (zze) message.obj;
            zzeVar.zzzA();
            zzeVar.unregister();
        }

        private boolean zzb(Message message) {
            return message.what == 2 || message.what == 1 || message.what == 5;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (zzf.this.zzaRw.get() != message.arg1) {
                if (zzb(message)) {
                    zza(message);
                }
            } else if ((message.what == 1 || message.what == 5) && !zzf.this.isConnecting()) {
                zza(message);
            } else {
                if (message.what == 3) {
                    ConnectionResult connectionResult = new ConnectionResult(message.arg2, message.obj instanceof PendingIntent ? (PendingIntent) message.obj : null);
                    zzf.this.zzaRn.zzg(connectionResult);
                    zzf.this.onConnectionFailed(connectionResult);
                } else if (message.what == 4) {
                    zzf.this.zza(4, 0);
                    if (zzf.this.zzaRs != null) {
                        zzf.this.zzaRs.onConnectionSuspended(message.arg2);
                    }
                    zzf.this.onConnectionSuspended(message.arg2);
                    zzf.this.zza(4, 1, 0);
                } else if (message.what == 2 && !zzf.this.isConnected()) {
                    zza(message);
                } else if (zzb(message)) {
                    ((zze) message.obj).zzzB();
                } else {
                    int i = message.what;
                    StringBuilder sb = new StringBuilder(45);
                    sb.append("Don't know how to handle message: ");
                    sb.append(i);
                    Log.wtf("GmsClient", sb.toString(), new Exception());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public abstract class zze<TListener> {
        private TListener mListener;
        private boolean zzaRz = false;

        public zze(TListener tlistener) {
            this.mListener = tlistener;
        }

        public void unregister() {
            zzzC();
            synchronized (zzf.this.zzaRp) {
                zzf.this.zzaRp.remove(this);
            }
        }

        protected abstract void zzA(TListener tlistener);

        protected abstract void zzzA();

        public void zzzB() {
            TListener tlistener;
            synchronized (this) {
                tlistener = this.mListener;
                if (this.zzaRz) {
                    String valueOf = String.valueOf(this);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 47);
                    sb.append("Callback proxy ");
                    sb.append(valueOf);
                    sb.append(" being reused. This is not safe.");
                    Log.w("GmsClient", sb.toString());
                }
            }
            if (tlistener != null) {
                try {
                    zzA(tlistener);
                } catch (RuntimeException e) {
                    zzzA();
                    throw e;
                }
            } else {
                zzzA();
            }
            synchronized (this) {
                this.zzaRz = true;
            }
            unregister();
        }

        public void zzzC() {
            synchronized (this) {
                this.mListener = null;
            }
        }
    }

    /* renamed from: com.google.android.gms.common.internal.zzf$zzf  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0020zzf {
        void zzg(ConnectionResult connectionResult);
    }

    /* loaded from: classes.dex */
    public static final class zzg extends zzu.zza {
        /* Phase01: methods called by zzl ctor (stripped by decompiler) */
        public int zzzJ() {
            return 0;
        }

        public Account getAccount() {
            return null;
        }

        public java.util.Set<Scope> zzzG() {
            return new java.util.HashSet<Scope>();
        }

        private zzf zzaRA;
        private final int zzaRB;

        public zzg(zzf zzfVar, int i) {
            this.zzaRA = zzfVar;
            this.zzaRB = i;
        }

        private void zzzD() {
            this.zzaRA = null;
        }

        @Override // com.google.android.gms.common.internal.zzu
        public void zza(int i, Bundle bundle) {
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        }

        @Override // com.google.android.gms.common.internal.zzu
        public void zza(int i, IBinder iBinder, Bundle bundle) {
            zzac.zzb(this.zzaRA, "onPostInitComplete can be called only once per call to getRemoteService");
            this.zzaRA.zza(i, iBinder, bundle, this.zzaRB);
            zzzD();
        }
    }

    /* loaded from: classes.dex */
    public final class zzh implements ServiceConnection {
        private final int zzaRB;

        public zzh(int i) {
            this.zzaRB = i;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            zzf zzfVar;
            int i;
            if (iBinder == null) {
                zzfVar = zzf.this;
                i = 8;
            } else {
                synchronized (zzf.this.zzaRl) {
                    zzf.this.zzaRm = zzv.zza.zzdh(iBinder);
                }
                zzfVar = zzf.this;
                i = 0;
            }
            zzfVar.zza(i, (Bundle) null, this.zzaRB);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            synchronized (zzf.this.zzaRl) {
                zzf.this.zzaRm = null;
            }
            zzf.this.mHandler.sendMessage(zzf.this.mHandler.obtainMessage(4, this.zzaRB, 1));
        }
    }

    /* loaded from: classes.dex */
    protected class zzi implements InterfaceC0020zzf {
        public zzi() {
        }

        @Override // com.google.android.gms.common.internal.zzf.InterfaceC0020zzf
        public void zzg(ConnectionResult connectionResult) {
            if (connectionResult.isSuccess()) {
                zzf zzfVar = zzf.this;
                zzfVar.zza((zzr) null, zzfVar.zzzy());
            } else if (zzf.this.zzaRt != null) {
                zzf.this.zzaRt.onConnectionFailed(connectionResult);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public final class zzj extends zza {
        public final IBinder zzaRC;

        public zzj(int i, IBinder iBinder, Bundle bundle) {
            super(i, bundle);
            this.zzaRC = iBinder;
        }

        @Override // com.google.android.gms.common.internal.zzf.zza
        protected void zzm(ConnectionResult connectionResult) {
            if (zzf.this.zzaRt != null) {
                zzf.this.zzaRt.onConnectionFailed(connectionResult);
            }
            zzf.this.onConnectionFailed(connectionResult);
        }

        @Override // com.google.android.gms.common.internal.zzf.zza
        protected boolean zzzz() {
            try {
                String interfaceDescriptor = this.zzaRC.getInterfaceDescriptor();
                if (!zzf.this.zzeK().equals(interfaceDescriptor)) {
                    String valueOf = String.valueOf(zzf.this.zzeK());
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 34 + String.valueOf(interfaceDescriptor).length());
                    sb.append("service descriptor mismatch: ");
                    sb.append(valueOf);
                    sb.append(" vs. ");
                    sb.append(interfaceDescriptor);
                    Log.e("GmsClient", sb.toString());
                    return false;
                }
                IInterface zzh = zzf.this.zzh(this.zzaRC);
                if (zzh == null || !zzf.this.zza(2, 3, (int) zzh)) {
                    return false;
                }
                Bundle zzwi = zzf.this.zzwi();
                if (zzf.this.zzaRs != null) {
                    zzf.this.zzaRs.onConnected(zzwi);
                    return true;
                }
                return true;
            } catch (RemoteException e) {
                Log.w("GmsClient", "service probably died");
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public final class zzk extends zza {
        public zzk(int i, Bundle bundle) {
            super(i, bundle);
        }

        @Override // com.google.android.gms.common.internal.zzf.zza
        protected void zzm(ConnectionResult connectionResult) {
            zzf.this.zzaRn.zzg(connectionResult);
            zzf.this.onConnectionFailed(connectionResult);
        }

        @Override // com.google.android.gms.common.internal.zzf.zza
        protected boolean zzzz() {
            zzf.this.zzaRn.zzg(ConnectionResult.zzaJO);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public zzf(Context context, Looper looper, int i, zzb zzbVar, zzc zzcVar, String str) {
        this(context, looper, zzn.zzbb(context), GoogleApiAvailabilityLight.getInstance(), i, (zzb) zzac.zzC(zzbVar), (zzc) zzac.zzC(zzcVar), str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public zzf(Context context, Looper looper, zzn zznVar, GoogleApiAvailabilityLight googleApiAvailabilityLight, int i, zzb zzbVar, zzc zzcVar, String str) {
        this.zzrU = new Object();
        this.zzaRl = new Object();
        this.zzaRp = new ArrayList<>();
        this.zzaRr = 1;
        this.zzaRw = new AtomicInteger(0);
        this.mContext = (Context) zzac.zzb(context, "Context must not be null");
        this.zzrD = (Looper) zzac.zzb(looper, "Looper must not be null");
        this.zzaRk = (zzn) zzac.zzb(zznVar, "Supervisor must not be null");
        this.zzaMu = (GoogleApiAvailabilityLight) zzac.zzb(googleApiAvailabilityLight, "API availability must not be null");
        this.mHandler = new zzd(looper);
        this.zzaRu = i;
        this.zzaRs = zzbVar;
        this.zzaRt = zzcVar;
        this.zzaRv = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zza(int i, T t) {
        zzac.zzaw((i == 3) == (t != null));
        synchronized (this.zzrU) {
            this.zzaRr = i;
            this.zzaRo = t;
            if (i == 1) {
                zzzr();
            } else if (i == 2) {
                zzzq();
            } else if (i == 3) {
                zza((zzf<T>) t);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean zza(int i, int i2, T t) {
        synchronized (this.zzrU) {
            if (this.zzaRr != i) {
                return false;
            }
            zza(i2, (int) t);
            return true;
        }
    }

    private void zzzq() {
        if (this.zzaRq != null) {
            String valueOf = String.valueOf(zzeJ());
            String valueOf2 = String.valueOf(zzzo());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 70 + String.valueOf(valueOf2).length());
            sb.append("Calling connect() while still connected, missing disconnect() for ");
            sb.append(valueOf);
            sb.append(" on ");
            sb.append(valueOf2);
            Log.e("GmsClient", sb.toString());
            this.zzaRk.zzb(zzeJ(), zzzo(), this.zzaRq, zzzp());
            this.zzaRw.incrementAndGet();
        }
        this.zzaRq = new zzh(this.zzaRw.get());
        if (this.zzaRk.zza(zzeJ(), zzzo(), this.zzaRq, zzzp())) {
            return;
        }
        String valueOf3 = String.valueOf(zzeJ());
        String valueOf4 = String.valueOf(zzzo());
        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf3).length() + 34 + String.valueOf(valueOf4).length());
        sb2.append("unable to connect to service: ");
        sb2.append(valueOf3);
        sb2.append(" on ");
        sb2.append(valueOf4);
        Log.e("GmsClient", sb2.toString());
        zza(16, (Bundle) null, this.zzaRw.get());
    }

    private void zzzr() {
        if (this.zzaRq != null) {
            this.zzaRk.zzb(zzeJ(), zzzo(), this.zzaRq, zzzp());
            this.zzaRq = null;
        }
    }

    public void disconnect() {
        this.zzaRw.incrementAndGet();
        synchronized (this.zzaRp) {
            int size = this.zzaRp.size();
            for (int i = 0; i < size; i++) {
                this.zzaRp.get(i).zzzC();
            }
            this.zzaRp.clear();
        }
        synchronized (this.zzaRl) {
            this.zzaRm = null;
        }
        zza(1, null);
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int i;
        T t;
        zzv zzvVar;
        synchronized (this.zzrU) {
            i = this.zzaRr;
            t = this.zzaRo;
        }
        synchronized (this.zzaRl) {
            zzvVar = this.zzaRm;
        }
        printWriter.append((CharSequence) str).append("mConnectState=");
        printWriter.print(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "UNKNOWN" : "DISCONNECTING" : "CONNECTED" : "CONNECTING" : "DISCONNECTED");
        printWriter.append(" mService=");
        if (t == null) {
            printWriter.append("null");
        } else {
            printWriter.append((CharSequence) zzeK()).append("@").append((CharSequence) Integer.toHexString(System.identityHashCode(t.asBinder())));
        }
        printWriter.append(" mServiceBroker=");
        if (zzvVar == null) {
            printWriter.println("null");
        } else {
            printWriter.append("IGmsServiceBroker@").println(Integer.toHexString(System.identityHashCode(zzvVar.asBinder())));
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
        if (this.zzaRh > 0) {
            PrintWriter append = printWriter.append((CharSequence) str).append("lastConnectedTime=");
            long j = this.zzaRh;
            String valueOf = String.valueOf(simpleDateFormat.format(new Date(this.zzaRh)));
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 21);
            sb.append(j);
            sb.append(" ");
            sb.append(valueOf);
            append.println(sb.toString());
        }
        if (this.zzaRg > 0) {
            printWriter.append((CharSequence) str).append("lastSuspendedCause=");
            int i2 = this.zzaRf;
            printWriter.append((CharSequence) (i2 != 1 ? i2 != 2 ? String.valueOf(i2) : "CAUSE_NETWORK_LOST" : "CAUSE_SERVICE_DISCONNECTED"));
            PrintWriter append2 = printWriter.append(" lastSuspendedTime=");
            long j2 = this.zzaRg;
            String valueOf2 = String.valueOf(simpleDateFormat.format(new Date(this.zzaRg)));
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 21);
            sb2.append(j2);
            sb2.append(" ");
            sb2.append(valueOf2);
            append2.println(sb2.toString());
        }
        if (this.zzaRj > 0) {
            printWriter.append((CharSequence) str).append("lastFailedStatus=").append((CharSequence) CommonStatusCodes.getStatusCodeString(this.zzaRi));
            PrintWriter append3 = printWriter.append(" lastFailedTime=");
            long j3 = this.zzaRj;
            String valueOf3 = String.valueOf(simpleDateFormat.format(new Date(this.zzaRj)));
            StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf3).length() + 21);
            sb3.append(j3);
            sb3.append(" ");
            sb3.append(valueOf3);
            append3.println(sb3.toString());
        }
    }

    public Account getAccount() {
        return null;
    }

    public final Context getContext() {
        return this.mContext;
    }

    public final Looper getLooper() {
        return this.zzrD;
    }

    public boolean isConnected() {
        boolean z;
        synchronized (this.zzrU) {
            z = this.zzaRr == 3;
        }
        return z;
    }

    public boolean isConnecting() {
        boolean z;
        synchronized (this.zzrU) {
            z = this.zzaRr == 2;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onConnectionFailed(ConnectionResult connectionResult) {
        this.zzaRi = connectionResult.getErrorCode();
        this.zzaRj = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onConnectionSuspended(int i) {
        this.zzaRf = i;
        this.zzaRg = System.currentTimeMillis();
    }

    protected void zza(int i, Bundle bundle, int i2) {
        Handler handler = this.mHandler;
        handler.sendMessage(handler.obtainMessage(5, i2, -1, new zzk(i, bundle)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void zza(int i, IBinder iBinder, Bundle bundle, int i2) {
        Handler handler = this.mHandler;
        handler.sendMessage(handler.obtainMessage(1, i2, -1, new zzj(i, iBinder, bundle)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void zza(T t) {
        this.zzaRh = System.currentTimeMillis();
    }

    @Deprecated
    public final void zza(zze<?> zzeVar) {
        synchronized (this.zzaRp) {
            this.zzaRp.add(zzeVar);
        }
        Handler handler = this.mHandler;
        handler.sendMessage(handler.obtainMessage(2, this.zzaRw.get(), -1, zzeVar));
    }

    public void zza(InterfaceC0020zzf interfaceC0020zzf) {
        this.zzaRn = (InterfaceC0020zzf) zzac.zzb(interfaceC0020zzf, "Connection progress callbacks cannot be null.");
        zza(2, 0);
    }

    public void zza(InterfaceC0020zzf interfaceC0020zzf, int i, PendingIntent pendingIntent) {
        this.zzaRn = (InterfaceC0020zzf) zzac.zzb(interfaceC0020zzf, "Connection progress callbacks cannot be null.");
        Handler handler = this.mHandler;
        handler.sendMessage(handler.obtainMessage(3, this.zzaRw.get(), i, pendingIntent));
    }

    public void zza(zzr zzrVar, Set<Scope> set) {
        RemoteException e = null;
        com.google.android.gms.common.internal.zzj zzv = new com.google.android.gms.common.internal.zzj(this.zzaRu).zzcX(this.mContext.getPackageName()).zzv(zzql());
        if (set != null) {
            zzv.zzf(set);
        }
        if (zzqB()) {
            zzv.zzd(zzzu()).zzb(zzrVar);
        } else if (zzzx()) {
            zzv.zzd(getAccount());
        }
        zzv.zza(zzzt());
        try {
            synchronized (this.zzaRl) {
                if (this.zzaRm != null) {
                    this.zzaRm.zza(new zzg(this, this.zzaRw.get()), zzv);
                } else {
                    Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                }
            }
        } catch (DeadObjectException e_caught) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e_caught);
            zzfW(1);
        } catch (RemoteException e2) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e2);
            zza(8, (IBinder) null, (Bundle) null, this.zzaRw.get());
        } catch (SecurityException e3) {
            throw e3;
        } catch (RuntimeException e4) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e4);
            zza(8, (IBinder) null, (Bundle) null, this.zzaRw.get());
        }
    }

    protected abstract String zzeJ();

    protected abstract String zzeK();

    public void zzfW(int i) {
        Handler handler = this.mHandler;
        handler.sendMessage(handler.obtainMessage(4, this.zzaRw.get(), i));
    }

    protected abstract T zzh(IBinder iBinder);

    public boolean zzqB() {
        return false;
    }

    public boolean zzqP() {
        return false;
    }

    public Intent zzqQ() {
        throw new UnsupportedOperationException("Not a sign in API");
    }

    protected Bundle zzql() {
        return new Bundle();
    }

    public boolean zzwT() {
        return true;
    }

    public IBinder zzwU() {
        synchronized (this.zzaRl) {
            if (this.zzaRm == null) {
                return null;
            }
            return this.zzaRm.asBinder();
        }
    }

    public Bundle zzwi() {
        return null;
    }

    protected String zzzo() {
        return "com.google.android.gms";
    }

    protected final String zzzp() {
        String str = this.zzaRv;
        return str == null ? this.mContext.getClass().getName() : str;
    }

    public void zzzs() {
        int isGooglePlayServicesAvailable = this.zzaMu.isGooglePlayServicesAvailable(this.mContext);
        if (isGooglePlayServicesAvailable == 0) {
            zza(new zzi());
            return;
        }
        zza(1, null);
        zza(new zzi(), isGooglePlayServicesAvailable, (PendingIntent) null);
    }

    public com.google.android.gms.common.zzc[] zzzt() {
        return new com.google.android.gms.common.zzc[0];
    }

    public final Account zzzu() {
        return getAccount() != null ? getAccount() : new Account("<<default account>>", "com.google");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void zzzv() {
        if (!isConnected()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    public final T zzzw() throws DeadObjectException {
        T t;
        synchronized (this.zzrU) {
            if (this.zzaRr == 4) {
                throw new DeadObjectException();
            }
            zzzv();
            zzac.zza(this.zzaRo != null, "Client is connected but service is null");
            t = this.zzaRo;
        }
        return t;
    }

    public boolean zzzx() {
        return false;
    }

    protected Set<Scope> zzzy() {
        return Collections.EMPTY_SET;
    }
}
