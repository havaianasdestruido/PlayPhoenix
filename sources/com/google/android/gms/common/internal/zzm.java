package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class zzm implements Handler.Callback {
    private final Handler mHandler;
    private final zza zzaRX;
    private final ArrayList<GoogleApiClient.ConnectionCallbacks> zzaRY = new ArrayList<>();
    final ArrayList<GoogleApiClient.ConnectionCallbacks> zzaRZ = new ArrayList<>();
    private final ArrayList<GoogleApiClient.OnConnectionFailedListener> zzaSa = new ArrayList<>();
    private volatile boolean zzaSb = false;
    private final AtomicInteger zzaSc = new AtomicInteger(0);
    private boolean zzaSd = false;
    private final Object zzrU = new Object();

    /* loaded from: classes.dex */
    public interface zza {
        boolean isConnected();

        Bundle zzwi();
    }

    public zzm(Looper looper, zza zzaVar) {
        this.zzaRX = zzaVar;
        this.mHandler = new Handler(looper, this);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 1) {
            int i = message.what;
            StringBuilder sb = new StringBuilder(45);
            sb.append("Don't know how to handle message: ");
            sb.append(i);
            Log.wtf("GmsClientEvents", sb.toString(), new Exception());
            return false;
        }
        GoogleApiClient.ConnectionCallbacks connectionCallbacks = (GoogleApiClient.ConnectionCallbacks) message.obj;
        synchronized (this.zzrU) {
            if (this.zzaSb && this.zzaRX.isConnected() && this.zzaRY.contains(connectionCallbacks)) {
                connectionCallbacks.onConnected(this.zzaRX.zzwi());
            }
        }
        return true;
    }

    public void registerConnectionCallbacks(GoogleApiClient.ConnectionCallbacks connectionCallbacks) {
        zzac.zzC(connectionCallbacks);
        synchronized (this.zzrU) {
            if (this.zzaRY.contains(connectionCallbacks)) {
                String valueOf = String.valueOf(connectionCallbacks);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 62);
                sb.append("registerConnectionCallbacks(): listener ");
                sb.append(valueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                this.zzaRY.add(connectionCallbacks);
            }
        }
        if (this.zzaRX.isConnected()) {
            Handler handler = this.mHandler;
            handler.sendMessage(handler.obtainMessage(1, connectionCallbacks));
        }
    }

    public void registerConnectionFailedListener(GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        zzac.zzC(onConnectionFailedListener);
        synchronized (this.zzrU) {
            if (this.zzaSa.contains(onConnectionFailedListener)) {
                String valueOf = String.valueOf(onConnectionFailedListener);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 67);
                sb.append("registerConnectionFailedListener(): listener ");
                sb.append(valueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                this.zzaSa.add(onConnectionFailedListener);
            }
        }
    }

    public void unregisterConnectionCallbacks(GoogleApiClient.ConnectionCallbacks connectionCallbacks) {
        zzac.zzC(connectionCallbacks);
        synchronized (this.zzrU) {
            if (!this.zzaRY.remove(connectionCallbacks)) {
                String valueOf = String.valueOf(connectionCallbacks);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 52);
                sb.append("unregisterConnectionCallbacks(): listener ");
                sb.append(valueOf);
                sb.append(" not found");
                Log.w("GmsClientEvents", sb.toString());
            } else if (this.zzaSd) {
                this.zzaRZ.add(connectionCallbacks);
            }
        }
    }

    public void unregisterConnectionFailedListener(GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        zzac.zzC(onConnectionFailedListener);
        synchronized (this.zzrU) {
            if (!this.zzaSa.remove(onConnectionFailedListener)) {
                String valueOf = String.valueOf(onConnectionFailedListener);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 57);
                sb.append("unregisterConnectionFailedListener(): listener ");
                sb.append(valueOf);
                sb.append(" not found");
                Log.w("GmsClientEvents", sb.toString());
            }
        }
    }

    public void zzfZ(int i) {
        zzac.zza(Looper.myLooper() == this.mHandler.getLooper(), "onUnintentionalDisconnection must only be called on the Handler thread");
        this.mHandler.removeMessages(1);
        synchronized (this.zzrU) {
            this.zzaSd = true;
            ArrayList arrayList = new ArrayList(this.zzaRY);
            int i2 = this.zzaSc.get();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                GoogleApiClient.ConnectionCallbacks connectionCallbacks = (GoogleApiClient.ConnectionCallbacks) it.next();
                if (!this.zzaSb || this.zzaSc.get() != i2) {
                    break;
                } else if (this.zzaRY.contains(connectionCallbacks)) {
                    connectionCallbacks.onConnectionSuspended(i);
                }
            }
            this.zzaRZ.clear();
            this.zzaSd = false;
        }
    }

    public void zzn(ConnectionResult connectionResult) {
        zzac.zza(Looper.myLooper() == this.mHandler.getLooper(), "onConnectionFailure must only be called on the Handler thread");
        this.mHandler.removeMessages(1);
        synchronized (this.zzrU) {
            ArrayList arrayList = new ArrayList(this.zzaSa);
            int i = this.zzaSc.get();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener = (GoogleApiClient.OnConnectionFailedListener) it.next();
                if (this.zzaSb && this.zzaSc.get() == i) {
                    if (this.zzaSa.contains(onConnectionFailedListener)) {
                        onConnectionFailedListener.onConnectionFailed(connectionResult);
                    }
                }
                return;
            }
        }
    }

    public void zzw(Bundle bundle) {
        boolean z = true;
        zzac.zza(Looper.myLooper() == this.mHandler.getLooper(), "onConnectionSuccess must only be called on the Handler thread");
        synchronized (this.zzrU) {
            zzac.zzav(!this.zzaSd);
            this.mHandler.removeMessages(1);
            this.zzaSd = true;
            if (this.zzaRZ.size() != 0) {
                z = false;
            }
            zzac.zzav(z);
            ArrayList arrayList = new ArrayList(this.zzaRY);
            int i = this.zzaSc.get();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                GoogleApiClient.ConnectionCallbacks connectionCallbacks = (GoogleApiClient.ConnectionCallbacks) it.next();
                if (!this.zzaSb || !this.zzaRX.isConnected() || this.zzaSc.get() != i) {
                    break;
                } else if (!this.zzaRZ.contains(connectionCallbacks)) {
                    connectionCallbacks.onConnected(bundle);
                }
            }
            this.zzaRZ.clear();
            this.zzaSd = false;
        }
    }

    public void zzzR() {
        this.zzaSb = false;
        this.zzaSc.incrementAndGet();
    }

    public void zzzS() {
        this.zzaSb = true;
    }
}
