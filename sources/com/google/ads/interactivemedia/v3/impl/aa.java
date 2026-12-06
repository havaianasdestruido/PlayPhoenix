package com.google.ads.interactivemedia.v3.impl;

import android.content.Context;
import android.util.Log;
import com.google.ads.interactivemedia.v3.api.AdDisplayContainer;
import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import com.google.ads.interactivemedia.v3.impl.w;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public class aa implements af {

    /* renamed from: a  reason: collision with root package name */
    private final VideoAdPlayer f131a;
    private final f b;
    private final h c;
    private final j d;
    private final e e;

    public aa(String str, z zVar, x xVar, h hVar, AdDisplayContainer adDisplayContainer, Context context) throws AdError {
        this(str, zVar, xVar, hVar, adDisplayContainer, null, null, context);
    }

    public aa(String str, z zVar, x xVar, h hVar, AdDisplayContainer adDisplayContainer, f fVar, j jVar, Context context) throws AdError {
        VideoAdPlayer player = adDisplayContainer.getPlayer();
        this.f131a = player;
        if (player == null) {
            throw new AdError(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INVALID_ARGUMENTS, "Ad Player was not provided.");
        }
        if (fVar == null) {
            this.b = new f(this.f131a, zVar.a());
        } else {
            this.b = fVar;
        }
        this.c = hVar;
        if (jVar == null) {
            this.d = new j(str, zVar, xVar, adDisplayContainer, context);
        } else {
            this.d = jVar;
        }
        this.e = new e(xVar, str, this.b);
    }

    @Override // com.google.ads.interactivemedia.v3.impl.af
    public void a() {
        this.b.a(this.d);
        this.b.a(this.e);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.AdProgressProvider
    public VideoProgressUpdate getAdProgress() {
        return this.f131a.getAdProgress();
    }

    /* compiled from: IMASDK */
    /* renamed from: com.google.ads.interactivemedia.v3.impl.aa$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f132a;

        static {
            int[] iArr = new int[w.c.values().length];
            f132a = iArr;
            try {
                iArr[w.c.play.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                f132a[w.c.pause.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                f132a[w.c.resume.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                f132a[w.c.load.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                f132a[w.c.startTracking.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                f132a[w.c.stopTracking.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                f132a[w.c.showVideo.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                f132a[w.c.hide.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
        }
    }

    @Override // com.google.ads.interactivemedia.v3.impl.af
    public boolean a(w.c cVar, com.google.ads.interactivemedia.v3.impl.data.j jVar) {
        switch (AnonymousClass1.f132a[cVar.ordinal()]) {
            case 1:
                this.f131a.playAd();
                return true;
            case 2:
                this.f131a.pauseAd();
                return true;
            case 3:
                this.f131a.resumeAd();
                return true;
            case 4:
                if (jVar != null && jVar.videoUrl != null) {
                    this.f131a.loadAd(jVar.videoUrl);
                    return true;
                }
                this.c.a(new c(new AdError(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INTERNAL_ERROR, "Load message must contain video url.")));
                return true;
            case 5:
                this.b.b();
                return true;
            case 6:
                this.b.c();
                return true;
            default:
                return false;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.impl.af
    public boolean b(w.c cVar, com.google.ads.interactivemedia.v3.impl.data.j jVar) {
        int i = AnonymousClass1.f132a[cVar.ordinal()];
        if (i == 7) {
            this.f131a.addCallback(this.e);
            return true;
        } else if (i == 8) {
            this.f131a.removeCallback(this.e);
            return true;
        } else {
            return false;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.impl.af
    public void a(com.google.ads.interactivemedia.v3.impl.data.b bVar) {
        this.d.a(bVar);
    }

    @Override // com.google.ads.interactivemedia.v3.impl.af
    public void b() {
        this.f131a.stopAd();
        this.d.a();
    }

    @Override // com.google.ads.interactivemedia.v3.impl.af
    public void c() {
    }

    @Override // com.google.ads.interactivemedia.v3.impl.af
    public void d() {
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdErrorEvent.AdErrorListener
    public void onAdError(AdErrorEvent adErrorEvent) {
        this.d.a();
    }

    @Override // com.google.ads.interactivemedia.v3.impl.af
    public void e() {
        Log.d("SDK_DEBUG", "Destroying NativeVideoDisplay");
        this.b.c();
        this.b.b(this.d);
        this.b.b(this.e);
        this.d.a();
        this.f131a.removeCallback(this.e);
    }
}
