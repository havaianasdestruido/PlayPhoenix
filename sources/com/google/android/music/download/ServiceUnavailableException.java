package com.google.android.music.download;

import org.apache.http.client.HttpResponseException;

/* loaded from: classes.dex */
public class ServiceUnavailableException extends HttpResponseException {
    private long mRetryAfterInSeconds;

    public ServiceUnavailableException(long retryAfterInSeconds, String s) {
        super(503, s);
        this.mRetryAfterInSeconds = retryAfterInSeconds;
    }

    public long getRetryAfterInSeconds() {
        return this.mRetryAfterInSeconds;
    }
}
