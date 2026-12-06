package com.google.android.music.sync.common;

/* loaded from: classes2.dex */
public class SoftSyncException extends Exception {
    private long mRetryAfter;

    public SoftSyncException() {
        this.mRetryAfter = 0L;
    }

    public SoftSyncException(Throwable cause) {
        super(cause);
        this.mRetryAfter = 0L;
    }

    public SoftSyncException(String message, Throwable cause) {
        super(message, cause);
        this.mRetryAfter = 0L;
    }

    public long getRetryAfter() {
        return this.mRetryAfter;
    }

    public void setRetryAfter(long retryAfter) {
        this.mRetryAfter = retryAfter;
    }
}
