package com.google.android.music.sync.common;

/* loaded from: classes2.dex */
public class HardSyncException extends Exception {
    private long mRetryAfter;

    public HardSyncException() {
        this.mRetryAfter = 0L;
    }

    public HardSyncException(String message) {
        super(message);
        this.mRetryAfter = 0L;
    }

    public HardSyncException(Throwable cause) {
        super(cause);
        this.mRetryAfter = 0L;
    }

    public HardSyncException(String message, Throwable cause) {
        super(message, cause);
        this.mRetryAfter = 0L;
    }
}
