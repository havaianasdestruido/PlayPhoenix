package com.google.android.libraries.phenotype.client.stable;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final /* synthetic */ class AccountRemovedBroadcastReceiver$$Lambda$1 implements ThreadFactory {
    static final ThreadFactory $instance = new AccountRemovedBroadcastReceiver$$Lambda$1();

    private AccountRemovedBroadcastReceiver$$Lambda$1() {
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return AccountRemovedBroadcastReceiver.lambda$getExecutor$1$AccountRemovedBroadcastReceiver(runnable);
    }
}
