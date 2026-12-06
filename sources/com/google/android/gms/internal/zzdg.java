package com.google.android.gms.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import com.google.android.gms.ads.internal.config.Flags;
import java.util.ArrayList;
import java.util.List;

@zzlz
/* loaded from: classes.dex */
public class zzdg {
    private final Object zzxZ = new Object();
    private zza zzya = null;
    private boolean zzyb = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class zza implements Application.ActivityLifecycleCallbacks {
        private Activity mActivity;
        private Context mContext;
        private Runnable zzye;
        private long zzyf;
        private final Object zzrU = new Object();
        private boolean zzyc = true;
        private boolean zzyd = false;
        private List<zzb> mListeners = new ArrayList();
        private boolean zzus = false;

        zza() {
        }

        private void setActivity(Activity activity) {
            synchronized (this.zzrU) {
                if (!activity.getClass().getName().startsWith("com.google.android.gms.ads")) {
                    this.mActivity = activity;
                }
            }
        }

        public Activity getActivity() {
            return this.mActivity;
        }

        public Context getContext() {
            return this.mContext;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            synchronized (this.zzrU) {
                if (this.mActivity == null) {
                    return;
                }
                if (this.mActivity.equals(activity)) {
                    this.mActivity = null;
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            setActivity(activity);
            this.zzyd = true;
            if (this.zzye != null) {
                zzpj.zzXk.removeCallbacks(this.zzye);
            }
            Handler handler = zzpj.zzXk;
            Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.zzdg.zza.1
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (zza.this.zzrU) {
                        if (zza.this.zzyc && zza.this.zzyd) {
                            zza.this.zzyc = false;
                            zzpf.d("App went background");
                            for (zzb zzbVar : zza.this.mListeners) {
                                try {
                                    zzbVar.zzk(false);
                                } catch (Exception e) {
                                    zzpf.e("OnForegroundStateChangedListener threw exception.", e);
                                }
                            }
                        } else {
                            zzpf.d("App is still foreground");
                        }
                    }
                }
            };
            this.zzye = runnable;
            handler.postDelayed(runnable, this.zzyf);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            setActivity(activity);
            this.zzyd = false;
            boolean z = !this.zzyc;
            this.zzyc = true;
            if (this.zzye != null) {
                zzpj.zzXk.removeCallbacks(this.zzye);
            }
            synchronized (this.zzrU) {
                if (z) {
                    for (zzb zzbVar : this.mListeners) {
                        try {
                            zzbVar.zzk(true);
                        } catch (Exception e) {
                            zzpf.e("OnForegroundStateChangedListener threw exception.", e);
                        }
                    }
                } else {
                    zzpf.d("App is still foreground.");
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            setActivity(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        public void zza(Application application, Context context) {
            if (this.zzus) {
                return;
            }
            application.registerActivityLifecycleCallbacks(this);
            if (context instanceof Activity) {
                setActivity((Activity) context);
            }
            this.mContext = context;
            this.zzyf = Flags.zzDd.get().longValue();
            this.zzus = true;
        }

        public void zza(zzb zzbVar) {
            this.mListeners.add(zzbVar);
        }
    }

    /* loaded from: classes.dex */
    public interface zzb {
        void zzk(boolean z);
    }

    public Activity getActivity() {
        synchronized (this.zzxZ) {
            com.google.android.gms.common.util.zzt.zzAR();
            if (this.zzya != null) {
                return this.zzya.getActivity();
            }
            return null;
        }
    }

    public Context getContext() {
        synchronized (this.zzxZ) {
            com.google.android.gms.common.util.zzt.zzAR();
            if (this.zzya != null) {
                return this.zzya.getContext();
            }
            return null;
        }
    }

    public void initialize(Context context) {
        synchronized (this.zzxZ) {
            if (!this.zzyb) {
                com.google.android.gms.common.util.zzt.zzAR();
                if (!Flags.zzDc.get().booleanValue()) {
                    return;
                }
                Context applicationContext = context.getApplicationContext();
                if (applicationContext == null) {
                    applicationContext = context;
                }
                Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
                if (application == null) {
                    zzpf.w("Can not cast Context to Application");
                    return;
                }
                if (this.zzya == null) {
                    this.zzya = new zza();
                }
                this.zzya.zza(application, context);
                this.zzyb = true;
            }
        }
    }

    public void zza(zzb zzbVar) {
        synchronized (this.zzxZ) {
            com.google.android.gms.common.util.zzt.zzAR();
            if (Flags.zzDc.get().booleanValue()) {
                if (this.zzya == null) {
                    this.zzya = new zza();
                }
                this.zzya.zza(zzbVar);
            }
        }
    }
}
