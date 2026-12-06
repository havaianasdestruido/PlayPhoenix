package com.google.android.libraries.performance.primes;

import com.google.android.libraries.performance.primes.transmitter.MetricTransmitter;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import javax.inject.Provider;

/* loaded from: classes.dex */
public abstract class PrimesConfigurations {
    public abstract Provider<MetricTransmitter> getMetricTransmitterProvider();

    public Optional<PrimesGlobalConfigurations> globalConfigurations() {
        return Optional.absent();
    }

    public Optional<PrimesMemoryConfigurations> memoryConfigurations() {
        return Optional.absent();
    }

    public Optional<PrimesTimerConfigurations> timerConfigurations() {
        return Optional.absent();
    }

    public Optional<PrimesCrashConfigurations> crashConfigurations() {
        return Optional.absent();
    }

    public Optional<Object> networkConfigurations() {
        return Optional.absent();
    }

    public Optional<PrimesPackageConfigurations> packageConfigurations() {
        return Optional.absent();
    }

    public Optional<PrimesJankConfigurations> jankConfigurations() {
        return Optional.absent();
    }

    public Optional<PrimesTikTokTraceConfigurations> tiktokTraceConfigurations() {
        return Optional.absent();
    }

    public Optional<PrimesTraceConfigurations> primesTraceConfigurations() {
        return Optional.absent();
    }

    public Optional<PrimesBatteryConfigurations> batteryConfigurations() {
        return Optional.absent();
    }

    public Optional<PrimesMemoryLeakConfigurations> memoryLeakConfigurations() {
        return Optional.absent();
    }

    public Optional<PrimesExperimentalConfigurations> experimentalConfigurations() {
        return Optional.absent();
    }

