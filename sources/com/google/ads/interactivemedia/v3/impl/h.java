package com.google.ads.interactivemedia.v3.impl;

import android.content.Context;
import android.util.Log;
import com.google.ads.interactivemedia.v3.api.Ad;
import com.google.ads.interactivemedia.v3.api.AdDisplayContainer;
import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import com.google.ads.interactivemedia.v3.api.AdEvent;
import com.google.ads.interactivemedia.v3.api.AdsManager;
import com.google.ads.interactivemedia.v3.api.AdsRenderingSettings;
import com.google.ads.interactivemedia.v3.api.BaseDisplayContainer;
import com.google.ads.interactivemedia.v3.api.StreamDisplayContainer;
import com.google.ads.interactivemedia.v3.api.player.ContentProgressProvider;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import com.google.ads.interactivemedia.v3.impl.data.CompanionData;
import com.google.ads.interactivemedia.v3.impl.w;
import com.google.ads.interactivemedia.v3.impl.x;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public class h implements AdsManager {

    /* renamed from: a  reason: collision with root package name */
    private final x f147a;
    private final String b;
    private af c;
    private com.google.ads.interactivemedia.v3.impl.data.b d;
    private List<CompanionData> e;
    private r f;
    private List<Float> g;
    private s h;
    private boolean i;
    private final w.a j;
    private final List<AdEvent.AdEventListener> k;
    private final t l;
    private com.google.ads.interactivemedia.v3.impl.a m;
    private boolean n;

    public h(String str, x xVar, z zVar, BaseDisplayContainer baseDisplayContainer, ContentProgressProvider contentProgressProvider, List<Float> list, SortedSet<Float> sortedSet, Context context, boolean z, boolean z2) throws AdError {
        this(str, xVar, zVar, baseDisplayContainer, contentProgressProvider, list, sortedSet, null, null, null, context, z, z2);
    }

    h(String str, x xVar, z zVar, BaseDisplayContainer baseDisplayContainer, ContentProgressProvider contentProgressProvider, List<Float> list, SortedSet<Float> sortedSet, af afVar, s sVar, com.google.ads.interactivemedia.v3.impl.a aVar, Context context, boolean z, boolean z2) throws AdError {
        this.i = false;
        this.k = new ArrayList(1);
        this.l = new t();
        this.b = str;
        this.f147a = xVar;
        this.n = z;
        this.j = zVar.b();
        if (afVar != null) {
            this.c = afVar;
        } else if (!z) {
            int i = AnonymousClass1.f148a[this.j.ordinal()];
            if (i == 1 || i == 2) {
                this.c = new aa(str, zVar, xVar, this, (AdDisplayContainer) baseDisplayContainer, context);
            } else {
                AdError.AdErrorType adErrorType = AdError.AdErrorType.PLAY;
                AdError.AdErrorCode adErrorCode = AdError.AdErrorCode.INTERNAL_ERROR;
                String valueOf = String.valueOf(this.j.name());
                throw new AdError(adErrorType, adErrorCode, valueOf.length() != 0 ? "UI style not supported: ".concat(valueOf) : new String("UI style not supported: "));
            }
        } else {
            ae aeVar = new ae(str, zVar, xVar, this, (StreamDisplayContainer) baseDisplayContainer, context);
            this.c = aeVar;
            aeVar.f();
        }
        addAdErrorListener(this.c);
        this.g = list;
        if (aVar == null) {
            this.m = new com.google.ads.interactivemedia.v3.impl.a(str, xVar, baseDisplayContainer.getAdContainer());
        } else {
            this.m = aVar;
        }
        this.m.a(z2);
        if (sortedSet != null && !sortedSet.isEmpty()) {
            if (contentProgressProvider == null) {
                throw new AdError(AdError.AdErrorType.PLAY, AdError.AdErrorCode.PLAYLIST_NO_CONTENT_TRACKING, "Unable to handle cue points, no content progress provider configured.");
            }
            if (sVar == null) {
                this.h = new s(contentProgressProvider, zVar.a());
            } else {
                this.h = sVar;
            }
            r rVar = new r(xVar, sortedSet, str);
            this.f = rVar;
            this.h.a(rVar);
            this.h.b();
        }
        xVar.a(this.c, str);
        xVar.a(new a(this, null), str);
        this.m.a();
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManager
    public void init() {
        init(null);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManager
    public void init(AdsRenderingSettings adsRenderingSettings) {
        VideoProgressUpdate a2;
        HashMap hashMap = new HashMap();
        hashMap.put("adsRenderingSettings", adsRenderingSettings == null ? new k() : adsRenderingSettings);
        s sVar = this.h;
        if (sVar != null && (a2 = sVar.a()) != VideoProgressUpdate.VIDEO_TIME_NOT_READY) {
            double currentTime = a2.getCurrentTime();
            StringBuilder sb = new StringBuilder(68);
            sb.append("AdsManager.init -> Setting contentStartTime ");
            sb.append(currentTime);
            Log.d("IMASDK", sb.toString());
            hashMap.put("contentStartTime", Double.valueOf(currentTime));
        }
        this.c.a();
        this.f147a.a(adsRenderingSettings);
        this.f147a.b(new w(w.b.adsManager, w.c.init, this.b, hashMap));
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManager
    public void start() {
        a(w.c.start);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManager
    public void pause() {
        a(w.c.pause);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManager
    public void resume() {
        a(w.c.resume);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.AdProgressProvider
    public VideoProgressUpdate getAdProgress() {
        return this.c.getAdProgress();
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManager
    public void destroy() {
        a(w.c.destroy);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManager
    public List<Float> getAdCuePoints() {
        return this.g;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManager
    public Ad getCurrentAd() {
        return this.d;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManager
    public boolean isCustomPlaybackUsed() {
        return true;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManager
    public void addAdErrorListener(AdErrorEvent.AdErrorListener adErrorListener) {
        this.l.a(adErrorListener);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManager
    public void removeAdErrorListener(AdErrorEvent.AdErrorListener adErrorListener) {
        this.l.b(adErrorListener);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManager
    public void addAdEventListener(AdEvent.AdEventListener adEventListener) {
        this.k.add(adEventListener);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManager
    public void removeAdEventListener(AdEvent.AdEventListener adEventListener) {
        this.k.remove(adEventListener);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManager
    public void skip() {
        a(w.c.skip);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsManager
    public void discardAdBreak() {
        a(w.c.discardAdBreak);
    }

    public boolean a() {
        return this.n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        this.c.e();
        s sVar = this.h;
        if (sVar != null) {
            sVar.c();
        }
        this.m.b();
        this.f147a.c(this.b);
        this.d = null;
        this.e = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(w.c cVar) {
        this.f147a.b(new w(w.b.adsManager, cVar, this.b));
    }

    void a(AdEvent.AdEventType adEventType) {
        a(adEventType, (Map<String, String>) null);
    }

    void a(AdEvent.AdEventType adEventType, Map<String, String> map) {
        d dVar = new d(adEventType, this.d, map);
        for (AdEvent.AdEventListener adEventListener : this.k) {
            adEventListener.onAdEvent(dVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(AdErrorEvent adErrorEvent) {
        this.l.a(adErrorEvent);
    }

    void a(com.google.ads.interactivemedia.v3.impl.data.b bVar) {
        this.d = bVar;
    }

    void a(Map<String, CompanionData> map) {
        this.e = null;
        if (map != null) {
            this.e = com.google.c.b.m.a((Collection) map.values());
        }
    }

    private List<CompanionData> getCurrentCompanions() {
        return this.e;
    }

    private void onCompanionRendered(String str) {
        this.f147a.a(str, this.b);
    }

    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    private class a implements x.c {
        private a() {
        }

        /* synthetic */ a(h hVar, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.google.ads.interactivemedia.v3.impl.x.c
        public void a(AdEvent.AdEventType adEventType, com.google.ads.interactivemedia.v3.impl.data.b bVar) {
            switch (AnonymousClass1.b[adEventType.ordinal()]) {
                case 1:
                    h.this.a(bVar);
                    break;
                case 2:
                    if (bVar != null) {
                        h.this.a(bVar);
                    }
                    h.this.c.a(bVar);
                    break;
                case 3:
                case 4:
                    h.this.c.b();
                    break;
                case 5:
                    if (h.this.h != null) {
                        h.this.h.c();
                    }
                    h.this.m.c();
                    break;
                case 6:
                    if (h.this.h != null) {
                        h.this.h.b();
                    }
                    h.this.m.d();
                    break;
                case 7:
                    if (!h.this.a()) {
                        h.this.b();
                        if (!h.this.i) {
                            h.this.a(w.c.destroy);
                            break;
                        }
                    }
                    break;
                case 8:
                    String clickThruUrl = bVar.getClickThruUrl();
                    if (!com.google.ads.interactivemedia.v3.impl.b2.b.a(clickThruUrl)) {
                        h.this.f147a.d(clickThruUrl);
                        break;
                    }
                    break;
                case 9:
                    if (h.this.a()) {
                        h.this.c.c();
                        break;
                    }
                    break;
                case 10:
                    if (h.this.a()) {
                        h.this.c.d();
                        break;
                    }
                    break;
            }
            if (adEventType != AdEvent.AdEventType.AD_BREAK_STARTED && adEventType != AdEvent.AdEventType.AD_BREAK_ENDED) {
                h.this.a(adEventType);
            }
            if (adEventType == AdEvent.AdEventType.COMPLETED || adEventType == AdEvent.AdEventType.SKIPPED) {
                h.this.a((com.google.ads.interactivemedia.v3.impl.data.b) null);
                h.this.a((Map<String, CompanionData>) null);
            }
        }

        @Override // com.google.ads.interactivemedia.v3.impl.x.c
        public void a(AdEvent.AdEventType adEventType, com.google.ads.interactivemedia.v3.impl.data.b bVar, Map<String, String> map) {
            if (bVar != null) {
                h.this.a(bVar);
            }
            h.this.a(adEventType, map);
        }

        @Override // com.google.ads.interactivemedia.v3.impl.x.c
        public void a(AdError.AdErrorType adErrorType, int i, String str) {
            h.this.a(new c(new AdError(adErrorType, i, str)));
        }

        @Override // com.google.ads.interactivemedia.v3.impl.x.c
        public void a(AdError.AdErrorType adErrorType, AdError.AdErrorCode adErrorCode, String str) {
            h.this.a(new c(new AdError(adErrorType, adErrorCode, str)));
        }

        @Override // com.google.ads.interactivemedia.v3.impl.x.c
        public void a(Map<String, CompanionData> map) {
            h.this.a(map);
        }
    }

    /* compiled from: IMASDK */
    /* renamed from: com.google.ads.interactivemedia.v3.impl.h$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f148a;
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[AdEvent.AdEventType.values().length];
            b = iArr;
            try {
                iArr[AdEvent.AdEventType.LOADED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                b[AdEvent.AdEventType.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                b[AdEvent.AdEventType.COMPLETED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                b[AdEvent.AdEventType.SKIPPED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                b[AdEvent.AdEventType.CONTENT_PAUSE_REQUESTED.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                b[AdEvent.AdEventType.CONTENT_RESUME_REQUESTED.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                b[AdEvent.AdEventType.ALL_ADS_COMPLETED.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                b[AdEvent.AdEventType.CLICKED.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                b[AdEvent.AdEventType.AD_BREAK_STARTED.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                b[AdEvent.AdEventType.AD_BREAK_ENDED.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            int[] iArr2 = new int[w.a.values().length];
            f148a = iArr2;
            try {
                iArr2[w.a.webViewUi.ordinal()] = 1;
            } catch (NoSuchFieldError e11) {
            }
            try {
                f148a[w.a.nativeUi.ordinal()] = 2;
            } catch (NoSuchFieldError e12) {
            }
        }
    }
}
