package com.google.android.libraries.performance.primes.transmitter.impl;

import com.google.common.base.Supplier;
import javax.inject.Provider;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final /* synthetic */ class CompositeTransmitterProvider$$Lambda$1 implements Provider {
    private final Supplier arg$1;

    private CompositeTransmitterProvider$$Lambda$1(Supplier supplier) {
        this.arg$1 = supplier;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Provider get$Lambda(Supplier supplier) {
        return new CompositeTransmitterProvider$$Lambda$1(supplier);
    }

    @Override // javax.inject.Provider
    public Object get() {
        return this.arg$1.get();
    }
}
