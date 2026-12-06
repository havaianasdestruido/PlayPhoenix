package com.google.android.libraries.storage.salt;

import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes.dex */
public interface SaltPersister {
    ListenableFuture<String> get();
}
