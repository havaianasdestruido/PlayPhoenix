package com.google.ads.interactivemedia.v3.impl;

import com.google.ads.interactivemedia.v3.api.AdsManager;
import com.google.ads.interactivemedia.v3.api.AdsManagerLoadedEvent;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public class i implements AdsManagerLoadedEvent {

    /* renamed from: a  reason: collision with root package name */
    private final AdsManager f150a;
    private final Object b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(AdsManager adsManager, Object obj) {
        this.f150a = adsManager;
        this.b = obj;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManagerLoadedEvent
    public AdsManager getAdsManager() {
        return this.f150a;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManagerLoadedEvent
    public Object getUserRequestContext() {
        return this.b;
    }
}
