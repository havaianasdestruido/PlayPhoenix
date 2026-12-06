package com.google.common.util.concurrent;

import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public interface ListeningExecutorService extends ExecutorService {
    @Override // java.util.concurrent.ExecutorService, com.google.common.util.concurrent.ListeningExecutorService
    ListenableFuture<?> submit(Runnable runnable);
}
