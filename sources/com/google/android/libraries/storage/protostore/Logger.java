package com.google.android.libraries.storage.protostore;

import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes.dex */
public interface Logger {
    void logGetData(ListenableFuture<String> listenableFuture);

    void logUpdateData(ListenableFuture<String> listenableFuture);
}
