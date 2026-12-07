package com.google.ads.interactivemedia.v3.impl.a2;

/* renamed from: com.google.ads.interactivemedia.v3.impl.a.e reason: Phase01 Java package rename for package/type collision */

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.google.ads.interactivemedia.v3.api.Ad;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import com.google.ads.interactivemedia.v3.impl.ab;
import com.google.ads.interactivemedia.v3.impl.w;
import com.google.ads.interactivemedia.v3.impl.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public class e extends RelativeLayout implements View.OnClickListener, ab.b, x.d {

    /* renamed from: a  reason: collision with root package name */
    private FrameLayout f126a;
    private List<a> b;
    private final float c;
    private final String d;
    private x e;
    private boolean f;
    private float g;
    private String h;
    private SkipState i;
    private com.google.ads.interactivemedia.v3.impl.a2.b j;
    private d k;
    private com.google.ads.interactivemedia.v3.impl.a2.a l;
    private int m;
    private int n;

    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    public interface a extends a.InterfaceC0007a {
        /* Phase01: decompiler dropped this nested type; structural stub (interface) */
        public interface InterfaceC0007a {
        }
        void a();

        void b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    public enum SkipState {
        NOT_SKIPPABLE,
        WAITING_TO_SKIP,
        SKIPPABLE
    }

    public e(Context context, d dVar, x xVar, String str) {
        this(context, dVar, xVar, str, null, null);
    }

    e(Context context, d dVar, x xVar, String str, com.google.ads.interactivemedia.v3.impl.a2.a aVar, com.google.ads.interactivemedia.v3.impl.a2.b bVar) {
        super(context);
        this.b = new ArrayList();
        this.f = false;
        this.e = xVar;
        this.d = str;
        this.k = dVar;
        this.l = aVar;
        this.j = bVar;
        this.c = getResources().getDisplayMetrics().density;
        d(context);
        if (dVar.b) {
            c(context);
        }
        a(this.f);
    }

    public View a() {
        return this;
    }

    /* compiled from: IMASDK */
    /* renamed from: com.google.ads.interactivemedia.v3.impl.a.e$2  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass2 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f128a;

        static {
            int[] iArr = new int[w.c.values().length];
            f128a = iArr;
            try {
                iArr[w.c.adRemainingTime.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                f128a[w.c.learnMore.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                f128a[w.c.preSkipButton.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                f128a[w.c.skipButton.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
        }
    }

    @Override // com.google.ads.interactivemedia.v3.impl.x.d
    public void a(w.c cVar, String str) {
        int i = AnonymousClass2.f128a[cVar.ordinal()];
        if (i == 1) {
            a(str);
        } else if (i == 2) {
            b(str);
        } else if (i == 3) {
            this.j.a(str);
        } else if (i == 4) {
            this.j.a(str);
            this.i = com.google.ads.interactivemedia.v3.impl.a2.e.SkipState.SKIPPABLE;
            for (a aVar : this.b) {
                aVar.b();
            }
        }
    }

    private void c(Context context) {
        a(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f126a = frameLayout;
        frameLayout.addView(this.j, new RelativeLayout.LayoutParams(-2, -2));
        int a2 = c.a(this.k.r, this.c);
        this.f126a.setPadding(a2, a2, 0, a2);
        this.f126a.setOnClickListener(this);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.addView(this.f126a, new RelativeLayout.LayoutParams(-2, -2));
        frameLayout2.setPadding(0, 0, 0, c.a(this.k.s, this.c));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(12);
        layoutParams.addRule(11);
        frameLayout2.setLayoutParams(layoutParams);
        addView(frameLayout2);
    }

    private void d(Context context) {
        b(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(10);
        addView(this.l, layoutParams);
        this.l.a(new a.InterfaceC0007a() { // from class: com.google.ads.interactivemedia.v3.impl.a2.e.1
            @Override // com.google.ads.interactivemedia.v3.impl.a2.a.InterfaceC0007a
            public void c() {
                for (a aVar : e.this.b) {
                    aVar.c();
                }
            }
        });
    }

    private void a(String str) {
        if (!this.f) {
            this.l.a(str);
        } else if (!TextUtils.isEmpty(this.h)) {
            com.google.ads.interactivemedia.v3.impl.a2.a aVar = this.l;
            String str2 = this.h;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 3 + String.valueOf(str2).length());
            sb.append(str);
            sb.append(": ");
            sb.append(str2);
            sb.append("»");
            aVar.a(sb.toString());
        } else {
            this.l.a(str);
        }
    }

    private void b(String str) {
        this.l.b(str);
    }

    public void a(a aVar) {
        this.b.add(aVar);
    }

    public void a(Ad ad) {
        this.m = ad.getAdPodInfo().getAdPosition();
        this.n = ad.getAdPodInfo().getTotalAds();
        a("");
        if (this.k.m) {
            b(this.k.n);
            this.e.b(new w(w.b.i18n, w.c.learnMore, this.d));
        }
        if (ad.isSkippable()) {
            this.i = com.google.ads.interactivemedia.v3.impl.a2.e.SkipState.WAITING_TO_SKIP;
            this.f126a.setVisibility(0);
            HashMap hashMap = new HashMap(1);
            hashMap.put("seconds", 5);
            this.e.b(new w(w.b.i18n, w.c.preSkipButton, this.d, hashMap));
        } else {
            this.i = com.google.ads.interactivemedia.v3.impl.a2.e.SkipState.NOT_SKIPPABLE;
            FrameLayout frameLayout = this.f126a;
            if (frameLayout != null) {
                frameLayout.setVisibility(4);
            }
        }
        setVisibility(0);
    }

    @Override // com.google.ads.interactivemedia.v3.impl.ab.b
    public void a(VideoProgressUpdate videoProgressUpdate) {
        if (videoProgressUpdate == null || videoProgressUpdate.getDuration() < 0.0f) {
            return;
        }
        float duration = videoProgressUpdate.getDuration() - videoProgressUpdate.getCurrentTime();
        boolean z = Math.floor((double) duration) != Math.floor((double) this.g);
        if (z) {
            HashMap hashMap = new HashMap(4);
            int i = (int) duration;
            hashMap.put("minutes", Integer.valueOf(i / 60));
            hashMap.put("seconds", Integer.valueOf(i % 60));
            hashMap.put("adPosition", Integer.valueOf(this.m));
            hashMap.put("totalAds", Integer.valueOf(this.n));
            this.e.b(new w(w.b.i18n, w.c.adRemainingTime, this.d, hashMap));
        }
        this.g = duration;
        if (this.i != com.google.ads.interactivemedia.v3.impl.a2.e.SkipState.WAITING_TO_SKIP) {
            return;
        }
        float currentTime = 5.0f - videoProgressUpdate.getCurrentTime();
        if (currentTime <= 0.0f) {
            this.e.b(new w(w.b.i18n, w.c.skipButton, this.d));
        } else if (z) {
            HashMap hashMap2 = new HashMap(1);
            hashMap2.put("seconds", Float.valueOf(currentTime));
            this.e.b(new w(w.b.i18n, w.c.preSkipButton, this.d, hashMap2));
        }
    }

    public void a(boolean z) {
        this.f = z;
    }

    public void b() {
        setVisibility(4);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.f126a && this.i == com.google.ads.interactivemedia.v3.impl.a2.e.SkipState.SKIPPABLE) {
            for (a aVar : this.b) {
                aVar.a();
            }
        }
    }

    protected void a(Context context) {
        this.j = new com.google.ads.interactivemedia.v3.impl.a2.b(context, this.k);
    }

    protected void b(Context context) {
        this.l = new com.google.ads.interactivemedia.v3.impl.a2.a(context, this.k);
    }
}
