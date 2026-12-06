package com.google.android.libraries.performance.primes;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import com.google.android.libraries.performance.primes.AppLifecycleListener;
import com.google.android.libraries.performance.primes.metriccapture.ProcessStats;
import com.google.android.libraries.stitch.util.Preconditions;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class AppLifecycleTracker {
    private final Callbacks callbacks = new Callbacks();

    public void attachToApp(Application application) {
        application.registerActivityLifecycleCallbacks(this.callbacks);
        application.registerComponentCallbacks(this.callbacks);
    }

    public void detachFromApp(Application application) {
        application.unregisterActivityLifecycleCallbacks(this.callbacks);
        application.unregisterComponentCallbacks(this.callbacks);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getActivityResumedCount() {
        return this.callbacks.resumedCount.get();
    }

    public void register(AppLifecycleListener listener) {
        Preconditions.checkNotNull(listener);
        this.callbacks.lifecycleListeners.add(listener);
    }

    public void unregister(AppLifecycleListener listener) {
        Preconditions.checkNotNull(listener);
        this.callbacks.lifecycleListeners.remove(listener);
    }

    /* loaded from: classes.dex */
    private static final class Callbacks implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {
        private final AtomicInteger createdCount;
        private final AtomicInteger destroyedCount;
        private Boolean lastForegroundState;
        private final List<AppLifecycleListener> lifecycleListeners;
        private volatile String nameOfForegroundActivity;
        private final AtomicInteger pausedCount;
        private final AtomicInteger resumedCount;
        private final AtomicInteger startedCount;
        private volatile Activity stoppedActivity;
        private final AtomicInteger stoppedCount;

        private Callbacks() {
            this.lifecycleListeners = new CopyOnWriteArrayList();
            this.createdCount = new AtomicInteger();
            this.startedCount = new AtomicInteger();
            this.resumedCount = new AtomicInteger();
            this.pausedCount = new AtomicInteger();
            this.stoppedCount = new AtomicInteger();
            this.destroyedCount = new AtomicInteger();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
            this.createdCount.incrementAndGet();
            this.stoppedActivity = null;
            for (AppLifecycleListener appLifecycleListener : this.lifecycleListeners) {
                if (appLifecycleListener instanceof AppLifecycleListener.OnActivityCreated) {
                    ((AppLifecycleListener.OnActivityCreated) appLifecycleListener).onActivityCreated(activity, savedInstanceState);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            this.startedCount.incrementAndGet();
            this.stoppedActivity = null;
            checkVisibilityAndNotifyListeners(activity);
            for (AppLifecycleListener appLifecycleListener : this.lifecycleListeners) {
                if (appLifecycleListener instanceof AppLifecycleListener.OnActivityStarted) {
                    ((AppLifecycleListener.OnActivityStarted) appLifecycleListener).onActivityStarted(activity);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            this.resumedCount.incrementAndGet();
            this.stoppedActivity = null;
            this.nameOfForegroundActivity = activity.getClass().getSimpleName();
            for (AppLifecycleListener appLifecycleListener : this.lifecycleListeners) {
                if (appLifecycleListener instanceof AppLifecycleListener.OnActivityResumed) {
                    ((AppLifecycleListener.OnActivityResumed) appLifecycleListener).onActivityResumed(activity);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            this.pausedCount.incrementAndGet();
            this.nameOfForegroundActivity = null;
            for (AppLifecycleListener appLifecycleListener : this.lifecycleListeners) {
                if (appLifecycleListener instanceof AppLifecycleListener.OnActivityPaused) {
                    ((AppLifecycleListener.OnActivityPaused) appLifecycleListener).onActivityPaused(activity);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            this.stoppedCount.incrementAndGet();
            this.stoppedActivity = activity;
            for (AppLifecycleListener appLifecycleListener : this.lifecycleListeners) {
                if (appLifecycleListener instanceof AppLifecycleListener.OnActivityStopped) {
                    ((AppLifecycleListener.OnActivityStopped) appLifecycleListener).onActivityStopped(activity);
                }
            }
            checkVisibilityAndNotifyListeners(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            for (AppLifecycleListener appLifecycleListener : this.lifecycleListeners) {
                if (appLifecycleListener instanceof AppLifecycleListener.OnActivitySaveInstanceState) {
                    ((AppLifecycleListener.OnActivitySaveInstanceState) appLifecycleListener).onActivitySaveInstanceState(activity, outState);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            this.destroyedCount.incrementAndGet();
            this.stoppedActivity = null;
            for (AppLifecycleListener appLifecycleListener : this.lifecycleListeners) {
                if (appLifecycleListener instanceof AppLifecycleListener.OnActivityDestroyed) {
                    ((AppLifecycleListener.OnActivityDestroyed) appLifecycleListener).onActivityDestroyed(activity);
                }
            }
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int level) {
            for (AppLifecycleListener appLifecycleListener : this.lifecycleListeners) {
                if (appLifecycleListener instanceof AppLifecycleListener.OnTrimMemory) {
                    ((AppLifecycleListener.OnTrimMemory) appLifecycleListener).onTrimMemory(level);
                }
            }
            if (level >= 20 && this.stoppedActivity != null) {
                ensureToBackground(this.stoppedActivity);
            }
            this.stoppedActivity = null;
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration newConfig) {
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }

        private void checkVisibilityAndNotifyListeners(Activity activity) {
            setForegroundState(Boolean.valueOf(ProcessStats.isAppInForeground(activity.getApplicationContext())), activity);
        }

        private void ensureToBackground(Activity activity) {
            setForegroundState(false, activity);
        }

        private void setForegroundState(Boolean inForeground, Activity activity) {
            if (inForeground.equals(this.lastForegroundState)) {
                PrimesLog.i("AppLifecycleTracker", "App foreground state unchanged: inForeground ? %b", inForeground);
                return;
            }
            this.lastForegroundState = inForeground;
            if (inForeground.booleanValue()) {
                PrimesLog.i("AppLifecycleTracker", "App transition to foreground", new Object[0]);
                for (AppLifecycleListener appLifecycleListener : this.lifecycleListeners) {
                    if (appLifecycleListener instanceof AppLifecycleListener.OnAppToForeground) {
                        ((AppLifecycleListener.OnAppToForeground) appLifecycleListener).onAppToForeground(activity);
                    }
                }
                return;
            }
            PrimesLog.i("AppLifecycleTracker", "App transition to background", new Object[0]);
            for (AppLifecycleListener appLifecycleListener2 : this.lifecycleListeners) {
                if (appLifecycleListener2 instanceof AppLifecycleListener.OnAppToBackground) {
                    ((AppLifecycleListener.OnAppToBackground) appLifecycleListener2).onAppToBackground(activity);
                }
            }
        }
    }
}
