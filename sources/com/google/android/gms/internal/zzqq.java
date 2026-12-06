package com.google.android.gms.internal;

import android.content.Context;
import android.view.ViewGroup;

@zzlz
/* loaded from: classes.dex */
public class zzqq {
    private final Context mContext;
    private final zzqr zzIh;
    private com.google.android.gms.ads.internal.overlay.zzl zzOV;
    private final ViewGroup zzZc;

    public zzqq(Context context, ViewGroup viewGroup, zzqr zzqrVar) {
        this(context, viewGroup, zzqrVar, null);
    }

    zzqq(Context context, ViewGroup viewGroup, zzqr zzqrVar, com.google.android.gms.ads.internal.overlay.zzl zzlVar) {
        this.mContext = context;
        this.zzZc = viewGroup;
        this.zzIh = zzqrVar;
        this.zzOV = zzlVar;
    }

    public void onDestroy() {
        com.google.android.gms.common.internal.zzac.zzcU("onDestroy must be called from the UI thread.");
        com.google.android.gms.ads.internal.overlay.zzl zzlVar = this.zzOV;
        if (zzlVar != null) {
            zzlVar.destroy();
            this.zzZc.removeView(this.zzOV);
            this.zzOV = null;
        }
    }

    public void onPause() {
        com.google.android.gms.common.internal.zzac.zzcU("onPause must be called from the UI thread.");
        com.google.android.gms.ads.internal.overlay.zzl zzlVar = this.zzOV;
        if (zzlVar != null) {
            zzlVar.pause();
        }
    }

    public void zza(int i, int i2, int i3, int i4, int i5, boolean z) {
        if (this.zzOV != null) {
            return;
        }
        zzgc.zza(this.zzIh.zzlK().zzfJ(), this.zzIh.zzlJ(), "vpr2");
        Context context = this.mContext;
        zzqr zzqrVar = this.zzIh;
        com.google.android.gms.ads.internal.overlay.zzl zzlVar = new com.google.android.gms.ads.internal.overlay.zzl(context, zzqrVar, i5, z, zzqrVar.zzlK().zzfJ());
        this.zzOV = zzlVar;
        this.zzZc.addView(zzlVar, 0, new ViewGroup.LayoutParams(-1, -1));
        this.zzOV.zzd(i, i2, i3, i4);
        this.zzIh.zzlA().zzO(false);
    }

    public void zze(int i, int i2, int i3, int i4) {
        com.google.android.gms.common.internal.zzac.zzcU("The underlay may only be modified from the UI thread.");
        com.google.android.gms.ads.internal.overlay.zzl zzlVar = this.zzOV;
        if (zzlVar != null) {
            zzlVar.zzd(i, i2, i3, i4);
        }
    }

    public com.google.android.gms.ads.internal.overlay.zzl zzlt() {
        com.google.android.gms.common.internal.zzac.zzcU("getAdVideoUnderlay must be called from the UI thread.");
        return this.zzOV;
    }
}
