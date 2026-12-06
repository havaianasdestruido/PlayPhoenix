package com.google.android.music.provider.framework.loader;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.os.OperationCanceledException;
import android.support.v4.content.AsyncTaskLoader;
import com.google.android.music.log.Log;
import com.google.android.music.utils.IOUtils;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;

/* loaded from: classes2.dex */
public class ContentProviderFileLoader<T> extends AsyncTaskLoader<T> {
    private CancellationSignal mCancellationSignal;
    private ContentProviderFileLoader<T>.ForceLoadContentObserver mObserver;
    private Parser<T> mParser;
    private T mResult;
    private Uri mUri;

    /* loaded from: classes2.dex */
    public interface Parser<T> {
        T parse(InputStream inputStream) throws IOException;
    }

    public ContentProviderFileLoader(Context context, Uri uri, Parser<T> parser) {
        super(context);
        this.mUri = uri;
        this.mParser = parser;
    }

    @Override // android.support.v4.content.AsyncTaskLoader
    public T loadInBackground() {
        synchronized (this) {
            if (isLoadInBackgroundCanceled()) {
                throw new OperationCanceledException();
            }
            this.mCancellationSignal = new CancellationSignal();
        }
        try {
            try {
                InputStream openInputStream = getContext().getContentResolver().openInputStream(this.mUri);
                synchronized (this) {
                    this.mCancellationSignal = null;
                }
                try {
                    try {
                        T parse = this.mParser.parse(openInputStream);
                        IOUtils.safeClose(openInputStream);
                        this.mObserver = new ForceLoadContentObserver();
                        getContext().getContentResolver().registerContentObserver(this.mUri, true, this.mObserver);
                        return parse;
                    } catch (IOException e) {
                        String valueOf = String.valueOf(this.mUri);
                        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 28);
                        sb.append("Unable to parse stream for: ");
                        sb.append(valueOf);
                        Log.e("CPFileLoader", sb.toString(), e);
                        IOUtils.safeClose(openInputStream);
                        return null;
                    }
                } catch (Throwable th) {
                    IOUtils.safeClose(openInputStream);
                    throw th;
                }
            } catch (FileNotFoundException e2) {
                String valueOf2 = String.valueOf(this.mUri);
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 25);
                sb2.append("Unable to find file for: ");
                sb2.append(valueOf2);
                Log.e("CPFileLoader", sb2.toString(), e2);
                synchronized (this) {
                    this.mCancellationSignal = null;
                    return null;
                }
            }
        } catch (Throwable th2) {
            synchronized (this) {
                this.mCancellationSignal = null;
                throw th2;
            }
        }
    }

    @Override // android.support.v4.content.AsyncTaskLoader
    public void cancelLoadInBackground() {
        super.cancelLoadInBackground();
        synchronized (this) {
            if (this.mCancellationSignal != null) {
                this.mCancellationSignal.cancel();
            }
        }
    }

    @Override // android.support.v4.content.Loader
    public void deliverResult(T result) {
        if (isReset()) {
            return;
        }
        this.mResult = result;
        if (isStarted()) {
            super.deliverResult(result);
        }
    }

    @Override // android.support.v4.content.Loader
    protected void onStartLoading() {
        T t = this.mResult;
        if (t != null) {
            deliverResult(t);
        }
        if (takeContentChanged() || this.mResult == null) {
            forceLoad();
        }
    }

    @Override // android.support.v4.content.Loader
    protected void onStopLoading() {
        cancelLoad();
    }

    @Override // android.support.v4.content.AsyncTaskLoader
    public void onCanceled(T result) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v4.content.Loader
    public void onReset() {
        super.onReset();
        onStopLoading();
        if (this.mObserver != null) {
            getContext().getContentResolver().unregisterContentObserver(this.mObserver);
            this.mObserver = null;
        }
        this.mResult = null;
    }

    @Override // android.support.v4.content.AsyncTaskLoader, android.support.v4.content.Loader
    public void dump(String prefix, FileDescriptor fd, PrintWriter writer, String[] args) {
        super.dump(prefix, fd, writer, args);
        writer.print(prefix);
        writer.print("mUri=");
        writer.println(this.mUri);
    }

    /* loaded from: classes2.dex */
    private final class ForceLoadContentObserver extends ContentObserver {
        public ForceLoadContentObserver() {
            super(new Handler(Looper.getMainLooper()));
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange) {
            ContentProviderFileLoader.this.onContentChanged();
        }
    }
}
