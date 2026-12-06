package com.google.android.music.store;

/* loaded from: classes2.dex */
public class PlayQueueAddResult {
    private final int mAddedSize;
    private final int mPlayPosition;
    private final int mRequestedSize;
    private final boolean mSetQueueRequired;

    public PlayQueueAddResult(int howManyAdded, int howManyRequested, int pos) {
        this(howManyAdded, howManyRequested, pos, false);
    }

    public PlayQueueAddResult(int howManyAdded, int howManyRequested, int pos, boolean setQueueRequired) {
        this.mRequestedSize = howManyRequested;
        this.mAddedSize = howManyAdded;
        this.mPlayPosition = pos;
        this.mSetQueueRequired = setQueueRequired;
    }

    public int getAddedSize() {
        return this.mAddedSize;
    }

    public int getPlayPosition() {
        return this.mPlayPosition;
    }

    public boolean isSetQueueRequired() {
        return this.mSetQueueRequired;
    }
}
