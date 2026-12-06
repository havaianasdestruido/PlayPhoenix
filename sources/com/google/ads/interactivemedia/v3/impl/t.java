package com.google.ads.interactivemedia.v3.impl;

import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import java.util.ArrayList;
import java.util.List;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public class t {

    /* renamed from: a  reason: collision with root package name */
    private final List<AdErrorEvent.AdErrorListener> f161a = new ArrayList(1);

    public void a(AdErrorEvent.AdErrorListener adErrorListener) {
        this.f161a.add(adErrorListener);
    }

    public void b(AdErrorEvent.AdErrorListener adErrorListener) {
        this.f161a.remove(adErrorListener);
    }

    public void a(AdErrorEvent adErrorEvent) {
        for (AdErrorEvent.AdErrorListener adErrorListener : this.f161a) {
            adErrorListener.onAdError(adErrorEvent);
        }
    }

    public String toString() {
        String valueOf = String.valueOf(this.f161a);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 38);
        sb.append("ErrorListenerSupport [errorListeners=");
        sb.append(valueOf);
        sb.append("]");
        return sb.toString();
    }
}
