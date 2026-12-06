package com.google.ads.interactivemedia.v3.impl;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.SystemClock;
import android.support.v4.util.ArrayMap;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.api.AdEvent;
import com.google.ads.interactivemedia.v3.api.AdsRenderingSettings;
import com.google.ads.interactivemedia.v3.api.BaseDisplayContainer;
import com.google.ads.interactivemedia.v3.api.CompanionAdSlot;
import com.google.ads.interactivemedia.v3.api.ImaSdkSettings;
import com.google.ads.interactivemedia.v3.impl.data.CompanionData;
import com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration;
import com.google.ads.interactivemedia.v3.impl.w;
import com.google.ads.interactivemedia.v3.impl.y;
import com.google.android.music.cloudclient.TrackJson;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedSet;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public class x implements y.a {
    private final Context g;
    private final y h;
    private z i;
    private long l;
    private TestingConfiguration m;
    private String n;
    private AdsRenderingSettings o;

    /* renamed from: a  reason: collision with root package name */
    private Map<String, c> f170a = new HashMap();
    private Map<String, a> b = new HashMap();
    private Map<String, b> c = new HashMap();
    private Map<String, d> d = new HashMap();
    private Map<String, af> e = new HashMap();
    private Map<String, BaseDisplayContainer> f = new HashMap();
    private boolean j = false;
    private Queue<w> k = new LinkedList();

    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    public interface a {
        void a(String str, String str2);

        void a(String str, String str2, String str3);
    }

    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    public interface b {
        void a(String str, AdError.AdErrorType adErrorType, int i, String str2);

        void a(String str, AdError.AdErrorType adErrorType, AdError.AdErrorCode adErrorCode, String str2);

        void a(String str, z zVar, List<Float> list, SortedSet<Float> sortedSet, boolean z);

        void a(String str, z zVar, boolean z);
    }

    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    public interface c {
        void a(AdError.AdErrorType adErrorType, int i, String str);

        void a(AdError.AdErrorType adErrorType, AdError.AdErrorCode adErrorCode, String str);

        void a(AdEvent.AdEventType adEventType, com.google.ads.interactivemedia.v3.impl.data.b bVar);

        void a(AdEvent.AdEventType adEventType, com.google.ads.interactivemedia.v3.impl.data.b bVar, Map<String, String> map);

        void a(Map<String, CompanionData> map);
    }

    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    public interface d {
        void a(w.c cVar, String str);
    }

    protected Uri a(Uri uri, ImaSdkSettings imaSdkSettings) {
        Uri.Builder appendQueryParameter = uri.buildUpon().appendQueryParameter("sdk_version", "a.3.1.3").appendQueryParameter("hl", imaSdkSettings.getLanguage()).appendQueryParameter("wvr", TrackJson.MEDIA_TYPE_PODCAST_EPISODE).appendQueryParameter("app", this.g.getApplicationContext().getPackageName());
        if (this.m != null) {
            appendQueryParameter.appendQueryParameter(TestingConfiguration.PARAMETER_KEY, new com.google.ads.interactivemedia.v3.a.g().a(new com.google.b.c()).a(new com.google.b.b()).a().a(this.m));
        }
        return appendQueryParameter.build();
    }

    public x(Context context, Uri uri, ImaSdkSettings imaSdkSettings, TestingConfiguration testingConfiguration) {
        this.g = context;
        this.m = testingConfiguration;
        this.h = new y(context, this);
        this.n = a(uri, imaSdkSettings).toString();
    }

    public void a() {
        this.l = SystemClock.elapsedRealtime();
        this.h.a(this.n);
    }

    public void a(AdsRenderingSettings adsRenderingSettings) {
        this.o = adsRenderingSettings;
    }

    public WebView b() {
        return this.h.a();
    }

    public z c() {
        return this.i;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.y.a
    public void a(w wVar) {
        com.google.ads.interactivemedia.v3.impl.data.j jVar = (com.google.ads.interactivemedia.v3.impl.data.j) wVar.c();
        String d2 = wVar.d();
        w.c b2 = wVar.b();
        switch (AnonymousClass2.f172a[wVar.a().ordinal()]) {
            case 1:
                f(b2, d2, jVar);
                return;
            case 2:
                g(b2, d2, jVar);
                return;
            case 3:
                e(b2, d2, jVar);
                return;
            case 4:
                d(b2, d2, jVar);
                return;
            case 5:
                b(b2, d2, jVar);
                return;
            case 6:
                c(b2, d2, jVar);
                return;
            case 7:
            case 8:
                a(b2, d2, jVar);
                return;
            default:
                String valueOf = String.valueOf(wVar.a());
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 25);
                sb.append("Unknown message channel: ");
                sb.append(valueOf);
                Log.e("IMASDK", sb.toString());
                return;
        }
    }

    private void a(w.c cVar, String str, com.google.ads.interactivemedia.v3.impl.data.j jVar) {
        int i = AnonymousClass2.b[cVar.ordinal()];
        if (i == 1) {
            w.a aVar = w.a.nativeUi;
            try {
                if (jVar.adUiStyle != null) {
                    aVar = w.a.valueOf(jVar.adUiStyle);
                }
            } catch (IllegalArgumentException e) {
            }
            this.i = new z(jVar.adTimeUpdateMs, aVar);
            this.j = true;
            a(SystemClock.elapsedRealtime() - this.l, str);
            d();
        } else if (i == 2) {
            if (jVar.ln == null || jVar.n == null || jVar.m == null) {
                String valueOf = String.valueOf(jVar);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 30);
                sb.append("Invalid logging message data: ");
                sb.append(valueOf);
                Log.e("IMASDK", sb.toString());
                return;
            }
            String valueOf2 = String.valueOf(jVar.n);
            String concat = valueOf2.length() != 0 ? "SDK_LOG:".concat(valueOf2) : new String("SDK_LOG:");
            char charAt = jVar.ln.charAt(0);
            if (charAt == 'D') {
                Log.d(concat, jVar.m);
                return;
            }
            if (charAt != 'E') {
                if (charAt == 'I') {
                    Log.i(concat, jVar.m);
                    return;
                } else if (charAt != 'S') {
                    if (charAt == 'V') {
                        Log.v(concat, jVar.m);
                        return;
                    } else if (charAt == 'W') {
                        Log.w(concat, jVar.m);
                        return;
                    } else {
                        String valueOf3 = String.valueOf(jVar.ln);
                        Log.w("IMASDK", valueOf3.length() != 0 ? "Unrecognized log level: ".concat(valueOf3) : new String("Unrecognized log level: "));
                        Log.w(concat, jVar.m);
                        return;
                    }
                }
            }
            Log.e(concat, jVar.m);
        } else {
            a("other", cVar);
        }
    }

    private void a(long j, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("webViewLoadingTime", Long.valueOf(j));
        b(new w(w.b.webViewLoaded, w.c.csi, str, hashMap));
    }

    private void b(w.c cVar, String str, com.google.ads.interactivemedia.v3.impl.data.j jVar) {
        o oVar = (o) this.f.get(str);
        c cVar2 = this.f170a.get(str);
        af afVar = this.e.get(str);
        if (oVar == null || cVar2 == null || afVar == null) {
            String valueOf = String.valueOf(cVar);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 60 + String.valueOf(str).length());
            sb.append("Received displayContainer message: ");
            sb.append(valueOf);
            sb.append(" for invalid session id: ");
            sb.append(str);
            Log.e("IMASDK", sb.toString());
        } else if (!afVar.b(cVar, jVar)) {
            if (AnonymousClass2.b[cVar.ordinal()] == 3) {
                if (jVar == null || jVar.companions == null) {
                    cVar2.a(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INTERNAL_ERROR, "Display companions message requires companions in data.");
                    return;
                }
                Map<String, ViewGroup> a2 = a(oVar, jVar.companions.keySet());
                cVar2.a(jVar.companions);
                if (a2 == null) {
                    cVar2.a(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INTERNAL_ERROR, "Display requested for invalid companion slot.");
                    return;
                }
                AdsRenderingSettings adsRenderingSettings = this.o;
                if (adsRenderingSettings == null || adsRenderingSettings.isRenderCompanions()) {
                    for (String str2 : a2.keySet()) {
                        a(a2.get(str2), jVar.companions.get(str2), str, oVar.a().get(str2));
                    }
                    return;
                }
                return;
            }
            a(w.b.displayContainer.toString(), cVar);
        }
    }

    private void c(w.c cVar, String str, com.google.ads.interactivemedia.v3.impl.data.j jVar) {
        d dVar = this.d.get(str);
        if (dVar != null) {
            dVar.a(cVar, jVar.translation);
        }
    }

    private Map<String, ViewGroup> a(o oVar, Set<String> set) {
        HashMap hashMap = new HashMap(set.size());
        for (String str : set) {
            CompanionAdSlot companionAdSlot = oVar.a().get(str);
            if (companionAdSlot.getContainer() == null) {
                return null;
            }
            hashMap.put(str, companionAdSlot.getContainer());
        }
        return hashMap;
    }

    private void d(w.c cVar, String str, com.google.ads.interactivemedia.v3.impl.data.j jVar) {
        b bVar = this.c.get(str);
        if (bVar == null) {
            String valueOf = String.valueOf(cVar);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 51 + String.valueOf(str).length());
            sb.append("Received request message: ");
            sb.append(valueOf);
            sb.append(" for invalid session id: ");
            sb.append(str);
            Log.e("IMASDK", sb.toString());
            return;
        }
        int i = AnonymousClass2.b[cVar.ordinal()];
        if (i == 4) {
            if (jVar == null) {
                bVar.a(str, AdError.AdErrorType.LOAD, AdError.AdErrorCode.INTERNAL_ERROR, "adsLoaded message did not contain cue points.");
            } else {
                bVar.a(str, this.i, jVar.adCuePoints, jVar.internalCuePoints, jVar.monitorAppLifecycle);
            }
        } else if (i == 5) {
            bVar.a(str, this.i, jVar.monitorAppLifecycle);
        } else if (i == 6) {
            bVar.a(str, AdError.AdErrorType.LOAD, jVar.errorCode, b(jVar.errorMessage, jVar.innerError));
        } else {
            a(w.b.adsLoader.toString(), cVar);
        }
    }

    private void e(w.c cVar, String str, com.google.ads.interactivemedia.v3.impl.data.j jVar) {
        af afVar = this.e.get(str);
        if (afVar == null) {
            String valueOf = String.valueOf(cVar);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 56 + String.valueOf(str).length());
            sb.append("Received videoDisplay message: ");
            sb.append(valueOf);
            sb.append(" for invalid session id: ");
            sb.append(str);
            Log.w("IMASDK", sb.toString());
            return;
        }
        afVar.a(cVar, jVar);
    }

    private void f(w.c cVar, String str, com.google.ads.interactivemedia.v3.impl.data.j jVar) {
        com.google.ads.interactivemedia.v3.impl.data.b bVar;
        c cVar2 = this.f170a.get(str);
        if (cVar2 == null) {
            String valueOf = String.valueOf(cVar);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 51 + String.valueOf(str).length());
            sb.append("Received manager message: ");
            sb.append(valueOf);
            sb.append(" for invalid session id: ");
            sb.append(str);
            Log.e("IMASDK", sb.toString());
            return;
        }
        if (jVar != null && jVar.adData != null) {
            bVar = jVar.adData;
        } else {
            bVar = null;
        }
        int i = AnonymousClass2.b[cVar.ordinal()];
        if (i != 2) {
            switch (i) {
                case 6:
                    cVar2.a(AdError.AdErrorType.PLAY, jVar.errorCode, b(jVar.errorMessage, jVar.innerError));
                    return;
                case 7:
                case 21:
                case 22:
                    return;
                case 8:
                    if (bVar == null) {
                        Log.e("IMASDK", "Ad loaded message requires adData");
                        cVar2.a(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INTERNAL_ERROR, "Ad loaded message did not contain adData.");
                        return;
                    }
                    cVar2.a(AdEvent.AdEventType.LOADED, bVar);
                    return;
                case 9:
                    cVar2.a(AdEvent.AdEventType.CONTENT_PAUSE_REQUESTED, null);
                    return;
                case 10:
                    cVar2.a(AdEvent.AdEventType.CONTENT_RESUME_REQUESTED, null);
                    return;
                case 11:
                    cVar2.a(AdEvent.AdEventType.COMPLETED, bVar);
                    return;
                case 12:
                    cVar2.a(AdEvent.AdEventType.ALL_ADS_COMPLETED, null);
                    return;
                case 13:
                    cVar2.a(AdEvent.AdEventType.SKIPPED, bVar);
                    return;
                case 14:
                    cVar2.a(AdEvent.AdEventType.STARTED, bVar);
                    return;
                case 15:
                    cVar2.a(AdEvent.AdEventType.PAUSED, bVar);
                    return;
                case 16:
                    cVar2.a(AdEvent.AdEventType.RESUMED, bVar);
                    return;
                case 17:
                    cVar2.a(AdEvent.AdEventType.FIRST_QUARTILE, bVar);
                    return;
                case 18:
                    cVar2.a(AdEvent.AdEventType.MIDPOINT, bVar);
                    return;
                case 19:
                    cVar2.a(AdEvent.AdEventType.THIRD_QUARTILE, bVar);
                    return;
                case 20:
                    cVar2.a(AdEvent.AdEventType.CLICKED, bVar);
                    return;
                case 23:
                    cVar2.a(AdEvent.AdEventType.TAPPED, bVar);
                    return;
                case 24:
                    ArrayMap arrayMap = new ArrayMap(1);
                    arrayMap.put("adBreakTime", jVar.adBreakTime);
                    cVar2.a(AdEvent.AdEventType.AD_BREAK_READY, (com.google.ads.interactivemedia.v3.impl.data.b) null, arrayMap);
                    return;
                case 25:
                    cVar2.a(AdEvent.AdEventType.AD_BREAK_STARTED, bVar);
                    return;
                case 26:
                    cVar2.a(AdEvent.AdEventType.AD_BREAK_ENDED, bVar);
                    return;
                default:
                    a(w.b.adsManager.toString(), cVar);
                    return;
            }
        }
        cVar2.a(AdEvent.AdEventType.LOG, bVar, jVar.logData.constructMap());
    }

    private void g(w.c cVar, String str, com.google.ads.interactivemedia.v3.impl.data.j jVar) {
        a aVar = this.b.get(str);
        if (aVar == null) {
            String valueOf = String.valueOf(cVar);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 51 + String.valueOf(str).length());
            sb.append("Received monitor message: ");
            sb.append(valueOf);
            sb.append(" for invalid session id: ");
            sb.append(str);
            Log.e("IMASDK", sb.toString());
        } else if (jVar == null) {
            String valueOf2 = String.valueOf(cVar);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 56 + String.valueOf(str).length());
            sb2.append("Received monitor message: ");
            sb2.append(valueOf2);
            sb2.append(" for session id: ");
            sb2.append(str);
            sb2.append(" with no data");
            Log.e("IMASDK", sb2.toString());
        } else {
            int i = AnonymousClass2.b[cVar.ordinal()];
            if (i == 27) {
                aVar.a(jVar.queryId, jVar.eventId);
            } else if (i == 28) {
                aVar.a(jVar.queryId, jVar.eventId, jVar.vastEvent);
            } else {
                a(w.b.activityMonitor.toString(), cVar);
            }
        }
    }

    private void a(String str, w.c cVar) {
        String valueOf = String.valueOf(cVar);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 43 + String.valueOf(str).length());
        sb.append("Illegal message type ");
        sb.append(valueOf);
        sb.append(" received for ");
        sb.append(str);
        sb.append(" channel");
        Log.i("IMASDK", sb.toString());
    }

    private String b(String str, String str2) {
        if (str2 == null || str2.length() == 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 12 + String.valueOf(str2).length());
        sb.append(str);
        sb.append(" Caused by: ");
        sb.append(str2);
        return sb.toString();
    }

    public void a(b bVar, String str) {
        this.c.put(str, bVar);
    }

    public void a(d dVar, String str) {
        this.d.put(str, dVar);
    }

    public void a(String str) {
        this.d.remove(str);
    }

    public void a(c cVar, String str) {
        this.f170a.put(str, cVar);
    }

    public void a(a aVar, String str) {
        this.b.put(str, aVar);
    }

    public void b(String str) {
        this.b.remove(str);
    }

    public void a(af afVar, String str) {
        this.e.put(str, afVar);
    }

    public void a(BaseDisplayContainer baseDisplayContainer, String str) {
        this.f.put(str, baseDisplayContainer);
    }

    public void c(String str) {
        this.f170a.remove(str);
        this.f.remove(str);
        this.e.remove(str);
    }

    public void b(w wVar) {
        this.k.add(wVar);
        d();
    }

    private void d() {
        while (this.j && !this.k.isEmpty()) {
            this.h.a(this.k.remove());
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.ads.interactivemedia.v3.impl.x$1] */
    public void d(final String str) {
        new AsyncTask<Void, Void, Void>() { // from class: com.google.ads.interactivemedia.v3.impl.x.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* renamed from: a */
            public Void doInBackground(Void... voidArr) {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                if (!(x.this.g instanceof Activity)) {
                    intent.setFlags(268435456);
                }
                x.this.g.startActivity(intent);
                return null;
            }
        }.execute(new Void[0]);
    }

    private void a(ViewGroup viewGroup, CompanionData companionData, String str, CompanionAdSlot companionAdSlot) {
        View a2;
        viewGroup.removeAllViews();
        int i = AnonymousClass2.c[companionData.type().ordinal()];
        if (i == 1 || i == 2) {
            a2 = a(viewGroup.getContext(), companionData);
        } else {
            a2 = i != 3 ? null : a(viewGroup.getContext(), companionData, str);
        }
        a2.setTag(str);
        ((p) companionAdSlot).a(str);
        viewGroup.addView(a2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IMASDK */
    /* renamed from: com.google.ads.interactivemedia.v3.impl.x$2  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass2 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f172a;
        static final /* synthetic */ int[] b;
        static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[CompanionData.a.values().length];
            c = iArr;
            try {
                iArr[CompanionData.a.Html.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                c[CompanionData.a.IFrame.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                c[CompanionData.a.Static.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            int[] iArr2 = new int[w.c.values().length];
            b = iArr2;
            try {
                iArr2[w.c.initialized.ordinal()] = 1;
            } catch (NoSuchFieldError e4) {
            }
            try {
                b[w.c.log.ordinal()] = 2;
            } catch (NoSuchFieldError e5) {
            }
            try {
                b[w.c.displayCompanions.ordinal()] = 3;
            } catch (NoSuchFieldError e6) {
            }
            try {
                b[w.c.adsLoaded.ordinal()] = 4;
            } catch (NoSuchFieldError e7) {
            }
            try {
                b[w.c.streamInitialized.ordinal()] = 5;
            } catch (NoSuchFieldError e8) {
            }
            try {
                b[w.c.error.ordinal()] = 6;
            } catch (NoSuchFieldError e9) {
            }
            try {
                b[w.c.adMetadata.ordinal()] = 7;
            } catch (NoSuchFieldError e10) {
            }
            try {
                b[w.c.loaded.ordinal()] = 8;
            } catch (NoSuchFieldError e11) {
            }
            try {
                b[w.c.contentPauseRequested.ordinal()] = 9;
            } catch (NoSuchFieldError e12) {
            }
            try {
                b[w.c.contentResumeRequested.ordinal()] = 10;
            } catch (NoSuchFieldError e13) {
            }
            try {
                b[w.c.complete.ordinal()] = 11;
            } catch (NoSuchFieldError e14) {
            }
            try {
                b[w.c.allAdsCompleted.ordinal()] = 12;
            } catch (NoSuchFieldError e15) {
            }
            try {
                b[w.c.skip.ordinal()] = 13;
            } catch (NoSuchFieldError e16) {
            }
            try {
                b[w.c.start.ordinal()] = 14;
            } catch (NoSuchFieldError e17) {
            }
            try {
                b[w.c.pause.ordinal()] = 15;
            } catch (NoSuchFieldError e18) {
            }
            try {
                b[w.c.resume.ordinal()] = 16;
            } catch (NoSuchFieldError e19) {
            }
            try {
                b[w.c.firstquartile.ordinal()] = 17;
            } catch (NoSuchFieldError e20) {
            }
            try {
                b[w.c.midpoint.ordinal()] = 18;
            } catch (NoSuchFieldError e21) {
            }
            try {
                b[w.c.thirdquartile.ordinal()] = 19;
            } catch (NoSuchFieldError e22) {
            }
            try {
                b[w.c.click.ordinal()] = 20;
            } catch (NoSuchFieldError e23) {
            }
            try {
                b[w.c.impression.ordinal()] = 21;
            } catch (NoSuchFieldError e24) {
            }
            try {
                b[w.c.skippableStateChanged.ordinal()] = 22;
            } catch (NoSuchFieldError e25) {
            }
            try {
                b[w.c.videoClicked.ordinal()] = 23;
            } catch (NoSuchFieldError e26) {
            }
            try {
                b[w.c.adBreakReady.ordinal()] = 24;
            } catch (NoSuchFieldError e27) {
            }
            try {
                b[w.c.adBreakStarted.ordinal()] = 25;
            } catch (NoSuchFieldError e28) {
            }
            try {
                b[w.c.adBreakEnded.ordinal()] = 26;
            } catch (NoSuchFieldError e29) {
            }
            try {
                b[w.c.getViewability.ordinal()] = 27;
            } catch (NoSuchFieldError e30) {
            }
            try {
                b[w.c.reportVastEvent.ordinal()] = 28;
            } catch (NoSuchFieldError e31) {
            }
            int[] iArr3 = new int[w.b.values().length];
            f172a = iArr3;
            try {
                iArr3[w.b.adsManager.ordinal()] = 1;
            } catch (NoSuchFieldError e32) {
            }
            try {
                f172a[w.b.activityMonitor.ordinal()] = 2;
            } catch (NoSuchFieldError e33) {
            }
            try {
                f172a[w.b.videoDisplay.ordinal()] = 3;
            } catch (NoSuchFieldError e34) {
            }
            try {
                f172a[w.b.adsLoader.ordinal()] = 4;
            } catch (NoSuchFieldError e35) {
            }
            try {
                f172a[w.b.displayContainer.ordinal()] = 5;
            } catch (NoSuchFieldError e36) {
            }
            try {
                f172a[w.b.i18n.ordinal()] = 6;
            } catch (NoSuchFieldError e37) {
            }
            try {
                f172a[w.b.webViewLoaded.ordinal()] = 7;
            } catch (NoSuchFieldError e38) {
            }
            try {
                f172a[w.b.log.ordinal()] = 8;
            } catch (NoSuchFieldError e39) {
            }
        }
    }

    public void a(String str, String str2) {
        if (!com.google.c.a.h.a(str) && !com.google.c.a.h.a(str2)) {
            HashMap hashMap = new HashMap();
            hashMap.put("companionId", str);
            b(new w(w.b.displayContainer, w.c.companionView, str2, hashMap));
        }
    }

    protected View a(Context context, CompanionData companionData) {
        return new q(context, this, companionData);
    }

    protected View a(Context context, CompanionData companionData, String str) {
        v vVar = new v(context, this, companionData, str);
        vVar.a();
        return vVar;
    }
}
