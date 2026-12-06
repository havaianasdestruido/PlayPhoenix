package com.google.android.gms.internal;

import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import java.util.Map;

@zzlz
/* loaded from: classes.dex */
public class zzqz extends zzrb {
    public zzqz(zzqr zzqrVar, boolean z) {
        super(zzqrVar, z);
    }

    @Override // com.google.android.gms.internal.zzqs, android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return zza(webView, str, (Map<String, String>) null);
    }
}
