package com.google.android.gms.internal;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.Context;
import android.graphics.Rect;
import android.os.PowerManager;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.TextView;
import com.google.android.gms.ads.internal.config.Flags;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

@zzlz
/* loaded from: classes.dex */
public class zzdh extends Thread {
    private final zzdf zzyi;
    private final zzly zzyj;
    private boolean mStarted = false;
    private boolean zzyh = false;
    private boolean zzak = false;
    private final Object zzrU = new Object();
    private final int zzxI = Flags.zzCt.get().intValue();
    private final int zzyl = Flags.zzCu.get().intValue();
    private final int zzxK = Flags.zzCv.get().intValue();
    private final int zzym = Flags.zzCw.get().intValue();
    private final int zzyn = Flags.zzCz.get().intValue();
    private final int zzyo = Flags.zzCB.get().intValue();
    private final int zzyp = Flags.zzCC.get().intValue();
    private final int zzyk = Flags.zzCx.get().intValue();
    private final String zzyq = Flags.zzCE.get();

    /* JADX INFO: Access modifiers changed from: package-private */
    @zzlz
    /* loaded from: classes.dex */
    public class zza {
        final int zzyy;
        final int zzyz;

        zza(zzdh zzdhVar, int i, int i2) {
            this.zzyy = i;
            this.zzyz = i2;
        }
    }

    public zzdh(zzdf zzdfVar, zzly zzlyVar) {
        this.zzyi = zzdfVar;
        this.zzyj = zzlyVar;
        setName("ContentFetchTask");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0043 A[EXC_TOP_SPLITTER, LOOP:1: B:33:0x0043->B:38:0x0043, LOOP_START, SYNTHETIC] */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r3 = this;
        L0:
            boolean r0 = r3.zzeu()     // Catch: java.lang.Throwable -> L2c java.lang.InterruptedException -> L3a
            if (r0 == 0) goto L1d
            com.google.android.gms.internal.zzdg r0 = com.google.android.gms.ads.internal.zzw.zzda()     // Catch: java.lang.Throwable -> L2c java.lang.InterruptedException -> L3a
            android.app.Activity r0 = r0.getActivity()     // Catch: java.lang.Throwable -> L2c java.lang.InterruptedException -> L3a
            if (r0 != 0) goto L19
            java.lang.String r0 = "ContentFetchThread: no activity. Sleeping."
            com.google.android.gms.internal.zzpf.d(r0)     // Catch: java.lang.Throwable -> L2c java.lang.InterruptedException -> L3a
        L15:
            r3.zzew()     // Catch: java.lang.Throwable -> L2c java.lang.InterruptedException -> L3a
            goto L23
        L19:
            r3.zza(r0)     // Catch: java.lang.Throwable -> L2c java.lang.InterruptedException -> L3a
            goto L23
        L1d:
            java.lang.String r0 = "ContentFetchTask: sleeping"
            com.google.android.gms.internal.zzpf.d(r0)     // Catch: java.lang.Throwable -> L2c java.lang.InterruptedException -> L3a
            goto L15
        L23:
            int r0 = r3.zzyk     // Catch: java.lang.Throwable -> L2c java.lang.InterruptedException -> L3a
            int r0 = r0 * 1000
            long r0 = (long) r0     // Catch: java.lang.Throwable -> L2c java.lang.InterruptedException -> L3a
            java.lang.Thread.sleep(r0)     // Catch: java.lang.Throwable -> L2c java.lang.InterruptedException -> L3a
            goto L40
        L2c:
            r0 = move-exception
            java.lang.String r1 = "Error in ContentFetchTask"
            com.google.android.gms.internal.zzpf.e(r1, r0)
            com.google.android.gms.internal.zzly r1 = r3.zzyj
            java.lang.String r2 = "ContentFetchTask.run"
            r1.zza(r0, r2)
            goto L40
        L3a:
            r0 = move-exception
            java.lang.String r1 = "Error in ContentFetchTask"
            com.google.android.gms.internal.zzpf.e(r1, r0)
        L40:
            java.lang.Object r0 = r3.zzrU
            monitor-enter(r0)
        L43:
            boolean r1 = r3.zzyh     // Catch: java.lang.Throwable -> L56
            if (r1 == 0) goto L54
            java.lang.String r1 = "ContentFetchTask: waiting"
            com.google.android.gms.internal.zzpf.d(r1)     // Catch: java.lang.InterruptedException -> L52 java.lang.Throwable -> L56
            java.lang.Object r1 = r3.zzrU     // Catch: java.lang.InterruptedException -> L52 java.lang.Throwable -> L56
            r1.wait()     // Catch: java.lang.InterruptedException -> L52 java.lang.Throwable -> L56
            goto L43
        L52:
            r1 = move-exception
            goto L43
        L54:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L56
            goto L0
        L56:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L56
            goto L5a
        L59:
            throw r1
        L5a:
            goto L59
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.zzdh.run():void");
    }

