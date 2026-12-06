package com.google.android.libraries.performance.primes;

import android.app.Application;
import android.content.SharedPreferences;
import com.google.common.base.Supplier;

/* loaded from: classes.dex */
interface ApiProviderFactory {
    ApiProvider create(Application application, PrimesConfigurationsProvider configurationsProvider, Supplier<PrimesFlags> flagsSupplier, Supplier<SharedPreferences> sharedPreferencesSupplier, PrimesThreadsConfigurations threadsConfigurations, Supplier<Shutdown> shutdownSupplier);
}
