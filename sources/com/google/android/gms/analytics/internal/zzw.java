package com.google.android.gms.analytics.internal;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.support.v4.app.NotificationCompat;

/* loaded from: classes.dex */
public class zzw extends zzd {
    private boolean zzaeP;
    private boolean zzaeQ;
    private AlarmManager zzaeR;

    /* JADX INFO: Access modifiers changed from: protected */
    public zzw(zzf zzfVar) {
        super(zzfVar);
        this.zzaeR = (AlarmManager) getContext().getSystemService(NotificationCompat.CATEGORY_ALARM);
    }

    private PendingIntent zzpd() {
        Intent intent = new Intent("com.google.android.gms.analytics.ANALYTICS_DISPATCH");
        intent.setComponent(new ComponentName(getContext(), "com.google.android.gms.analytics.AnalyticsReceiver"));
        return PendingIntent.getBroadcast(getContext(), 0, intent, 0);
    }

    public void cancel() {
        zznA();
        this.zzaeQ = false;
        this.zzaeR.cancel(zzpd());
    }

    @Override // com.google.android.gms.analytics.internal.zzd
    protected void onInitialize() {
        ActivityInfo receiverInfo;
        try {
            this.zzaeR.cancel(zzpd());
            if (zzns().zzoD() <= 0 || (receiverInfo = getContext().getPackageManager().getReceiverInfo(new ComponentName(getContext(), "com.google.android.gms.analytics.AnalyticsReceiver"), 2)) == null || !receiverInfo.enabled) {
                return;
            }
            zzbr("Receiver registered. Using alarm for local dispatch.");
            this.zzaeP = true;
        } catch (PackageManager.NameNotFoundException e) {
        }
    }

    public void schedule() {
        zznA();
        com.google.android.gms.common.internal.zzac.zza(zzpc(), "Receiver not registered");
        long zzoD = zzns().zzoD();
        if (zzoD > 0) {
            cancel();
            this.zzaeQ = true;
            this.zzaeR.setInexactRepeating(2, zznq().elapsedRealtime() + zzoD, 0L, zzpd());
        }
    }

    public boolean zzcJ() {
        return this.zzaeQ;
    }

    public boolean zzpc() {
        return this.zzaeP;
    }
}
