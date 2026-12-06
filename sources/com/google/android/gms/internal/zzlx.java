package com.google.android.gms.internal;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.config.Flags;
import com.google.android.gms.internal.zzly;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.WeakHashMap;

@zzlz
/* loaded from: classes.dex */
public class zzlx implements zzly {
    private final String mPackageName;
    private final Object zzQS = new Object();
    private final WeakHashMap<Thread, Boolean> zzQT = new WeakHashMap<>();
    private final zzqc zzuv;
    private static final Object zzuq = new Object();
    private static zzly zzQR = null;

    zzlx(String str, zzqc zzqcVar) {
        this.mPackageName = str;
        this.zzuv = zzqcVar;
        zzjr();
        zzjq();
    }

    public static zzly zzb(Context context, zzqc zzqcVar) {
        synchronized (zzuq) {
            if (zzQR == null) {
                zzQR = Flags.zzBE.get().booleanValue() ? new zzlx(context.getApplicationContext().getPackageName(), zzqcVar) : new zzly.zza();
            }
        }
        return zzQR;
    }

    private Throwable zzd(Throwable th) {
        if (Flags.zzBF.get().booleanValue()) {
            return th;
        }
        LinkedList linkedList = new LinkedList();
        while (th != null) {
            linkedList.push(th);
            th = th.getCause();
        }
        Throwable th2 = null;
        while (!linkedList.isEmpty()) {
            Throwable th3 = (Throwable) linkedList.pop();
            StackTraceElement[] stackTrace = th3.getStackTrace();
            ArrayList arrayList = new ArrayList();
            arrayList.add(new StackTraceElement(th3.getClass().getName(), "<filtered>", "<filtered>", 1));
            boolean z = false;
            for (StackTraceElement stackTraceElement : stackTrace) {
                if (zzaH(stackTraceElement.getClassName())) {
                    arrayList.add(stackTraceElement);
                    z = true;
                } else {
                    if (!zzaI(stackTraceElement.getClassName())) {
                        stackTraceElement = new StackTraceElement("<filtered>", "<filtered>", "<filtered>", 1);
                    }
                    arrayList.add(stackTraceElement);
                }
            }
            if (z) {
                th2 = th2 == null ? new Throwable(th3.getMessage()) : new Throwable(th3.getMessage(), th2);
                th2.setStackTrace((StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]));
            }
        }
        return th2;
    }

    private void zzjq() {
        final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.google.android.gms.internal.zzlx.1
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                try {
                    zzlx.this.zza(thread, th);
                } catch (Throwable th2) {
                    try {
                        zzpf.e("AdMob exception reporter failed reporting the exception.");
                        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = defaultUncaughtExceptionHandler;
                        if (uncaughtExceptionHandler == null) {
                        }
                    } finally {
                        Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = defaultUncaughtExceptionHandler;
                        if (uncaughtExceptionHandler2 != null) {
                            uncaughtExceptionHandler2.uncaughtException(thread, th);
                        }
                    }
                }
            }
        });
    }

    private void zzjr() {
        zza(Looper.getMainLooper().getThread());
    }

    String zza(Class cls, Throwable th, String str) {
        StringWriter stringWriter = new StringWriter();
        ThrowableExtension.printStackTrace(th, new PrintWriter(stringWriter));
        return new Uri.Builder().scheme("https").path("//pagead2.googlesyndication.com/pagead/gen_204").appendQueryParameter("id", "gmob-apps-report-exception").appendQueryParameter("os", Build.VERSION.RELEASE).appendQueryParameter("api", String.valueOf(Build.VERSION.SDK_INT)).appendQueryParameter("device", com.google.android.gms.ads.internal.zzw.zzcX().zzkS()).appendQueryParameter("js", this.zzuv.zzaZ).appendQueryParameter("appid", this.mPackageName).appendQueryParameter("exceptiontype", cls.getName()).appendQueryParameter("stacktrace", stringWriter.toString()).appendQueryParameter("eids", TextUtils.join(",", Flags.zzfB())).appendQueryParameter("exceptionkey", str).appendQueryParameter("cl", "149960398").appendQueryParameter("rc", "dev").appendQueryParameter("session_id", com.google.android.gms.ads.internal.zzw.zzdb().getSessionId()).toString();
    }

    public void zza(Thread thread) {
        if (thread == null) {
            return;
        }
        synchronized (this.zzQS) {
            this.zzQT.put(thread, true);
        }
        final Thread.UncaughtExceptionHandler uncaughtExceptionHandler = thread.getUncaughtExceptionHandler();
        thread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.google.android.gms.internal.zzlx.2
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread2, Throwable th) {
                try {
                    zzlx.this.zza(thread2, th);
                } catch (Throwable th2) {
                    try {
                        zzpf.e("AdMob exception reporter failed reporting the exception.");
                        Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = uncaughtExceptionHandler;
                        if (uncaughtExceptionHandler2 == null) {
                        }
                    } finally {
                        Thread.UncaughtExceptionHandler uncaughtExceptionHandler3 = uncaughtExceptionHandler;
                        if (uncaughtExceptionHandler3 != null) {
                            uncaughtExceptionHandler3.uncaughtException(thread2, th);
                        }
                    }
                }
            }
        });
    }

    protected void zza(Thread thread, Throwable th) {
        if (zzb(th)) {
            zzc(th);
        }
    }

    @Override // com.google.android.gms.internal.zzly
    public void zza(Throwable th, String str) {
        Throwable zzd = zzd(th);
        if (zzd == null) {
            return;
        }
        Class<?> cls = th.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.add(zza(cls, zzd, str));
        com.google.android.gms.ads.internal.zzw.zzcX().zza(arrayList, com.google.android.gms.ads.internal.zzw.zzdb().zzks());
    }

    protected boolean zzaH(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.startsWith(Flags.zzBG.get())) {
            return true;
        }
        try {
            return Class.forName(str).isAnnotationPresent(zzlz.class);
        } catch (Exception e) {
            String valueOf = String.valueOf(str);
            zzpf.d(valueOf.length() != 0 ? "Fail to check class type for class ".concat(valueOf) : new String("Fail to check class type for class "), e);
            return false;
        }
    }

    protected boolean zzaI(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("android.") || str.startsWith("java.");
    }

    protected boolean zzb(Throwable th) {
        StackTraceElement[] stackTrace;
        if (th == null) {
            return false;
        }
        boolean z = false;
        boolean z2 = false;
        while (th != null) {
            boolean z3 = z2;
            boolean z4 = z;
            for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                if (zzaH(stackTraceElement.getClassName())) {
                    z4 = true;
                }
                if (getClass().getName().equals(stackTraceElement.getClassName())) {
                    z3 = true;
                }
            }
            th = th.getCause();
            z = z4;
            z2 = z3;
        }
        return z && !z2;
    }

    public void zzc(Throwable th) {
        zza(th, "");
    }
}
