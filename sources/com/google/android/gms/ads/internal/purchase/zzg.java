package com.google.android.gms.ads.internal.purchase;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.gms.ads.internal.zzw;
import com.google.android.gms.internal.zzlc;
import com.google.android.gms.internal.zzlz;
import com.google.android.gms.internal.zzpf;

@zzlz
/* loaded from: classes.dex */
public final class zzg extends zzlc.zza implements ServiceConnection {
    private Context mContext;
    private int mResultCode;
    zzb zzPg;
    private String zzPm;
    private zzf zzPq;
    private boolean zzPw;
    private Intent zzPx;

    public zzg(Context context, String str, boolean z, int i, Intent intent, zzf zzfVar) {
        this.zzPw = false;
        this.zzPm = str;
        this.mResultCode = i;
        this.zzPx = intent;
        this.zzPw = z;
        this.mContext = context;
        this.zzPq = zzfVar;
    }

    @Override // com.google.android.gms.internal.zzlc
    public void finishPurchase() {
        int zzd = zzw.zzdl().zzd(this.zzPx);
        if (this.mResultCode == -1 && zzd == 0) {
            this.zzPg = new zzb(this.mContext);
            Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
            intent.setPackage("com.android.vending");
            com.google.android.gms.common.stats.zza.zzAu().zza(this.mContext, intent, this, 1);
        }
    }

    @Override // com.google.android.gms.internal.zzlc
    public String getProductId() {
        return this.zzPm;
    }

    @Override // com.google.android.gms.internal.zzlc
    public Intent getPurchaseData() {
        return this.zzPx;
    }

    @Override // com.google.android.gms.internal.zzlc
    public int getResultCode() {
        return this.mResultCode;
    }

    @Override // com.google.android.gms.internal.zzlc
    public boolean isVerified() {
        return this.zzPw;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        zzpf.i("In-app billing service connected.");
        this.zzPg.zzV(iBinder);
        String zzaE = zzw.zzdl().zzaE(zzw.zzdl().zze(this.zzPx));
        if (zzaE == null) {
            return;
        }
        if (this.zzPg.zzm(this.mContext.getPackageName(), zzaE) == 0) {
            zzh.zzu(this.mContext).zza(this.zzPq);
        }
        com.google.android.gms.common.stats.zza.zzAu().zza(this.mContext, this);
        this.zzPg.destroy();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        zzpf.i("In-app billing service disconnected.");
        this.zzPg.destroy();
    }
}
