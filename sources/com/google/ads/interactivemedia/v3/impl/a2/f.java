package com.google.ads.interactivemedia.v3.impl.a2;

/* renamed from: com.google.ads.interactivemedia.v3.impl.a.f reason: Phase01 Java package rename for package/type collision */

import android.view.ViewGroup;
import android.webkit.WebView;
import com.google.ads.interactivemedia.v3.impl.x;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    private final ViewGroup f130a;
    private final WebView b;

    public f(x xVar, ViewGroup viewGroup) {
        this.f130a = viewGroup;
        this.b = xVar.b();
    }

    public void a() {
        this.f130a.addView(this.b, new ViewGroup.LayoutParams(-1, -1));
        this.b.setVisibility(0);
    }

    public void b() {
        this.b.setVisibility(4);
        this.f130a.removeView(this.b);
    }
}
