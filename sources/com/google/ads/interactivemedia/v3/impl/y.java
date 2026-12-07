package com.google.ads.interactivemedia.v3.impl;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.ads.interactivemedia.v3.impl.u;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public class y {

    /* renamed from: a  reason: collision with root package name */
    private final a f173a;
    private final WebView b;

    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    public interface a {
        void a(w wVar);
    }

    public y(Context context, a aVar) {
        this(new WebView(context), aVar);
    }

    public y(WebView webView, a aVar) {
        this.f173a = aVar;
        this.b = webView;
        webView.setBackgroundColor(0);
        if (Build.VERSION.SDK_INT == 15) {
            this.b.setLayerType(1, null);
        }
        webView.getSettings().setJavaScriptEnabled(true);
        webView.setWebViewClient(new WebViewClient() { // from class: com.google.ads.interactivemedia.v3.impl.y.1
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                if (!str.startsWith("gmsg://")) {
                    return false;
                }
                y.this.b(str);
                return true;
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView2, String str, Bitmap bitmap) {
                String valueOf = String.valueOf(str);
                y.c(valueOf.length() != 0 ? "Started ".concat(valueOf) : new String("Started "));
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView2, String str) {
                String valueOf = String.valueOf(str);
                y.c(valueOf.length() != 0 ? "Finished ".concat(valueOf) : new String("Finished "));
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView2, int i, String str, String str2) {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 20 + String.valueOf(str2).length());
                sb.append("Error: ");
                sb.append(i);
                sb.append(" ");
                sb.append(str);
                sb.append(" ");
                sb.append(str2);
                y.c(sb.toString());
            }
        });
        webView.setWebChromeClient(new WebChromeClient());
        com.google.ads.interactivemedia.v3.impl.b2.a.a(webView.getSettings());
    }

    public WebView a() {
        return this.b;
    }

    public void a(String str) {
        this.b.loadUrl(str);
    }

    public void a(w wVar) {
        String e = wVar.e();
        a(true, wVar, e);
        if (Build.VERSION.SDK_INT >= 19) {
            try {
                this.b.evaluateJavascript(e, null);
                return;
            } catch (IllegalStateException e2) {
                this.b.loadUrl(e);
                return;
            }
        }
        this.b.loadUrl(e);
    }

    protected void b(String str) {
        try {
            w a2 = w.a(str);
            a(false, a2, str);
            this.f173a.a(a2);
        } catch (IllegalArgumentException e) {
            String valueOf = String.valueOf("Invalid internal message, ignoring. Please make sure the Google IMA SDK library is up to date. Message: ");
            String valueOf2 = String.valueOf(str);
            Log.w("IMASDK", valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf));
        } catch (Exception e2) {
            String valueOf3 = String.valueOf(str);
            Log.e("IMASDK", valueOf3.length() != 0 ? "An internal error occured parsing message from javascript.  Message to be parsed: ".concat(valueOf3) : new String("An internal error occured parsing message from javascript.  Message to be parsed: "), e2);
        }
    }

    static final void a(boolean z, w wVar, String str) {
        String str2 = z ? "Sending javascript msg: " : "Received msg: ";
        if (u.a.a(u.a.VERBOSE)) {
            String valueOf = String.valueOf(wVar);
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 7 + String.valueOf(valueOf).length() + String.valueOf(str).length());
            sb.append(str2);
            sb.append(valueOf);
            sb.append("; URL: ");
            sb.append(str);
            Log.d("IMASDK", sb.toString());
        } else if (u.a.a(u.a.ABRIDGED)) {
            String valueOf2 = String.valueOf(wVar.a().name());
            String valueOf3 = String.valueOf(wVar.b().name());
            StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 17 + String.valueOf(valueOf2).length() + String.valueOf(valueOf3).length());
            sb2.append(str2);
            sb2.append("Channel: ");
            sb2.append(valueOf2);
            sb2.append("; type: ");
            sb2.append(valueOf3);
            Log.d("IMASDK", sb2.toString());
        }
    }

    static final void c(String str) {
        if (u.a.a(u.a.LIFECYCLE)) {
            Log.d("IMASDK", str);
        }
    }
}
