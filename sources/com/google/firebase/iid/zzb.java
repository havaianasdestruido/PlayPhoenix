package com.google.firebase.iid;

import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.IBinder;
import android.os.Process;
import android.support.v4.content.WakefulBroadcastReceiver;
import android.util.Log;
import android.util.Pair;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes2.dex */
public abstract class zzb extends Service {
    private Binder vV;
    private int vW;
    final ExecutorService zzbOA = Executors.newSingleThreadExecutor();
    private final Object zzrU = new Object();
    private int vX = 0;

    /* loaded from: classes2.dex */
    public static class zza extends Binder {
        private final zzb wa;

        zza(zzb zzbVar) {
            this.wa = zzbVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void zza(BroadcastReceiver.PendingResult pendingResult) {
            if (pendingResult != null) {
                pendingResult.finish();
            }
        }

        public void zza(final Intent intent, final BroadcastReceiver.PendingResult pendingResult) {
            if (Binder.getCallingUid() != Process.myUid()) {
                throw new SecurityException("Binding only allowed within app");
            }
            if (Log.isLoggable("EnhancedIntentService", 3)) {
                Log.d("EnhancedIntentService", "service received new intent via bind strategy");
            }
            if (this.wa.zzO(intent)) {
                zza(pendingResult);
                return;
            }
            if (Log.isLoggable("EnhancedIntentService", 3)) {
                Log.d("EnhancedIntentService", "intent being queued for bg execution");
            }
            this.wa.zzbOA.execute(new Runnable() { // from class: com.google.firebase.iid.zzb.zza.1
                @Override // java.lang.Runnable
                public void run() {
                    if (Log.isLoggable("EnhancedIntentService", 3)) {
                        Log.d("EnhancedIntentService", "bg processing of the intent starting now");
                    }
                    zza.this.wa.handleIntent(intent);
                    zza.zza(pendingResult);
                }
            });
        }
    }

    /* renamed from: com.google.firebase.iid.zzb$zzb  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class ServiceConnectionC0205zzb implements ServiceConnection {
        private final Intent wd;
        private zza wf;
        private final Context zzqm;
        private final Queue<Pair<Intent, BroadcastReceiver.PendingResult>> we = new LinkedList();
        private boolean wg = false;

        public ServiceConnectionC0205zzb(Context context, String str) {
            this.zzqm = context.getApplicationContext();
            this.wd = new Intent(str).setPackage(this.zzqm.getPackageName());
        }

        private synchronized void zzyt() {
            if (Log.isLoggable("EnhancedIntentService", 3)) {
                Log.d("EnhancedIntentService", "flush queue called");
            }
            while (!this.we.isEmpty()) {
                if (Log.isLoggable("EnhancedIntentService", 3)) {
                    Log.d("EnhancedIntentService", "found intent to be delivered");
                }
                if (this.wf == null || !this.wf.isBinderAlive()) {
                    if (Log.isLoggable("EnhancedIntentService", 3)) {
                        boolean z = !this.wg;
                        StringBuilder sb = new StringBuilder(39);
                        sb.append("binder is dead. start connection? ");
                        sb.append(z);
                        Log.d("EnhancedIntentService", sb.toString());
                    }
                    if (!this.wg) {
                        this.wg = true;
                        try {
                        } catch (SecurityException e) {
                            Log.e("EnhancedIntentService", "Exception while binding the service", e);
                        }
                        if (com.google.android.gms.common.stats.zza.zzAu().zza(this.zzqm, this.wd, this, 65)) {
                            return;
                        }
                        Log.e("EnhancedIntentService", "binding to the service failed");
                        while (!this.we.isEmpty()) {
                            ((BroadcastReceiver.PendingResult) this.we.poll().second).finish();
                        }
                    }
                    return;
                }
                if (Log.isLoggable("EnhancedIntentService", 3)) {
                    Log.d("EnhancedIntentService", "binder is alive, sending the intent.");
                }
                Pair<Intent, BroadcastReceiver.PendingResult> poll = this.we.poll();
                this.wf.zza((Intent) poll.first, (BroadcastReceiver.PendingResult) poll.second);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            synchronized (this) {
                this.wg = false;
                this.wf = (zza) iBinder;
                if (Log.isLoggable("EnhancedIntentService", 3)) {
                    String valueOf = String.valueOf(componentName);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 20);
                    sb.append("onServiceConnected: ");
                    sb.append(valueOf);
                    Log.d("EnhancedIntentService", sb.toString());
                }
                zzyt();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            if (Log.isLoggable("EnhancedIntentService", 3)) {
                String valueOf = String.valueOf(componentName);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 23);
                sb.append("onServiceDisconnected: ");
                sb.append(valueOf);
                Log.d("EnhancedIntentService", sb.toString());
            }
            zzyt();
        }

        public synchronized void zzb(Intent intent, BroadcastReceiver.PendingResult pendingResult) {
            if (Log.isLoggable("EnhancedIntentService", 3)) {
                Log.d("EnhancedIntentService", "new intent queued in the bind-strategy delivery");
            }
            this.we.add(new Pair<>(intent, pendingResult));
            zzyt();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzM(Intent intent) {
        if (intent != null) {
            WakefulBroadcastReceiver.completeWakefulIntent(intent);
        }
        synchronized (this.zzrU) {
            int i = this.vX - 1;
            this.vX = i;
            if (i == 0) {
                zzBb(this.vW);
            }
        }
    }

    public abstract void handleIntent(Intent intent);

    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            Log.d("EnhancedIntentService", "Service received bind request");
        }
        if (this.vV == null) {
            this.vV = new zza(this);
        }
        return this.vV;
    }

    @Override // android.app.Service
    public final int onStartCommand(final Intent intent, int i, int i2) {
        synchronized (this.zzrU) {
            this.vW = i2;
            this.vX++;
        }
        final Intent zzN = zzN(intent);
        if (zzN == null) {
            zzM(intent);
            return 2;
        } else if (zzO(zzN)) {
            zzM(intent);
            return 2;
        } else {
            this.zzbOA.execute(new Runnable() { // from class: com.google.firebase.iid.zzb.1
                @Override // java.lang.Runnable
                public void run() {
                    zzb.this.handleIntent(zzN);
                    zzb.this.zzM(intent);
                }
            });
            return 3;
        }
    }

    boolean zzBb(int i) {
        return stopSelfResult(i);
    }

    protected Intent zzN(Intent intent) {
        return intent;
    }

    public boolean zzO(Intent intent) {
        return false;
    }
}
