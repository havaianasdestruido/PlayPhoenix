package com.google.android.libraries.bind.async;

import android.os.Handler;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
final /* synthetic */ class AsyncUtil$$Lambda$0 implements Executor {
    private final Handler arg$1;

    private AsyncUtil$$Lambda$0(Handler handler) {
        this.arg$1 = handler;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Executor get$Lambda(Handler handler) {
        return new AsyncUtil$$Lambda$0(handler);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.arg$1.post(runnable);
    }
}
