package com.google.ads.interactivemedia.v3.impl.data;

import com.google.ads.interactivemedia.v3.impl.data.d;

/* compiled from: IMASDK */
@com.google.b.a(a = d.class)
/* loaded from: classes.dex */
public abstract class a {

    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    public interface b {
        b appState(String str);

        a build();

        b eventId(String str);

        b nativeTime(long j);

        b nativeViewBounds(AbstractC0008a abstractC0008a);

        b nativeViewHidden(boolean z);

        b nativeViewVisibleBounds(AbstractC0008a abstractC0008a);

        b nativeVolume(double d);

        b queryId(String str);

        b vastEvent(String str);
    }

    public abstract String appState();

    public abstract String eventId();

    public abstract long nativeTime();

    public abstract AbstractC0008a nativeViewBounds();

    public abstract boolean nativeViewHidden();

    public abstract AbstractC0008a nativeViewVisibleBounds();

    public abstract double nativeVolume();

    public abstract String queryId();

    public abstract String vastEvent();

    /* compiled from: IMASDK */
    @com.google.b.a(a = e.class)
    /* renamed from: com.google.ads.interactivemedia.v3.impl.data.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0008a {
        public abstract int height();

        public abstract int left();

        public abstract int top();

        public abstract int width();

        public static AbstractC0008a create(int i, int i2, int i3, int i4) {
            return new e(i, i2, i3, i4);
        }
    }

    public static b builder() {
        return new d.a();
    }
}
