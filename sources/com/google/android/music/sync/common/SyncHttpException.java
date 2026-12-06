package com.google.android.music.sync.common;

/* loaded from: classes2.dex */
public class SyncHttpException extends Exception {
    private long mRetryAfter;
    private final int mStatusCode;

    public SyncHttpException(String message, Throwable cause, int statusCode) {
        super(message, cause);
        this.mRetryAfter = 0L;
        this.mStatusCode = statusCode;
    }

    public SyncHttpException(String message, int statusCode) {
        super(message);
        this.mRetryAfter = 0L;
        this.mStatusCode = statusCode;
    }

    public int getStatusCode() {
        return this.mStatusCode;
    }

    public void setRetryAfter(long retryAfter) {
        this.mRetryAfter = retryAfter;
    }
}
