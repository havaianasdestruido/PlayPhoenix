package com.google.ads.interactivemedia.v3.impl;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Rect;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import com.google.ads.interactivemedia.v3.impl.w;
import com.google.ads.interactivemedia.v3.impl.x;
import com.google.protobuf.nano.CodedInputByteBufferNano;
import com.google.protobuf.nano.ExtendableMessageNano;
import java.io.IOException;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public class a implements x.a {
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class AbstractC0008a extends ExtendableMessageNano<AbstractC0008a> {
        /* Phase01: factory used by a.g() native-bounds */
        public static AbstractC0008a create(int left, int top, int height, int width) {
            return new AbstractC0008a();
        }

        public AbstractC0008a clear() {
            return this;
        }
    
        @Override
        public AbstractC0008a mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
    }

    /* renamed from: a  reason: collision with root package name */
    private final x f116a;
    private String b;
    private View c;
    private b d;
    private C0006a e;
    private Activity f;
    private boolean g;

    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    public interface b {
        long a();
    }

    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    private static class c implements b {
        private c() {
        }

        @Override // com.google.ads.interactivemedia.v3.impl.a2.b
        public long a() {
            return System.currentTimeMillis();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: IMASDK */
    /* renamed from: com.google.ads.interactivemedia.v3.impl.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0006a implements Application.ActivityLifecycleCallbacks {
        protected C0006a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            if (a.this.f == activity) {
                a.this.f116a.b(new w(w.b.activityMonitor, w.c.appStateChanged, a.this.b, a.this.a("", "", "", "active")));
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (a.this.f == null || a.this.f == activity) {
                a.this.f = activity;
                a.this.f116a.b(new w(w.b.activityMonitor, w.c.appStateChanged, a.this.b, a.this.a("", "", "", "inactive")));
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (a.this.f == activity) {
                a.this.f = null;
                Application i = a.this.i();
                if (i != null) {
                    i.unregisterActivityLifecycleCallbacks(a.this.e);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }
    }

    public a(String str, x xVar, View view) {
        this(str, xVar, view, new c());
    }

    protected a(String str, x xVar, View view, b bVar) {
        this.b = str;
        this.f116a = xVar;
        this.c = view;
        this.d = bVar;
        this.f = null;
        this.e = null;
        this.g = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(boolean z) {
        this.g = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Application i() {
        Context applicationContext = this.c.getContext().getApplicationContext();
        if (applicationContext instanceof Application) {
            return (Application) applicationContext;
        }
        return null;
    }

    public void a() {
        this.f116a.a(this, this.b);
    }

    public void b() {
        this.f116a.b(this.b);
    }

    public void c() {
        Application i;
        if (Build.VERSION.SDK_INT >= 14 && this.g && (i = i()) != null) {
            C0006a c0006a = new C0006a();
            this.e = c0006a;
            i.registerActivityLifecycleCallbacks(c0006a);
        }
    }

    public void d() {
        Application i;
        C0006a c0006a;
        if (Build.VERSION.SDK_INT >= 14 && (i = i()) != null && (c0006a = this.e) != null) {
            i.unregisterActivityLifecycleCallbacks(c0006a);
        }
    }

    public double e() {
        AudioManager audioManager = (AudioManager) this.c.getContext().getSystemService("audio");
        if (audioManager == null) {
            return 0.0d;
        }
        double streamVolume = audioManager.getStreamVolume(3);
        double streamMaxVolume = audioManager.getStreamMaxVolume(3);
        Double.isNaN(streamVolume);
        Double.isNaN(streamMaxVolume);
        return streamVolume / streamMaxVolume;
    }

    public boolean f() {
        return (this.c.getGlobalVisibleRect(new Rect()) && this.c.isShown()) ? false : true;
    }

    public a.AbstractC0008a g() {
        int[] iArr = new int[2];
        this.c.getLocationOnScreen(iArr);
        return a.AbstractC0008a.create(iArr[0], iArr[1], this.c.getHeight(), this.c.getWidth());
    }

    public a.AbstractC0008a h() {
        Rect rect = new Rect();
        boolean globalVisibleRect = this.c.getGlobalVisibleRect(rect);
        boolean z = this.c.getWindowToken() != null;
        if (!globalVisibleRect || !z || !this.c.isShown()) {
            rect.set(0, 0, 0, 0);
        }
        return a.AbstractC0008a.create(rect.left, rect.top, rect.height(), rect.width());
    }

    public com.google.ads.interactivemedia.v3.impl.data.a a(String str, String str2, String str3, String str4) {
        a.AbstractC0008a g = g();
        return com.google.ads.interactivemedia.v3.impl.data.a.builder().queryId(str).eventId(str2).vastEvent(str3).appState(str4).nativeTime(this.d.a()).nativeVolume(e()).nativeViewHidden(f()).nativeViewBounds(g).nativeViewVisibleBounds(h()).build();
    }

    @Override // com.google.ads.interactivemedia.v3.impl.x.a
    public void a(String str, String str2) {
        this.f116a.b(new w(w.b.activityMonitor, w.c.viewability, this.b, a(str, str2, "", "")));
    }

    @Override // com.google.ads.interactivemedia.v3.impl.x.a
    public void a(String str, String str2, String str3) {
        this.f116a.b(new w(w.b.activityMonitor, w.c.viewability, this.b, a(str, str2, str3, "")));
    }
}
