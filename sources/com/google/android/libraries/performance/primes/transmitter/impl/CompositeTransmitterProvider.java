package com.google.android.libraries.performance.primes.transmitter.impl;

import android.os.Build;
import com.google.android.libraries.performance.primes.PrimesLog;
import com.google.android.libraries.performance.primes.transmitter.MetricTransmitter;
import com.google.android.libraries.stitch.util.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Provider;
import logs.proto.wireless.performance.mobile.SystemHealthProto;

/* loaded from: classes.dex */
public final class CompositeTransmitterProvider implements Provider<MetricTransmitter> {
    private final Supplier<Provider<MetricTransmitter>> metricTransmitterSetProviderLazySupplier;

    private CompositeTransmitterProvider(final List<Provider<MetricTransmitter>> providers, final List<MetricTransmitter> transmitters, final Provider<Set<MetricTransmitter>> metricTransmitterSetProvider) {
        this.metricTransmitterSetProviderLazySupplier = Suppliers.memoize(new Supplier(providers, transmitters, metricTransmitterSetProvider) { // from class: com.google.android.libraries.performance.primes.transmitter.impl.CompositeTransmitterProvider$$Lambda$0
            private final List arg$1;
            private final List arg$2;
            private final Provider arg$3;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = providers;
                this.arg$2 = transmitters;
                this.arg$3 = metricTransmitterSetProvider;
            }

            @Override // com.google.common.base.Supplier
            public Object get() {
                return CompositeTransmitterProvider.lambda$new$1$CompositeTransmitterProvider(this.arg$1, this.arg$2, this.arg$3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Provider lambda$new$1$CompositeTransmitterProvider(List list, List list2, final Provider provider) {
        final ArrayList arrayList = new ArrayList(list.size() + list2.size());
        arrayList.addAll(list);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Supplier ofInstance = Suppliers.ofInstance((MetricTransmitter) it.next());
            ofInstance.getClass();
            arrayList.add(CompositeTransmitterProvider$$Lambda$1.get$Lambda(ofInstance));
        }
        return new Provider(arrayList, provider) { // from class: com.google.android.libraries.performance.primes.transmitter.impl.CompositeTransmitterProvider$$Lambda$2
            private final List arg$1;
            private final Provider arg$2;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = arrayList;
                this.arg$2 = provider;
            }

            @Override // javax.inject.Provider
            public Object get() {
                return CompositeTransmitterProvider.lambda$new$0$CompositeTransmitterProvider(this.arg$1, this.arg$2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ MetricTransmitter lambda$new$0$CompositeTransmitterProvider(List list, Provider provider) {
        return new CompositeTransmitter(list, provider);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // javax.inject.Provider
    public MetricTransmitter get() {
        return this.metricTransmitterSetProviderLazySupplier.get().get();
    }

    @Deprecated
    public MetricTransmitter getTransmitter() {
        return get();
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    /* loaded from: classes.dex */
    public static class Builder {
        private Provider<Set<MetricTransmitter>> metricTransmitterSetProvider;
        private final List<Provider<MetricTransmitter>> providers;
        private final List<MetricTransmitter> transmitters;

        private Builder() {
            this.providers = new ArrayList();
            this.transmitters = new ArrayList();
        }

        @Deprecated
        public Builder addTransmitters(Iterable<? extends MetricTransmitter> transmitters) {
            for (MetricTransmitter metricTransmitter : transmitters) {
                Preconditions.checkNotNull(metricTransmitter);
                this.transmitters.add(metricTransmitter);
            }
            return this;
        }

        public CompositeTransmitterProvider build() {
            Preconditions.checkState((this.providers.isEmpty() && this.transmitters.isEmpty() && this.metricTransmitterSetProvider == null) ? false : true);
            return new CompositeTransmitterProvider(this.providers, this.transmitters, this.metricTransmitterSetProvider);
        }
    }

    /* loaded from: classes.dex */
    public static final class CompositeTransmitter implements MetricTransmitter {
        private final Provider<Set<MetricTransmitter>> metricTransmitterSetProvider;
        private final List<Provider<MetricTransmitter>> transmitters;

        CompositeTransmitter(Collection<Provider<MetricTransmitter>> transmitters, Provider<Set<MetricTransmitter>> metricTransmitterSetProvider) {
            this.transmitters = new ArrayList(transmitters);
            this.metricTransmitterSetProvider = metricTransmitterSetProvider;
        }

        @Override // com.google.android.libraries.performance.primes.transmitter.MetricTransmitter
        public void send(SystemHealthProto.SystemHealthMetric message) {
            RuntimeException runtimeException = null;
            for (Provider<MetricTransmitter> provider : this.transmitters) {
                try {
                    provider.get().send(message);
                } catch (RuntimeException e) {
                    PrimesLog.w("CompositeTransmitter", "One transmitter failed to send message", e, new Object[0]);
                    if (runtimeException == null) {
                        runtimeException = e;
                    } else if (Build.VERSION.SDK_INT >= 19) {
                        ThrowableExtension.addSuppressed(runtimeException, e);
                    }
                }
            }
            Provider<Set<MetricTransmitter>> provider2 = this.metricTransmitterSetProvider;
            if (provider2 != null) {
                for (MetricTransmitter metricTransmitter : provider2.get()) {
                    try {
                        metricTransmitter.send(message);
                    } catch (RuntimeException e2) {
                        PrimesLog.w("CompositeTransmitter", "One transmitter failed to send message", e2, new Object[0]);
                        if (runtimeException == null) {
                            runtimeException = e2;
                        } else if (Build.VERSION.SDK_INT >= 19) {
                            ThrowableExtension.addSuppressed(runtimeException, e2);
                        }
                    }
                }
            }
            if (runtimeException != null) {
                throw runtimeException;
            }
        }
    }
}
