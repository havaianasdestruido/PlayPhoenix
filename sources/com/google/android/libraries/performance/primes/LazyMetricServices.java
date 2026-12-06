package com.google.android.libraries.performance.primes;

import android.app.Application;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.StrictMode;
import com.google.android.libraries.performance.primes.MetricStamper;
import com.google.android.libraries.performance.primes.jank.FrameTimeHistogramFactory;
import com.google.android.libraries.performance.primes.metriccapture.ProcessStats;
import com.google.android.libraries.performance.primes.transmitter.MetricTransmitter;
import com.google.common.base.Optional;
import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import com.google.common.util.concurrent.ListeningScheduledExecutorService;
import java.util.concurrent.ConcurrentHashMap;
import javax.inject.Provider;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class LazyMetricServices {
    private final Application application;
    private volatile BatteryMetricService batteryMetricServiceInstance;
    private final PrimesConfigurations configs;
    private volatile CpuProfilingService cpuProfilingServiceInstance;
    private volatile CrashMetricService crashMetricServiceInstance;
    private final Supplier<ListeningScheduledExecutorService> executorServiceSupplier;
    private volatile FrameMetricService frameMetricServiceInstance;
    private volatile MagicEyeLogService magicEyeLogServiceInstance;
    private volatile MemoryLeakMetricService memoryLeakMetricServiceInstance;
    private volatile MemoryMetricService memoryMetricServiceInstance;
    private final Supplier<MetricStamper> metricStamperSupplier;
    private final Provider<MetricTransmitter> metricTransmitterProvider;
    private final PrimesFlags primesFlags;
    private final SharedPreferences sharedPreferences;
    private final Shutdown shutdown;
    private volatile StrictModeService strictModeServiceInstance;
    private final Supplier<Optional<TimerMetricService>> timerMetricServiceSupplier;
    private volatile TraceMetricService traceMetricServiceInstance;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LazyMetricServices(final Application application, final Supplier<ListeningScheduledExecutorService> executorServiceSupplier, final PrimesConfigurations configs, PrimesFlags primesFlags, SharedPreferences sharedPreferences, Shutdown shutdown, final Optional<ConcurrentHashMap<String, TimerEvent>> timerEvents) {
        this.application = application;
        this.configs = configs;
        this.executorServiceSupplier = executorServiceSupplier;
        this.metricTransmitterProvider = configs.getMetricTransmitterProvider();
        this.primesFlags = primesFlags;
        this.sharedPreferences = sharedPreferences;
        this.shutdown = shutdown;
        this.metricStamperSupplier = Suppliers.memoize(new Supplier<MetricStamper>(this) { // from class: com.google.android.libraries.performance.primes.LazyMetricServices.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.common.base.Supplier
            public MetricStamper get() {
                MetricStamper.Builder application2 = MetricStamper.newBuilder().setApplication(application);
                if (configs.globalConfigurations().isPresent()) {
                    application2.setComponentNameSupplier(configs.globalConfigurations().get().getComponentNameSupplier());
                }
                return application2.build();
            }
        });
        this.timerMetricServiceSupplier = Suppliers.memoize(new Supplier<Optional<TimerMetricService>>() { // from class: com.google.android.libraries.performance.primes.LazyMetricServices.2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.common.base.Supplier
            public Optional<TimerMetricService> get() {
                AbstractMetricService createService;
                if (configs.timerConfigurations().isPresent() && configs.timerConfigurations().get().isEnabled()) {
                    LazyMetricServices lazyMetricServices = LazyMetricServices.this;
                    if (lazyMetricServices.primesTraceEnabled()) {
                        createService = TimerMetricServiceWithTracing.createService(LazyMetricServices.this.metricTransmitterProvider, application, LazyMetricServices.this.metricStamperSupplier, executorServiceSupplier, LazyMetricServices.this.traceMetricService(), configs.timerConfigurations().get(), timerEvents);
                    } else {
                        createService = TimerMetricService.createService(LazyMetricServices.this.metricTransmitterProvider, application, LazyMetricServices.this.metricStamperSupplier, executorServiceSupplier, configs.timerConfigurations().get(), timerEvents);
                    }
                    return Optional.of((TimerMetricService) lazyMetricServices.registerShutdownListener(createService));
                }
                return Optional.absent();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Shutdown getShutdown() {
        return this.shutdown;
    }

    <X extends ShutdownListener> X registerShutdownListener(X shutdownListener) {
        if (!this.shutdown.registerShutdownListener(shutdownListener)) {
            shutdownListener.onShutdown();
        }
        return shutdownListener;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean cpuProfilingEnabled() {
        if (Build.VERSION.SDK_INT >= 23) {
            return this.configs.experimentalConfigurations().isPresent() && this.configs.experimentalConfigurations().get().profilingConfigurations.isPresent() && this.configs.experimentalConfigurations().get().profilingConfigurations.get().isEnabled();
        }
        PrimesLog.d("LazyMetricServices", "Service unsupported on SDK %d", Integer.valueOf(Build.VERSION.SDK_INT));
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CpuProfilingService cpuProfilingService() {
        if (this.cpuProfilingServiceInstance == null) {
            synchronized (CpuProfilingService.class) {
                if (this.cpuProfilingServiceInstance == null) {
                    this.cpuProfilingServiceInstance = (CpuProfilingService) registerShutdownListener(CpuProfilingService.createService(this.metricTransmitterProvider, this.application, this.metricStamperSupplier, this.executorServiceSupplier, this.configs.experimentalConfigurations().get().profilingConfigurations.get()));
                }
            }
        }
        return this.cpuProfilingServiceInstance;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean magicEyeLogEnabled() {
        return this.primesFlags.isMagicEyeLogEnabled();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MagicEyeLogService magicEyeLogService() {
        if (this.magicEyeLogServiceInstance == null) {
            synchronized (MagicEyeLogService.class) {
                if (this.magicEyeLogServiceInstance == null) {
                    this.magicEyeLogServiceInstance = (MagicEyeLogService) registerShutdownListener(MagicEyeLogService.createService(this.metricTransmitterProvider, this.application, this.metricStamperSupplier, this.executorServiceSupplier));
                }
            }
        }
        return this.magicEyeLogServiceInstance;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean frameMetricEnabled() {
        return Build.VERSION.SDK_INT >= 24 && this.configs.jankConfigurations().isPresent() && this.configs.jankConfigurations().get().isEnabled() && !this.configs.jankConfigurations().get().isUseAnimator();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FrameMetricService frameMetricService() {
        if (this.frameMetricServiceInstance == null) {
            synchronized (FrameMetricService.class) {
                if (this.frameMetricServiceInstance == null) {
                    this.frameMetricServiceInstance = (FrameMetricService) registerShutdownListener(FrameMetricService.createService(this.metricTransmitterProvider, this.application, this.metricStamperSupplier, this.executorServiceSupplier, new FrameTimeHistogramFactory(), this.configs.jankConfigurations().get()));
                }
            }
        }
        return this.frameMetricServiceInstance;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean crashMetricEnabled() {
        return this.configs.crashConfigurations().isPresent() && this.configs.crashConfigurations().get().isEnabled();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CrashMetricService crashMetricService() {
        if (this.crashMetricServiceInstance == null) {
            synchronized (CrashMetricService.class) {
                if (this.crashMetricServiceInstance == null) {
                    PrimesCrashConfigurations primesCrashConfigurations = this.configs.crashConfigurations().get();
                    this.crashMetricServiceInstance = (CrashMetricService) registerShutdownListener(CrashMetricService.createService(this.metricTransmitterProvider, this.application, this.metricStamperSupplier, this.executorServiceSupplier, primesCrashConfigurations, primesCrashConfigurations.isDeferredInitLogging() && ProcessStats.isMyProcessInForeground(this.application), this.primesFlags.isPersistCrashStatsEnabled()));
                }
            }
        }
        return this.crashMetricServiceInstance;
    }

    boolean tiktokTraceEnabled() {
        return this.configs.tiktokTraceConfigurations().isPresent() && this.configs.tiktokTraceConfigurations().get().isEnabled();
    }

    boolean primesTraceEnabled() {
        return this.configs.primesTraceConfigurations().isPresent() && this.configs.primesTraceConfigurations().get().isEnabled();
    }

    TraceMetricService traceMetricService() {
        TraceMetricService createServiceWithPrimesTracing;
        if (this.traceMetricServiceInstance == null) {
            synchronized (TraceMetricService.class) {
                if (this.traceMetricServiceInstance == null) {
                    if (tiktokTraceEnabled()) {
                        createServiceWithPrimesTracing = TraceMetricService.createServiceWithTikTokTracing(this.metricTransmitterProvider, this.application, this.metricStamperSupplier, this.executorServiceSupplier, this.configs.tiktokTraceConfigurations());
                    } else {
                        createServiceWithPrimesTracing = TraceMetricService.createServiceWithPrimesTracing(this.metricTransmitterProvider, this.application, this.metricStamperSupplier, this.executorServiceSupplier, this.configs.primesTraceConfigurations());
                    }
                    this.traceMetricServiceInstance = (TraceMetricService) registerShutdownListener(createServiceWithPrimesTracing);
                }
            }
        }
        return this.traceMetricServiceInstance;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean memoryMetricEnabled() {
        return this.configs.memoryConfigurations().isPresent() && this.configs.memoryConfigurations().get().isEnabled();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MemoryMetricService memoryMetricService() {
        if (this.memoryMetricServiceInstance == null) {
            synchronized (MemoryMetricService.class) {
                if (this.memoryMetricServiceInstance == null) {
                    this.memoryMetricServiceInstance = (MemoryMetricService) registerShutdownListener(MemoryMetricService.createService(this.metricTransmitterProvider, this.application, this.metricStamperSupplier, this.executorServiceSupplier, this.configs.memoryConfigurations().get(), this.primesFlags.isMemorySummaryDisabled()));
                }
            }
        }
        return this.memoryMetricServiceInstance;
    }

    boolean timerMetricEnabled() {
        return this.timerMetricServiceSupplier.get().isPresent();
    }

    TimerMetricService timerMetricService() {
        return this.timerMetricServiceSupplier.get().get();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean memoryLeakMetricEnabled() {
        return (this.configs.memoryLeakConfigurations().isPresent() && this.configs.memoryLeakConfigurations().get().isEnabled()) || this.primesFlags.isLeakDetectionEnabled() || this.primesFlags.isLeakDetectionV2Enabled();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MemoryLeakMetricService memoryLeakMetricService() {
        if (this.memoryLeakMetricServiceInstance == null) {
            synchronized (MemoryLeakMetricService.class) {
                if (this.memoryLeakMetricServiceInstance == null) {
                    this.memoryLeakMetricServiceInstance = (MemoryLeakMetricService) registerShutdownListener(MemoryLeakMetricService.createService(this.metricTransmitterProvider, this.application, this.primesFlags.isLeakDetectionV2Enabled(), this.metricStamperSupplier, this.executorServiceSupplier, this.configs.memoryLeakConfigurations(), AppLifecycleMonitor.getInstance(this.application)));
                }
            }
        }
        return this.memoryLeakMetricServiceInstance;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean batteryMetricEnabled() {
        return Build.VERSION.SDK_INT >= 24 && this.configs.batteryConfigurations().isPresent() && this.configs.batteryConfigurations().get().isEnabled();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BatteryMetricService batteryMetricService() {
        if (this.batteryMetricServiceInstance == null) {
            synchronized (BatteryMetricService.class) {
                if (this.batteryMetricServiceInstance == null) {
                    this.batteryMetricServiceInstance = (BatteryMetricService) registerShutdownListener(BatteryMetricService.createService(this.metricTransmitterProvider, this.application, this.metricStamperSupplier, this.executorServiceSupplier, this.sharedPreferences, this.configs.batteryConfigurations()));
                }
            }
        }
        return this.batteryMetricServiceInstance;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean startupMetricEnabled() {
        return timerMetricEnabled() && PrimesStartupMeasure.get().getAppClassLoadedAt() > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PrimesStartupMetricHandler startupMetricHandler() {
        Optional<PrimesTraceConfigurations> absent;
        AppLifecycleMonitor appLifecycleMonitor = AppLifecycleMonitor.getInstance(this.application);
        Supplier<TimerMetricService> supplier = new Supplier<TimerMetricService>() { // from class: com.google.android.libraries.performance.primes.LazyMetricServices.3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.common.base.Supplier
            public TimerMetricService get() {
                return LazyMetricServices.this.timerMetricService();
            }
        };
        Supplier<Optional<TraceMetricRecordingService>> supplier2 = new Supplier<Optional<TraceMetricRecordingService>>() { // from class: com.google.android.libraries.performance.primes.LazyMetricServices.4
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.common.base.Supplier
            public Optional<TraceMetricRecordingService> get() {
                if (LazyMetricServices.this.primesFlags.isStartupTraceEnabled()) {
                    LazyMetricServices lazyMetricServices = LazyMetricServices.this;
                    return Optional.of((TraceMetricRecordingService) lazyMetricServices.registerShutdownListener(TraceMetricRecordingService.createService(lazyMetricServices.metricTransmitterProvider, LazyMetricServices.this.application, LazyMetricServices.this.metricStamperSupplier, LazyMetricServices.this.executorServiceSupplier)));
                }
                return Optional.absent();
            }
        };
        if (this.primesFlags.isStartupTraceEnabled()) {
            absent = this.configs.primesTraceConfigurations();
        } else {
            absent = Optional.absent();
        }
        return (PrimesStartupMetricHandler) registerShutdownListener(new PrimesStartupMetricHandler(appLifecycleMonitor, supplier, supplier2, absent));
    }

    private boolean packageMetricEnabled() {
        return this.configs.packageConfigurations().isPresent() && this.configs.packageConfigurations().get().isEnabled();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean autoPackageMetricEnabled() {
        return packageMetricEnabled() && !this.configs.packageConfigurations().get().isManualCapture();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PackageMetricService packageMetricService() {
        return (PackageMetricService) registerShutdownListener(PackageMetricService.createService(this.metricTransmitterProvider, this.application, this.metricStamperSupplier, this.executorServiceSupplier, this.sharedPreferences, this.configs.packageConfigurations().get().getDirStatsConfigurations()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean strictModeEnabled() {
        return Build.VERSION.SDK_INT >= 28 && StrictMode.ThreadPolicy.LAX.equals(StrictMode.getThreadPolicy()) && StrictMode.VmPolicy.LAX.equals(StrictMode.getVmPolicy()) && this.configs.experimentalConfigurations().isPresent() && this.configs.experimentalConfigurations().get().strictModeConfigurations.isPresent() && this.configs.experimentalConfigurations().get().strictModeConfigurations.get().isEnabled();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public StrictModeService strictModeService() {
        if (this.strictModeServiceInstance == null) {
            synchronized (StrictModeService.class) {
                if (this.strictModeServiceInstance == null) {
                    this.strictModeServiceInstance = (StrictModeService) registerShutdownListener(new StrictModeService(this.metricTransmitterProvider, this.application, this.metricStamperSupplier, this.executorServiceSupplier));
                }
            }
        }
        return this.strictModeServiceInstance;
    }
}
