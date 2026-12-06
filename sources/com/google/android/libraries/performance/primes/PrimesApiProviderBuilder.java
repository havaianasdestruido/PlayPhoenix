package com.google.android.libraries.performance.primes;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.libraries.performance.primes.flags.PrimesShutdown;
import com.google.android.libraries.stitch.util.Preconditions;
import com.google.common.base.Supplier;

/* loaded from: classes.dex */
public final class PrimesApiProviderBuilder {
    volatile ApiProviderFactory apiProviderFactory;
    private final Application application;
    private volatile PrimesConfigurationsProvider configurationsProvider;
    volatile Supplier<PrimesFlags> flagsSupplier;
    private volatile Supplier<SharedPreferences> sharedPrefsSupplier;
    private volatile Supplier<Shutdown> shutdownSupplier;
    private volatile PrimesThreadsConfigurations threadsConfigurations;

    /* JADX INFO: Access modifiers changed from: private */
    public static SharedPreferences defaultSharedPreferences(Context context) {
        return context.getSharedPreferences("primes", 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PrimesApiProviderBuilder(Application application) {
        this.application = application;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PrimesApiProviderBuilder setApiProviderFactory(ApiProviderFactory apiProviderFactory) {
        this.apiProviderFactory = apiProviderFactory;
        return this;
    }

    public PrimesApiProviderBuilder setFlagsSupplier(Supplier<PrimesFlags> flagsSupplier) {
        this.flagsSupplier = flagsSupplier;
        return this;
    }

    public PrimesApiProviderBuilder setConfigurationsProvider(PrimesConfigurationsProvider configurationsProvider) {
        this.configurationsProvider = configurationsProvider;
        return this;
    }

    public PrimesApiProviderBuilder setThreadsConfigurations(PrimesThreadsConfigurations threadsConfigurations) {
        this.threadsConfigurations = threadsConfigurations;
        return this;
    }

    public ApiProvider build() {
        Supplier<SharedPreferences> supplier;
        PrimesThreadsConfigurations primesThreadsConfigurations;
        Supplier<Shutdown> supplier2;
        ApiProviderFactory apiProviderFactory = (ApiProviderFactory) Preconditions.checkNotNull(this.apiProviderFactory);
        Application application = (Application) Preconditions.checkNotNull(this.application);
        PrimesConfigurationsProvider primesConfigurationsProvider = (PrimesConfigurationsProvider) Preconditions.checkNotNull(this.configurationsProvider);
        Supplier<PrimesFlags> supplier3 = (Supplier) Preconditions.checkNotNull(this.flagsSupplier);
        if (this.sharedPrefsSupplier == null) {
            supplier = new Supplier<SharedPreferences>() { // from class: com.google.android.libraries.performance.primes.PrimesApiProviderBuilder.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.google.common.base.Supplier
                public SharedPreferences get() {
                    return PrimesApiProviderBuilder.defaultSharedPreferences(PrimesApiProviderBuilder.this.application);
                }
            };
        } else {
            supplier = this.sharedPrefsSupplier;
        }
        if (this.threadsConfigurations == null) {
            primesThreadsConfigurations = PrimesThreadsConfigurations.newBuilder().build();
        } else {
            primesThreadsConfigurations = this.threadsConfigurations;
        }
        if (this.shutdownSupplier == null) {
            supplier2 = new Supplier<Shutdown>(this) { // from class: com.google.android.libraries.performance.primes.PrimesApiProviderBuilder.2
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.google.common.base.Supplier
                public Shutdown get() {
                    return PrimesShutdown.createInstance();
                }
            };
        } else {
            supplier2 = this.shutdownSupplier;
        }
        return apiProviderFactory.create(application, primesConfigurationsProvider, supplier3, supplier, primesThreadsConfigurations, supplier2);
    }
}
