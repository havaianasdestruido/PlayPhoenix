package com.google.android.gms.ads;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.dynamic.zzd;
import com.google.android.gms.internal.zzeo;
import com.google.android.gms.internal.zzku;
import com.google.android.gms.internal.zzqa;

/* loaded from: classes.dex */
public class AdActivity extends Activity {
    private zzku zzrG;

    private void zzbz() {
        zzku zzkuVar = this.zzrG;
        if (zzkuVar != null) {
            try {
                zzkuVar.zzbz();
            } catch (RemoteException e) {
                zzqa.w("Could not forward setContentViewSet to ad overlay:", e);
            }
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        try {
            this.zzrG.onActivityResult(i, i2, intent);
        } catch (Exception e) {
            zzqa.w("Could not forward onActivityResult to ad overlay:", e);
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        boolean z = true;
        try {
            if (this.zzrG != null) {
                z = this.zzrG.zzhO();
            }
        } catch (RemoteException e) {
            zzqa.w("Could not forward onBackPressed to ad overlay:", e);
        }
        if (z) {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        try {
            this.zzrG.zzo(zzd.zzJ(configuration));
        } catch (RemoteException e) {
            zzqa.w("Failed to wrap configuration.", e);
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        zzku zzc = zzeo.zzfe().zzc(this);
        this.zzrG = zzc;
        if (zzc == null) {
            zzqa.w("Could not create ad overlay.");
            finish();
            return;
        }
        try {
            zzc.onCreate(bundle);
        } catch (RemoteException e) {
            zzqa.w("Could not forward onCreate to ad overlay:", e);
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        try {
            if (this.zzrG != null) {
                this.zzrG.onDestroy();
            }
        } catch (RemoteException e) {
            zzqa.w("Could not forward onDestroy to ad overlay:", e);
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    protected void onPause() {
        try {
            if (this.zzrG != null) {
                this.zzrG.onPause();
            }
        } catch (RemoteException e) {
            zzqa.w("Could not forward onPause to ad overlay:", e);
            finish();
        }
        super.onPause();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        try {
            if (this.zzrG != null) {
                this.zzrG.onRestart();
            }
        } catch (RemoteException e) {
            zzqa.w("Could not forward onRestart to ad overlay:", e);
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        try {
            if (this.zzrG != null) {
                this.zzrG.onResume();
            }
        } catch (RemoteException e) {
            zzqa.w("Could not forward onResume to ad overlay:", e);
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        try {
            if (this.zzrG != null) {
                this.zzrG.onSaveInstanceState(bundle);
            }
        } catch (RemoteException e) {
            zzqa.w("Could not forward onSaveInstanceState to ad overlay:", e);
            finish();
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        try {
            if (this.zzrG != null) {
                this.zzrG.onStart();
            }
        } catch (RemoteException e) {
            zzqa.w("Could not forward onStart to ad overlay:", e);
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        try {
            if (this.zzrG != null) {
                this.zzrG.onStop();
            }
        } catch (RemoteException e) {
            zzqa.w("Could not forward onStop to ad overlay:", e);
            finish();
        }
        super.onStop();
    }

    @Override // android.app.Activity
    public void setContentView(int i) {
        super.setContentView(i);
        zzbz();
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        super.setContentView(view);
        zzbz();
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(view, layoutParams);
        zzbz();
    }
}
