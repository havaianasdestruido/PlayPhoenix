package com.google.android.music.playback2.tasks;

import com.google.android.music.playback.PlaybackJustification;
import com.google.android.music.playback2.ExecutionContext;
import com.google.android.music.playback2.PlayQueueItem;
import com.google.android.music.playback2.PlaybackServiceState;
import com.google.android.music.playback2.callables.GetPlayContextCallable;
import com.google.android.music.playback2.runtime.Task;
import com.google.android.music.playback2.runtime.TaskMessage;
import com.google.android.music.utils.DebugUtils;

/* loaded from: classes2.dex */
public class ServerSeekTask extends Task {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.PLAYBACK_SERVICE);
    private boolean mIsPlayingRemotely;
    private final boolean mIsPodcastMode;
    private final boolean mIsWoodstockMode;
    private final PlayQueueItem mPlayQueueItem;
    private final boolean mPlayWhenReady;
    private final long mRequestedPositionMillis;
    private final int mRequestedQueuePosition;

    public ServerSeekTask(ExecutionContext executionContext, int requestQueuePosition, PlayQueueItem queueItem, long requestedPositionMillis, boolean isWoodstockMode, boolean isPodcastMode, boolean playWhenReady, boolean isPlayingRemotely) {
        super(executionContext);
        this.mPlayQueueItem = queueItem;
        this.mRequestedQueuePosition = requestQueuePosition;
        this.mRequestedPositionMillis = requestedPositionMillis;
        this.mIsWoodstockMode = isWoodstockMode;
        this.mIsPodcastMode = isPodcastMode;
        this.mPlayWhenReady = playWhenReady;
        this.mIsPlayingRemotely = isPlayingRemotely;
        if (LOGV) {
            logd(String.format("ServerSeekTask [queueItem=%s requestedPositionMillis=%s isWoodstockMode=%s isPodcastMode=%s playWhenReady=%s mIsPlayingRemotely=%s]", queueItem, Long.valueOf(requestedPositionMillis), Boolean.valueOf(isWoodstockMode), Boolean.valueOf(isPodcastMode), Boolean.valueOf(playWhenReady), Boolean.valueOf(isPlayingRemotely)));
        }
    }

    @Override // com.google.android.music.playback2.runtime.Task
    public void start(PlaybackServiceState state) {
        submitToBackground(new GetPlayContextCallable(this.mExecutionContext.context(), this.mRequestedQueuePosition, this.mPlayQueueItem, this.mRequestedPositionMillis, true, this.mExecutionContext.backendManager(), this.mIsWoodstockMode, this.mIsPodcastMode, true, this.mIsPlayingRemotely, PlaybackJustification.userExplicit()));
    }

    @Override // com.google.android.music.playback2.runtime.Task
    public void onMessage(TaskMessage m) {
        if (this.mPlayWhenReady) {
            submitToMainThread(new TaskMessage(9, m.mData));
        } else {
            submitToMainThread(new TaskMessage(10, m.mData));
        }
        submitToMainThread(new TaskMessage(7, null));
    }
}
