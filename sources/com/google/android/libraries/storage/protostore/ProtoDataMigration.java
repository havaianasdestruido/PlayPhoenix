package com.google.android.libraries.storage.protostore;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.protobuf.MessageLite;

/* loaded from: classes.dex */
public interface ProtoDataMigration<T extends MessageLite> {
    ListenableFuture<?> cleanup();

    ListenableFuture<T> migrate(T t);

    ListenableFuture<Boolean> shouldMigrate();
}
