package com.google.android.music.download.cache;

import android.content.Context;
import com.google.android.music.store.Store;

/* loaded from: classes.dex */
abstract class BaseDeletionStrategy implements DeletionStrategy {
    private final Context mContext;
    private final FileSystem mFileSystem;
    private final Store mStore;

    /* JADX INFO: Access modifiers changed from: protected */
    public BaseDeletionStrategy(Context context, FileSystem fileSystem, Store store) {
        this.mContext = context;
        this.mStore = store;
        this.mFileSystem = fileSystem;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Context getContext() {
        return this.mContext;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Store getStore() {
        return this.mStore;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public FileSystem getFileSystem() {
        return this.mFileSystem;
    }
}
