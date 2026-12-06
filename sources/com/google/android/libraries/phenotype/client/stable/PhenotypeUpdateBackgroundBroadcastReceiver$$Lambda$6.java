package com.google.android.libraries.phenotype.client.stable;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final /* synthetic */ class PhenotypeUpdateBackgroundBroadcastReceiver$$Lambda$6 implements ThreadFactory {
    static final ThreadFactory $instance = new PhenotypeUpdateBackgroundBroadcastReceiver$$Lambda$6();

    private PhenotypeUpdateBackgroundBroadcastReceiver$$Lambda$6() {
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return PhenotypeUpdateBackgroundBroadcastReceiver.lambda$static$0$PhenotypeUpdateBackgroundBroadcastReceiver(runnable);
    }
}
