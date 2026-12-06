package com.google.android.libraries.storage.protostore;

import com.google.common.util.concurrent.AsyncFunction;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public interface InitializerApi<T> {
    ListenableFuture<Void> updateDataAsync(AsyncFunction<? super T, T> asyncFunction, Executor executor);
}
