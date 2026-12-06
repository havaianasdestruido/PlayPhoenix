package com.google.android.gms.ads.mediation;

import android.os.Bundle;

/* loaded from: classes.dex */
public interface MediationAdapter {

    /* loaded from: classes.dex */
    public static class zza {
        private int zzaaz;

        public zza zzaq(int i) {
            this.zzaaz = i;
            return this;
        }

        public Bundle zzms() {
            Bundle bundle = new Bundle();
            bundle.putInt("capabilities", this.zzaaz);
            return bundle;
        }
    }

    void onDestroy();

    void onPause();

    void onResume();
}
