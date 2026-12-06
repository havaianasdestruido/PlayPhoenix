package com.google.android.libraries.storage.protostore;

import android.net.Uri;
import android.os.Build;
import com.google.android.libraries.storage.file.Behavior;
import com.google.android.libraries.storage.file.SynchronousFileStorage;
import com.google.android.libraries.storage.file.behaviors.SyncingBehavior;
import com.google.android.libraries.storage.file.common.FileStorageUnavailableException;
import com.google.android.libraries.storage.file.openers.ReadStreamOpener;
import com.google.android.libraries.storage.file.openers.WriteStreamOpener;
import com.google.android.libraries.storage.protostore.XDataStoreVariant;
import com.google.android.libraries.storage.protostore.common.FileDiagnostics;
import com.google.android.libraries.storage.protostore.common.Uris;
import com.google.android.libraries.storage.protostore.serializers.ProtoSerializer;
import com.google.apps.tiktok.tracing.LibraryTracing;
import com.google.apps.tiktok.tracing.SpanEndSignal;
import com.google.apps.tiktok.tracing.TracePropagation;
import com.google.apps.tiktok.tracing.TracingRestricted;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.AsyncCallable;
import com.google.common.util.concurrent.AsyncFunction;
import com.google.common.util.concurrent.ExecutionSequencer;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.MessageLite;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class SingleProcProtoDataStore<T> implements XDataStoreVariant<T> {
    private final ListenableFuture<Uri> fileFuture;
    private final IOExceptionHandler<T> ioExceptionHandler;
    private final Executor ioExecutor;
    private final LibraryTracing libraryTracing;
    private final Serializer<T> serializer;
    private final SynchronousFileStorage storage;
    private final String tracingName;
    private final Object lock = new Object();
    private final ExecutionSequencer futureSerializer = ExecutionSequencer.create();
    private ListenableFuture<T> cachedData = null;
    private ListenableXDataStore$Listener listener = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class Factory extends XDataStoreVariantFactory {
        private static final XDataStoreVariantFactory INSTANCE = new Factory();

        private Factory() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Type inference failed for: r0v0, types: [com.google.protobuf.MessageLite] */
        @Override // com.google.android.libraries.storage.protostore.XDataStoreVariantFactory
        public <T extends MessageLite> SingleProcProtoDataStore<T> create(ProtoDataStoreConfig<T> protoDataStoreConfig, String str, Executor executor, SynchronousFileStorage synchronousFileStorage, LibraryRestricted libraryRestricted) {
            Preconditions.checkNotNull(libraryRestricted);
            return new SingleProcProtoDataStore<>(str, Futures.immediateFuture(protoDataStoreConfig.uri()), ProtoSerializer.create(protoDataStoreConfig.schema(), protoDataStoreConfig.useGeneratedExtensionRegistry() ? ExtensionRegistryLite.getGeneratedRegistry() : ExtensionRegistryLite.getEmptyRegistry()), executor, synchronousFileStorage, protoDataStoreConfig.handler(), protoDataStoreConfig.enableTracing() ? LibraryTracing.createForTikTok() : LibraryTracing.createForNonTikTok());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.libraries.storage.protostore.XDataStoreVariantFactory
        public String id(LibraryRestricted libraryRestricted) {
            Preconditions.checkNotNull(libraryRestricted);
            return "singleproc";
        }
    }

    /* loaded from: classes.dex */
    final class SingleProcIOExceptionHandlerApi<T> implements IOExceptionHandlerApi<T> {
        private final SingleProcProtoDataStore<T> store;

        private SingleProcIOExceptionHandlerApi(SingleProcProtoDataStore<T> singleProcProtoDataStore) {
            this.store = singleProcProtoDataStore;
        }

        @Override // com.google.android.libraries.storage.protostore.IOExceptionHandlerApi
        public ListenableFuture<Void> replaceData(ListenableFuture<T> listenableFuture) {
            return this.store.replaceData(listenableFuture);
        }
    }

    SingleProcProtoDataStore(String str, ListenableFuture<Uri> listenableFuture, Serializer<T> serializer, Executor executor, SynchronousFileStorage synchronousFileStorage, IOExceptionHandler<T> iOExceptionHandler, LibraryTracing libraryTracing) {
        this.tracingName = str;
        this.fileFuture = Futures.nonCancellationPropagating(listenableFuture);
        this.serializer = serializer;
        this.ioExecutor = MoreExecutors.newSequentialExecutor(executor);
        this.storage = synchronousFileStorage;
        this.ioExceptionHandler = iOExceptionHandler;
        this.libraryTracing = libraryTracing;
    }

    private void addCallbackIfListenerPresent(ListenableFuture<Void> listenableFuture) {
        synchronized (this.lock) {
            final ListenableXDataStore$Listener listenableXDataStore$Listener = this.listener;
            if (listenableXDataStore$Listener != null) {
                Futures.addCallback(listenableFuture, new FutureCallback<Object>(this) { // from class: com.google.android.libraries.storage.protostore.SingleProcProtoDataStore.1
                    @Override // com.google.common.util.concurrent.FutureCallback
                    public void onFailure(Throwable th) {
                    }

                    @Override // com.google.common.util.concurrent.FutureCallback
                    public void onSuccess(Object obj) {
                        listenableXDataStore$Listener.tickle(null);
                    }
                }, MoreExecutors.directExecutor());
            }
        }
    }

    public static XDataStoreVariantFactory factory() {
        return Factory.INSTANCE;
    }

    private ListenableFuture<T> getCachedIfSuccessful(ListenableFuture<T> listenableFuture) {
        return Futures.transformAsync(listenableFuture, new AsyncFunction(this) { // from class: com.google.android.libraries.storage.protostore.SingleProcProtoDataStore$$Lambda$2
            private final SingleProcProtoDataStore arg$1;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = this;
            }

            @Override // com.google.common.util.concurrent.AsyncFunction
            public ListenableFuture apply(Object obj) {
                return this.arg$1.lambda$getCachedIfSuccessful$2$SingleProcProtoDataStore(obj);
            }
        }, MoreExecutors.directExecutor());
    }

    private ListenableFuture<T> handleReadException(IOException iOException, IOExceptionHandlerApi<T> iOExceptionHandlerApi) {
        return ((iOException instanceof FileStorageUnavailableException) || (iOException.getCause() instanceof FileStorageUnavailableException)) ? Futures.immediateFailedFuture(iOException) : Futures.transformAsync(this.ioExceptionHandler.handleReadException(iOException, iOExceptionHandlerApi), TracePropagation.propagateAsyncFunction(new AsyncFunction(this) { // from class: com.google.android.libraries.storage.protostore.SingleProcProtoDataStore$$Lambda$6
            private final SingleProcProtoDataStore arg$1;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = this;
            }

            @Override // com.google.common.util.concurrent.AsyncFunction
            public ListenableFuture apply(Object obj) {
                return this.arg$1.lambda$handleReadException$6$SingleProcProtoDataStore((Void) obj);
            }
        }), this.ioExecutor);
    }

    private ListenableFuture<Void> lazyWriteData(final ListenableFuture<T> listenableFuture, final ListenableFuture<T> listenableFuture2) {
        return Futures.transformAsync(listenableFuture2, TracePropagation.propagateAsyncFunction(new AsyncFunction(this, listenableFuture, listenableFuture2) { // from class: com.google.android.libraries.storage.protostore.SingleProcProtoDataStore$$Lambda$4
            private final SingleProcProtoDataStore arg$1;
            private final ListenableFuture arg$2;
            private final ListenableFuture arg$3;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = this;
                this.arg$2 = listenableFuture;
                this.arg$3 = listenableFuture2;
            }

            @Override // com.google.common.util.concurrent.AsyncFunction
            public ListenableFuture apply(Object obj) {
                return this.arg$1.lambda$lazyWriteData$4$SingleProcProtoDataStore(this.arg$2, this.arg$3, obj);
            }
        }), MoreExecutors.directExecutor());
    }

    private ListenableFuture<Void> migrateBackup(ListenableFuture<Uri> listenableFuture) {
        return Futures.transformAsync(listenableFuture, TracePropagation.propagateAsyncFunction(new AsyncFunction(this) { // from class: com.google.android.libraries.storage.protostore.SingleProcProtoDataStore$$Lambda$8
            private final SingleProcProtoDataStore arg$1;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = this;
            }

            @Override // com.google.common.util.concurrent.AsyncFunction
            public ListenableFuture apply(Object obj) {
                return this.arg$1.lambda$migrateBackup$8$SingleProcProtoDataStore((Uri) obj);
            }
        }), this.ioExecutor);
    }

    private ListenableFuture<T> populateAndGetCachedData() {
        ListenableFuture<T> listenableFuture;
        synchronized (this.lock) {
            ListenableFuture<T> listenableFuture2 = this.cachedData;
            if (listenableFuture2 != null && listenableFuture2.isDone()) {
                try {
                    Futures.getDone(this.cachedData);
                } catch (ExecutionException e) {
                    this.cachedData = null;
                }
            }
            if (this.cachedData == null) {
                this.cachedData = readData();
            }
            listenableFuture = this.cachedData;
        }
        return listenableFuture;
    }

    private ListenableFuture<T> readData() {
        return Futures.nonCancellationPropagating(this.futureSerializer.submitAsync(TracePropagation.propagateAsyncCallable(new AsyncCallable(this) { // from class: com.google.android.libraries.storage.protostore.SingleProcProtoDataStore$$Lambda$3
            private final SingleProcProtoDataStore arg$1;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = this;
            }

            @Override // com.google.common.util.concurrent.AsyncCallable
            public ListenableFuture call() {
                return this.arg$1.lambda$readData$3$SingleProcProtoDataStore();
            }
        }), this.ioExecutor));
    }

    private T readDataSync(Uri uri) {
        try {
            try {
                LibraryTracing libraryTracing = this.libraryTracing;
                String valueOf = String.valueOf(this.tracingName);
                SpanEndSignal beginSpan = libraryTracing.beginSpan(valueOf.length() != 0 ? "Read ".concat(valueOf) : new String("Read "), TracingRestricted.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS);
                try {
                    InputStream inputStream = (InputStream) this.storage.open(uri, ReadStreamOpener.create(), new Behavior[0]);
                    T readFrom = this.serializer.readFrom(inputStream);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (beginSpan != null) {
                        beginSpan.close();
                    }
                    return readFrom;
                } catch (Throwable th) {
                    if (beginSpan != null) {
                        try {
                            beginSpan.close();
                        } catch (Throwable th2) {
                            ThrowableExtension.addSuppressed(th, th2);
                        }
                    }
                    throw th;
                }
            } catch (FileNotFoundException e) {
                if (this.storage.exists(uri)) {
                    throw e;
                }
                return this.serializer.defaultValue();
            }
        } catch (IOException e2) {
            throw FileDiagnostics.attachFileDebugInfoV1(this.storage, uri, e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ListenableFuture<Void> replaceData(ListenableFuture<T> listenableFuture) {
        return Futures.transformAsync(listenableFuture, TracePropagation.propagateAsyncFunction(new AsyncFunction(this) { // from class: com.google.android.libraries.storage.protostore.SingleProcProtoDataStore$$Lambda$7
            private final SingleProcProtoDataStore arg$1;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = this;
            }

            @Override // com.google.common.util.concurrent.AsyncFunction
            public ListenableFuture apply(Object obj) {
                return this.arg$1.lambda$replaceData$7$SingleProcProtoDataStore(obj);
            }
        }), this.ioExecutor);
    }

    private ListenableFuture<Void> writeData(final ListenableFuture<T> listenableFuture) {
        ListenableFuture<Void> transformAsync = Futures.transformAsync(listenableFuture, TracePropagation.propagateAsyncFunction(new AsyncFunction(this, listenableFuture) { // from class: com.google.android.libraries.storage.protostore.SingleProcProtoDataStore$$Lambda$5
            private final SingleProcProtoDataStore arg$1;
            private final ListenableFuture arg$2;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = this;
                this.arg$2 = listenableFuture;
            }

            @Override // com.google.common.util.concurrent.AsyncFunction
            public ListenableFuture apply(Object obj) {
                return this.arg$1.lambda$writeData$5$SingleProcProtoDataStore(this.arg$2, obj);
            }
        }), this.ioExecutor);
        addCallbackIfListenerPresent(transformAsync);
        return transformAsync;
    }

    private void writeDataSync(Uri uri, T t) {
        Uri addSuffix = Uris.addSuffix(uri, ".tmp");
        try {
            LibraryTracing libraryTracing = this.libraryTracing;
            String valueOf = String.valueOf(this.tracingName);
            SpanEndSignal beginSpan = libraryTracing.beginSpan(valueOf.length() != 0 ? "Write ".concat(valueOf) : new String("Write "), TracingRestricted.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS);
            SyncingBehavior syncingBehavior = new SyncingBehavior();
            try {
                OutputStream outputStream = (OutputStream) this.storage.open(addSuffix, WriteStreamOpener.create(), syncingBehavior);
                try {
                    this.serializer.writeTo(t, outputStream);
                    syncingBehavior.sync();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    if (beginSpan != null) {
                        beginSpan.close();
                    }
                    this.storage.rename(addSuffix, uri);
                } catch (Throwable th) {
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (Throwable th2) {
                            ThrowableExtension.addSuppressed(th, th2);
                        }
                    }
                    throw th;
                }
            } catch (IOException e) {
                throw FileDiagnostics.attachFileDebugInfoV1(this.storage, uri, e);
            }
        } catch (IOException e2) {
            if (this.storage.exists(addSuffix)) {
                try {
                    this.storage.deleteFile(addSuffix);
                } catch (IOException e3) {
                    if (Build.VERSION.SDK_INT >= 19) {
                        ThrowableExtension.addSuppressed(e2, e3);
                    }
                }
            }
            throw e2;
        }
    }

    @Override // com.google.android.libraries.storage.protostore.XDataStoreVariant
    public AsyncCallable<Void> getInitializer() {
        return new AsyncCallable(this) { // from class: com.google.android.libraries.storage.protostore.SingleProcProtoDataStore$$Lambda$0
            private final SingleProcProtoDataStore arg$1;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = this;
            }

            @Override // com.google.common.util.concurrent.AsyncCallable
            public ListenableFuture call() {
                return this.arg$1.lambda$getInitializer$0$SingleProcProtoDataStore();
            }
        };
    }

    @Override // com.google.android.libraries.storage.protostore.XDataStoreVariant
    public String getTracingName() {
        return this.tracingName;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture lambda$getCachedIfSuccessful$2$SingleProcProtoDataStore(Object obj) {
        ListenableFuture<T> listenableFuture;
        synchronized (this.lock) {
            listenableFuture = this.cachedData;
        }
        return listenableFuture;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture lambda$getInitializer$0$SingleProcProtoDataStore() {
        return Futures.nonCancellationPropagating(migrateBackup(this.fileFuture));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture lambda$handleReadException$6$SingleProcProtoDataStore(Void r1) {
        return Futures.immediateFuture(readDataSync((Uri) Futures.getDone(this.fileFuture)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture lambda$lazyWriteData$4$SingleProcProtoDataStore(ListenableFuture listenableFuture, ListenableFuture listenableFuture2, Object obj) {
        return Futures.getDone(listenableFuture).equals(Futures.getDone(listenableFuture2)) ? Futures.immediateVoidFuture() : writeData(listenableFuture2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture lambda$migrateBackup$8$SingleProcProtoDataStore(Uri uri) {
        Uri addSuffix = Uris.addSuffix(uri, ".bak");
        try {
            if (this.storage.exists(addSuffix)) {
                this.storage.rename(addSuffix, uri);
            }
            return Futures.immediateVoidFuture();
        } catch (IOException e) {
            return Futures.immediateFailedFuture(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture lambda$readData$3$SingleProcProtoDataStore() {
        try {
            return Futures.immediateFuture(readDataSync((Uri) Futures.getDone(this.fileFuture)));
        } catch (IOException e) {
            return handleReadException(e, new SingleProcIOExceptionHandlerApi());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ ListenableFuture lambda$replaceData$7$SingleProcProtoDataStore(Object obj) {
        writeDataSync((Uri) Futures.getDone(this.fileFuture), obj);
        return Futures.immediateVoidFuture();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ ListenableFuture lambda$update$1$SingleProcProtoDataStore(ListenableFuture listenableFuture, AsyncFunction asyncFunction, Executor executor) {
        ListenableFuture<T> cachedIfSuccessful = getCachedIfSuccessful(listenableFuture);
        return lazyWriteData(cachedIfSuccessful, Futures.transformAsync(cachedIfSuccessful, asyncFunction, executor));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ ListenableFuture lambda$writeData$5$SingleProcProtoDataStore(ListenableFuture listenableFuture, Object obj) {
        writeDataSync((Uri) Futures.getDone(this.fileFuture), obj);
        synchronized (this.lock) {
            this.cachedData = listenableFuture;
        }
        return Futures.immediateVoidFuture();
    }

    @Override // com.google.android.libraries.storage.protostore.XDataStoreVariant
    public ListenableFuture<T> read(XDataStoreVariant.ReadParam readParam) {
        return populateAndGetCachedData();
    }

    @Override // com.google.android.libraries.storage.protostore.XDataStoreVariant
    public ListenableFuture<Void> update(final AsyncFunction<? super T, T> asyncFunction, final Executor executor) {
        final ListenableFuture<T> populateAndGetCachedData = populateAndGetCachedData();
        return this.futureSerializer.submitAsync(TracePropagation.propagateAsyncCallable(new AsyncCallable(this, populateAndGetCachedData, asyncFunction, executor) { // from class: com.google.android.libraries.storage.protostore.SingleProcProtoDataStore$$Lambda$1
            private final SingleProcProtoDataStore arg$1;
            private final ListenableFuture arg$2;
            private final AsyncFunction arg$3;
            private final Executor arg$4;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = this;
                this.arg$2 = populateAndGetCachedData;
                this.arg$3 = asyncFunction;
                this.arg$4 = executor;
            }

            @Override // com.google.common.util.concurrent.AsyncCallable
            public ListenableFuture call() {
                return this.arg$1.lambda$update$1$SingleProcProtoDataStore(this.arg$2, this.arg$3, this.arg$4);
            }
        }), MoreExecutors.directExecutor());
    }
}
