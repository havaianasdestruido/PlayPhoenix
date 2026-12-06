package com.google.android.libraries.performance.primes;

import android.app.Activity;
import com.google.common.util.concurrent.ListeningScheduledExecutorService;

/* loaded from: classes.dex */
public final class PrimesThreadsConfigurations {
    private final ActivityResumedCallback activityResumedCallback;
    private final boolean enableEarlyTimers;
    private final InitAfterResumedFlag initAfterResumed;
    private final ListeningScheduledExecutorService primesExecutorService;
    private final int primesInitializationPriority;
    private final int primesMetricExecutorPoolSize;
    private final int primesMetricExecutorPriority;

    /* loaded from: classes.dex */
    public interface ActivityResumedCallback {
        void onActivityResumed(Activity activity, Runnable initTask);
    }

    /* loaded from: classes.dex */
    public interface InitAfterResumedFlag {
        boolean isEnabled();
    }

    private PrimesThreadsConfigurations(ListeningScheduledExecutorService primesExecutorService, int primesInitializationPriority, int primesMetricExecutorPriority, int primesMetricExecutorPoolSize, InitAfterResumedFlag initAfterResumed, ActivityResumedCallback activityResumedCallback, boolean enableEarlyTimers) {
        this.primesExecutorService = primesExecutorService;
        this.primesInitializationPriority = primesInitializationPriority;
        this.primesMetricExecutorPriority = primesMetricExecutorPriority;
        this.primesMetricExecutorPoolSize = primesMetricExecutorPoolSize;
        this.initAfterResumed = initAfterResumed;
        this.activityResumedCallback = activityResumedCallback;
        this.enableEarlyTimers = enableEarlyTimers;
    }

    public ListeningScheduledExecutorService getPrimesExecutorService() {
        return this.primesExecutorService;
    }

    public int getPrimesInitializationPriority() {
        return this.primesInitializationPriority;
    }

    public int getPrimesMetricExecutorPriority() {
        return this.primesMetricExecutorPriority;
    }

    public int getPrimesMetricExecutorPoolSize() {
        return this.primesMetricExecutorPoolSize;
    }

    public InitAfterResumedFlag getInitAfterResumed() {
        return this.initAfterResumed;
    }

    public ActivityResumedCallback getActivityResumedCallback() {
        return this.activityResumedCallback;
    }

    public boolean enableEarlyTimers() {
        return this.enableEarlyTimers;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    /* loaded from: classes.dex */
    public static final class Builder {
        private ActivityResumedCallback activityResumedCallback;
        private boolean enableEarlyTimers;
        private InitAfterResumedFlag initAfterResumed;
        private ListeningScheduledExecutorService primesExecutorService;
        private int primesInitializationPriority;
        private int primesMetricExecutorPoolSize;
        private int primesMetricExecutorPriority;

        private Builder() {
            this.primesInitializationPriority = 0;
            this.primesMetricExecutorPriority = 0;
            this.primesMetricExecutorPoolSize = 2;
        }

        public PrimesThreadsConfigurations build() {
            return new PrimesThreadsConfigurations(this.primesExecutorService, this.primesInitializationPriority, this.primesMetricExecutorPriority, this.primesMetricExecutorPoolSize, this.initAfterResumed, this.activityResumedCallback, this.enableEarlyTimers);
        }
    }
}
