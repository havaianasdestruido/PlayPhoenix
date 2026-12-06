package com.google.android.music.sync.api;

/* loaded from: classes2.dex */
public class ServiceUnavailableException extends Exception {
    private long mRetryAfter;

    public ServiceUnavailableException() {
        this.mRetryAfter = 0L;
    }

    public ServiceUnavailableException(String message) {
        super(message);
        this.mRetryAfter = 0L;
    }

    public long getRetryAfter() {
        return this.mRetryAfter;
    }

    public void setRetryAfter(long retryAfter) {
        this.mRetryAfter = retryAfter;
    }
}
