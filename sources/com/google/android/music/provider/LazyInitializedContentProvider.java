package com.google.android.music.provider;

import android.content.ContentValues;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import com.google.android.music.lifecycle.LifecycleLoggedContentProvider;
import com.google.android.music.log.Log;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* loaded from: classes2.dex */
public abstract class LazyInitializedContentProvider extends LifecycleLoggedContentProvider {
    private static final Handler mainHandler = new Handler(Looper.getMainLooper());
    private volatile boolean mInitialized;

    protected abstract int deleteImpl(Uri uri, String selection, String[] selectionArgs);

    protected abstract String getTypeImpl(Uri uri);

    protected abstract void initialize();

    protected abstract Uri insertImpl(Uri uri, ContentValues values);

    protected abstract Cursor queryImpl(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder);

    protected abstract int updateImpl(Uri uri, ContentValues values, String selection, String[] selectionArgs);

    @Override // com.google.android.music.lifecycle.LifecycleLoggedContentProvider, android.content.ContentProvider
    public final boolean onCreate() {
        super.onCreate();
        return true;
    }

    protected final void ensureInitialized() {
        if (this.mInitialized) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runInitialize();
            return;
        }
        FutureTask futureTask = new FutureTask(new Runnable() { // from class: com.google.android.music.provider.LazyInitializedContentProvider.1
            @Override // java.lang.Runnable
            public void run() {
                LazyInitializedContentProvider.this.runInitialize();
            }
        }, null);
        mainHandler.post(futureTask);
        try {
            futureTask.get();
        } catch (InterruptedException e) {
            Log.e("LazyContentProvider", "InterruptedException waiting for initialization", e);
            Thread.currentThread().interrupt();
        } catch (ExecutionException e2) {
            Log.e("LazyContentProvider", "ExecutionException waiting for initialization", e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void runInitialize() {
        if (this.mInitialized) {
            return;
        }
        logLifecycleEvent("initializing");
        initialize();
        this.mInitialized = true;
    }

    @Override // android.content.ContentProvider, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        ensureInitialized();
        onConfigurationChangedImpl(newConfig);
    }

    protected void onConfigurationChangedImpl(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
    }

    @Override // android.content.ContentProvider, android.content.ComponentCallbacks
    public final void onLowMemory() {
        if (this.mInitialized) {
            onLowMemoryImpl();
        }
    }

    protected void onLowMemoryImpl() {
        super.onLowMemory();
    }

    @Override // android.content.ContentProvider, android.content.ComponentCallbacks2
    public final void onTrimMemory(int level) {
        if (this.mInitialized) {
            onTrimMemoryImpl(level);
        }
        super.onTrimMemory(level);
    }

    protected void onTrimMemoryImpl(int level) {
        super.onTrimMemory(level);
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder, CancellationSignal cancellationSignal) {
        ensureInitialized();
        return queryImpl(uri, projection, selection, selectionArgs, sortOrder, cancellationSignal);
    }

    protected Cursor queryImpl(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder, CancellationSignal cancellationSignal) {
        return super.query(uri, projection, selection, selectionArgs, sortOrder, cancellationSignal);
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] projection, Bundle queryArgs, CancellationSignal cancellationSignal) {
        ensureInitialized();
        return queryImpl(uri, projection, queryArgs, cancellationSignal);
    }

    protected Cursor queryImpl(Uri uri, String[] projection, Bundle queryArgs, CancellationSignal cancellationSignal) {
        return super.query(uri, projection, queryArgs, cancellationSignal);
    }

    @Override // android.content.ContentProvider
    public final Uri canonicalize(Uri url) {
        ensureInitialized();
        return canonicalizeImpl(url);
    }

    protected Uri canonicalizeImpl(Uri url) {
        return super.canonicalize(url);
    }

    @Override // android.content.ContentProvider
    public final Uri uncanonicalize(Uri url) {
        ensureInitialized();
        return uncanonicalizeImpl(url);
    }

