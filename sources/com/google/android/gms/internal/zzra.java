package com.google.android.gms.internal;

import android.view.View;
import android.webkit.WebChromeClient;

@zzlz
/* loaded from: classes.dex */
public final class zzra extends zzqy {
    public zzra(zzqr zzqrVar) {
        super(zzqrVar);
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, int i, WebChromeClient.CustomViewCallback customViewCallback) {
        zza(view, i, customViewCallback);
    }
}
