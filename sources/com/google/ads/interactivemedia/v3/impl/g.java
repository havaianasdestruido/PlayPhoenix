package com.google.ads.interactivemedia.v3.impl;

import android.app.UiModeManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.StrictMode;
import android.util.Log;
import com.google.ads.interactivemedia.v3.api.AdDisplayContainer;
import com.google.ads.interactivemedia.v3.api.AdError;
import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import com.google.ads.interactivemedia.v3.api.AdsLoader;
import com.google.ads.interactivemedia.v3.api.AdsManagerLoadedEvent;
import com.google.ads.interactivemedia.v3.api.AdsRequest;
import com.google.ads.interactivemedia.v3.api.ImaSdkSettings;
import com.google.ads.interactivemedia.v3.api.StreamDisplayContainer;
import com.google.ads.interactivemedia.v3.api.StreamRequest;
import com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration;
import com.google.ads.interactivemedia.v3.impl.w;
import com.google.ads.interactivemedia.v3.impl.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.SortedSet;
import java.util.UUID;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public class g implements AdsLoader {

    /* renamed from: a  reason: collision with root package name */
    x.b f144a;
    private final x mFieldB;
    private final Context c;
    private final t d;
    private final List<AdsLoader.AdsLoadedListener> e;
    private final Map<String, AdsRequest> f;
    private final Map<String, StreamRequest> g;
    private com.google.a.a.g h;
    private ImaSdkSettings i;
    private TestingConfiguration j;

    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    public static abstract class b {
        public abstract int appVersion();

        public abstract String packageName();

        public static b create(int i, String str) {
            return new m(i, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    public class a extends AsyncTask<String, Void, String> {
        private AdsRequest b;
        private String c;

        public a(AdsRequest adsRequest, String str) {
            this.mFieldB = adsRequest;
            this.c = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: a */
        public String doInBackground(String... strArr) {
            String str = strArr[0];
            try {
                if (g.this.h == null) {
                    g.this.h = new com.google.a.a.g(com.google.a.a.f.a("a.3.1.3", g.this.c));
                }
                if (str != null) {
                    Uri parse = Uri.parse(str);
                    if (g.this.h.b(parse)) {
                        return g.this.h.a(parse, g.this.c).toString();
                    }
                    return str;
                }
                return str;
            } catch (com.google.a.a.h e) {
                return str;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: a */
        public void onPostExecute(String str) {
            this.mFieldB.setAdTagUrl(str);
            g.this.mFieldB.b(new w(w.b.adsLoader, w.c.requestAds, this.c, com.google.ads.interactivemedia.v3.impl.data.i.create(this.mFieldB, g.this.c(), g.this.d(), g.this.i, g.this.e(), g.this.f())));
        }
    }

    public g(Context context, Uri uri, ImaSdkSettings imaSdkSettings) {
        this(context, uri, imaSdkSettings, null);
        this.mFieldB.a();
    }

    public g(Context context, Uri uri, ImaSdkSettings imaSdkSettings, TestingConfiguration testingConfiguration) {
        this(new x(context, uri, imaSdkSettings, testingConfiguration), context);
        this.i = imaSdkSettings;
        this.j = testingConfiguration;
    }

    public g(x xVar, Context context) {
        this.f144a = new x.b() { // from class: com.google.ads.interactivemedia.v3.impl.g.1
            @Override // com.google.ads.interactivemedia.v3.impl.x.b
            public void a(String str, z zVar, List<Float> list, SortedSet<Float> sortedSet, boolean z) {
                AdsRequest adsRequest = (AdsRequest) g.this.f.get(str);
                try {
                    g.this.a(new i(new h(str, g.this.mFieldB, zVar, adsRequest.getAdDisplayContainer(), adsRequest.getContentProgressProvider(), list, sortedSet, g.this.c, false, z), adsRequest.getUserRequestContext()));
                } catch (AdError e) {
                    g.this.d.a(new c(e, adsRequest.getUserRequestContext()));
                }
            }

            @Override // com.google.ads.interactivemedia.v3.impl.x.b
            public void a(String str, z zVar, boolean z) {
                StreamRequest streamRequest = (StreamRequest) g.this.g.get(str);
                try {
                    g.this.a(new i(new h(str, g.this.mFieldB, zVar, streamRequest.getStreamDisplayContainer(), streamRequest.getStreamDisplayContainer().getVideoStreamPlayer(), null, null, g.this.c, true, z), streamRequest.getUserRequestContext()));
                } catch (AdError e) {
                    g.this.d.a(new c(e, streamRequest.getUserRequestContext()));
                }
            }

            @Override // com.google.ads.interactivemedia.v3.impl.x.b
            public void a(String str, AdError.AdErrorType adErrorType, int i, String str2) {
                g.this.d.a(new c(new AdError(adErrorType, i, str2), g.this.f.get(str) != null ? ((AdsRequest) g.this.f.get(str)).getUserRequestContext() : ((StreamRequest) g.this.g.get(str)).getUserRequestContext()));
            }

            @Override // com.google.ads.interactivemedia.v3.impl.x.b
            public void a(String str, AdError.AdErrorType adErrorType, AdError.AdErrorCode adErrorCode, String str2) {
                g.this.d.a(new c(new AdError(adErrorType, adErrorCode, str2), g.this.f.get(str) != null ? ((AdsRequest) g.this.f.get(str)).getUserRequestContext() : ((StreamRequest) g.this.g.get(str)).getUserRequestContext()));
            }
        };
        this.d = new t();
        this.e = new ArrayList(1);
        this.f = new HashMap();
        this.g = new HashMap();
        this.i = new ImaSdkSettings();
        this.mFieldB = xVar;
        this.c = context;
    }

    public void a() {
        this.mFieldB.a();
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader
    public void contentComplete() {
        this.mFieldB.b(new w(w.b.adsLoader, w.c.contentComplete, "*"));
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader
    public void requestAds(AdsRequest adsRequest) {
        a(adsRequest, b());
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader
    public String requestStream(StreamRequest streamRequest) {
        String b2 = b();
        a(streamRequest, b2);
        return b2;
    }

    void a(AdsRequest adsRequest, String str) {
        if (!a(adsRequest)) {
            return;
        }
        this.f.put(str, adsRequest);
        this.mFieldB.a(this.f144a, str);
        this.mFieldB.a(adsRequest.getAdDisplayContainer(), str);
        new a(adsRequest, str).execute(adsRequest.getAdTagUrl());
    }

    void a(StreamRequest streamRequest, String str) {
        if (!a(streamRequest)) {
            return;
        }
        this.g.put(str, streamRequest);
        this.mFieldB.a(this.f144a, str);
        this.mFieldB.a(streamRequest.getStreamDisplayContainer(), str);
        b(streamRequest, str);
    }

    private void b(StreamRequest streamRequest, String str) {
        this.mFieldB.b(new w(w.b.adsLoader, w.c.requestStream, str, com.google.ads.interactivemedia.v3.impl.data.i.createFromStreamRequest(streamRequest, c(), d(), this.i, e(), f())));
    }

    private String b() {
        TestingConfiguration testingConfiguration = this.j;
        if (testingConfiguration != null && testingConfiguration.ignoreStrictModeFalsePositives()) {
            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().build());
            String uuid = UUID.randomUUID().toString();
            StrictMode.setThreadPolicy(threadPolicy);
            return uuid;
        }
        return UUID.randomUUID().toString();
    }

    private boolean a(AdsRequest adsRequest) {
        if (adsRequest == null) {
            this.d.a(new c(new AdError(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INVALID_ARGUMENTS, "AdsRequest cannot be null.")));
            return false;
        }
        AdDisplayContainer adDisplayContainer = adsRequest.getAdDisplayContainer();
        if (adDisplayContainer == null) {
            this.d.a(new c(new AdError(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INVALID_ARGUMENTS, "Ad display container must be provided in the AdsRequest.")));
            return false;
        } else if (adDisplayContainer.getAdContainer() == null) {
            this.d.a(new c(new AdError(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INVALID_ARGUMENTS, "Ad display container must have a UI container.")));
            return false;
        } else if (this.mFieldB.c() != null && this.mFieldB.c().b() == w.a.nativeUi && adDisplayContainer.getPlayer() == null) {
            this.d.a(new c(new AdError(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INVALID_ARGUMENTS, "Ad Player was not provided.")));
            return false;
        } else if (com.google.c.a.h.a(adsRequest.getAdTagUrl()) && com.google.c.a.h.a(adsRequest.getAdsResponse())) {
            this.d.a(new c(new AdError(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INVALID_ARGUMENTS, "Ad tag url must non-null and non empty.")));
            return false;
        } else {
            return true;
        }
    }

    private boolean a(StreamRequest streamRequest) {
        if (streamRequest == null) {
            this.d.a(new c(new AdError(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INVALID_ARGUMENTS, "StreamRequest cannot be null.")));
            return false;
        } else if (com.google.c.a.h.a(streamRequest.getAssetKey())) {
            this.d.a(new c(new AdError(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INVALID_ARGUMENTS, "Asset key must be non-null and non empty.")));
            return false;
        } else if (streamRequest.getAssetType() == null) {
            this.d.a(new c(new AdError(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INVALID_ARGUMENTS, "Asset type must be non-null.")));
            return false;
        } else {
            StreamDisplayContainer streamDisplayContainer = streamRequest.getStreamDisplayContainer();
            if (streamDisplayContainer == null) {
                this.d.a(new c(new AdError(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INVALID_ARGUMENTS, "Ad display container must be provided in the StreamRequest.")));
                return false;
            } else if (streamDisplayContainer.getVideoStreamPlayer() == null) {
                this.d.a(new c(new AdError(AdError.AdErrorType.LOAD, AdError.AdErrorCode.INVALID_ARGUMENTS, "Stream requests must specify a player.")));
                return false;
            } else {
                return true;
            }
        }
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader
    public ImaSdkSettings getSettings() {
        return this.i;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader
    public void addAdsLoadedListener(AdsLoader.AdsLoadedListener adsLoadedListener) {
        this.e.add(adsLoadedListener);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader
    public void removeAdsLoadedListener(AdsLoader.AdsLoadedListener adsLoadedListener) {
        this.e.remove(adsLoadedListener);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader
    public void addAdErrorListener(AdErrorEvent.AdErrorListener adErrorListener) {
        this.d.a(adErrorListener);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader
    public void removeAdErrorListener(AdErrorEvent.AdErrorListener adErrorListener) {
        this.d.b(adErrorListener);
    }

    void a(AdsManagerLoadedEvent adsManagerLoadedEvent) {
        for (AdsLoader.AdsLoadedListener adsLoadedListener : this.e) {
            adsLoadedListener.onAdsManagerLoaded(adsManagerLoadedEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String c() {
        return String.format("android%s:%s:%s", Build.VERSION.RELEASE, "3.1.3", this.c.getPackageName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String d() {
        if (this.c.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") != 0) {
            Log.w("IMASDK", "Host application doesn't have ACCESS_NETWORK_STATE permission");
            return "android:0";
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.c.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo == null ? "android:0" : String.format(Locale.US, "android:%d:%d", Integer.valueOf(activeNetworkInfo.getType()), Integer.valueOf(activeNetworkInfo.getSubtype()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public b e() {
        ActivityInfo activityInfo;
        PackageManager packageManager = this.c.getPackageManager();
        ResolveInfo resolveActivity = packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.google.ads.interactivemedia.v3")), 65536);
        if (resolveActivity == null || (activityInfo = resolveActivity.activityInfo) == null) {
            return null;
        }
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(activityInfo.packageName, 0);
            if (packageInfo == null) {
                return null;
            }
            return b.create(packageInfo.versionCode, activityInfo.packageName);
        } catch (PackageManager.NameNotFoundException e) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f() {
        UiModeManager uiModeManager;
        TestingConfiguration testingConfiguration = this.j;
        if (testingConfiguration == null || !testingConfiguration.forceTvMode()) {
            return Build.VERSION.SDK_INT > 12 && (uiModeManager = (UiModeManager) this.c.getSystemService("uimode")) != null && uiModeManager.getCurrentModeType() == 4;
        }
        return true;
    }
}
