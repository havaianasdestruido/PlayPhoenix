package com.google.android.music.playback2.players;

import com.google.android.music.playback.PlaybackJustification;
import com.google.android.music.playback2.PlayQueueItem;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public class UrlPlayContext extends PlayContext {
    private final String mUrl;

    public UrlPlayContext(PlayQueueItem playQueueItem, long playPositionMillis, String url, int localCopyType, boolean isContentProtected, long setDataSourceStartTime, boolean isSeek, PlaybackJustification justification, int statusCode) {
        super(playQueueItem, playPositionMillis, localCopyType, isContentProtected, setDataSourceStartTime, isSeek, justification, statusCode);
        if (statusCode == 0) {
            Preconditions.checkNotNull(url);
        }
        this.mUrl = url;
    }

    public String getUrl() {
        return this.mUrl;
    }
}
