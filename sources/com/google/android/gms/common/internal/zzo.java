package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.internal.zzn;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzo extends zzn implements Handler.Callback {
    private final Handler mHandler;
    private final HashMap<zzn.zza, zza> zzaSh = new HashMap<>();
    private final com.google.android.gms.common.stats.zza zzaSi = com.google.android.gms.common.stats.zza.zzAu();
    private final long zzaSj = 5000;
    private final long zzaSk = 300000;
    private final Context zzwB;

    /* loaded from: classes.dex */
    private final class zza implements ServiceConnection {
        private boolean zzaSm;
        private final zzn.zza zzaSn;
        private ComponentName zzauU;
        private IBinder zzsA;
        private final Set<ServiceConnection> zzaSl = new HashSet();
        private int mState = 2;

        public zza(zzn.zza zzaVar) {
            this.zzaSn = zzaVar;
        }

        public IBinder getBinder() {
            return this.zzsA;
        }

        public ComponentName getComponentName() {
            return this.zzauU;
        }

        public int getState() {
            return this.mState;
        }

        public boolean isBound() {
            return this.zzaSm;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            synchronized (zzo.this.zzaSh) {
                zzo.this.mHandler.removeMessages(1, this.zzaSn);
                this.zzsA = iBinder;
                this.zzauU = componentName;
                for (ServiceConnection serviceConnection : this.zzaSl) {
                    serviceConnection.onServiceConnected(componentName, iBinder);
                }
                this.mState = 1;
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            synchronized (zzo.this.zzaSh) {
                zzo.this.mHandler.removeMessages(1, this.zzaSn);
                this.zzsA = null;
                this.zzauU = componentName;
                for (ServiceConnection serviceConnection : this.zzaSl) {
                    serviceConnection.onServiceDisconnected(componentName);
                }
                this.mState = 2;
            }
        }

        public void zza(ServiceConnection serviceConnection, String str) {
            zzo.this.zzaSi.zza(zzo.this.zzwB, serviceConnection, str, this.zzaSn.zzzT());
            this.zzaSl.add(serviceConnection);
        }

        public boolean zza(ServiceConnection serviceConnection) {
            return this.zzaSl.contains(serviceConnection);
        }

        public void zzb(ServiceConnection serviceConnection, String str) {
            zzo.this.zzaSi.zzb(zzo.this.zzwB, serviceConnection);
            this.zzaSl.remove(serviceConnection);
        }

        public void zzcY(String str) {
            this.mState = 3;
            boolean zza = zzo.this.zzaSi.zza(zzo.this.zzwB, str, this.zzaSn.zzzT(), this, 129);
            this.zzaSm = zza;
            if (zza) {
                zzo.this.mHandler.sendMessageDelayed(zzo.this.mHandler.obtainMessage(1, this.zzaSn), zzo.this.zzaSk);
                return;
            }
            this.mState = 2;
            try {
                zzo.this.zzaSi.zza(zzo.this.zzwB, this);
            } catch (IllegalArgumentException e) {
            }
        }

        public void zzcZ(String str) {
            zzo.this.mHandler.removeMessages(1, this.zzaSn);
            zzo.this.zzaSi.zza(zzo.this.zzwB, this);
            this.zzaSm = false;
            this.mState = 2;
        }

        public boolean zzzU() {
            return this.zzaSl.isEmpty();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzo(Context context) {
        this.zzwB = context.getApplicationContext();
        this.mHandler = new Handler(context.getMainLooper(), this);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            synchronized (this.zzaSh) {
                zzn.zza zzaVar = (zzn.zza) message.obj;
                zza zzaVar2 = this.zzaSh.get(zzaVar);
                if (zzaVar2 != null && zzaVar2.zzzU()) {
                    if (zzaVar2.isBound()) {
                        zzaVar2.zzcZ("GmsClientSupervisor");
                    }
                    this.zzaSh.remove(zzaVar);
                }
            }
            return true;
        } else if (i != 1) {
            return false;
        } else {
            synchronized (this.zzaSh) {
                zzn.zza zzaVar3 = (zzn.zza) message.obj;
                zza zzaVar4 = this.zzaSh.get(zzaVar3);
                if (zzaVar4 != null && zzaVar4.getState() == 3) {
                    String valueOf = String.valueOf(zzaVar3);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 47);
                    sb.append("Timeout waiting for ServiceConnection callback ");
                    sb.append(valueOf);
                    Log.wtf("GmsClientSupervisor", sb.toString(), new Exception());
                    ComponentName componentName = zzaVar4.getComponentName();
                    if (componentName == null) {
                        componentName = zzaVar3.getComponentName();
                    }
                    if (componentName == null) {
                        componentName = new ComponentName(zzaVar3.getPackage(), "unknown");
                    }
                    zzaVar4.onServiceDisconnected(componentName);
                }
            }
            return true;
        }
    }

    @Override // com.google.android.gms.common.internal.zzn
    protected boolean zza(zzn.zza zzaVar, ServiceConnection serviceConnection, String str) {
        boolean isBound;
        zzac.zzb(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.zzaSh) {
            zza zzaVar2 = this.zzaSh.get(zzaVar);
            if (zzaVar2 == null) {
                zzaVar2 = new zza(zzaVar);
                zzaVar2.zza(serviceConnection, str);
                zzaVar2.zzcY(str);
                this.zzaSh.put(zzaVar, zzaVar2);
            } else {
                this.mHandler.removeMessages(0, zzaVar);
                if (zzaVar2.zza(serviceConnection)) {
                    String valueOf = String.valueOf(zzaVar);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(valueOf);
                    throw new IllegalStateException(sb.toString());
                }
                zzaVar2.zza(serviceConnection, str);
                int state = zzaVar2.getState();
                if (state == 1) {
                    serviceConnection.onServiceConnected(zzaVar2.getComponentName(), zzaVar2.getBinder());
                } else if (state == 2) {
                    zzaVar2.zzcY(str);
                }
            }
            isBound = zzaVar2.isBound();
        }
        return isBound;
    }

    @Override // com.google.android.gms.common.internal.zzn
    protected void zzb(zzn.zza zzaVar, ServiceConnection serviceConnection, String str) {
        zzac.zzb(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.zzaSh) {
            zza zzaVar2 = this.zzaSh.get(zzaVar);
            if (zzaVar2 == null) {
                String valueOf = String.valueOf(zzaVar);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 50);
                sb.append("Nonexistent connection status for service config: ");
                sb.append(valueOf);
                throw new IllegalStateException(sb.toString());
            } else if (!zzaVar2.zza(serviceConnection)) {
                String valueOf2 = String.valueOf(zzaVar);
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 76);
                sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                sb2.append(valueOf2);
                throw new IllegalStateException(sb2.toString());
            } else {
                zzaVar2.zzb(serviceConnection, str);
                if (zzaVar2.zzzU()) {
                    this.mHandler.sendMessageDelayed(this.mHandler.obtainMessage(0, zzaVar), this.zzaSj);
                }
            }
        }
    }
}
