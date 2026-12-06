package com.google.android.libraries.phenotype.client.stable;

import android.content.BroadcastReceiver;

/* loaded from: classes.dex */
final /* synthetic */ class PhenotypeUpdateBackgroundBroadcastReceiver$$Lambda$2 implements Runnable {
    private final BroadcastReceiver.PendingResult arg$1;

    private PhenotypeUpdateBackgroundBroadcastReceiver$$Lambda$2(BroadcastReceiver.PendingResult pendingResult) {
        this.arg$1 = pendingResult;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Runnable get$Lambda(BroadcastReceiver.PendingResult pendingResult) {
        return new PhenotypeUpdateBackgroundBroadcastReceiver$$Lambda$2(pendingResult);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.arg$1.finish();
    }
}
