package com.google.android.gms.ads.internal.purchase;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import com.google.android.gms.ads.internal.zzw;
import com.google.android.gms.internal.zzld;
import com.google.android.gms.internal.zzlz;
import com.google.android.gms.internal.zzpe;
import com.google.android.gms.internal.zzpf;
import com.google.android.gms.internal.zzpj;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@zzlz
/* loaded from: classes.dex */
public class zzc extends zzpe implements ServiceConnection {
    private Context mContext;
    private zzld zzJk;
    private boolean zzPf;
    private zzb zzPg;
    private zzh zzPh;
    private List<zzf> zzPi;
    private zzk zzPj;
    private final Object zzrU;

    public zzc(Context context, zzld zzldVar, zzk zzkVar) {
        this(context, zzldVar, zzkVar, new zzb(context), zzh.zzu(context.getApplicationContext()));
    }

    zzc(Context context, zzld zzldVar, zzk zzkVar, zzb zzbVar, zzh zzhVar) {
        this.zzrU = new Object();
        this.zzPf = false;
        this.zzPi = null;
        this.mContext = context;
        this.zzJk = zzldVar;
        this.zzPj = zzkVar;
        this.zzPg = zzbVar;
        this.zzPh = zzhVar;
        this.zzPi = zzhVar.zzl(10L);
    }

    private void zzj(long j) {
        do {
            if (!zzk(j)) {
                zzpf.v("Timeout waiting for pending transaction to be processed.");
            }
        } while (!this.zzPf);
    }

    private boolean zzk(long j) {
        long elapsedRealtime = 60000 - (SystemClock.elapsedRealtime() - j);
        if (elapsedRealtime <= 0) {
            return false;
        }
        try {
            this.zzrU.wait(elapsedRealtime);
            return true;
        } catch (InterruptedException e) {
            zzpf.w("waitWithTimeout_lock interrupted");
            return true;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.zzrU) {
            this.zzPg.zzV(iBinder);
            zziO();
            this.zzPf = true;
            this.zzrU.notify();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        zzpf.i("In-app billing service disconnected.");
        this.zzPg.destroy();
    }

    @Override // com.google.android.gms.internal.zzpe
    public void onStop() {
        synchronized (this.zzrU) {
            com.google.android.gms.common.stats.zza.zzAu().zza(this.mContext, this);
            this.zzPg.destroy();
        }
    }

    protected void zza(final zzf zzfVar, String str, String str2) {
        final Intent intent = new Intent();
        zzw.zzdl();
        intent.putExtra("RESPONSE_CODE", 0);
        zzw.zzdl();
        intent.putExtra("INAPP_PURCHASE_DATA", str);
        zzw.zzdl();
        intent.putExtra("INAPP_DATA_SIGNATURE", str2);
        zzpj.zzXk.post(new Runnable() { // from class: com.google.android.gms.ads.internal.purchase.zzc.1
            @Override // java.lang.Runnable
            public void run() {
                zzld zzldVar;
                zzg zzgVar;
                try {
                    if (zzc.this.zzPj.zza(zzfVar.zzPu, -1, intent)) {
                        zzldVar = zzc.this.zzJk;
                        zzgVar = new zzg(zzc.this.mContext, zzfVar.zzPv, true, -1, intent, zzfVar);
                    } else {
                        zzldVar = zzc.this.zzJk;
                        zzgVar = new zzg(zzc.this.mContext, zzfVar.zzPv, false, -1, intent, zzfVar);
                    }
                    zzldVar.zza(zzgVar);
                } catch (RemoteException e) {
                    zzpf.w("Fail to verify and dispatch pending transaction");
                }
            }
        });
    }

    @Override // com.google.android.gms.internal.zzpe
    public void zzcz() {
        synchronized (this.zzrU) {
            Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
            intent.setPackage("com.android.vending");
            com.google.android.gms.common.stats.zza.zzAu().zza(this.mContext, intent, this, 1);
            zzj(SystemClock.elapsedRealtime());
            com.google.android.gms.common.stats.zza.zzAu().zza(this.mContext, this);
            this.zzPg.destroy();
        }
    }

    protected void zziO() {
        if (this.zzPi.isEmpty()) {
            return;
        }
        HashMap hashMap = new HashMap();
        for (zzf zzfVar : this.zzPi) {
            hashMap.put(zzfVar.zzPv, zzfVar);
        }
        String str = null;
        do {
            Bundle zzn = this.zzPg.zzn(this.mContext.getPackageName(), str);
            if (zzn == null || zzw.zzdl().zze(zzn) != 0) {
                break;
            }
            ArrayList<String> stringArrayList = zzn.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
            ArrayList<String> stringArrayList2 = zzn.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
            ArrayList<String> stringArrayList3 = zzn.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
            str = zzn.getString("INAPP_CONTINUATION_TOKEN");
            for (int i = 0; i < stringArrayList.size(); i++) {
                if (hashMap.containsKey(stringArrayList.get(i))) {
                    String str2 = stringArrayList.get(i);
                    String str3 = stringArrayList2.get(i);
                    String str4 = stringArrayList3.get(i);
                    zzf zzfVar2 = (zzf) hashMap.get(str2);
                    if (zzfVar2.zzPu.equals(zzw.zzdl().zzaD(str3))) {
                        zza(zzfVar2, str3, str4);
                        hashMap.remove(str2);
                    }
                }
            }
            if (str == null) {
                break;
            }
        } while (!hashMap.isEmpty());
        for (String str5 : (Iterable<String>) (Iterable) (hashMap.keySet())) {
            this.zzPh.zza((zzf) hashMap.get(str5));
        }
    }
}