    public Optional<PrimesCpuConfigurations> cpuConfigurations() {
        return Optional.absent();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static PrimesConfigurations lazyValid(PrimesConfigurations configs) {
        return configs instanceof LazyValid ? configs : new LazyValid(configs);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class LazyValid extends PrimesConfigurations {
        private volatile Optional<PrimesBatteryConfigurations> batteryConfigurations;
        private final PrimesConfigurations configs;
        private volatile Optional<PrimesCpuConfigurations> cpuConfigurations;
        private volatile Optional<PrimesCrashConfigurations> crashConfigurations;
        private volatile Optional<PrimesExperimentalConfigurations> experimentalConfigurations;
        private volatile Optional<PrimesGlobalConfigurations> globalConfigurations;
        private volatile Optional<PrimesJankConfigurations> jankConfigurations;
        private volatile Optional<PrimesMemoryConfigurations> memoryConfigurations;
        private volatile Optional<PrimesMemoryLeakConfigurations> memoryLeakConfigurations;
        private volatile Provider<MetricTransmitter> metricTransmitterProvider;
        private final Object mutex = new Object();
        private volatile Optional<Object> networkConfigurations;
        private volatile Optional<PrimesPackageConfigurations> packageConfigurations;
        private volatile Optional<PrimesTraceConfigurations> primesTraceConfigurations;
        private volatile Optional<PrimesTikTokTraceConfigurations> tiktokTraceConfigurations;
        private volatile Optional<PrimesTimerConfigurations> timerConfigurations;

        LazyValid(PrimesConfigurations configs) {
            this.configs = configs;
        }

        @Override // com.google.android.libraries.performance.primes.PrimesConfigurations
        public Provider<MetricTransmitter> getMetricTransmitterProvider() {
            if (this.metricTransmitterProvider == null) {
                synchronized (this.mutex) {
                    if (this.metricTransmitterProvider == null) {
                        this.metricTransmitterProvider = (Provider) Preconditions.checkNotNull(this.configs.getMetricTransmitterProvider());
                    }
                }
            }
            return this.metricTransmitterProvider;
        }

        @Override // com.google.android.libraries.performance.primes.PrimesConfigurations
        public Optional<PrimesMemoryConfigurations> memoryConfigurations() {
            if (this.memoryConfigurations == null) {
                synchronized (this.mutex) {
                    if (this.memoryConfigurations == null) {
                        this.memoryConfigurations = this.configs.memoryConfigurations();
                    }
                }
            }
            return this.memoryConfigurations;
        }

        @Override // com.google.android.libraries.performance.primes.PrimesConfigurations
        public Optional<PrimesGlobalConfigurations> globalConfigurations() {
            if (this.globalConfigurations == null) {
                synchronized (this.mutex) {
                    if (this.globalConfigurations == null) {
                        this.globalConfigurations = this.configs.globalConfigurations();
                    }
                }
            }
            return this.globalConfigurations;
        }

        @Override // com.google.android.libraries.performance.primes.PrimesConfigurations
        public Optional<PrimesTimerConfigurations> timerConfigurations() {
            if (this.timerConfigurations == null) {
                synchronized (this.mutex) {
                    if (this.timerConfigurations == null) {
                        Optional<PrimesTimerConfigurations> timerConfigurations = this.configs.timerConfigurations();
                        if (!timerConfigurations.isPresent() || timerConfigurations.get().getSampleRatePerSecond() <= 0) {
                            timerConfigurations = Optional.absent();
                        }
                        this.timerConfigurations = timerConfigurations;
                    }
                }
            }
            return this.timerConfigurations;
        }

        @Override // com.google.android.libraries.performance.primes.PrimesConfigurations
        public Optional<PrimesCrashConfigurations> crashConfigurations() {
            if (this.crashConfigurations == null) {
                synchronized (this.mutex) {
                    if (this.crashConfigurations == null) {
                        this.crashConfigurations = this.configs.crashConfigurations();
                    }
                }
            }
            return this.crashConfigurations;
        }

        @Override // com.google.android.libraries.performance.primes.PrimesConfigurations
        public Optional<Object> networkConfigurations() {
            if (this.networkConfigurations == null) {
                synchronized (this.mutex) {
                    if (this.networkConfigurations == null) {
                        this.networkConfigurations = this.configs.networkConfigurations();
                    }
                }
            }
            return this.networkConfigurations;
        }

        @Override // com.google.android.libraries.performance.primes.PrimesConfigurations
        public Optional<PrimesPackageConfigurations> packageConfigurations() {
            if (this.packageConfigurations == null) {
                synchronized (this.mutex) {
                    if (this.packageConfigurations == null) {
                        this.packageConfigurations = this.configs.packageConfigurations();
                    }
                }
            }
            return this.packageConfigurations;
        }

        @Override // com.google.android.libraries.performance.primes.PrimesConfigurations
        public Optional<PrimesJankConfigurations> jankConfigurations() {
            if (this.jankConfigurations == null) {
                synchronized (this.mutex) {
                    if (this.jankConfigurations == null) {
                        this.jankConfigurations = this.configs.jankConfigurations();
                    }
                }
            }
            return this.jankConfigurations;
        }

        @Override // com.google.android.libraries.performance.primes.PrimesConfigurations
        public Optional<PrimesTikTokTraceConfigurations> tiktokTraceConfigurations() {
            if (this.tiktokTraceConfigurations == null) {
                synchronized (this.mutex) {
                    if (this.tiktokTraceConfigurations == null) {
                        this.tiktokTraceConfigurations = this.configs.tiktokTraceConfigurations();
                    }
                }
            }
            return this.tiktokTraceConfigurations;
        }

        @Override // com.google.android.libraries.performance.primes.PrimesConfigurations
        public Optional<PrimesTraceConfigurations> primesTraceConfigurations() {
            if (this.primesTraceConfigurations == null) {
                synchronized (this.mutex) {
                    if (this.primesTraceConfigurations == null) {
                        this.primesTraceConfigurations = this.configs.primesTraceConfigurations();
                    }
                }
            }
            return this.primesTraceConfigurations;
        }

        @Override // com.google.android.libraries.performance.primes.PrimesConfigurations
        public Optional<PrimesBatteryConfigurations> batteryConfigurations() {
            if (this.batteryConfigurations == null) {
                synchronized (this.mutex) {
                    if (this.batteryConfigurations == null) {
                        this.batteryConfigurations = this.configs.batteryConfigurations();
                    }
                }
            }
            return this.batteryConfigurations;
        }

        @Override // com.google.android.libraries.performance.primes.PrimesConfigurations
        public Optional<PrimesMemoryLeakConfigurations> memoryLeakConfigurations() {
            if (this.memoryLeakConfigurations == null) {
                synchronized (this.mutex) {
                    if (this.memoryLeakConfigurations == null) {
                        this.memoryLeakConfigurations = this.configs.memoryLeakConfigurations();
                    }
                }
            }
            return this.memoryLeakConfigurations;
        }

        @Override // com.google.android.libraries.performance.primes.PrimesConfigurations
        public Optional<PrimesExperimentalConfigurations> experimentalConfigurations() {
            if (this.experimentalConfigurations == null) {
                synchronized (this.mutex) {
                    if (this.experimentalConfigurations == null) {
                        this.experimentalConfigurations = this.configs.experimentalConfigurations();
                    }
                }
            }
            return this.experimentalConfigurations;
        }

        @Override // com.google.android.libraries.performance.primes.PrimesConfigurations
        public Optional<PrimesCpuConfigurations> cpuConfigurations() {
            if (this.cpuConfigurations == null) {
                synchronized (this.mutex) {
                    if (this.cpuConfigurations == null) {
                        Optional<PrimesCpuConfigurations> cpuConfigurations = this.configs.cpuConfigurations();
                        if (!cpuConfigurations.isPresent() || cpuConfigurations.get().getInitialDelay() <= 0 || cpuConfigurations.get().getNumSamples() <= 0 || cpuConfigurations.get().getTimeBetweenSamples() < 100) {
                            cpuConfigurations = Optional.absent();
                        }
                        this.cpuConfigurations = cpuConfigurations;
                    }
                }
            }
            return this.cpuConfigurations;
        }
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    /* loaded from: classes.dex */
    public static final class Builder {
        private Optional<PrimesBatteryConfigurations> batteryConfigs;
        private Optional<PrimesCpuConfigurations> cpuConfigs;
        private Optional<PrimesCrashConfigurations> crashConfigs;
        private Optional<PrimesExperimentalConfigurations> experimentalConfigs;
        private Optional<PrimesGlobalConfigurations> globalConfigs;
        private Optional<PrimesJankConfigurations> jankConfigs;
        private Optional<PrimesMemoryConfigurations> memoryConfigs;
        private Optional<PrimesMemoryLeakConfigurations> memoryLeakConfigs;
        private Provider<MetricTransmitter> metricTransmitterProvider;
        private Optional<Object> networkConfigs;
        private Optional<PrimesPackageConfigurations> packageConfigs;
        private Optional<PrimesTraceConfigurations> primesTraceConfigs;
        private Optional<PrimesTikTokTraceConfigurations> tiktokTraceConfigs;
        private Optional<PrimesTimerConfigurations> timerConfigs;

        private Builder() {
            Supplier ofInstance = Suppliers.ofInstance(MetricTransmitter.NOOP_TRANSMITTER);
            ofInstance.getClass();
            this.metricTransmitterProvider = PrimesConfigurations$Builder$$Lambda$0.get$Lambda(ofInstance);
            this.globalConfigs = Optional.absent();
            this.memoryConfigs = Optional.absent();
            this.timerConfigs = Optional.absent();
            this.crashConfigs = Optional.absent();
            this.networkConfigs = Optional.absent();
            this.packageConfigs = Optional.absent();
            this.jankConfigs = Optional.absent();
            this.tiktokTraceConfigs = Optional.absent();
            this.primesTraceConfigs = Optional.absent();
            this.batteryConfigs = Optional.absent();
            this.memoryLeakConfigs = Optional.absent();
            this.experimentalConfigs = Optional.absent();
            this.cpuConfigs = Optional.absent();
        }

        public Builder mergeFrom(PrimesConfigurations configurations) {
            this.metricTransmitterProvider = configurations.getMetricTransmitterProvider();
            this.globalConfigs = configurations.globalConfigurations();
            this.memoryConfigs = configurations.memoryConfigurations();
            this.timerConfigs = configurations.timerConfigurations();
            this.crashConfigs = configurations.crashConfigurations();
            this.networkConfigs = configurations.networkConfigurations();
            this.packageConfigs = configurations.packageConfigurations();
            this.jankConfigs = configurations.jankConfigurations();
            this.tiktokTraceConfigs = configurations.tiktokTraceConfigurations();
            this.primesTraceConfigs = configurations.primesTraceConfigurations();
            this.batteryConfigs = configurations.batteryConfigurations();
            this.memoryLeakConfigs = configurations.memoryLeakConfigurations();
            this.experimentalConfigs = configurations.experimentalConfigurations();
            this.cpuConfigs = configurations.cpuConfigurations();
            return this;
        }

        @Deprecated
        public Builder setMetricTransmitter(MetricTransmitter metricTransmitter) {
            Supplier ofInstance = Suppliers.ofInstance(metricTransmitter);
            ofInstance.getClass();
            return setMetricTransmitterProvider(PrimesConfigurations$Builder$$Lambda$1.get$Lambda(ofInstance));
        }

        public Builder setMetricTransmitterProvider(Provider<MetricTransmitter> metricTransmitterProvider) {
            this.metricTransmitterProvider = metricTransmitterProvider;
            return this;
        }

        public Builder setMemoryConfigurations(PrimesMemoryConfigurations memoryConfigs) {
            this.memoryConfigs = Optional.fromNullable(memoryConfigs);
            return this;
        }

        public Builder setCrashConfigurations(PrimesCrashConfigurations crashConfigs) {
            this.crashConfigs = Optional.fromNullable(crashConfigs);
            return this;
        }

        public Builder setPackageConfigurations(PrimesPackageConfigurations packageConfigs) {
            this.packageConfigs = Optional.fromNullable(packageConfigs);
            return this;
        }

        public PrimesConfigurations build() {
            return PrimesConfigurations.lazyValid(new FromBuilder(this.metricTransmitterProvider, this.globalConfigs, this.memoryConfigs, this.timerConfigs, this.crashConfigs, this.networkConfigs, this.packageConfigs, this.jankConfigs, this.tiktokTraceConfigs, this.primesTraceConfigs, this.batteryConfigs, this.memoryLeakConfigs, this.experimentalConfigs, this.cpuConfigs));
        }
    }

    /* loaded from: classes.dex */
    static final class FromBuilder extends PrimesConfigurations {
        private final Optional<PrimesBatteryConfigurations> batteryConfigurations;
        private final Optional<PrimesCpuConfigurations> cpuConfigurations;
        private final Optional<PrimesCrashConfigurations> crashConfigurations;
        private final Optional<PrimesExperimentalConfigurations> experimentalConfigurations;
        private final Optional<PrimesGlobalConfigurations> globalConfigurations;
        private final Optional<PrimesJankConfigurations> jankConfigurations;
        private final Optional<PrimesMemoryConfigurations> memoryConfigurations;
        private final Optional<PrimesMemoryLeakConfigurations> memoryLeakConfigurations;
        private final Provider<MetricTransmitter> metricTransmitterProvider;
        private final Optional<Object> networkConfigurations;
        private final Optional<PrimesPackageConfigurations> packageConfigurations;
        private final Optional<PrimesTraceConfigurations> primesTraceConfigurations;
        private final Optional<PrimesTikTokTraceConfigurations> tiktokTraceConfigurations;
        private final Optional<PrimesTimerConfigurations> timerConfigurations;

        private FromBuilder(Provider<MetricTransmitter> metricTransmitterProvider, Optional<PrimesGlobalConfigurations> globalConfigurations, Optional<PrimesMemoryConfigurations> memoryConfigurations, Optional<PrimesTimerConfigurations> timerConfigurations, Optional<PrimesCrashConfigurations> crashConfigurations, Optional<Object> networkConfigurations, Optional<PrimesPackageConfigurations> packageConfigurations, Optional<PrimesJankConfigurations> jankConfigurations, Optional<PrimesTikTokTraceConfigurations> tiktokTraceConfigurations, Optional<PrimesTraceConfigurations> primesTraceConfigurations, Optional<PrimesBatteryConfigurations> batteryConfigurations, Optional<PrimesMemoryLeakConfigurations> memoryLeakConfigurations, Optional<PrimesExperimentalConfigurations> experimentalConfigurations, Optional<PrimesCpuConfigurations> cpuConfigurations) {
            this.metricTransmitterProvider = metricTransmitterProvider;
            this.globalConfigurations = globalConfigurations;
            this.memoryConfigurations = memoryConfigurations;
            this.timerConfigurations = timerConfigurations;
            this.crashConfigurations = crashConfigurations;
            this.networkConfigurations = networkConfigurations;
            this.packageConfigurations = packageConfigurations;
            this.jankConfigurations = jankConfigurations;
            this.tiktokTraceConfigurations = tiktokTraceConfigurations;
            this.primesTraceConfigurations = primesTraceConfigurations;
            this.batteryConfigurations = batteryConfigurations;
            this.memoryLeakConfigurations = memoryLeakConfigurations;
            this.experimentalConfigurations = experimentalConfigurations;
            this.cpuConfigurations = cpuConfigurations;
        }

        @Override // com.google.android.libraries.performance.primes.PrimesConfigurations
        public Provider<MetricTransmitter> getMetricTransmitterProvider() {
            return this.metricTransmitterProvider;
        }

        @Override // com.google.android.libraries.performance.primes.PrimesConfigurations
        public Optional<PrimesGlobalConfigurations> globalConfigurations() {
            return this.globalConfigurations;
        }

        @Override // com.google.android.libraries.performance.primes.PrimesConfigurations
        public Optional<PrimesMemoryConfigurations> memoryConfigurations() {
            return this.memoryConfigurations;
        }

        @Override // com.google.android.libraries.performance.primes.PrimesConfigurations
        public Optional<PrimesTimerConfigurations> timerConfigurations() {
            return this.timerConfigurations;
        }

        @Override // com.google.android.libraries.performance.primes.PrimesConfigurations
        public Optional<PrimesCrashConfigurations> crashConfigurations() {
            return this.crashConfigurations;
        }

        @Override // com.google.android.libraries.performance.primes.PrimesConfigurations
        public Optional<Object> networkConfigurations() {
            return this.networkConfigurations;
        }

        @Override // com.google.android.libraries.performance.primes.PrimesConfigurations
        public Optional<PrimesPackageConfigurations> packageConfigurations() {
            return this.packageConfigurations;
        }

        @Override // com.google.android.libraries.performance.primes.PrimesConfigurations
        public Optional<PrimesJankConfigurations> jankConfigurations() {
            return this.jankConfigurations;
        }

        @Override // com.google.android.libraries.performance.primes.PrimesConfigurations
        public Optional<PrimesTikTokTraceConfigurations> tiktokTraceConfigurations() {
            return this.tiktokTraceConfigurations;
        }

        @Override // com.google.android.libraries.performance.primes.PrimesConfigurations
        public Optional<PrimesTraceConfigurations> primesTraceConfigurations() {
            return this.primesTraceConfigurations;
        }

        @Override // com.google.android.libraries.performance.primes.PrimesConfigurations
        public Optional<PrimesBatteryConfigurations> batteryConfigurations() {
            return this.batteryConfigurations;
        }

        @Override // com.google.android.libraries.performance.primes.PrimesConfigurations
        public Optional<PrimesMemoryLeakConfigurations> memoryLeakConfigurations() {
            return this.memoryLeakConfigurations;
        }

        @Override // com.google.android.libraries.performance.primes.PrimesConfigurations
        public Optional<PrimesExperimentalConfigurations> experimentalConfigurations() {
            return this.experimentalConfigurations;
        }

        @Override // com.google.android.libraries.performance.primes.PrimesConfigurations
        public Optional<PrimesCpuConfigurations> cpuConfigurations() {
            return this.cpuConfigurations;
        }
    }
}
