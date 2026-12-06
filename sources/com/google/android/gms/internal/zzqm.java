package com.google.android.gms.internal;

import android.view.View;
import android.view.ViewTreeObserver;

@zzlz
/* loaded from: classes.dex */
public class zzqm {
    public void zza(View view, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        new zzqn(view, onGlobalLayoutListener).zzls();
    }

    public void zza(View view, ViewTreeObserver.OnScrollChangedListener onScrollChangedListener) {
        new zzqo(view, onScrollChangedListener).zzls();
    }
}
