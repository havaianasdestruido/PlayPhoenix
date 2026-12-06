package com.google.android.libraries.bind.async;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
final /* synthetic */ class AsyncUtil$$Lambda$1 implements Executor {
    static final Executor $instance = new AsyncUtil$$Lambda$1();

    private AsyncUtil$$Lambda$1() {
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }
}
