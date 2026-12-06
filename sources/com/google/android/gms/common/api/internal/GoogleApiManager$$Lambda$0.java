package com.google.android.gms.common.api.internal;

import android.os.Handler;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
final /* synthetic */ class GoogleApiManager$$Lambda$0 implements Executor {
    private final Handler arg$1;

    private GoogleApiManager$$Lambda$0(Handler handler) {
        this.arg$1 = handler;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Executor get$Lambda(Handler handler) {
        return new GoogleApiManager$$Lambda$0(handler);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.arg$1.post(runnable);
    }
}
