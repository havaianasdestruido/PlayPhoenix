package com.google.android.gms.analytics;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Process;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import com.google.android.gms.analytics.data.AppInfo;
import com.google.android.gms.analytics.data.DeviceInfo;
import com.google.android.gms.analytics.internal.zzao;
import com.google.android.gms.common.internal.zzac;
import java.lang.Thread;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class zzh {
    private static volatile zzh zzabS;
    private final Context mContext;
    private final List<Object> zzabT;
    private final zzd zzabU;
    private final zza zzabV;
    private volatile AppInfo zzabW;
    private Thread.UncaughtExceptionHandler zzabX;

    /* loaded from: classes.dex */
    private class zza extends ThreadPoolExecutor {
        public zza() {
            super(1, 1, 1L, TimeUnit.MINUTES, new LinkedBlockingQueue());
            setThreadFactory(new zzb());
            allowCoreThreadTimeOut(true);
        }

        @Override // java.util.concurrent.AbstractExecutorService
        protected <T> RunnableFuture<T> newTaskFor(Runnable runnable, T t) {
            return new FutureTask<T>(runnable, t) { // from class: com.google.android.gms.analytics.zzh.zza.1
                @Override // java.util.concurrent.FutureTask
                protected void setException(Throwable th) {
                    Thread.UncaughtExceptionHandler uncaughtExceptionHandler = zzh.this.zzabX;
                    if (uncaughtExceptionHandler != null) {
                        uncaughtExceptionHandler.uncaughtException(Thread.currentThread(), th);
                    } else if (Log.isLoggable("GAv4", 6)) {
                        String valueOf = String.valueOf(th);
                        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 37);
                        sb.append("MeasurementExecutor: job failed with ");
                        sb.append(valueOf);
                        Log.e("GAv4", sb.toString());
                    }
                    super.setException(th);
                }
            };
        }
    }

    /* loaded from: classes.dex */
    private static class zzb implements ThreadFactory {
        private static final AtomicInteger zzacb = new AtomicInteger();

        private zzb() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            int incrementAndGet = zzacb.incrementAndGet();
            StringBuilder sb = new StringBuilder(23);
            sb.append("measurement-");
            sb.append(incrementAndGet);
            return new zzc(runnable, sb.toString());
        }
    }

    /* loaded from: classes.dex */
    private static class zzc extends Thread {
        zzc(Runnable runnable, String str) {
            super(runnable, str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            super.run();
        }
    }

    zzh(Context context) {
        Context applicationContext = context.getApplicationContext();
        zzac.zzC(applicationContext);
        this.mContext = applicationContext;
        this.zzabV = new zza();
        this.zzabT = new CopyOnWriteArrayList();
        this.zzabU = new zzd();
    }

    public static zzh zzaq(Context context) {
        zzac.zzC(context);
        if (zzabS == null) {
            synchronized (zzh.class) {
                if (zzabS == null) {
                    zzabS = new zzh(context);
                }
            }
        }
        return zzabS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zzb(zze zzeVar) {
        zzac.zzcV("deliver should be called from worker thread");
        zzac.zzb(zzeVar.zzmM(), "Measurement must be submitted");
        List<zzi> zzmJ = zzeVar.zzmJ();
        if (zzmJ.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet();
        for (zzi zziVar : zzmJ) {
            Uri zzmx = zziVar.zzmx();
            if (!hashSet.contains(zzmx)) {
                hashSet.add(zzmx);
                zziVar.zzb(zzeVar);
            }
        }
    }

    public static void zzmW() {
        if (!(Thread.currentThread() instanceof zzc)) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    public Context getContext() {
        return this.mContext;
    }

    public void zza(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.zzabX = uncaughtExceptionHandler;
    }

    public <V> Future<V> zzc(Callable<V> callable) {
        zzac.zzC(callable);
        if (Thread.currentThread() instanceof zzc) {
            FutureTask futureTask = new FutureTask(callable);
            futureTask.run();
            return futureTask;
        }
        return this.zzabV.submit(callable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void zze(zze zzeVar) {
        if (zzeVar.zzmQ()) {
            throw new IllegalStateException("Measurement prototype can't be submitted");
        }
        if (zzeVar.zzmM()) {
            throw new IllegalStateException("Measurement can only be submitted once");
        }
        final zze zzmH = zzeVar.zzmH();
        zzmH.zzmN();
        this.zzabV.execute(new Runnable() { // from class: com.google.android.gms.analytics.zzh.1
            @Override // java.lang.Runnable
            public void run() {
                zzmH.zzmO().zza(zzmH);
                Iterator it = zzh.this.zzabT.iterator();
                while (it.hasNext()) {
                    it.next();
                }
                zzh.this.zzb(zzmH);
            }
        });
    }

    public void zzg(Runnable runnable) {
        zzac.zzC(runnable);
        this.zzabV.submit(runnable);
    }

    public AppInfo zzmU() {
        if (this.zzabW == null) {
            synchronized (this) {
                if (this.zzabW == null) {
                    AppInfo appInfo = new AppInfo();
                    PackageManager packageManager = this.mContext.getPackageManager();
                    String packageName = this.mContext.getPackageName();
                    appInfo.setAppId(packageName);
                    appInfo.setAppInstallerId(packageManager.getInstallerPackageName(packageName));
                    String str = null;
                    try {
                        PackageInfo packageInfo = packageManager.getPackageInfo(this.mContext.getPackageName(), 0);
                        if (packageInfo != null) {
                            CharSequence applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                            if (!TextUtils.isEmpty(applicationLabel)) {
                                packageName = applicationLabel.toString();
                            }
                            str = packageInfo.versionName;
                        }
                    } catch (PackageManager.NameNotFoundException e) {
                        String valueOf = String.valueOf(packageName);
                        Log.e("GAv4", valueOf.length() != 0 ? "Error retrieving package info: appName set to ".concat(valueOf) : new String("Error retrieving package info: appName set to "));
                    }
                    appInfo.setAppName(packageName);
                    appInfo.setAppVersion(str);
                    this.zzabW = appInfo;
                }
            }
        }
        return this.zzabW;
    }

    public DeviceInfo zzmV() {
        DisplayMetrics displayMetrics = this.mContext.getResources().getDisplayMetrics();
        DeviceInfo deviceInfo = new DeviceInfo();
        deviceInfo.setLanguage(zzao.zza(Locale.getDefault()));
        deviceInfo.setScreenWidth(displayMetrics.widthPixels);
        deviceInfo.setScreenHeight(displayMetrics.heightPixels);
        return deviceInfo;
    }
}
