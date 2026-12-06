package com.google.android.libraries.storage.protostore.handlers;

import com.google.android.libraries.storage.protostore.IOExceptionHandler;
import com.google.android.libraries.storage.protostore.IOExceptionHandlerApi;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;

/* loaded from: classes.dex */
public final class NoOpIOExceptionHandler<T> extends IOExceptionHandler<T> {
    private static final NoOpIOExceptionHandler INSTANCE = new NoOpIOExceptionHandler();

    private NoOpIOExceptionHandler() {
    }

    public static final <T> NoOpIOExceptionHandler<T> getInstance() {
        return INSTANCE;
    }

    @Override // com.google.android.libraries.storage.protostore.IOExceptionHandler
    public ListenableFuture<Void> handleReadException(IOException iOException, IOExceptionHandlerApi<T> iOExceptionHandlerApi) {
        return Futures.immediateFailedFuture(iOException);
    }
}
