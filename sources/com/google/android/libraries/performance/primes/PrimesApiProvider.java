package com.google.android.libraries.performance.primes;

import android.app.Application;
import com.google.android.libraries.performance.primes.flags.ServiceFlags;
import com.google.android.libraries.performance.primes.transmitter.MetricTransmitter;
import com.google.android.libraries.stitch.util.Preconditions;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class PrimesApiProvider {
    public static final AtomicInteger providerInstanceCounter = new AtomicInteger();

    public static PrimesApiProviderBuilder newBuilder(Application application) {
        PrimesApiProviderBuilder primesApiProviderBuilder = new PrimesApiProviderBuilder(application);
        primesApiProviderBuilder.setFlagsSupplier(new ServiceFlags.DefaultFlagsSupplier());
        primesApiProviderBuilder.setApiProviderFactory(new ApiProviderDefault());
        primesApiProviderBuilder.setFlagsSupplier(new ServiceFlags.GserviceFlagsSupplier(application));
        return primesApiProviderBuilder;
    }

    public static ApiProvider newInstance(Application application, PrimesConfigurationsProvider configurationsProvider) {
        return newInstance(application, configurationsProvider, PrimesThreadsConfigurations.newBuilder().build());
    }

    @Deprecated
    public static ApiProvider newInstance(Application application, final MetricTransmitter transmitter, final PrimesConfigurations configurations) {
        Preconditions.checkNotNull(transmitter);
        Preconditions.checkNotNull(configurations);
        return newInstance(application, new PrimesConfigurationsProvider() { // from class: com.google.android.libraries.performance.primes.PrimesApiProvider.1
            @Override // com.google.android.libraries.performance.primes.PrimesConfigurationsProvider
            public PrimesConfigurations get() {
                return PrimesConfigurations.newBuilder().mergeFrom(PrimesConfigurations.this).setMetricTransmitter(transmitter).build();
            }
        });
    }

    public static ApiProvider newInstance(Application application, PrimesConfigurationsProvider configurationsProvider, PrimesThreadsConfigurations threadsConfigurations) {
        return newBuilder((Application) Preconditions.checkNotNull(application)).setConfigurationsProvider((PrimesConfigurationsProvider) Preconditions.checkNotNull(configurationsProvider)).setThreadsConfigurations((PrimesThreadsConfigurations) Preconditions.checkNotNull(threadsConfigurations)).build();
    }
}
