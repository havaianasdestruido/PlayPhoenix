package com.google.android.music.utils;

import android.app.ApplicationErrorReport;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.feedback.Feedback;
import com.google.android.gms.feedback.FeedbackOptions;
import com.google.android.music.Feature;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class SilentFeedbackHandler {
    private final String mCategoryPrefix;
    private final Context mContext;
    private final LoggableHandler mHandler = new LoggableHandler("SilentFeedbackHandler") { // from class: com.google.android.music.utils.SilentFeedbackHandler.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what == 1) {
                ErrorInfo errorInfo = (ErrorInfo) msg.obj;
                SilentFeedbackHandler.this.reportException(errorInfo.mThrowable, errorInfo.mFeedbackBucketType, errorInfo.mType);
                return;
            }
            int i = msg.what;
            StringBuilder sb = new StringBuilder(36);
            sb.append("Received invalid message ");
            sb.append(i);
            Log.i("SilentFeedbackHandler", sb.toString());
        }
    };

    /* loaded from: classes2.dex */
    public static class Factory {
        public SilentFeedbackHandler newInstance(Context context) {
            return new SilentFeedbackHandler(context);
        }
    }

    public SilentFeedbackHandler(Context context) {
        this.mContext = context;
        this.mCategoryPrefix = context.getPackageName();
    }

    public void reportError(SilentFeedbackType type, FeedbackBucketType feedbackBucket) {
        Throwable th = new Throwable();
        th.setStackTrace(Thread.currentThread().getStackTrace());
        reportError(type, th, feedbackBucket);
    }

    public void reportError(SilentFeedbackType type, Throwable throwable, FeedbackBucketType feedbackBucket) {
        if (Feature.get().isSilentFeedbackEnabled()) {
            ErrorInfo errorInfo = new ErrorInfo();
            errorInfo.mType = type;
            errorInfo.mFeedbackBucketType = feedbackBucket;
            errorInfo.mThrowable = throwable;
            LoggableHandler loggableHandler = this.mHandler;
            loggableHandler.sendMessage(loggableHandler.obtainMessage(1, errorInfo));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void reportException(Throwable throwable, FeedbackBucketType bucketType, SilentFeedbackType type) {
        try {
            FeedbackOptions.Builder excludePii = new FeedbackOptions.CrashBuilder(throwable).setExceptionMessage("").setStackTrace(getCleanedThrowable(throwable)).setExcludePii(true);
            String valueOf = String.valueOf(this.mCategoryPrefix);
            String valueOf2 = String.valueOf(bucketType.getName());
            FeedbackOptions.Builder categoryTag = excludePii.setCategoryTag(valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf));
            if (type == SilentFeedbackType.CRASH) {
                categoryTag.setDescription(new ApplicationErrorReport.CrashInfo(throwable).throwMethodName);
            } else {
                categoryTag.setDescription(type.getName());
            }
            sendSilentFeedback(categoryTag.build());
        } catch (Exception e) {
            Log.e("SilentFeedbackHandler", "Could not send feedback.", e);
        }
    }

    private void sendSilentFeedback(FeedbackOptions feedbackOptions) throws InterruptedException {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        GoogleApiClient build = new GoogleApiClient.Builder(this.mContext).addApi(Feedback.API).addOnConnectionFailedListener(new ConnectionFailedListener()).build();
        build.registerConnectionCallbacks(new ConnectionCallbacks(build, feedbackOptions, countDownLatch));
        build.connect();
        countDownLatch.await(2L, TimeUnit.SECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class ConnectionCallbacks implements GoogleApiClient.ConnectionCallbacks {
        private final GoogleApiClient mClient;
        private final FeedbackOptions mOptions;
        private final CountDownLatch mSendFeedbackLatch;

        ConnectionCallbacks(GoogleApiClient client, FeedbackOptions options, CountDownLatch sendFeedbackLatch) {
            this.mClient = client;
            this.mOptions = options;
            this.mSendFeedbackLatch = sendFeedbackLatch;
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
        public void onConnected(Bundle connectionHint) {
            Log.d("SilentFeedbackHandler", "Connected to GmsCore.");
            Feedback.silentSendFeedback(this.mClient, this.mOptions).setResultCallback(new ResultCallback<Status>() { // from class: com.google.android.music.utils.SilentFeedbackHandler.ConnectionCallbacks.1
                @Override // com.google.android.gms.common.api.ResultCallback
                public void onResult(Status status) {
                    ConnectionCallbacks.this.mClient.disconnect();
                    ConnectionCallbacks.this.mSendFeedbackLatch.countDown();
                }
            });
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
        public void onConnectionSuspended(int cause) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class ConnectionFailedListener implements GoogleApiClient.OnConnectionFailedListener {
        private ConnectionFailedListener() {
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
        public void onConnectionFailed(ConnectionResult result) {
            String valueOf = String.valueOf(result);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 19);
            sb.append("Connection failed: ");
            sb.append(valueOf);
            Log.e("SilentFeedbackHandler", sb.toString());
        }
    }

    private String getCleanedThrowable(Throwable ex) {
        StringBuilder sb = new StringBuilder();
        printCleanedThrowableHelper(ex, sb, new HashSet(), null);
        return sb.toString();
    }

    private void printCleanedThrowableHelper(Throwable ex, StringBuilder builder, Set<Throwable> seen, String prefix) {
        StackTraceElement[] stackTrace;
        if (ex != null && !seen.contains(ex)) {
            seen.add(ex);
            if (prefix != null) {
                builder.append(prefix);
            }
            builder.append(ex.getClass().getName());
            builder.append(':');
            for (StackTraceElement stackTraceElement : ex.getStackTrace()) {
                builder.append("\n\tat ");
                builder.append(stackTraceElement);
            }
            if (Build.VERSION.SDK_INT >= 19) {
                for (Throwable th : ThrowableExtension.getSuppressed(ex)) {
                    printCleanedThrowableHelper(th, builder, seen, "\nSuppressed: ");
                }
            }
            if (ex.getCause() != null) {
                printCleanedThrowableHelper(ex.getCause(), builder, seen, "\nCaused by: ");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class ErrorInfo {
        FeedbackBucketType mFeedbackBucketType;
        Throwable mThrowable;
        SilentFeedbackType mType;

        private ErrorInfo() {
        }
    }

    public void onDestroy() {
        this.mHandler.quitSafely();
    }
}
