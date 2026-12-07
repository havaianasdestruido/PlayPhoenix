package com.google.android.gms.internal;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
class zzdc implements Application.ActivityLifecycleCallbacks {
    private final WeakReference<Application.ActivityLifecycleCallbacks> zzxF;
    private boolean zzxG = false;
    private final Application zzxl;

    /* loaded from: classes.dex */
    public abstract static class zza {
        public zza(zzdc zzdcVar) {
        }

        public abstract void zza(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks);
    }

    public zzdc(Application application, Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        this.zzxF = new WeakReference<>(activityLifecycleCallbacks);
        this.zzxl = application;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(final Activity activity, final Bundle bundle) {
        zza(new zza(this) { // from class: com.google.android.gms.internal.zzdc.1
            @Override // com.google.android.gms.internal.zzdc.zza
            public void zza(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
                activityLifecycleCallbacks.onActivityCreated(activity, bundle);
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(final Activity activity) {
        zza(new zza(this) { // from class: com.google.android.gms.internal.zzdc.7
            @Override // com.google.android.gms.internal.zzdc.zza
            public void zza(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
                activityLifecycleCallbacks.onActivityDestroyed(activity);
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(final Activity activity) {
        zza(new zza(this) { // from class: com.google.android.gms.internal.zzdc.4
            @Override // com.google.android.gms.internal.zzdc.zza
            public void zza(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
                activityLifecycleCallbacks.onActivityPaused(activity);
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(final Activity activity) {
        zza(new zza(this) { // from class: com.google.android.gms.internal.zzdc.3
            @Override // com.google.android.gms.internal.zzdc.zza
            public void zza(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
                activityLifecycleCallbacks.onActivityResumed(activity);
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(final Activity activity, final Bundle bundle) {
        zza(new zza(this) { // from class: com.google.android.gms.internal.zzdc.6
            @Override // com.google.android.gms.internal.zzdc.zza
            public void zza(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
                activityLifecycleCallbacks.onActivitySaveInstanceState(activity, bundle);
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(final Activity activity) {
        zza(new zza(this) { // from class: com.google.android.gms.internal.zzdc.2
            @Override // com.google.android.gms.internal.zzdc.zza
            public void zza(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
                activityLifecycleCallbacks.onActivityStarted(activity);
            }
        });
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(final Activity activity) {
        zza(new zza(this) { // from class: com.google.android.gms.internal.zzdc.5
            @Override // com.google.android.gms.internal.zzdc.zza
            public void zza(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
                activityLifecycleCallbacks.onActivityStopped(activity);
            }
        });
    }

    protected void zza(zza zzaVar) {
        try {
            Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = this.zzxF.get();
            if (activityLifecycleCallbacks != null) {
                zzaVar.zza(activityLifecycleCallbacks);
            } else if (!this.zzxG) {
                this.zzxl.unregisterActivityLifecycleCallbacks(this);
                this.zzxG = true;
            }
        } catch (Exception e) {
            zzpf.e("Error while dispatching lifecycle callback.", e);
        }
    }
}
