package com.google.android.music.playback2.players;

import com.google.android.music.playback.PlaybackJustification;
import com.google.android.music.playback2.PlayQueueItem;

/* loaded from: classes2.dex */
public class CloudQueuePlayContext extends PlayContext {
    public CloudQueuePlayContext(PlayQueueItem playQueueItem, long playPositionMillis, int localCopyType, boolean isContentProtected, long setDataSourceStartTime, boolean isSeek, PlaybackJustification justification, int statusCode) {
        super(playQueueItem, playPositionMillis, localCopyType, isContentProtected, setDataSourceStartTime, isSeek, justification, statusCode);
    }
}
