package com.google.android.libraries.performance.primes;

import com.google.android.libraries.performance.primes.PrimesStartupMeasureListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class PrimesStartupMeasure {
    private static final List<PrimesStartupMeasureListener.OnActivityInit> ON_ACTIVITY_INIT_EMPTY_LIST = Collections.emptyList();
    private static final List<PrimesStartupMeasureListener.OnDraw> ON_DRAW_EMPTY_LIST = Collections.emptyList();
    private static volatile PrimesStartupMeasure instance = new PrimesStartupMeasure();
    private volatile long appClassLoadedAt;
    private volatile long appOnCreateAt;
    private volatile long firstAppInteractiveAt;
    private volatile long firstDrawnAt;
    private volatile long firstOnActivityInitAt;
    private volatile long firstOnActivityResumedAt;
    private volatile long firstOnActivityStartedAt;
    private volatile boolean startedByUser;
    private volatile NoPiiString startupType;
    private final List<StartupActivityInfo> startupActivityInfos = new ArrayList();
    private volatile List<PrimesStartupMeasureListener.OnActivityInit> onActivityInitListeners = ON_ACTIVITY_INIT_EMPTY_LIST;
    private volatile List<PrimesStartupMeasureListener.OnDraw> onDrawListeners = ON_DRAW_EMPTY_LIST;
    private final Object onActivityInitListenerLock = new Object();
    private final Object onDrawListenerLock = new Object();

    /* loaded from: classes.dex */
    static final class StartupActivityInfo {
        volatile String activityName;
        volatile long onActivityCreatedAt;

        StartupActivityInfo() {
        }
    }

    PrimesStartupMeasure() {
    }

    public static PrimesStartupMeasure get() {
        return instance;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void registerOrRunOnActivityInitListener(PrimesStartupMeasureListener.OnActivityInit listener) {
        synchronized (this.onActivityInitListenerLock) {
            if (this.firstOnActivityInitAt > 0) {
                runOnActivityInit(listener);
            } else {
                if (this.onActivityInitListeners == ON_ACTIVITY_INIT_EMPTY_LIST) {
                    this.onActivityInitListeners = new ArrayList();
                }
                this.onActivityInitListeners.add(listener);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void registerOrRunOnDrawListener(PrimesStartupMeasureListener.OnDraw listener) {
        synchronized (this.onDrawListenerLock) {
            if (this.firstDrawnAt > 0) {
                runOnDraw(listener);
            } else {
                if (this.onDrawListeners == ON_DRAW_EMPTY_LIST) {
                    this.onDrawListeners = new ArrayList();
                }
                this.onDrawListeners.add(listener);
            }
        }
    }

    private static void runOnActivityInit(PrimesStartupMeasureListener.OnActivityInit listener) {
        try {
            listener.onActivityInit();
        } catch (RuntimeException e) {
            PrimesLog.d("PrimesStartupMeasure", "Error running onActivityInit listener", e, new Object[0]);
        }
    }

    private static void runOnDraw(PrimesStartupMeasureListener.OnDraw listener) {
        try {
            listener.onDraw();
        } catch (RuntimeException e) {
            PrimesLog.d("PrimesStartupMeasure", "Error running onDraw listener", e, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isColdStartup() {
        return this.startedByUser;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getAppClassLoadedAt() {
        return this.appClassLoadedAt;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getAppOnCreateAt() {
        return this.appOnCreateAt;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getFirstOnActivityInitAt() {
        return this.firstOnActivityInitAt;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public StartupActivityInfo[] getStartupActivityInfos() {
        StartupActivityInfo[] startupActivityInfoArr;
        synchronized (this.startupActivityInfos) {
            startupActivityInfoArr = (StartupActivityInfo[]) this.startupActivityInfos.toArray(new StartupActivityInfo[this.startupActivityInfos.size()]);
        }
        return startupActivityInfoArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getFirstOnActivityStartedAt() {
        return this.firstOnActivityStartedAt;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getFirstOnActivityResumedAt() {
        return this.firstOnActivityResumedAt;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getFirstDrawnAt() {
        return this.firstDrawnAt;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getFirstAppInteractiveAt() {
        return this.firstAppInteractiveAt;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public NoPiiString getStartupType() {
        return this.startupType;
    }
}
