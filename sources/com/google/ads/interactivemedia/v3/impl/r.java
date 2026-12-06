package com.google.ads.interactivemedia.v3.impl;

import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import com.google.ads.interactivemedia.v3.impl.ab;
import com.google.ads.interactivemedia.v3.impl.w;
import java.util.SortedSet;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public class r implements ab.b {

    /* renamed from: a  reason: collision with root package name */
    private final SortedSet<Float> f159a;
    private x b;
    private String c;
    private float d = 0.0f;

    public r(x xVar, SortedSet<Float> sortedSet, String str) {
        this.b = xVar;
        this.c = str;
        this.f159a = sortedSet;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.ab.b
    public void a(VideoProgressUpdate videoProgressUpdate) {
        if (videoProgressUpdate == null || videoProgressUpdate.getDuration() < 0.0f) {
            return;
        }
        boolean z = !a(videoProgressUpdate.getCurrentTime()).isEmpty();
        this.d = videoProgressUpdate.getCurrentTime();
        if (z) {
            this.b.b(new w(w.b.contentTimeUpdate, w.c.contentTimeUpdate, this.c, videoProgressUpdate));
        }
    }

    private SortedSet<Float> a(float f) {
        float f2 = this.d;
        if (f2 < f) {
            return this.f159a.subSet(Float.valueOf(f2), Float.valueOf(f));
        }
        return this.f159a.subSet(Float.valueOf(f), Float.valueOf(this.d));
    }
}
