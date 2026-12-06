package com.google.common.flogger.backend.android;

import com.google.common.flogger.backend.Metadata;
import com.google.common.flogger.backend.NoOpContextDataProvider;
import com.google.common.flogger.context.ContextDataProvider;
import com.google.common.flogger.context.Tags;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* loaded from: classes.dex */
final class ProxyContextDataProvider extends ContextDataProvider {
    private static final ProxyContextDataProvider INSTANCE = new ProxyContextDataProvider();
    private static final AtomicReference<ContextDataProvider> provider = new AtomicReference<>(NoOpContextDataProvider.getInstance());

    ProxyContextDataProvider() {
    }

    public static final ProxyContextDataProvider getInstance() {
        return INSTANCE;
    }

    @Override // com.google.common.flogger.context.ContextDataProvider
    public Metadata getMetadata() {
        return provider.get().getMetadata();
    }

    @Override // com.google.common.flogger.context.ContextDataProvider
    public Tags getTags() {
        return provider.get().getTags();
    }

    @Override // com.google.common.flogger.context.ContextDataProvider
    public boolean shouldForceLogging(String str, Level level, boolean z) {
        return provider.get().shouldForceLogging(str, level, z);
    }
}
