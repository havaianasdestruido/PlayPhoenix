package com.google.android.gms.internal;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.KeyguardManager;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.support.v4.app.FragmentTransaction;
import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.AdapterView;
import android.widget.PopupWindow;
import com.google.android.gms.ads.internal.ClientApi;
import com.google.android.gms.ads.internal.config.Flags;
import com.google.android.gms.common.util.IOUtils;
import com.google.android.gms.internal.zzgm;
import com.google.android.gms.internal.zzpz;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzlz
/* loaded from: classes.dex */
public class zzpj {
    public static final Handler zzXk = new zzpg(Looper.getMainLooper());
    private String zzIp;
    private zzjd zzTk;
    private final Object zzrU = new Object();
    private boolean zzXl = true;
    private boolean zzXm = false;

    /* loaded from: classes.dex */
    private final class zza extends BroadcastReceiver {
        private zza() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            zzpj zzpjVar;
            boolean z;
            if ("android.intent.action.USER_PRESENT".equals(intent.getAction())) {
                zzpjVar = zzpj.this;
                z = true;
            } else if (!"android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                return;
            } else {
                zzpjVar = zzpj.this;
                z = false;
            }
            zzpjVar.zzXl = z;
        }
    }

    private JSONArray zza(Collection<?> collection) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            zza(jSONArray, it.next());
        }
        return jSONArray;
    }

    private void zza(JSONArray jSONArray, Object obj) throws JSONException {
        if (obj instanceof Bundle) {
            obj = zzj((Bundle) obj);
        } else if (obj instanceof Map) {
            obj = zzQ((Map) obj);
        } else if (obj instanceof Collection) {
            obj = zza((Collection) obj);
        } else if (obj instanceof Object[]) {
            obj = zza((Object[]) obj);
        }
        jSONArray.put(obj);
    }

    private void zza(JSONObject jSONObject, String str, Object obj) throws JSONException {
        Collection<?> asList = null;
        if (obj instanceof Bundle) {
            obj = zzj((Bundle) obj);
        } else if (obj instanceof Map) {
            obj = zzQ((Map) obj);
        } else {
            if (obj instanceof Collection) {
                if (str == null) {
                    str = "null";
                }
                asList = (Collection) obj;
            } else if (obj instanceof Object[]) {
                asList = Arrays.asList((Object[]) obj);
            }
            obj = zza(asList);
        }
        jSONObject.put(str, obj);
    }

    private boolean zza(KeyguardManager keyguardManager) {
        if (keyguardManager == null) {
            return false;
        }
        return keyguardManager.inKeyguardRestrictedInputMode();
    }

    private boolean zza(PowerManager powerManager) {
        return powerManager == null || powerManager.isScreenOn();
    }

    public static void zzb(Runnable runnable) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            runnable.run();
        } else {
            zzpi.zza(runnable);
        }
    }

    private boolean zzi(Context context) {
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            return false;
        }
        return powerManager.isScreenOn();
    }

    private JSONObject zzj(Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (String str : bundle.keySet()) {
            zza(jSONObject, str, bundle.get(str));
        }
        return jSONObject;
    }

    private Bitmap zzq(View view) {
        try {
            int width = view.getWidth();
            int height = view.getHeight();
            if (width != 0 && height != 0) {
                Bitmap createBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
                Canvas canvas = new Canvas(createBitmap);
                view.layout(0, 0, width, height);
                view.draw(canvas);
                return createBitmap;
            }
            zzpf.w("Width or height of view is zero");
            return null;
        } catch (RuntimeException e) {
            zzpf.e("Fail to capture the webview", e);
            return null;
        }
    }

    private Bitmap zzr(View view) {
        Bitmap r0 = null;
        try {
            boolean isDrawingCacheEnabled = view.isDrawingCacheEnabled();
            view.setDrawingCacheEnabled(true);
            Bitmap drawingCache = view.getDrawingCache();
            r0 = drawingCache != null ? Bitmap.createBitmap(drawingCache) : null;
            view.setDrawingCacheEnabled(isDrawingCacheEnabled);
        } catch (RuntimeException e) {
            zzpf.e("Fail to capture the web view", e);
        }
        return r0;
    }

    public void runOnUiThread(Runnable runnable) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            runnable.run();
        } else {
            zzXk.post(runnable);
        }
    }

    public boolean zzJ(Context context) {
        String str;
        boolean z;
        Intent intent = new Intent();
        intent.setClassName(context, "com.google.android.gms.ads.AdActivity");
        ResolveInfo resolveActivity = context.getPackageManager().resolveActivity(intent, 65536);
        if (resolveActivity == null || resolveActivity.activityInfo == null) {
            str = "Could not find com.google.android.gms.ads.AdActivity, please make sure it is declared in AndroidManifest.xml.";
        } else {
            if ((resolveActivity.activityInfo.configChanges & 16) == 0) {
                zzpf.w(String.format("com.google.android.gms.ads.AdActivity requires the android:configChanges value to contain \"%s\".", "keyboard"));
                z = false;
            } else {
                z = true;
            }
            if ((resolveActivity.activityInfo.configChanges & 32) == 0) {
                zzpf.w(String.format("com.google.android.gms.ads.AdActivity requires the android:configChanges value to contain \"%s\".", "keyboardHidden"));
                z = false;
            }
            if ((resolveActivity.activityInfo.configChanges & 128) == 0) {
                zzpf.w(String.format("com.google.android.gms.ads.AdActivity requires the android:configChanges value to contain \"%s\".", "orientation"));
                z = false;
            }
            if ((resolveActivity.activityInfo.configChanges & 256) == 0) {
                zzpf.w(String.format("com.google.android.gms.ads.AdActivity requires the android:configChanges value to contain \"%s\".", "screenLayout"));
                z = false;
            }
            if ((resolveActivity.activityInfo.configChanges & NotificationCompat.FLAG_GROUP_SUMMARY) == 0) {
                zzpf.w(String.format("com.google.android.gms.ads.AdActivity requires the android:configChanges value to contain \"%s\".", "uiMode"));
                z = false;
            }
            if ((resolveActivity.activityInfo.configChanges & 1024) == 0) {
                zzpf.w(String.format("com.google.android.gms.ads.AdActivity requires the android:configChanges value to contain \"%s\".", "screenSize"));
                z = false;
            }
            if ((resolveActivity.activityInfo.configChanges & 2048) != 0) {
                return z;
            }
            str = String.format("com.google.android.gms.ads.AdActivity requires the android:configChanges value to contain \"%s\".", "smallestScreenSize");
        }
        zzpf.w(str);
        return false;
    }

    public boolean zzK(Context context) {
        if (this.zzXm) {
            return false;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        context.getApplicationContext().registerReceiver(new zza(), intentFilter);
        this.zzXm = true;
        return true;
    }

    protected String zzL(Context context) {
        try {
            return new WebView(context).getSettings().getUserAgentString();
        } catch (Exception e) {
            return zzkP();
        }
    }

    public AlertDialog.Builder zzM(Context context) {
        return new AlertDialog.Builder(context);
    }

    public zzfy zzN(Context context) {
        return new zzfy(context);
    }

    public String zzO(Context context) {
        List<ActivityManager.RunningTaskInfo> runningTasks;
        ActivityManager.RunningTaskInfo runningTaskInfo;
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null && (runningTasks = activityManager.getRunningTasks(1)) != null && !runningTasks.isEmpty() && (runningTaskInfo = runningTasks.get(0)) != null && runningTaskInfo.topActivity != null) {
                return runningTaskInfo.topActivity.getClassName();
            }
        } catch (Exception e) {
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
        if (r3.importance != 100) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003f, code lost:
        if (r2.inKeyguardRestrictedInputMode() != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
        if (zzi(r7) == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean zzP(android.content.Context r7) {
        /*
            r6 = this;
            r0 = 0
            java.lang.String r1 = "activity"
            java.lang.Object r1 = r7.getSystemService(r1)     // Catch: java.lang.Throwable -> L4a
            android.app.ActivityManager r1 = (android.app.ActivityManager) r1     // Catch: java.lang.Throwable -> L4a
            java.lang.String r2 = "keyguard"
            java.lang.Object r2 = r7.getSystemService(r2)     // Catch: java.lang.Throwable -> L4a
            android.app.KeyguardManager r2 = (android.app.KeyguardManager) r2     // Catch: java.lang.Throwable -> L4a
            if (r1 == 0) goto L49
            if (r2 != 0) goto L16
            goto L49
        L16:
            java.util.List r1 = r1.getRunningAppProcesses()     // Catch: java.lang.Throwable -> L4a
            if (r1 != 0) goto L1d
            return r0
        L1d:
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L4a
        L21:
            boolean r3 = r1.hasNext()     // Catch: java.lang.Throwable -> L4a
            if (r3 == 0) goto L49
            java.lang.Object r3 = r1.next()     // Catch: java.lang.Throwable -> L4a
            android.app.ActivityManager$RunningAppProcessInfo r3 = (android.app.ActivityManager.RunningAppProcessInfo) r3     // Catch: java.lang.Throwable -> L4a
            int r4 = android.os.Process.myPid()     // Catch: java.lang.Throwable -> L4a
            int r5 = r3.pid     // Catch: java.lang.Throwable -> L4a
            if (r4 != r5) goto L21
            int r1 = r3.importance     // Catch: java.lang.Throwable -> L4a
            r3 = 100
            if (r1 != r3) goto L49
            boolean r1 = r2.inKeyguardRestrictedInputMode()     // Catch: java.lang.Throwable -> L4a
            if (r1 != 0) goto L49
            boolean r7 = r6.zzi(r7)     // Catch: java.lang.Throwable -> L4a
            if (r7 == 0) goto L49
            r7 = 1
            return r7
        L49:
            return r0
        L4a:
            r7 = move-exception
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.zzpj.zzP(android.content.Context):boolean");
    }

    public Bitmap zzQ(Context context) {
        Bitmap bitmap = null;
        if (context instanceof Activity) {
            try {
                if (Flags.zzEg.get().booleanValue()) {
                    Window window = ((Activity) context).getWindow();
                    if (window != null) {
                        bitmap = zzr(window.getDecorView().getRootView());
                    }
                } else {
                    bitmap = zzq(((Activity) context).getWindow().getDecorView());
                }
            } catch (RuntimeException e) {
                zzpf.e("Fail to capture screen shot", e);
            }
            return bitmap;
        }
        return null;
    }

    public JSONObject zzQ(Map<String, ?> map) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            for (String str : map.keySet()) {
                zza(jSONObject, str, map.get(str));
            }
            return jSONObject;
        } catch (ClassCastException e) {
            String valueOf = String.valueOf(e.getMessage());
            throw new JSONException(valueOf.length() != 0 ? "Could not convert map to JSON: ".concat(valueOf) : new String("Could not convert map to JSON: "));
        }
    }

    public AudioManager zzR(Context context) {
        return (AudioManager) context.getSystemService("audio");
    }

    public float zzS(Context context) {
        AudioManager zzR = zzR(context);
        if (zzR == null) {
            return 0.0f;
        }
        int streamMaxVolume = zzR.getStreamMaxVolume(3);
        int streamVolume = zzR.getStreamVolume(3);
        if (streamMaxVolume == 0) {
            return 0.0f;
        }
        return streamVolume / streamMaxVolume;
    }

    public int zzT(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        if (applicationInfo == null) {
            return 0;
        }
        return applicationInfo.targetSdkVersion;
    }

    public boolean zzU(Context context) {
        try {
            context.getClassLoader().loadClass(ClientApi.class.getName());
            return false;
        } catch (ClassNotFoundException e) {
            return true;
        } catch (Throwable th) {
            zzpf.e("Error loading class.", th);
            com.google.android.gms.ads.internal.zzw.zzdb().zza(th, "AdUtil.isLiteSdk");
            return false;
        }
    }

    public Bundle zzV(Context context) {
        zzdh zzH = com.google.android.gms.ads.internal.zzw.zzdb().zzH(context);
        if (zzH == null) {
            return null;
        }
        return zza(zzH);
    }

    public Uri zza(Uri uri, String str, String str2) throws UnsupportedOperationException {
        return zzc(uri.toString(), str, str2);
    }

    public Bundle zza(zzdh zzdhVar) {
        String zzkt;
        String zzku;
        String str;
        if (zzdhVar == null) {
            return null;
        }
        if (Flags.zzCy.get().booleanValue() || Flags.zzCA.get().booleanValue()) {
            if (com.google.android.gms.ads.internal.zzw.zzdb().zzkl() && com.google.android.gms.ads.internal.zzw.zzdb().zzkm()) {
                return null;
            }
            if (zzdhVar.zzex()) {
                zzdhVar.wakeup();
            }
            zzde zzev = zzdhVar.zzev();
            if (zzev != null) {
                zzkt = zzev.getSignature();
                str = zzev.zzel();
                zzku = zzev.zzem();
                if (zzkt != null) {
                    com.google.android.gms.ads.internal.zzw.zzdb().zzaT(zzkt);
                }
                if (zzku != null) {
                    com.google.android.gms.ads.internal.zzw.zzdb().zzaU(zzku);
                }
            } else {
                zzkt = com.google.android.gms.ads.internal.zzw.zzdb().zzkt();
                zzku = com.google.android.gms.ads.internal.zzw.zzdb().zzku();
                str = null;
            }
            Bundle bundle = new Bundle(1);
            if (zzku != null && Flags.zzCA.get().booleanValue() && !com.google.android.gms.ads.internal.zzw.zzdb().zzkm()) {
                bundle.putString("v_fp_vertical", zzku);
            }
            if (zzkt != null && Flags.zzCy.get().booleanValue() && !com.google.android.gms.ads.internal.zzw.zzdb().zzkl()) {
                bundle.putString("fingerprint", zzkt);
                if (!zzkt.equals(str)) {
                    bundle.putString("v_fp", str);
                }
            }
            if (bundle.isEmpty()) {
                return null;
            }
            return bundle;
        }
        return null;
    }

    public DisplayMetrics zza(WindowManager windowManager) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics;
    }

    public PopupWindow zza(View view, int i, int i2, boolean z) {
        return new PopupWindow(view, i, i2, z);
    }

    public String zza(Context context, View view, zzej zzejVar) {
        if (Flags.zzCP.get().booleanValue()) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("width", zzejVar.width);
                jSONObject2.put("height", zzejVar.height);
                jSONObject.put("size", jSONObject2);
                jSONObject.put("activity", zzO(context));
                if (!zzejVar.zzzS) {
                    JSONArray jSONArray = new JSONArray();
                    while (view != null) {
                        ViewParent parent = view.getParent();
                        if (parent != null) {
                            int indexOfChild = parent instanceof ViewGroup ? ((ViewGroup) parent).indexOfChild(view) : -1;
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("type", parent.getClass().getName());
                            jSONObject3.put("index_of_child", indexOfChild);
                            jSONArray.put(jSONObject3);
                        }
                        view = (parent == null || !(parent instanceof View)) ? null : (View) parent;
                    }
                    if (jSONArray.length() > 0) {
                        jSONObject.put("parents", jSONArray);
                    }
                }
                return jSONObject.toString();
            } catch (JSONException e) {
                zzpf.w("Fail to get view hierarchy json", e);
                return null;
            }
        }
        return null;
    }

    public String zza(Context context, zzaw zzawVar, String str, View view) {
        if (zzawVar == null) {
            return str;
        }
        try {
            Uri parse = Uri.parse(str);
            if (zzawVar.zzc(parse)) {
                parse = zzawVar.zza(parse, context, view);
            }
            return parse.toString();
        } catch (Exception e) {
            return str;
        }
    }

    public String zza(zzqr zzqrVar, String str) {
        return zza(zzqrVar.getContext(), zzqrVar.zzlC(), str, zzqrVar.getView());
    }

    public String zza(InputStreamReader inputStreamReader) throws IOException {
        StringBuilder sb = new StringBuilder((int) FragmentTransaction.TRANSIT_EXIT_MASK);
        char[] cArr = new char[2048];
        while (true) {
            int read = inputStreamReader.read(cArr);
            if (read == -1) {
                return sb.toString();
            }
            sb.append(cArr, 0, read);
        }
    }

    public Map<String, Integer> zza(View view, WindowManager windowManager) {
        DisplayMetrics zza2 = zza(windowManager);
        int i = zza2.widthPixels;
        int i2 = zza2.heightPixels;
        int[] iArr = new int[2];
        HashMap hashMap = new HashMap();
        view.getLocationInWindow(iArr);
        hashMap.put("xInPixels", Integer.valueOf(iArr[0]));
        hashMap.put("yInPixels", Integer.valueOf(iArr[1]));
        hashMap.put("windowWidthInPixels", Integer.valueOf(i));
        hashMap.put("windowHeightInPixels", Integer.valueOf(i2));
        return hashMap;
    }

    JSONArray zza(Object[] objArr) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (Object obj : objArr) {
            zza(jSONArray, obj);
        }
        return jSONArray;
    }

    public void zza(Activity activity, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        Window window = activity.getWindow();
        if (window == null || window.getDecorView() == null || window.getDecorView().getViewTreeObserver() == null) {
            return;
        }
        window.getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
    }

    public void zza(Activity activity, ViewTreeObserver.OnScrollChangedListener onScrollChangedListener) {
        Window window = activity.getWindow();
        if (window == null || window.getDecorView() == null || window.getDecorView().getViewTreeObserver() == null) {
            return;
        }
        window.getDecorView().getViewTreeObserver().addOnScrollChangedListener(onScrollChangedListener);
    }

    public void zza(Context context, Uri uri) {
        try {
            Bundle bundle = new Bundle();
            if (Flags.zzFa.get().booleanValue() && com.google.android.gms.common.util.zzt.zzAV()) {
                bundle.putBinder("android.support.customtabs.extra.SESSION", null);
            }
            bundle.putString("com.android.browser.application_id", context.getPackageName());
            context.startActivity(new Intent("android.intent.action.VIEW", uri).putExtras(bundle));
            String valueOf = String.valueOf(uri.toString());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 26);
            sb.append("Opening ");
            sb.append(valueOf);
            sb.append(" in a new browser.");
            zzpf.d(sb.toString());
        } catch (ActivityNotFoundException e) {
            zzpf.e("No browser is found.", e);
        }
    }

    public void zza(Context context, String str, WebSettings webSettings) {
        webSettings.setUserAgentString(zzu(context, str));
    }

    public void zza(final Context context, final String str, String str2, Bundle bundle, boolean z) {
        if (z) {
            bundle.putString("device", com.google.android.gms.ads.internal.zzw.zzcX().zzkS());
            bundle.putString("eids", TextUtils.join(",", Flags.zzfB()));
        }
        zzeo.zzfd().zza(context, str, str2, bundle, z, new zzpz.zza() { // from class: com.google.android.gms.internal.zzpj.3
            @Override // com.google.android.gms.internal.zzpz.zza
            public void zzt(String str3) {
                com.google.android.gms.ads.internal.zzw.zzcX().zzf(context, str, str3);
            }
        });
    }

    public void zza(Context context, String str, List<String> list) {
        for (String str2 : list) {
            new zzpt(context, str, str2).zziV();
        }
    }

    public void zza(Context context, String str, boolean z, HttpURLConnection httpURLConnection) {
        zza(context, str, z, httpURLConnection, false);
    }

    public void zza(Context context, String str, boolean z, HttpURLConnection httpURLConnection, boolean z2) {
        httpURLConnection.setConnectTimeout(60000);
        httpURLConnection.setInstanceFollowRedirects(z);
        httpURLConnection.setReadTimeout(60000);
        httpURLConnection.setRequestProperty("User-Agent", zzu(context, str));
        httpURLConnection.setUseCaches(z2);
    }

    public void zza(final Context context, final List<String> list) {
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (TextUtils.isEmpty(zzcgo.zzcK(activity))) {
                return;
            }
            if (list == null) {
                zzpf.v("Cannot ping urls: empty list.");
            } else if (!zzgm.zzo(context)) {
                zzpf.v("Cannot ping url because custom tabs is not supported");
            } else {
                final zzgm zzgmVar = new zzgm();
                zzgmVar.zza(new zzgm.zza() { // from class: com.google.android.gms.internal.zzpj.1
                    @Override // com.google.android.gms.internal.zzgm.zza
                    public void zzfS() {
                        for (String str : list) {
                            String valueOf = String.valueOf(str);
                            zzpf.i(valueOf.length() != 0 ? "Pinging url: ".concat(valueOf) : new String("Pinging url: "));
                            zzgmVar.mayLaunchUrl(Uri.parse(str), null, null);
                        }
                        zzgmVar.zzd((Activity) context);
                    }

                    @Override // com.google.android.gms.internal.zzgm.zza
                    public void zzfT() {
                    }
                });
                zzgmVar.zze(activity);
            }
        }
    }

    public void zza(List<String> list, String str) {
        for (String str2 : list) {
            new zzpt(str2, str).zziV();
        }
    }

    public boolean zza(Activity activity, Configuration configuration) {
        zzpz zzfd = zzeo.zzfd();
        int zzb = zzfd.zzb(activity, configuration.screenHeightDp);
        int zzb2 = zzfd.zzb(activity, configuration.screenWidthDp);
        DisplayMetrics zza2 = zza((WindowManager) activity.getApplicationContext().getSystemService("window"));
        int i = zza2.heightPixels;
        int i2 = zza2.widthPixels;
        int identifier = activity.getResources().getIdentifier("status_bar_height", "dimen", "android");
        int dimensionPixelSize = identifier > 0 ? activity.getResources().getDimensionPixelSize(identifier) : 0;
        double d = activity.getResources().getDisplayMetrics().density;
        Double.isNaN(d);
        int round = ((int) Math.round(d + 0.5d)) * Flags.zzFi.get().intValue();
        return zzb(i, zzb + dimensionPixelSize, round) && zzb(i2, zzb2, round);
    }

    public boolean zza(View view, Context context) {
        Context applicationContext = context.getApplicationContext();
        KeyguardManager keyguardManager = null;
        PowerManager powerManager = applicationContext != null ? (PowerManager) applicationContext.getSystemService("power") : null;
        Object systemService = context.getSystemService("keyguard");
        if (systemService != null && (systemService instanceof KeyguardManager)) {
            keyguardManager = (KeyguardManager) systemService;
        }
        return zza(view, powerManager, keyguardManager);
    }

    public boolean zza(View view, PowerManager powerManager, KeyguardManager keyguardManager) {
        boolean z = com.google.android.gms.ads.internal.zzw.zzcX().zzkO() || !zza(keyguardManager);
        if (view.getVisibility() == 0 && view.isShown() && zza(powerManager) && z) {
            return !Flags.includeLocalOrGlobalRectanglesForVisibility.get().booleanValue() || view.getLocalVisibleRect(new Rect()) || view.getGlobalVisibleRect(new Rect());
        }
        return false;
    }

    public boolean zza(ClassLoader classLoader, Class<?> cls, String str) {
        try {
            return cls.isAssignableFrom(Class.forName(str, false, classLoader));
        } catch (Throwable th) {
            return false;
        }
    }

    public String zzaW(String str) {
        return Uri.parse(str).buildUpon().query(null).build().toString();
    }

    public int zzaX(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            String valueOf = String.valueOf(e);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 22);
            sb.append("Could not parse value:");
            sb.append(valueOf);
            zzpf.w(sb.toString());
            return 0;
        }
    }

    public boolean zzaY(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.matches("([^\\s]+(\\.(?i)(jpg|png|gif|bmp|webp))$)");
    }

    public String zzb(String str, Map<String, String> map) {
        for (String str2 : map.keySet()) {
            str = str.replaceAll(String.format("(?<!@)((?:@@)*)@%s(?<!@)((?:@@)*)@", str2), String.format("$1%s$2", Uri.encode(map.get(str2))));
        }
        return str.replaceAll(String.format("(?<!@)((?:@@)*)@%s(?<!@)((?:@@)*)@", "[^@]+"), String.format("$1%s$2", "")).replaceAll("@@", "@");
    }

    public void zzb(Activity activity, ViewTreeObserver.OnScrollChangedListener onScrollChangedListener) {
        Window window = activity.getWindow();
        if (window == null || window.getDecorView() == null || window.getDecorView().getViewTreeObserver() == null) {
            return;
        }
        window.getDecorView().getViewTreeObserver().removeOnScrollChangedListener(onScrollChangedListener);
    }

    public void zzb(Context context, Intent intent) {
        try {
            context.startActivity(intent);
        } catch (Throwable th) {
            intent.addFlags(268435456);
            context.startActivity(intent);
        }
    }

    public void zzb(Context context, String str, String str2, Bundle bundle, boolean z) {
        if (Flags.zzDF.get().booleanValue()) {
            zza(context, str, str2, bundle, z);
        }
    }

    boolean zzb(int i, int i2, int i3) {
        return Math.abs(i - i2) <= i3;
    }

    public Uri zzc(String str, String str2, String str3) throws UnsupportedOperationException {
        int indexOf = str.indexOf("&adurl");
        if (indexOf == -1) {
            indexOf = str.indexOf("?adurl");
        }
        if (indexOf != -1) {
            int i = indexOf + 1;
            return Uri.parse(str.substring(0, i) + str2 + "=" + str3 + "&" + str.substring(i));
        }
        return Uri.parse(str).buildUpon().appendQueryParameter(str2, str3).build();
    }

    public float zzcB() {
        com.google.android.gms.ads.internal.zzq zzcA = com.google.android.gms.ads.internal.zzw.zzdr().zzcA();
        if (zzcA == null || !zzcA.zzcC()) {
            return 1.0f;
        }
        return zzcA.zzcB();
    }

    public boolean zzcD() {
        com.google.android.gms.ads.internal.zzq zzcA = com.google.android.gms.ads.internal.zzw.zzdr().zzcA();
        if (zzcA != null) {
            return zzcA.zzcD();
        }
        return false;
    }

    public zzjd zzd(Context context, zzqc zzqcVar) {
        zzjd zzjdVar;
        synchronized (this.zzrU) {
            if (this.zzTk == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                this.zzTk = new zzjd(context, zzqcVar, Flags.zzBz.get());
            }
            zzjdVar = this.zzTk;
        }
        return zzjdVar;
    }

    public boolean zze(Context context, String str, String str2) {
        return zzaca.zzbp(context).checkPermission(str2, str) == 0;
    }

    public Map<String, String> zzf(Uri uri) {
        if (uri == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (String str : com.google.android.gms.ads.internal.zzw.zzcZ().zzg(uri)) {
            hashMap.put(str, uri.getQueryParameter(str));
        }
        return hashMap;
    }

    public void zzf(Context context, String str, String str2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        zza(context, str, arrayList);
    }

    public void zzg(Context context, String str, String str2) {
        try {
            FileOutputStream openFileOutput = context.openFileOutput(str, 0);
            openFileOutput.write(str2.getBytes("UTF-8"));
            openFileOutput.close();
        } catch (Exception e) {
            zzpf.e("Error writing to file in internal storage.", e);
        }
    }

    public int[] zzh(Activity activity) {
        View findViewById;
        Window window = activity.getWindow();
        return (window == null || (findViewById = window.findViewById(16908290)) == null) ? zzkT() : new int[]{findViewById.getWidth(), findViewById.getHeight()};
    }

    public int[] zzi(Activity activity) {
        int[] zzh = zzh(activity);
        return new int[]{zzeo.zzfd().zzc(activity, zzh[0]), zzeo.zzfd().zzc(activity, zzh[1])};
    }

    public int[] zzj(Activity activity) {
        View findViewById;
        Window window = activity.getWindow();
        return (window == null || (findViewById = window.findViewById(16908290)) == null) ? zzkT() : new int[]{findViewById.getTop(), findViewById.getBottom()};
    }

    public int[] zzk(Activity activity) {
        int[] zzj = zzj(activity);
        return new int[]{zzeo.zzfd().zzc(activity, zzj[0]), zzeo.zzfd().zzc(activity, zzj[1])};
    }

    public boolean zzkO() {
        return this.zzXl;
    }

    String zzkP() {
        StringBuffer stringBuffer = new StringBuffer(256);
        stringBuffer.append("Mozilla/5.0 (Linux; U; Android");
        if (Build.VERSION.RELEASE != null) {
            stringBuffer.append(" ");
            stringBuffer.append(Build.VERSION.RELEASE);
        }
        stringBuffer.append("; ");
        stringBuffer.append(Locale.getDefault());
        if (Build.DEVICE != null) {
            stringBuffer.append("; ");
            stringBuffer.append(Build.DEVICE);
            if (Build.DISPLAY != null) {
                stringBuffer.append(" Build/");
                stringBuffer.append(Build.DISPLAY);
            }
        }
        stringBuffer.append(") AppleWebKit/533 Version/4.0 Safari/533");
        return stringBuffer.toString();
    }

    public String zzkQ() {
        return UUID.randomUUID().toString();
    }

    public String zzkR() {
        UUID randomUUID = UUID.randomUUID();
        byte[] byteArray = BigInteger.valueOf(randomUUID.getLeastSignificantBits()).toByteArray();
        byte[] byteArray2 = BigInteger.valueOf(randomUUID.getMostSignificantBits()).toByteArray();
        String bigInteger = new BigInteger(1, byteArray).toString();
        for (int i = 0; i < 2; i++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(byteArray);
                messageDigest.update(byteArray2);
                byte[] bArr = new byte[8];
                System.arraycopy(messageDigest.digest(), 0, bArr, 0, 8);
                bigInteger = new BigInteger(1, bArr).toString();
            } catch (NoSuchAlgorithmException e) {
            }
        }
        return bigInteger;
    }

    public String zzkS() {
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        if (str2.startsWith(str)) {
            return str2;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length());
        sb.append(str);
        sb.append(" ");
        sb.append(str2);
        return sb.toString();
    }

    protected int[] zzkT() {
        return new int[]{0, 0};
    }

    public Bundle zzkU() {
        Bundle bundle = new Bundle();
        try {
            if (Flags.zzCd.get().booleanValue()) {
                Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
                Debug.getMemoryInfo(memoryInfo);
                bundle.putParcelable("debug_memory_info", memoryInfo);
            }
            if (Flags.zzCe.get().booleanValue()) {
                Runtime runtime = Runtime.getRuntime();
                bundle.putLong("runtime_free_memory", runtime.freeMemory());
                bundle.putLong("runtime_max_memory", runtime.maxMemory());
                bundle.putLong("runtime_total_memory", runtime.totalMemory());
            }
            bundle.putInt("web_view_count", com.google.android.gms.ads.internal.zzw.zzdb().zzkI());
        } catch (Exception e) {
            zzpf.w("Unable to gather memory stats", e);
        }
        return bundle;
    }

    public Bitmap zzp(View view) {
        view.setDrawingCacheEnabled(true);
        Bitmap createBitmap = Bitmap.createBitmap(view.getDrawingCache());
        view.setDrawingCacheEnabled(false);
        return createBitmap;
    }

    public int zzs(View view) {
        if (view == null) {
            return -1;
        }
        ViewParent parent = view.getParent();
        while (parent != null && !(parent instanceof AdapterView)) {
            parent = parent.getParent();
        }
        if (parent == null) {
            return -1;
        }
        return ((AdapterView) parent).getPositionForView(view);
    }

    public String zzu(final Context context, String str) {
        synchronized (this.zzrU) {
            if (this.zzIp != null) {
                return this.zzIp;
            } else if (str == null) {
                return zzkP();
            } else {
                try {
                    this.zzIp = com.google.android.gms.ads.internal.zzw.zzcZ().getDefaultUserAgent(context);
                } catch (Exception e) {
                }
                if (TextUtils.isEmpty(this.zzIp)) {
                    if (zzeo.zzfd().zzlo()) {
                        this.zzIp = zzL(context);
                    } else {
                        this.zzIp = null;
                        zzXk.post(new Runnable() { // from class: com.google.android.gms.internal.zzpj.2
                            @Override // java.lang.Runnable
                            public void run() {
                                synchronized (zzpj.this.zzrU) {
                                    zzpj.this.zzIp = zzpj.this.zzL(context);
                                    zzpj.this.zzrU.notifyAll();
                                }
                            }
                        });
                        while (this.zzIp == null) {
                            try {
                                this.zzrU.wait();
                            } catch (InterruptedException e2) {
                                String zzkP = zzkP();
                                this.zzIp = zzkP;
                                String valueOf = String.valueOf(zzkP);
                                zzpf.w(valueOf.length() != 0 ? "Interrupted, use default user agent: ".concat(valueOf) : new String("Interrupted, use default user agent: "));
                            }
                        }
                    }
                }
                String valueOf2 = String.valueOf(this.zzIp);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf2).length() + 11 + String.valueOf(str).length());
                sb.append(valueOf2);
                sb.append(" (Mobile; ");
                sb.append(str);
                sb.append(")");
                String sb2 = sb.toString();
                this.zzIp = sb2;
                return sb2;
            }
        }
    }

    public String zzv(Context context, String str) {
        try {
            return new String(IOUtils.readInputStreamFully(context.openFileInput(str), true), "UTF-8");
        } catch (IOException e) {
            zzpf.e("Error reading from internal storage.", e);
            return "";
        }
    }
}
