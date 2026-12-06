package com.google.android.gms.analytics.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class zzag extends BroadcastReceiver {
    static final String zzafo = zzag.class.getName();
    private final zzf zzadx;
    private boolean zzafp;
    private boolean zzafq;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzag(zzf zzfVar) {
        com.google.android.gms.common.internal.zzac.zzC(zzfVar);
        this.zzadx = zzfVar;
    }

    private Context getContext() {
        return this.zzadx.getContext();
    }

    private zzb zzmF() {
        return this.zzadx.zzmF();
    }

    private zzaf zznr() {
        return this.zzadx.zznr();
    }

    private void zzpx() {
        zznr();
        zzmF();
    }

    public boolean isConnected() {
        if (!this.zzafp) {
            this.zzadx.zznr().zzbu("Connectivity unknown. Receiver not registered");
        }
        return this.zzafq;
    }

    protected boolean isNetworkConnected() {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) getContext().getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isConnected();
            }
            return false;
        } catch (SecurityException e) {
            return false;
        }
    }

    public boolean isRegistered() {
        return this.zzafp;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        zzpx();
        String action = intent.getAction();
        this.zzadx.zznr().zza("NetworkBroadcastReceiver received action", action);
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            boolean isNetworkConnected = isNetworkConnected();
            if (this.zzafq != isNetworkConnected) {
                this.zzafq = isNetworkConnected;
                zzmF().zzR(isNetworkConnected);
            }
        } else if (!"com.google.analytics.RADIO_POWERED".equals(action)) {
            this.zzadx.zznr().zzd("NetworkBroadcastReceiver received unknown action", action);
        } else if (intent.hasExtra(zzafo)) {
        } else {
            zzmF().zznn();
        }
    }

    public void unregister() {
        if (isRegistered()) {
            this.zzadx.zznr().zzbr("Unregistering connectivity change receiver");
            this.zzafp = false;
            this.zzafq = false;
            try {
                getContext().unregisterReceiver(this);
            } catch (IllegalArgumentException e) {
                zznr().zze("Failed to unregister the network broadcast receiver", e);
            }
        }
    }

    public void zzpw() {
        zzpx();
        if (this.zzafp) {
            return;
        }
        Context context = getContext();
        context.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        IntentFilter intentFilter = new IntentFilter("com.google.analytics.RADIO_POWERED");
        intentFilter.addCategory(context.getPackageName());
        context.registerReceiver(this, intentFilter);
        this.zzafq = isNetworkConnected();
        this.zzadx.zznr().zza("Registering connectivity change receiver. Network connected", Boolean.valueOf(this.zzafq));
        this.zzafp = true;
    }

    public void zzpy() {
        int i = Build.VERSION.SDK_INT;
        Context context = getContext();
        Intent intent = new Intent("com.google.analytics.RADIO_POWERED");
        intent.addCategory(context.getPackageName());
        intent.putExtra(zzafo, true);
        context.sendOrderedBroadcast(intent, null);
    }
}
