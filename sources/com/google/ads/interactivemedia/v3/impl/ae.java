package com.google.ads.interactivemedia.v3.impl;

import android.content.Context;
import android.util.Log;
import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import com.google.ads.interactivemedia.v3.api.StreamDisplayContainer;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import com.google.ads.interactivemedia.v3.api.player.VideoStreamPlayer;
import com.google.ads.interactivemedia.v3.impl.ab;
import com.google.ads.interactivemedia.v3.impl.w;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public class ae implements VideoStreamPlayer.VideoStreamPlayerCallback, ab.b, af {

    /* renamed from: a  reason: collision with root package name */
    private VideoStreamPlayer f137a;
    private x b;
    private h c;
    private s d;
    private j e;
    private String f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    public static abstract class a {
        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract String TXXX();

        public static a create(String str) {
            return new n(str);
        }
    }

    public ae(String str, z zVar, x xVar, h hVar, StreamDisplayContainer streamDisplayContainer, Context context) throws AdError {
        this(str, zVar, xVar, hVar, streamDisplayContainer, null, null, context);
    }

    public ae(String str, z zVar, x xVar, h hVar, StreamDisplayContainer streamDisplayContainer, s sVar, j jVar, Context context) throws AdError {
        VideoStreamPlayer videoStreamPlayer = streamDisplayContainer.getVideoStreamPlayer();
        this.f137a = videoStreamPlayer;
        if (videoStreamPlayer != null) {
            this.c = hVar;
            this.f = str;
            this.b = xVar;
            this.d = sVar;
            if (sVar == null) {
                this.d = new s(this.f137a, zVar.a());
            }
            this.e = jVar;
            if (jVar == null) {
                try {
                    this.e = new j(str, zVar, xVar, streamDisplayContainer, context);
                    return;
                } catch (AdError e) {
                    Log.e("IMASDK", "Error creating ad UI: ", e);
                    return;
                }
            }
            return;
        }
        throw new AdError(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INVALID_ARGUMENTS, "Server-side ad insertion player was not provided.");
    }

    @Override // com.google.ads.interactivemedia.v3.impl.af
    public void a() {
        this.d.a(this.e);
        this.d.a(this);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.AdProgressProvider
    public VideoProgressUpdate getAdProgress() {
        return this.f137a.getContentProgress();
    }

    /* compiled from: IMASDK */
    /* renamed from: com.google.ads.interactivemedia.v3.impl.ae$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f138a;

        static {
            int[] iArr = new int[w.c.values().length];
            f138a = iArr;
            try {
                iArr[w.c.loadStream.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
        }
    }

    @Override // com.google.ads.interactivemedia.v3.impl.af
    public boolean a(w.c cVar, com.google.ads.interactivemedia.v3.impl.data.j jVar) {
        if (AnonymousClass1.f138a[cVar.ordinal()] == 1) {
            if (jVar != null && jVar.streamUrl != null) {
                this.d.b();
                this.f137a.loadUrl(jVar.streamUrl);
            } else {
                this.c.a(new c(new AdError(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INTERNAL_ERROR, "Load message must contain video url.")));
            }
            return true;
        }
        return false;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.af
    public boolean b(w.c cVar, com.google.ads.interactivemedia.v3.impl.data.j jVar) {
        return false;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.af
    public void a(com.google.ads.interactivemedia.v3.impl.data.b bVar) {
        this.e.a(bVar);
    }

    @Override // com.google.ads.interactivemedia.v3.impl.af
    public void b() {
        this.e.a();
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdErrorEvent.AdErrorListener
    public void onAdError(AdErrorEvent adErrorEvent) {
    }

    @Override // com.google.ads.interactivemedia.v3.impl.af
    public void e() {
        Log.d("SDK_DEBUG", "Destroying StreamVideoDisplay");
        g();
        this.f137a = null;
        this.b = null;
        s sVar = this.d;
        if (sVar != null) {
            sVar.b(this.e);
            this.d.b(this);
        }
        this.d = null;
        this.e = null;
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoStreamPlayer.VideoStreamPlayerCallback
    public void onUserTextReceived(String str) {
        a(w.c.timedMetadata, a.create(str));
    }

    @Override // com.google.ads.interactivemedia.v3.impl.ab.b
    public void a(VideoProgressUpdate videoProgressUpdate) {
        a(w.c.timeupdate, videoProgressUpdate);
    }

    @Override // com.google.ads.interactivemedia.v3.impl.af
    public void c() {
        this.f137a.onAdBreakStarted();
    }

    @Override // com.google.ads.interactivemedia.v3.impl.af
    public void d() {
        this.f137a.onAdBreakEnded();
    }

    public void f() {
        this.f137a.addCallback(this);
    }

    public void g() {
        this.f137a.removeCallback(this);
    }

    private void a(w.c cVar, Object obj) {
        this.b.b(new w(w.b.videoDisplay, cVar, this.f, obj));
    }
}
