package com.google.android.music.playback2.players;

import com.google.android.music.playback.PlaybackJustification;
import com.google.android.music.playback2.PlayQueueItem;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public abstract class PlayContext {
    private final boolean mIsContentProtected;
    private final boolean mIsSeek;
    private PlaybackJustification mJustification;
    private final int mLocalCopyType;
    private final long mPlayPositionMillis;
    private final PlayQueueItem mPlayQueueItem;
    private long mSetDataSourceStartTime;
    protected int mStatusCode;

    /* JADX INFO: Access modifiers changed from: protected */
    public PlayContext(PlayQueueItem playQueueItem, long playPositionMillis, int localCopyType, boolean isContentProtected, long setDataSourceStartTime, boolean isSeek, PlaybackJustification justification, int statusCode) {
        this.mPlayQueueItem = (PlayQueueItem) Preconditions.checkNotNull(playQueueItem);
        this.mPlayPositionMillis = playPositionMillis;
        this.mLocalCopyType = localCopyType;
        this.mIsContentProtected = isContentProtected;
        this.mSetDataSourceStartTime = setDataSourceStartTime;
        this.mIsSeek = isSeek;
        this.mJustification = justification;
        this.mStatusCode = statusCode;
    }

    public PlayQueueItem getPlayQueueItem() {
        return this.mPlayQueueItem;
    }

    public long getPlayPositionMillis() {
        return this.mPlayPositionMillis;
    }

    public int getLocalCopyType() {
        return this.mLocalCopyType;
    }

    public boolean isContentProtected() {
        return this.mIsContentProtected;
    }

    public long getSetDataSourceStartTime() {
        return this.mSetDataSourceStartTime;
    }

    public boolean isSeek() {
        return this.mIsSeek;
    }

    public PlaybackJustification getJustification() {
        return this.mJustification;
    }

    public void setJustification(PlaybackJustification justification) {
        this.mJustification = justification;
    }

    public int getStatusCode() {
        return this.mStatusCode;
    }

    public String toString() {
        return "PlayContext{mPlayQueueItem=" + this.mPlayQueueItem + ", mPlayPositionMillis=" + this.mPlayPositionMillis + ", mLocalCopyType=" + this.mLocalCopyType + ", mIsContentProtected=" + this.mIsContentProtected + ", mSetDataSourceStartTime=" + this.mSetDataSourceStartTime + ", mIsSeek=" + this.mIsSeek + ", mJustification=" + this.mJustification + ", mStatusCode=" + this.mStatusCode;
    }
}
