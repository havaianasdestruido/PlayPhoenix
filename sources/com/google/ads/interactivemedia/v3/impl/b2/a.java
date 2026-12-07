package com.google.ads.interactivemedia.v3.impl.b2;

/* renamed from: com.google.ads.interactivemedia.v3.impl.b.a reason: Phase01 Java package rename for package/type collision */

import android.os.Build;
import android.webkit.WebSettings;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public class a {
    public static void a(WebSettings webSettings) {
        if (Build.VERSION.SDK_INT >= 17) {
            webSettings.setMediaPlaybackRequiresUserGesture(false);
        }
    }
}
