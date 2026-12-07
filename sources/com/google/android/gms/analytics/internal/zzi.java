package com.google.android.gms.analytics.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.analytics.internal.zzac;
import java.util.Collections;

/* loaded from: classes.dex */
public class zzi extends zzd {
    private final zza zzadU;
    private zzac zzadV;
    private final zzu zzadW;
    private zzal zzadX;

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public class zza implements ServiceConnection {
        private volatile zzac zzadZ;
        private volatile boolean zzaea;

        protected zza() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            com.google.android.gms.common.internal.zzac.zzcU("AnalyticsServiceConnection.onServiceConnected");
            synchronized (this) {
                if (iBinder == null) {
                    zzi.this.zzbv("Service connected with null binder");
                    notifyAll();
                    return;
                }
                zzac zzacVar = null;
                try {
                    String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                    if ("com.google.android.gms.analytics.internal.IAnalyticsService".equals(interfaceDescriptor)) {
                        zzacVar = zzac.zza.zzap(iBinder);
                        zzi.this.zzbr("Bound to IAnalyticsService interface");
                    } else {
                        zzi.this.zze("Got binder with a wrong descriptor", interfaceDescriptor);
                    }
                } catch (RemoteException e) {
                    zzi.this.zzbv("Service connect failed to get IAnalyticsService");
                }
                if (zzacVar == null) {
                    try {
                        com.google.android.gms.common.stats.zza.zzAu().zza(zzi.this.getContext(), zzi.this.zzadU);
                    } catch (IllegalArgumentException e2) {
                    }
                } else if (this.zzaea) {
                    this.zzadZ = zzacVar;
                } else {
                    zzi.this.zzbu("onServiceConnected received after the timeout limit");
                    final zzac finalZzacVar = zzacVar;
                    zzi.this.zznt().zzg(new Runnable() { // from class: com.google.android.gms.analytics.internal.zzi.zza.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (zzi.this.isConnected()) {
                                return;
                            }
                            zzi.this.zzbs("Connected to service after a timeout");
                            zzi.this.zza(finalZzacVar);
                        }
                    });
                }
                notifyAll();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(final ComponentName componentName) {
            com.google.android.gms.common.internal.zzac.zzcU("AnalyticsServiceConnection.onServiceDisconnected");
            final zzac finalZzacVar = zzacVar;
                    zzi.this.zznt().zzg(new Runnable() { // from class: com.google.android.gms.analytics.internal.zzi.zza.2
                @Override // java.lang.Runnable
                public void run() {
                    zzi.this.onServiceDisconnected(componentName);
                }
            });
        }

        public zzac zznP() {
            zzi.this.zzmW();
            Intent intent = new Intent("com.google.android.gms.analytics.service.START");
            intent.setComponent(new ComponentName("com.google.android.gms", "com.google.android.gms.analytics.service.AnalyticsService"));
            Context context = zzi.this.getContext();
            intent.putExtra("app_package_name", context.getPackageName());
            com.google.android.gms.common.stats.zza zzAu = com.google.android.gms.common.stats.zza.zzAu();
            synchronized (this) {
                this.zzadZ = null;
                this.zzaea = true;
                boolean zza = zzAu.zza(context, intent, zzi.this.zzadU, 129);
                zzi.this.zza("Bind to service requested", Boolean.valueOf(zza));
                if (!zza) {
                    this.zzaea = false;
                    return null;
                }
                try {
                    wait(zzi.this.zzns().zzoQ());
                } catch (InterruptedException e) {
                    zzi.this.zzbu("Wait for service connect was interrupted");
                }
                this.zzaea = false;
                zzac zzacVar = this.zzadZ;
                this.zzadZ = null;
                if (zzacVar == null) {
                    zzi.this.zzbv("Successfully bound to service but never got onServiceConnected callback");
                }
                return zzacVar;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public zzi(zzf zzfVar) {
        super(zzfVar);
        this.zzadX = new zzal(zzfVar.zznq());
        this.zzadU = new zza();
        this.zzadW = new zzu(zzfVar) { // from class: com.google.android.gms.analytics.internal.zzi.1
            @Override // com.google.android.gms.analytics.internal.zzu
            public void run() {
                zzi.this.zznO();
            }
        };
    }

    private void onDisconnect() {
        zzmF().zznm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onServiceDisconnected(ComponentName componentName) {
        zzmW();
        if (this.zzadV != null) {
            this.zzadV = null;
            zza("Disconnected from device AnalyticsService", componentName);
            onDisconnect();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zza(zzac zzacVar) {
        zzmW();
        this.zzadV = zzacVar;
        zznN();
        zzmF().onServiceConnected();
    }

    private void zznN() {
        this.zzadX.start();
        this.zzadW.zzC(zzns().zzoP());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zznO() {
        zzmW();
        if (isConnected()) {
            zzbr("Inactivity, disconnecting from device AnalyticsService");
            disconnect();
        }
    }

    public boolean connect() {
        zzmW();
        zznA();
        if (this.zzadV != null) {
            return true;
        }
        zzac zznP = this.zzadU.zznP();
        if (zznP != null) {
            this.zzadV = zznP;
            zznN();
            return true;
        }
        return false;
    }

    public void disconnect() {
        zzmW();
        zznA();
        try {
            com.google.android.gms.common.stats.zza.zzAu().zza(getContext(), this.zzadU);
        } catch (IllegalArgumentException e) {
        } catch (IllegalStateException e2) {
        }
        if (this.zzadV != null) {
            this.zzadV = null;
            onDisconnect();
        }
    }

    public boolean isConnected() {
        zzmW();
        zznA();
        return this.zzadV != null;
    }

    @Override // com.google.android.gms.analytics.internal.zzd
    protected void onInitialize() {
    }

    public boolean zzb(zzab zzabVar) {
        com.google.android.gms.common.internal.zzac.zzC(zzabVar);
        zzmW();
        zznA();
        zzac zzacVar = this.zzadV;
        if (zzacVar == null) {
            return false;
        }
        try {
            zzacVar.zza(zzabVar.zzfN(), zzabVar.zzpp(), zzabVar.zzpr() ? zzns().zzoI() : zzns().zzoJ(), Collections.emptyList());
            zznN();
            return true;
        } catch (RemoteException e) {
            zzbr("Failed to send hits to AnalyticsService");
            return false;
        }
    }
}
