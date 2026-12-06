package com.google.android.music.playback2.callables;

import android.content.Context;
import com.google.android.music.Factory;
import com.google.android.music.download.cache.OutOfSpaceException;
import com.google.android.music.download.stream2.StreamingContent;
import com.google.android.music.log.Log;
import com.google.android.music.playback.PlaybackJustification;
import com.google.android.music.playback2.BackendManager;
import com.google.android.music.playback2.PlayQueueItem;
import com.google.android.music.playback2.players.CloudQueuePlayContext;
import com.google.android.music.playback2.players.PlayContext;
import com.google.android.music.playback2.players.StreamingContentPlayContext;
import com.google.android.music.playback2.players.UrlPlayContext;
import com.google.android.music.playback2.runtime.TaskCallable;
import com.google.android.music.utils.Clock;
import com.google.android.music.utils.DebugUtils;

/* loaded from: classes2.dex */
public class GetPlayContextCallable implements TaskCallable<PlayContext> {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.PLAYBACK_SERVICE);
    private final BackendManager mBackendManager;
    private final Clock mClock = Factory.getClock();
    private final Context mContext;
    private final boolean mIsPlayRequest;
    private final boolean mIsPlayingRemotely;
    private final boolean mIsPodcastMode;
    private final boolean mIsSeek;
    private final boolean mIsWoodstockMode;
    private final PlaybackJustification mJustification;
    private final PlayQueueItem mPlayQueueItem;
    private final long mRequestedPlayPositionMillis;
    private final int mRequestedQueuePosition;

    public GetPlayContextCallable(Context context, int requestedQueuePosition, PlayQueueItem playQueueItem, long requestedPlayPositionMillis, boolean isSeek, BackendManager backendManager, boolean isWoodstockMode, boolean isPodcastMode, boolean isPlayRequest, boolean isPlayingRemotely, PlaybackJustification justification) {
        this.mContext = context;
        this.mRequestedQueuePosition = requestedQueuePosition;
        this.mPlayQueueItem = playQueueItem;
        this.mRequestedPlayPositionMillis = requestedPlayPositionMillis;
        this.mIsSeek = isSeek;
        this.mBackendManager = backendManager;
        this.mIsWoodstockMode = isWoodstockMode;
        this.mIsPodcastMode = isPodcastMode;
        this.mIsPlayRequest = isPlayRequest;
        this.mIsPlayingRemotely = isPlayingRemotely;
        this.mJustification = justification;
    }

    @Override // com.google.android.music.playback2.runtime.TaskCallable
    public int getTaskMessageId() {
        return 27;
    }

    @Override // java.util.concurrent.Callable
    public PlayContext call() throws Exception {
        StreamingContent streamingContent;
        int i;
        if (LOGV) {
            boolean z = this.mIsPlayRequest;
            StringBuilder sb = new StringBuilder(20);
            sb.append("isPlayRequest: ");
            sb.append(z);
            Log.d("GetPlayContextCallable", sb.toString());
        }
        long elapsedRealtimeInMilliseconds = this.mClock.elapsedRealtimeInMilliseconds();
        BackendManager.Content resolveContent = this.mBackendManager.resolveContent(this.mPlayQueueItem, this.mIsPlayingRemotely);
        if (LOGV) {
            String valueOf = String.valueOf(resolveContent);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 15);
            sb2.append("resolveContent ");
            sb2.append(valueOf);
            Log.d("GetPlayContextCallable", sb2.toString());
        }
        if (this.mIsPlayingRemotely) {
            return new CloudQueuePlayContext(this.mPlayQueueItem, this.mRequestedPlayPositionMillis, resolveContent.localCopyType(), resolveContent.isContentProtected(), elapsedRealtimeInMilliseconds, this.mIsSeek, this.mJustification, resolveContent.status());
        }
        if (resolveContent.shouldStream()) {
            int status = resolveContent.status();
            try {
                streamingContent = this.mBackendManager.streamTrack(this.mRequestedQueuePosition, this.mPlayQueueItem, this.mIsPlayRequest, this.mRequestedPlayPositionMillis, this.mIsWoodstockMode, this.mIsPodcastMode, this.mJustification.isUserExplicit());
            } catch (OutOfSpaceException e) {
                String valueOf2 = String.valueOf(e);
                StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf2).length() + 34);
                sb3.append("StreamTrack failed with exception ");
                sb3.append(valueOf2);
                Log.w("GetPlayContextCallable", sb3.toString());
                status = 2;
                streamingContent = null;
            }
            if (streamingContent != null && streamingContent.isFailed()) {
                String valueOf3 = String.valueOf(streamingContent);
                StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf3).length() + 19);
                sb4.append("StreamTrack failed ");
                sb4.append(valueOf3);
                Log.w("GetPlayContextCallable", sb4.toString());
                i = streamingContent.getDownloadProgress().getError();
            } else {
                i = status;
            }
            if (LOGV) {
                String valueOf4 = String.valueOf(streamingContent);
                StringBuilder sb5 = new StringBuilder(String.valueOf(valueOf4).length() + 26);
                sb5.append("Streaming content fetched ");
                sb5.append(valueOf4);
                Log.d("GetPlayContextCallable", sb5.toString());
            }
            return new StreamingContentPlayContext(this.mPlayQueueItem, this.mRequestedPlayPositionMillis, streamingContent, resolveContent.localCopyType(), resolveContent.isContentProtected(), elapsedRealtimeInMilliseconds, this.mIsSeek, this.mJustification, i);
        }
        return new UrlPlayContext(this.mPlayQueueItem, this.mRequestedPlayPositionMillis, resolveContent.url(), resolveContent.localCopyType(), resolveContent.isContentProtected(), elapsedRealtimeInMilliseconds, this.mIsSeek, this.mJustification, resolveContent.status());
    }
}
