package com.google.android.gms.ads.purchase;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.zzeo;
import com.google.android.gms.internal.zzla;
import com.google.android.gms.internal.zzqa;

/* loaded from: classes.dex */
public class InAppPurchaseActivity extends Activity {
    private zzla zzaaI;

    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        try {
            if (this.zzaaI != null) {
                this.zzaaI.onActivityResult(i, i2, intent);
            }
        } catch (RemoteException e) {
            zzqa.w("Could not forward onActivityResult to in-app purchase manager:", e);
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        zzla zzb = zzeo.zzfe().zzb(this);
        this.zzaaI = zzb;
        if (zzb == null) {
            zzqa.w("Could not create in-app purchase manager.");
            finish();
            return;
        }
        try {
            zzb.onCreate();
        } catch (RemoteException e) {
            zzqa.w("Could not forward onCreate to in-app purchase manager:", e);
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        try {
            if (this.zzaaI != null) {
                this.zzaaI.onDestroy();
            }
        } catch (RemoteException e) {
            zzqa.w("Could not forward onDestroy to in-app purchase manager:", e);
        }
        super.onDestroy();
    }
}
