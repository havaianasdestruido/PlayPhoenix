package com.google.android.libraries.phenotype.client;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final /* synthetic */ class PhenotypeContext$$Lambda$2 implements ThreadFactory {
    static final ThreadFactory $instance = new PhenotypeContext$$Lambda$2();

    private PhenotypeContext$$Lambda$2() {
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return PhenotypeContext.lambda$static$0$PhenotypeContext(runnable);
    }
}
