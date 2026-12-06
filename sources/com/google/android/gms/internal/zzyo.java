package com.google.android.gms.internal;

import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* loaded from: classes.dex */
public class zzyo extends zzys {
    private final SparseArray<zza> zzaLr;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class zza implements GoogleApiClient.OnConnectionFailedListener {
        public final int zzaLs;
        public final GoogleApiClient zzaLt;
        public final GoogleApiClient.OnConnectionFailedListener zzaLu;

        public zza(int i, GoogleApiClient googleApiClient, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
            this.zzaLs = i;
            this.zzaLt = googleApiClient;
            this.zzaLu = onConnectionFailedListener;
            googleApiClient.registerConnectionFailedListener(this);
        }

        public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.append((CharSequence) str).append("GoogleApiClient #").print(this.zzaLs);
            printWriter.println(":");
            this.zzaLt.dump(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
        public void onConnectionFailed(ConnectionResult connectionResult) {
            String valueOf = String.valueOf(connectionResult);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 27);
            sb.append("beginFailureResolution for ");
            sb.append(valueOf);
            Log.d("AutoManageHelper", sb.toString());
            zzyo.this.zzb(connectionResult, this.zzaLs);
        }

        public void zzxk() {
            this.zzaLt.unregisterConnectionFailedListener(this);
            this.zzaLt.disconnect();
        }
    }

    private zzyo(zzzt zzztVar) {
        super(zzztVar);
        this.zzaLr = new SparseArray<>();
        this.zzaOu.zza("AutoManageHelper", this);
    }

    public static zzyo zza(zzzr zzzrVar) {
        zzzt zzc = zzc(zzzrVar);
        zzyo zzyoVar = (zzyo) zzc.zza("AutoManageHelper", zzyo.class);
        return zzyoVar != null ? zzyoVar : new zzyo(zzc);
    }

    @Override // com.google.android.gms.internal.zzzs
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        for (int i = 0; i < this.zzaLr.size(); i++) {
            this.zzaLr.valueAt(i).dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // com.google.android.gms.internal.zzys, com.google.android.gms.internal.zzzs
    public void onStart() {
        super.onStart();
        boolean z = this.mStarted;
        String valueOf = String.valueOf(this.zzaLr);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 14);
        sb.append("onStart ");
        sb.append(z);
        sb.append(" ");
        sb.append(valueOf);
        Log.d("AutoManageHelper", sb.toString());
        if (this.zzaLD) {
            return;
        }
        for (int i = 0; i < this.zzaLr.size(); i++) {
            this.zzaLr.valueAt(i).zzaLt.connect();
        }
    }

    @Override // com.google.android.gms.internal.zzys, com.google.android.gms.internal.zzzs
    public void onStop() {
        super.onStop();
        for (int i = 0; i < this.zzaLr.size(); i++) {
            this.zzaLr.valueAt(i).zzaLt.disconnect();
        }
    }

    public void zza(int i, GoogleApiClient googleApiClient, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        com.google.android.gms.common.internal.zzac.zzb(googleApiClient, "GoogleApiClient instance cannot be null");
        boolean z = this.zzaLr.indexOfKey(i) < 0;
        StringBuilder sb = new StringBuilder(54);
        sb.append("Already managing a GoogleApiClient with id ");
        sb.append(i);
        com.google.android.gms.common.internal.zzac.zza(z, sb.toString());
        boolean z2 = this.mStarted;
        boolean z3 = this.zzaLD;
        StringBuilder sb2 = new StringBuilder(54);
        sb2.append("starting AutoManage for client ");
        sb2.append(i);
        sb2.append(" ");
        sb2.append(z2);
        sb2.append(" ");
        sb2.append(z3);
        Log.d("AutoManageHelper", sb2.toString());
        this.zzaLr.put(i, new zza(i, googleApiClient, onConnectionFailedListener));
        if (!this.mStarted || this.zzaLD) {
            return;
        }
        String valueOf = String.valueOf(googleApiClient);
        StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf).length() + 11);
        sb3.append("connecting ");
        sb3.append(valueOf);
        Log.d("AutoManageHelper", sb3.toString());
        googleApiClient.connect();
    }

    @Override // com.google.android.gms.internal.zzys
    protected void zza(ConnectionResult connectionResult, int i) {
        Log.w("AutoManageHelper", "Unresolved error while connecting client. Stopping auto-manage.");
        if (i < 0) {
            Log.wtf("AutoManageHelper", "AutoManageLifecycleHelper received onErrorResolutionFailed callback but no failing client ID is set", new Exception());
            return;
        }
        zza zzaVar = this.zzaLr.get(i);
        if (zzaVar != null) {
            zzfE(i);
            GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener = zzaVar.zzaLu;
            if (onConnectionFailedListener != null) {
                onConnectionFailedListener.onConnectionFailed(connectionResult);
            }
        }
    }

    public void zzfE(int i) {
        zza zzaVar = this.zzaLr.get(i);
        this.zzaLr.remove(i);
        if (zzaVar != null) {
            zzaVar.zzxk();
        }
    }

    @Override // com.google.android.gms.internal.zzys
    protected void zzxj() {
        for (int i = 0; i < this.zzaLr.size(); i++) {
            this.zzaLr.valueAt(i).zzaLt.connect();
        }
    }
}
