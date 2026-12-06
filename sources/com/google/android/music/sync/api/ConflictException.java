package com.google.android.music.sync.api;

/* loaded from: classes2.dex */
public class ConflictException extends Exception {
    private int mCount;

    public ConflictException() {
        this.mCount = 1;
    }

    public ConflictException(String message) {
        super(message);
        this.mCount = 1;
    }

    public ConflictException(Throwable cause) {
        super(cause);
        this.mCount = 1;
    }

    public void setConflictCount(int count) {
        this.mCount = count;
    }

    public int getConflictCount() {
        return this.mCount;
    }
}
