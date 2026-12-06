package com.google.android.libraries.storage.protostore;

import com.google.android.libraries.storage.file.SynchronousFileStorage;
import com.google.protobuf.MessageLite;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public abstract class XDataStoreVariantFactory {
    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract <T extends MessageLite> XDataStoreVariant<T> create(ProtoDataStoreConfig<T> protoDataStoreConfig, String str, Executor executor, SynchronousFileStorage synchronousFileStorage, LibraryRestricted libraryRestricted);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract String id(LibraryRestricted libraryRestricted);

    /* JADX INFO: Access modifiers changed from: package-private */
    public <T extends MessageLite> void postCreate(ProtoDataStoreConfig<T> protoDataStoreConfig, XDataStoreVariant<T> xDataStoreVariant, ProtoDataStore<T> protoDataStore, LibraryRestricted libraryRestricted) {
    }
}