    protected Uri uncanonicalizeImpl(Uri url) {
        return super.uncanonicalize(url);
    }

    @Override // android.content.ContentProvider
    public final boolean refresh(Uri uri, Bundle args, CancellationSignal cancellationSignal) {
        ensureInitialized();
        return refreshImpl(uri, args, cancellationSignal);
    }

    protected boolean refreshImpl(Uri uri, Bundle args, CancellationSignal cancellationSignal) {
        return super.refresh(uri, args, cancellationSignal);
    }

    @Override // android.content.ContentProvider
    public final ParcelFileDescriptor openFile(Uri uri, String mode) throws FileNotFoundException {
        ensureInitialized();
        return openFileImpl(uri, mode);
    }

    protected ParcelFileDescriptor openFileImpl(Uri uri, String mode) throws FileNotFoundException {
        return super.openFile(uri, mode);
    }

    @Override // android.content.ContentProvider
    public final ParcelFileDescriptor openFile(Uri uri, String mode, CancellationSignal signal) throws FileNotFoundException {
        ensureInitialized();
        return openFileImpl(uri, mode, signal);
    }

    protected ParcelFileDescriptor openFileImpl(Uri uri, String mode, CancellationSignal signal) throws FileNotFoundException {
        return super.openFile(uri, mode, signal);
    }

    @Override // android.content.ContentProvider
    public final AssetFileDescriptor openAssetFile(Uri uri, String mode) throws FileNotFoundException {
        ensureInitialized();
        return openAssetFileImpl(uri, mode);
    }

    protected AssetFileDescriptor openAssetFileImpl(Uri uri, String mode) throws FileNotFoundException {
        return super.openAssetFile(uri, mode);
    }

    @Override // android.content.ContentProvider
    public final AssetFileDescriptor openAssetFile(Uri uri, String mode, CancellationSignal signal) throws FileNotFoundException {
        ensureInitialized();
        return openAssetFileImpl(uri, mode, signal);
    }

    protected AssetFileDescriptor openAssetFileImpl(Uri uri, String mode, CancellationSignal signal) throws FileNotFoundException {
        return super.openAssetFile(uri, mode, signal);
    }

    @Override // android.content.ContentProvider
    public final String[] getStreamTypes(Uri uri, String mimeTypeFilter) {
        ensureInitialized();
        return getStreamTypesImpl(uri, mimeTypeFilter);
    }

    protected String[] getStreamTypesImpl(Uri uri, String mimeTypeFilter) {
        return super.getStreamTypes(uri, mimeTypeFilter);
    }

    @Override // android.content.ContentProvider
    public final Bundle call(String method, String arg, Bundle extras) {
        ensureInitialized();
        return callImpl(method, arg, extras);
    }

    protected Bundle callImpl(String method, String arg, Bundle extras) {
        return super.call(method, arg, extras);
    }

    @Override // android.content.ContentProvider
    public final void shutdown() {
        if (this.mInitialized) {
            shutdownImpl();
        }
    }

    protected void shutdownImpl() {
        super.shutdown();
    }

    @Override // android.content.ContentProvider
    public final void dump(FileDescriptor fd, PrintWriter writer, String[] args) {
        ensureInitialized();
        dumpImpl(fd, writer, args);
    }

    protected void dumpImpl(FileDescriptor fd, PrintWriter writer, String[] args) {
        super.dump(fd, writer, args);
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        ensureInitialized();
        return queryImpl(uri, projection, selection, selectionArgs, sortOrder);
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        ensureInitialized();
        return getTypeImpl(uri);
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues values) {
        ensureInitialized();
        return insertImpl(uri, values);
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String selection, String[] selectionArgs) {
        ensureInitialized();
        return deleteImpl(uri, selection, selectionArgs);
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        ensureInitialized();
        return updateImpl(uri, values, selection, selectionArgs);
    }
}
