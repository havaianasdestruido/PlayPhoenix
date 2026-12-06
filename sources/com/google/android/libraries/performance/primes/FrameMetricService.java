package com.google.android.libraries.performance.primes;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.FrameMetrics;
import android.view.Window;
import com.google.android.libraries.performance.primes.AppLifecycleListener;
import com.google.android.libraries.performance.primes.MetricRecorder;
import com.google.android.libraries.performance.primes.jank.FrameTimeMeasurement;
import com.google.android.libraries.performance.primes.jank.FrameTimeMeasurementFactory;
import com.google.android.libraries.performance.primes.metriccapture.DisplayStats;
import com.google.android.libraries.performance.primes.transmitter.MetricTransmitter;
import com.google.android.libraries.stitch.util.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.ListeningScheduledExecutorService;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Provider;
import logs.proto.wireless.performance.mobile.ExtensionMetric;
import logs.proto.wireless.performance.mobile.SystemHealthProto;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class FrameMetricService extends AbstractMetricService implements AppLifecycleListener.OnAppToBackground, PrimesStartupListener {
    private final ActivityTracker activityTracker;
    private final AppLifecycleMonitor appLifecycleMonitor;
    private final FrameTimeMeasurementFactory frameTimeMeasurementFactory;
    private final int maxAcceptedFrameTimeMs;
    private final Map<String, FrameTimeMeasurement> measurements;
    private final JankMetricExtensionProvider metricExtensionProvider;
    private final boolean monitorActivities;

    /* loaded from: classes.dex */
    interface FrameMetricCallback {
        void activityPaused(String activity);

        void activityResumed(String activity);

        void frameRendered(int renderTimeMs);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static FrameMetricService createService(Provider<MetricTransmitter> transmitterProvider, Application application, Supplier<MetricStamper> metricStamperSupplier, Supplier<ListeningScheduledExecutorService> executorServiceSupplier, FrameTimeMeasurementFactory frameTimeMeasurementFactory, PrimesJankConfigurations configuration) {
        Preconditions.checkState(Build.VERSION.SDK_INT >= 24);
        return new FrameMetricService(transmitterProvider, application, metricStamperSupplier, executorServiceSupplier, configuration.isMonitorActivities(), configuration.getSampleRatePerSecond(), frameTimeMeasurementFactory, configuration.getMetricExtensionProvider());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class ActivityTracker implements Window.OnFrameMetricsAvailableListener, AppLifecycleListener.OnActivityPaused, AppLifecycleListener.OnActivityResumed {
        private final FrameMetricCallback callback;
        private Activity currentActivity;
        private Handler handler;
        private HandlerThread handlerThread;
        private boolean measuring;
        private final boolean monitorActivities;

        ActivityTracker(FrameMetricCallback callback, boolean monitorActivities) {
            this.callback = callback;
            this.monitorActivities = monitorActivities;
            if (monitorActivities) {
                this.measuring = true;
            }
        }

        private Handler getHandler() {
            if (this.handler == null) {
                HandlerThread handlerThread = new HandlerThread("Primes-Jank");
                this.handlerThread = handlerThread;
                handlerThread.start();
                this.handler = new Handler(this.handlerThread.getLooper());
            }
            return this.handler;
        }

        private void attachToCurrentActivity() {
            Activity activity = this.currentActivity;
            if (activity != null) {
                activity.getWindow().addOnFrameMetricsAvailableListener(this, getHandler());
            }
        }

        private void detachFromCurrentActivity() {
            Activity activity = this.currentActivity;
            if (activity != null) {
                try {
                    activity.getWindow().removeOnFrameMetricsAvailableListener(this);
                } catch (RuntimeException e) {
                    PrimesLog.d("FrameMetricService", "remove frame metrics listener failed", e, new Object[0]);
                }
            }
        }

        @Override // com.google.android.libraries.performance.primes.AppLifecycleListener.OnActivityResumed
        public void onActivityResumed(Activity activity) {
            if (this.monitorActivities) {
                this.callback.activityResumed(generateAccountableName(activity));
            }
            synchronized (this) {
                this.currentActivity = activity;
                if (this.measuring) {
                    attachToCurrentActivity();
                }
            }
        }

        @Override // com.google.android.libraries.performance.primes.AppLifecycleListener.OnActivityPaused
        public void onActivityPaused(Activity activity) {
            synchronized (this) {
                if (this.measuring) {
                    detachFromCurrentActivity();
                }
                this.currentActivity = null;
            }
            if (this.monitorActivities) {
                this.callback.activityPaused(generateAccountableName(activity));
            }
        }

        private static String generateAccountableName(Activity activity) {
            if (activity instanceof WithAccountableName) {
                return NoPiiString.safeToString(((WithAccountableName) activity).getAccountableName());
            }
            return activity.getClass().getName();
        }

        void startCollecting() {
            synchronized (this) {
                this.measuring = true;
                if (this.currentActivity != null) {
                    attachToCurrentActivity();
                } else {
                    PrimesLog.d("FrameMetricService", "No activity", new Object[0]);
                }
            }
        }

        void stopCollecting() {
            synchronized (this) {
                this.measuring = false;
                detachFromCurrentActivity();
            }
        }

        void shutdown() {
            synchronized (this) {
                stopCollecting();
                if (this.handler != null) {
                    this.handlerThread.quitSafely();
                    this.handlerThread = null;
                    this.handler = null;
                }
            }
        }

        @Override // android.view.Window.OnFrameMetricsAvailableListener
        public void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int dropCountSinceLastInvocation) {
            double metric = frameMetrics.getMetric(8);
            Double.isNaN(metric);
            this.callback.frameRendered((int) (metric / 1000000.0d));
        }
    }

    FrameMetricService(Provider<MetricTransmitter> transmitterProvider, Application application, Supplier<MetricStamper> metricStamperSupplier, Supplier<ListeningScheduledExecutorService> executorServiceSupplier, boolean monitorActivities, int maxSampleRate, FrameTimeMeasurementFactory frameTimeMeasurementFactory, final JankMetricExtensionProvider metricExtensionProvider) {
        super(transmitterProvider, application, metricStamperSupplier, executorServiceSupplier, MetricRecorder.RunIn.BACKGROUND_THREAD, maxSampleRate);
        this.measurements = new HashMap();
        this.appLifecycleMonitor = AppLifecycleMonitor.getInstance(application);
        this.monitorActivities = monitorActivities;
        this.frameTimeMeasurementFactory = (FrameTimeMeasurementFactory) Preconditions.checkNotNull(frameTimeMeasurementFactory);
        this.metricExtensionProvider = metricExtensionProvider;
        this.maxAcceptedFrameTimeMs = DisplayStats.maxAcceptedFrameRenderTimeMs(application);
        ActivityTracker activityTracker = new ActivityTracker(new FrameMetricCallback() { // from class: com.google.android.libraries.performance.primes.FrameMetricService.1
            @Override // com.google.android.libraries.performance.primes.FrameMetricService.FrameMetricCallback
            public void activityResumed(String activity) {
                FrameMetricService.this.startMeasurement(activity);
            }

            @Override // com.google.android.libraries.performance.primes.FrameMetricService.FrameMetricCallback
            public void activityPaused(String activity) {
                FrameMetricService.this.stopMeasurement(activity, true, metricExtensionProvider.getMetricExtension());
            }

            @Override // com.google.android.libraries.performance.primes.FrameMetricService.FrameMetricCallback
            public void frameRendered(int renderTimeMs) {
                FrameMetricService.this.recordMeasurement(renderTimeMs);
            }
        }, monitorActivities);
        this.activityTracker = activityTracker;
        this.appLifecycleMonitor.register(activityTracker);
    }

    @Override // com.google.android.libraries.performance.primes.PrimesStartupListener
    public void onPrimesInitialize() {
    }

    @Override // com.google.android.libraries.performance.primes.PrimesStartupListener
    public void onFirstActivityCreated() {
    }

    @Override // com.google.android.libraries.performance.primes.AppLifecycleListener.OnAppToBackground
    public void onAppToBackground(Activity activity) {
        synchronized (this.measurements) {
            this.measurements.clear();
        }
    }

    void startMeasurement(String eventName) {
        synchronized (this.measurements) {
            if (this.measurements.containsKey(eventName)) {
                PrimesLog.w("FrameMetricService", "measurement already started: %s", eventName);
            } else if (this.measurements.size() >= 25) {
                PrimesLog.w("FrameMetricService", "Too many concurrent measurements, ignoring %s", eventName);
            } else {
                this.measurements.put(eventName, this.frameTimeMeasurementFactory.newMeasurement(eventName));
                if (this.measurements.size() == 1 && !this.monitorActivities) {
                    PrimesLog.d("FrameMetricService", "measuring start", new Object[0]);
                    this.activityTracker.startCollecting();
                }
            }
        }
    }

    void stopMeasurement(String eventName, boolean isConstEventName, ExtensionMetric.MetricExtension metricExtension) {
        FrameTimeMeasurement remove;
        JankMetricExtensionProvider jankMetricExtensionProvider;
        synchronized (this.measurements) {
            remove = this.measurements.remove(eventName);
            if (this.measurements.isEmpty() && !this.monitorActivities) {
                this.activityTracker.stopCollecting();
            }
        }
        if (remove != null) {
            if (remove.isMetricReadyToBeSent()) {
                SystemHealthProto.SystemHealthMetric.Builder jankMetric = SystemHealthProto.SystemHealthMetric.newBuilder().setJankMetric(remove.getMetric().toBuilder().setDeviceRefreshRate(DisplayStats.getRefreshRate(getApplication())));
                if (metricExtension == null && (jankMetricExtensionProvider = this.metricExtensionProvider) != null) {
                    try {
                        ExtensionMetric.MetricExtension metricExtension2 = jankMetricExtensionProvider.getMetricExtension();
                        if (metricExtension2 != null) {
                            jankMetric.setMetricExtension(metricExtension2);
                        }
                    } catch (Exception e) {
                        PrimesLog.w("FrameMetricService", "Exception while getting jank metric extension!", e, new Object[0]);
                    }
                } else if (metricExtension != null) {
                    jankMetric.setMetricExtension(metricExtension);
                }
                recordSystemHealthMetric(eventName, isConstEventName, jankMetric.build());
                return;
            }
            return;
        }
        PrimesLog.w("FrameMetricService", "Measurement not found: %s", eventName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void recordMeasurement(int renderTimeMs) {
        synchronized (this.measurements) {
            for (FrameTimeMeasurement frameTimeMeasurement : this.measurements.values()) {
                frameTimeMeasurement.addFrame(renderTimeMs, this.maxAcceptedFrameTimeMs);
            }
        }
    }

    @Override // com.google.android.libraries.performance.primes.AbstractMetricService
    void shutdownService() {
        this.appLifecycleMonitor.unregister(this.activityTracker);
        this.activityTracker.shutdown();
        synchronized (this.measurements) {
            this.measurements.clear();
        }
    }
}
