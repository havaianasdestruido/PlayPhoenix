package com.google.android.gms.internal;

import com.google.android.gms.ads.doubleclick.OnCustomRenderedAdLoadedListener;
import com.google.android.gms.internal.zzgk;

@zzlz
/* loaded from: classes.dex */
public final class zzgl extends zzgk.zza {
    private final OnCustomRenderedAdLoadedListener zzAJ;

    public zzgl(OnCustomRenderedAdLoadedListener onCustomRenderedAdLoadedListener) {
        this.zzAJ = onCustomRenderedAdLoadedListener;
    }

    @Override // com.google.android.gms.internal.zzgk
    public void zza(zzgj zzgjVar) {
        this.zzAJ.onCustomRenderedAdLoaded(new zzgi(zzgjVar));
    }
}
