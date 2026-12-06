package com.google.android.music.playback2.players;

import com.google.android.music.download.TrackDownloadProgress;
import com.google.android.music.download.stream2.StreamingContent;
import com.google.android.music.playback.PlaybackJustification;
import com.google.android.music.playback2.PlayQueueItem;

/* loaded from: classes2.dex */
public class StreamingContentPlayContext extends PlayContext {
    private final StreamingContent mStreamingContent;

    public StreamingContentPlayContext(PlayQueueItem playQueueItem, long playPositionMillis, StreamingContent streamingContent, int localCopyType, boolean isContentProtected, long setDataSourceStartTime, boolean isSeek, PlaybackJustification justification, int statusCode) {
        super(playQueueItem, playPositionMillis, localCopyType, isContentProtected, setDataSourceStartTime, isSeek, justification, statusCode);
        this.mStreamingContent = streamingContent;
    }

    public StreamingContent getStreamingContent() {
        return this.mStreamingContent;
    }

    @Override // com.google.android.music.playback2.players.PlayContext
    public int getStatusCode() {
        TrackDownloadProgress downloadProgress;
        StreamingContent streamingContent = this.mStreamingContent;
        if (streamingContent != null && (downloadProgress = streamingContent.getDownloadProgress()) != null && downloadProgress.getError() != 1) {
            this.mStatusCode = downloadProgress.getError();
        }
        return this.mStatusCode;
    }

    @Override // com.google.android.music.playback2.players.PlayContext
    public String toString() {
        String playContext = super.toString();
        String valueOf = String.valueOf(this.mStreamingContent);
        StringBuilder sb = new StringBuilder(String.valueOf(playContext).length() + 21 + String.valueOf(valueOf).length());
        sb.append(playContext);
        sb.append(", mStreamingContent= ");
        sb.append(valueOf);
        return sb.toString();
    }
}
