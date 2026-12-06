package com.google.android.gms.ads.internal.overlay;

import com.google.android.gms.internal.zzlz;
import com.google.android.gms.internal.zzpj;

/* JADX INFO: Access modifiers changed from: package-private */
@zzlz
/* loaded from: classes.dex */
public class zzaa implements Runnable {
    private zzl zzOV;
    private boolean zzyd = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzaa(zzl zzlVar) {
        this.zzOV = zzlVar;
    }

    private void zziF() {
        zzpj.zzXk.removeCallbacks(this);
        zzpj.zzXk.postDelayed(this, 250L);
    }

    public void pause() {
        this.zzyd = true;
    }

    public void resume() {
        this.zzyd = false;
        zziF();
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.zzyd) {
            return;
        }
        this.zzOV.zzij();
        zziF();
    }
}
