package com.google.android.libraries.performance.primes;

import android.app.Activity;
import android.app.Application;
import com.google.android.libraries.performance.primes.AppLifecycleListener;
import com.google.android.libraries.performance.primes.MetricRecorder;
import com.google.android.libraries.performance.primes.transmitter.MetricTransmitter;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.ListeningScheduledExecutorService;
import javax.inject.Provider;
import logs.proto.wireless.performance.mobile.SystemHealthProto;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class MagicEyeLogService extends AbstractMetricService implements AppLifecycleListener.OnAppToBackground, AppLifecycleListener.OnAppToForeground, PrimesStartupListener {
    private boolean monitoring;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static MagicEyeLogService createService(Provider<MetricTransmitter> transmitterProvider, Application application, Supplier<MetricStamper> metricStamperSupplier, Supplier<ListeningScheduledExecutorService> executorServiceSupplier) {
        return new MagicEyeLogService(transmitterProvider, application, metricStamperSupplier, executorServiceSupplier);
    }

    MagicEyeLogService(Provider<MetricTransmitter> transmitterProvider, Application application, Supplier<MetricStamper> metricStamperSupplier, Supplier<ListeningScheduledExecutorService> executorServiceSupplier) {
        super(transmitterProvider, application, metricStamperSupplier, executorServiceSupplier, MetricRecorder.RunIn.SAME_THREAD);
    }

    @Override // com.google.android.libraries.performance.primes.PrimesStartupListener
    public void onPrimesInitialize() {
        startMonitoring();
    }

    @Override // com.google.android.libraries.performance.primes.PrimesStartupListener
    public void onFirstActivityCreated() {
    }

    @Override // com.google.android.libraries.performance.primes.AppLifecycleListener.OnAppToBackground
    public void onAppToBackground(Activity activity) {
        sendInBackground(SystemHealthProto.MagicEyeMetric.AppStateEvent.APP_TO_BACKGROUND);
        PrimesLog.d("MagicEyeLogService", "Logging APP_TO_BACKGROUND", new Object[0]);
    }

    @Override // com.google.android.libraries.performance.primes.AppLifecycleListener.OnAppToForeground
    public void onAppToForeground(Activity activity) {
        sendInBackground(SystemHealthProto.MagicEyeMetric.AppStateEvent.APP_TO_FOREGROUND);
        PrimesLog.d("MagicEyeLogService", "Logging APP_TO_FOREGROUND", new Object[0]);
    }

    synchronized void startMonitoring() {
        if (!this.monitoring && !isShutdown()) {
            AppLifecycleMonitor.getInstance(getApplication()).register(this);
            this.monitoring = true;
        }
    }

    synchronized void stopMonitoring() {
        if (this.monitoring) {
            AppLifecycleMonitor.getInstance(getApplication()).unregister(this);
            this.monitoring = false;
        }
    }

    private void sendInBackground(final SystemHealthProto.MagicEyeMetric.AppStateEvent appStateEvent) {
        getListeningScheduledExecutorService().submit(new Runnable() { // from class: com.google.android.libraries.performance.primes.MagicEyeLogService$$Lambda$0
            private final MagicEyeLogService arg$1;
            private final SystemHealthProto.MagicEyeMetric.AppStateEvent arg$2;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = MagicEyeLogService.this;
                this.arg$2 = appStateEvent;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.arg$1.lambda$sendInBackground$0$MagicEyeLogService(this.arg$2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$sendInBackground$0$MagicEyeLogService(SystemHealthProto.MagicEyeMetric.AppStateEvent appStateEvent) {
        recordSystemHealthMetric(SystemHealthProto.SystemHealthMetric.newBuilder().setMagicEyeMetric(SystemHealthProto.MagicEyeMetric.newBuilder().setAppStateEvent(appStateEvent)).build());
    }

    @Override // com.google.android.libraries.performance.primes.AbstractMetricService
    void shutdownService() {
        stopMonitoring();
    }
}
