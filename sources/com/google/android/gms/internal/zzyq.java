package com.google.android.gms.internal;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class zzyq implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {
    private static final zzyq zzaLz = new zzyq();
    private final AtomicBoolean zzaLA = new AtomicBoolean();
    private final AtomicBoolean zzaLB = new AtomicBoolean();
    private final ArrayList<zza> mListeners = new ArrayList<>();
    private boolean zzady = false;

    /* loaded from: classes.dex */
    public interface zza {
        void zzas(boolean z);
    }

    private zzyq() {
    }

    public static void zza(Application application) {
        synchronized (zzaLz) {
            if (!zzaLz.zzady) {
                application.registerActivityLifecycleCallbacks(zzaLz);
                application.registerComponentCallbacks(zzaLz);
                zzaLz.zzady = true;
            }
        }
    }

    private void zzas(boolean z) {
        synchronized (zzaLz) {
            Iterator<zza> it = this.mListeners.iterator();
            while (it.hasNext()) {
                it.next().zzas(z);
            }
        }
    }

    public static zzyq zzxn() {
        return zzaLz;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        boolean compareAndSet = this.zzaLA.compareAndSet(true, false);
        this.zzaLB.set(true);
        if (compareAndSet) {
            zzas(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        boolean compareAndSet = this.zzaLA.compareAndSet(true, false);
        this.zzaLB.set(true);
        if (compareAndSet) {
            zzas(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        if (i == 20 && this.zzaLA.compareAndSet(false, true)) {
            this.zzaLB.set(true);
            zzas(true);
        }
    }

    public void zza(zza zzaVar) {
        synchronized (zzaLz) {
            this.mListeners.add(zzaVar);
        }
    }

    public boolean zzar(boolean z) {
        if (!this.zzaLB.get()) {
            if (!com.google.android.gms.common.util.zzt.zzAT()) {
                return z;
            }
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (!this.zzaLB.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                this.zzaLA.set(true);
            }
        }
        return zzxo();
    }

    public boolean zzxo() {
        return this.zzaLA.get();
    }
}
