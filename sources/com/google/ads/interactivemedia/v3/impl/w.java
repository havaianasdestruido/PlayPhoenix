package com.google.ads.interactivemedia.v3.impl;

import android.net.Uri;
import com.google.ads.interactivemedia.v3.api.CompanionAdSlot;
import com.google.ads.interactivemedia.v3.api.UiElement;
import com.google.c.b.n;
import java.lang.reflect.Type;
import java.net.MalformedURLException;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public class w {

    /* renamed from: a  reason: collision with root package name */
    private static final com.google.ads.interactivemedia.v3.a.f f166a = new com.google.ads.interactivemedia.v3.a.g().a(UiElement.class, com.google.ads.interactivemedia.v3.impl.data.k.GSON_TYPE_ADAPTER).a(CompanionAdSlot.class, new com.google.ads.interactivemedia.v3.a.s<CompanionAdSlot>() { // from class: com.google.ads.interactivemedia.v3.impl.w.1
        @Override // com.google.ads.interactivemedia.v3.a.s
        public com.google.ads.interactivemedia.v3.a.l a(CompanionAdSlot companionAdSlot, Type type, com.google.ads.interactivemedia.v3.a.r rVar) {
            int width = companionAdSlot.getWidth();
            int height = companionAdSlot.getHeight();
            StringBuilder sb = new StringBuilder(23);
            sb.append(width);
            sb.append("x");
            sb.append(height);
            return new com.google.ads.interactivemedia.v3.a.q(sb.toString());
        }
    }).a(new com.google.b.c()).a();
    private final b mFieldB;
    private final Object mFieldC;
    private final String d;
    private final c e;

    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    public enum a {
        nativeUi,
        webViewUi,
        none
    }

    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    public enum b {
        activityMonitor,
        adsManager,
        adsLoader,
        contentTimeUpdate,
        displayContainer,
        i18n,
        log,
        videoDisplay,
        webViewLoaded
    }

    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    public enum c {
        adBreakEnded,
        adBreakReady,
        adBreakStarted,
        adMetadata,
        adsLoaded,
        allAdsCompleted,
        appStateChanged,
        click,
        complete,
        companionView,
        contentComplete,
        contentPauseRequested,
        contentResumeRequested,
        contentTimeUpdate,
        csi,
        discardAdBreak,
        displayCompanions,
        destroy,
        end,
        error,
        firstquartile,
        fullscreen,
        getViewability,
        hide,
        impression,
        init,
        initialized,
        load,
        loaded,
        loadStream,
        log,
        midpoint,
        mute,
        pause,
        play,
        reportVastEvent,
        resume,
        requestAds,
        requestStream,
        setPlaybackOptions,
        showVideo,
        skip,
        skippableStateChanged,
        skipShown,
        start,
        startTracking,
        stop,
        stopTracking,
        streamInitialized,
        thirdquartile,
        timedMetadata,
        timeupdate,
        unmute,
        viewability,
        videoClicked,
        adRemainingTime,
        learnMore,
        preSkipButton,
        skipButton
    }

    public static w a(String str) throws MalformedURLException, com.google.ads.interactivemedia.v3.a.t {
        Uri parse = Uri.parse(str);
        String substring = parse.getPath().substring(1);
        if (parse.getQueryParameter("sid") == null) {
            throw new MalformedURLException("Session id must be provided in message.");
        }
        return new w(b.valueOf(substring), c.valueOf(parse.getQueryParameter("type")), parse.getQueryParameter("sid"), f166a.a(parse.getQueryParameter("data"), com.google.ads.interactivemedia.v3.impl.data.j.class));
    }

    public w(b bVar, c cVar, String str, Object obj) {
        this.mFieldB = bVar;
        this.e = cVar;
        this.d = str;
        this.mFieldC = obj;
    }

    public w(b bVar, c cVar, String str) {
        this(bVar, cVar, str, null);
    }

    public b a() {
        return this.mFieldB;
    }

    public c b() {
        return this.e;
    }

    public Object c() {
        return this.mFieldC;
    }

    public String d() {
        return this.d;
    }

    public String e() {
        n.a a2 = new n.a().a("type", this.e).a("sid", this.d);
        Object obj = this.mFieldC;
        if (obj != null) {
            a2.a("data", obj);
        }
        return String.format("%s('%s', %s);", "javascript:adsense.mobileads.afmanotify.receiveMessage", this.mFieldB, f166a.a(a2.a()));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        if (this.mFieldB == wVar.mFieldB && com.google.c.a.d.a(this.mFieldC, wVar.mFieldC) && com.google.c.a.d.a(this.d, wVar.d) && this.e == wVar.e) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return com.google.c.a.d.a(this.mFieldB, this.mFieldC, this.d, this.e);
    }

    public String toString() {
        return String.format("JavaScriptMessage [command=%s, type=%s, sid=%s, data=%s]", this.mFieldB, this.e, this.d, this.mFieldC);
    }
}
