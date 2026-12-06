package com.google.android.gms.analytics;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.text.TextUtils;
import com.google.android.gms.analytics.internal.zzaf;
import com.google.android.gms.analytics.internal.zzao;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.stats.WakeLock;

/* loaded from: classes.dex */
public class CampaignTrackingService extends Service {
    private static Boolean zzabj;
    private Handler mHandler;

    private Handler getHandler() {
        Handler handler = this.mHandler;
        if (handler == null) {
            Handler handler2 = new Handler(getMainLooper());
            this.mHandler = handler2;
            return handler2;
        }
        return handler;
    }

    public static boolean zzap(Context context) {
        zzac.zzC(context);
        Boolean bool = zzabj;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zzy = zzao.zzy(context, "com.google.android.gms.analytics.CampaignTrackingService");
        zzabj = Boolean.valueOf(zzy);
        return zzy;
    }

    private void zzmz() {
        try {
            synchronized (CampaignTrackingReceiver.zzuq) {
                WakeLock wakeLock = CampaignTrackingReceiver.zzabh;
                if (wakeLock != null && wakeLock.isHeld()) {
                    wakeLock.release();
                }
            }
        } catch (SecurityException e) {
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        com.google.android.gms.analytics.internal.zzf.zzar(this).zznr().zzbr("CampaignTrackingService is starting up");
    }

    @Override // android.app.Service
    public void onDestroy() {
        com.google.android.gms.analytics.internal.zzf.zzar(this).zznr().zzbr("CampaignTrackingService is shutting down");
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, final int i2) {
        zzmz();
        com.google.android.gms.analytics.internal.zzf zzar = com.google.android.gms.analytics.internal.zzf.zzar(this);
        final zzaf zznr = zzar.zznr();
        String stringExtra = intent.getStringExtra("referrer");
        final Handler handler = getHandler();
        if (TextUtils.isEmpty(stringExtra)) {
            zznr.zzbu("No campaign found on com.android.vending.INSTALL_REFERRER \"referrer\" extra");
            zzar.zznt().zzg(new Runnable() { // from class: com.google.android.gms.analytics.CampaignTrackingService.1
                @Override // java.lang.Runnable
                public void run() {
                    CampaignTrackingService.this.zza(zznr, handler, i2);
                }
            });
            return 2;
        }
        int zzoy = zzar.zzns().zzoy();
        if (stringExtra.length() > zzoy) {
            zznr.zzc("Campaign data exceed the maximum supported size and will be clipped. size, limit", Integer.valueOf(stringExtra.length()), Integer.valueOf(zzoy));
            stringExtra = stringExtra.substring(0, zzoy);
        }
        zznr.zza("CampaignTrackingService called. startId, campaign", Integer.valueOf(i2), stringExtra);
        zzar.zzmF().zza(stringExtra, new Runnable() { // from class: com.google.android.gms.analytics.CampaignTrackingService.2
            @Override // java.lang.Runnable
            public void run() {
                CampaignTrackingService.this.zza(zznr, handler, i2);
            }
        });
        return 2;
    }

    protected void zza(final zzaf zzafVar, Handler handler, final int i) {
        handler.post(new Runnable() { // from class: com.google.android.gms.analytics.CampaignTrackingService.3
            @Override // java.lang.Runnable
            public void run() {
                boolean stopSelfResult = CampaignTrackingService.this.stopSelfResult(i);
                if (stopSelfResult) {
                    zzafVar.zza("Install campaign broadcast processed", Boolean.valueOf(stopSelfResult));
                }
            }
        });
    }
}