    public void wakeup() {
        synchronized (this.zzrU) {
            this.zzyh = false;
            this.zzrU.notifyAll();
            zzpf.d("ContentFetchThread: wakeup");
        }
    }

    zza zza(View view, zzde zzdeVar) {
        if (view == null) {
            return new zza(this, 0, 0);
        }
        Context context = com.google.android.gms.ads.internal.zzw.zzda().getContext();
        if (context != null) {
            String str = (String) view.getTag(context.getResources().getIdentifier(Flags.zzCD.get(), "id", context.getPackageName()));
            if (!TextUtils.isEmpty(this.zzyq) && str != null && str.equals(this.zzyq)) {
                return new zza(this, 0, 0);
            }
        }
        boolean globalVisibleRect = view.getGlobalVisibleRect(new Rect());
        if ((view instanceof TextView) && !(view instanceof EditText)) {
            CharSequence text = ((TextView) view).getText();
            if (TextUtils.isEmpty(text)) {
                return new zza(this, 0, 0);
            }
            zzdeVar.zzb(text.toString(), globalVisibleRect, view.getX(), view.getY(), view.getWidth(), view.getHeight());
            return new zza(this, 1, 0);
        } else if ((view instanceof WebView) && !(view instanceof zzqr)) {
            zzdeVar.zzep();
            return zza((WebView) view, zzdeVar, globalVisibleRect) ? new zza(this, 0, 1) : new zza(this, 0, 0);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                zza zza2 = zza(viewGroup.getChildAt(i3), zzdeVar);
                i += zza2.zzyy;
                i2 += zza2.zzyz;
            }
            return new zza(this, i, i2);
        } else {
            return new zza(this, 0, 0);
        }
    }

    void zza(Activity activity) {
        if (activity == null) {
            return;
        }
        View view = null;
        try {
            if (activity.getWindow() != null && activity.getWindow().getDecorView() != null) {
                view = activity.getWindow().getDecorView().findViewById(16908290);
            }
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.zzw.zzdb().zza(th, "ContentFetchTask.extractContent");
            zzpf.d("Failed getting root view of activity. Content not extracted.");
        }
        if (view == null) {
            return;
        }
        zzh(view);
    }

    void zza(zzde zzdeVar, WebView webView, String str, boolean z) {
        zzdeVar.zzeo();
        try {
            if (!TextUtils.isEmpty(str)) {
                String optString = new JSONObject(str).optString("text");
                if (TextUtils.isEmpty(webView.getTitle())) {
                    zzdeVar.zza(optString, z, webView.getX(), webView.getY(), webView.getWidth(), webView.getHeight());
                } else {
                    String valueOf = String.valueOf(webView.getTitle());
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 1 + String.valueOf(optString).length());
                    sb.append(valueOf);
                    sb.append("\n");
                    sb.append(optString);
                    zzdeVar.zza(sb.toString(), z, webView.getX(), webView.getY(), webView.getWidth(), webView.getHeight());
                }
            }
            if (zzdeVar.zzek()) {
                this.zzyi.zzb(zzdeVar);
            }
        } catch (JSONException e) {
            zzpf.d("Json string may be malformed.");
        } catch (Throwable th) {
            zzpf.d("Failed to get webview content.", th);
            this.zzyj.zza(th, "ContentFetchTask.processWebViewContent");
        }
    }

    boolean zza(ActivityManager.RunningAppProcessInfo runningAppProcessInfo) {
        return runningAppProcessInfo.importance == 100;
    }

    boolean zza(final WebView webView, final zzde zzdeVar, final boolean z) {
        if (com.google.android.gms.common.util.zzt.zzAW()) {
            zzdeVar.zzep();
            webView.post(new Runnable() { // from class: com.google.android.gms.internal.zzdh.2
                ValueCallback<String> zzyt = new ValueCallback<String>() { // from class: com.google.android.gms.internal.zzdh.2.1
                    @Override // android.webkit.ValueCallback
                    /* renamed from: zzD */
                    public void onReceiveValue(String str) {
                        zzdh.this.zza(zzdeVar, webView, str, z);
                    }
                };

                @Override // java.lang.Runnable
                public void run() {
                    if (webView.getSettings().getJavaScriptEnabled()) {
                        try {
                            webView.evaluateJavascript("(function() { return  {text:document.body.innerText}})();", this.zzyt);
                        } catch (Throwable th) {
                            this.zzyt.onReceiveValue("");
                        }
                    }
                }
            });
            return true;
        }
        return false;
    }

    public void zzet() {
        synchronized (this.zzrU) {
            if (this.mStarted) {
                zzpf.d("Content hash thread already started, quiting...");
                return;
            }
            this.mStarted = true;
            start();
        }
    }

    boolean zzeu() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        try {
            Context context = com.google.android.gms.ads.internal.zzw.zzda().getContext();
            if (context == null) {
                return false;
            }
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
            if (activityManager == null || keyguardManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
                return false;
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (Process.myPid() == runningAppProcessInfo.pid) {
                    if (!zza(runningAppProcessInfo) || keyguardManager.inKeyguardRestrictedInputMode()) {
                        return false;
                    }
                    return zzi(context);
                }
            }
            return false;
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.zzw.zzdb().zza(th, "ContentFetchTask.isInForeground");
            return false;
        }
    }

    public zzde zzev() {
        return this.zzyi.zzes();
    }

    public void zzew() {
        synchronized (this.zzrU) {
            this.zzyh = true;
            StringBuilder sb = new StringBuilder(42);
            sb.append("ContentFetchThread: paused, mPause = ");
            sb.append(true);
            zzpf.d(sb.toString());
        }
    }

    public boolean zzex() {
        return this.zzyh;
    }

    boolean zzh(final View view) {
        if (view == null) {
            return false;
        }
        view.post(new Runnable() { // from class: com.google.android.gms.internal.zzdh.1
            @Override // java.lang.Runnable
            public void run() {
                zzdh.this.zzi(view);
            }
        });
        return true;
    }

    void zzi(View view) {
        try {
            zzde zzdeVar = new zzde(this.zzxI, this.zzyl, this.zzxK, this.zzym, this.zzyn, this.zzyo, this.zzyp);
            zza zza2 = zza(view, zzdeVar);
            zzdeVar.zzeq();
            if (zza2.zzyy == 0 && zza2.zzyz == 0) {
                return;
            }
            if (zza2.zzyz == 0 && zzdeVar.zzer() == 0) {
                return;
            }
            if (zza2.zzyz == 0 && this.zzyi.zza(zzdeVar)) {
                return;
            }
            this.zzyi.zzc(zzdeVar);
        } catch (Exception e) {
            zzpf.e("Exception in fetchContentOnUIThread", e);
            this.zzyj.zza(e, "ContentFetchTask.fetchContent");
        }
    }

    boolean zzi(Context context) {
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            return false;
        }
        return powerManager.isScreenOn();
    }
}
