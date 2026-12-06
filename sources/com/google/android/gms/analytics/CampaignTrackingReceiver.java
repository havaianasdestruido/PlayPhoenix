package com.google.android.gms.analytics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.analytics.internal.zzaf;
import com.google.android.gms.analytics.internal.zzao;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.stats.WakeLock;

/* loaded from: classes.dex */
public class CampaignTrackingReceiver extends BroadcastReceiver {
    static WakeLock zzabh;
    static Boolean zzabi;
    static Object zzuq = new Object();

    public static boolean zzao(Context context) {
        zzac.zzC(context);
        Boolean bool = zzabi;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zza = zzao.zza(context, "com.google.android.gms.analytics.CampaignTrackingReceiver", true);
        zzabi = Boolean.valueOf(zza);
        return zza;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String str;
        zzaf zznr = com.google.android.gms.analytics.internal.zzf.zzar(context).zznr();
        if (intent == null) {
            str = "CampaignTrackingReceiver received null intent";
        } else {
            String stringExtra = intent.getStringExtra("referrer");
            String action = intent.getAction();
            zznr.zza("CampaignTrackingReceiver received", action);
            if ("com.android.vending.INSTALL_REFERRER".equals(action) && !TextUtils.isEmpty(stringExtra)) {
                boolean zzap = CampaignTrackingService.zzap(context);
                if (!zzap) {
                    zznr.zzbu("CampaignTrackingService not registered or disabled. Installation tracking not possible. See http://goo.gl/8Rd3yj for instructions.");
                }
                zzw(context, stringExtra);
                Class<? extends CampaignTrackingService> zzmy = zzmy();
                zzac.zzC(zzmy);
                Intent intent2 = new Intent(context, zzmy);
                intent2.putExtra("referrer", stringExtra);
                synchronized (zzuq) {
                    context.startService(intent2);
                    if (zzap) {
                        try {
                            if (zzabh == null) {
                                WakeLock wakeLock = new WakeLock(context, 1, "Analytics campaign WakeLock");
                                zzabh = wakeLock;
                                wakeLock.setReferenceCounted(false);
                            }
                            zzabh.acquire(1000L);
                        } catch (SecurityException e) {
                            zznr.zzbu("CampaignTrackingService service at risk of not starting. For more reliable installation campaign reports, add the WAKE_LOCK permission to your manifest. See http://goo.gl/8Rd3yj for instructions.");
                        }
                        return;
                    }
                    return;
                }
            }
            str = "CampaignTrackingReceiver received unexpected intent without referrer extra";
        }
        zznr.zzbu(str);
    }

    protected Class<? extends CampaignTrackingService> zzmy() {
        return CampaignTrackingService.class;
    }

    protected void zzw(Context context, String str) {
    }
}
