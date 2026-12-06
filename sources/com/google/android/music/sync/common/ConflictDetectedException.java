package com.google.android.music.sync.common;

/* loaded from: classes2.dex */
public class ConflictDetectedException extends Exception {
    private int mCount;

    public void setConflictCount(int count) {
        this.mCount = count;
    }

    public int getConflictCount() {
        return this.mCount;
    }
}
