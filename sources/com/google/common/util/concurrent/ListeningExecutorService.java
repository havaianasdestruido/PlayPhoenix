package com.google.common.util.concurrent;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* loaded from: classes2.dex */
public interface ListeningExecutorService extends ExecutorService {
    @Override // java.util.concurrent.ExecutorService
    ListenableFuture<?> submit(Runnable task);

    @Override // java.util.concurrent.ExecutorService
    <T> ListenableFuture<T> submit(Runnable task, T result);

    @Override // java.util.concurrent.ExecutorService
    <T> ListenableFuture<T> submit(Callable<T> task);
}
