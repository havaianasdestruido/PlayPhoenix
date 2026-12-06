package com.google.android.gms.internal;

import com.google.android.gms.ads.doubleclick.AppEventListener;
import com.google.android.gms.internal.zzey;

@zzlz
/* loaded from: classes.dex */
public final class zzel extends zzey.zza {
    private final AppEventListener zzzX;

    public zzel(AppEventListener appEventListener) {
        this.zzzX = appEventListener;
    }

    @Override // com.google.android.gms.internal.zzey
    public void onAppEvent(String str, String str2) {
        this.zzzX.onAppEvent(str, str2);
    }
}
