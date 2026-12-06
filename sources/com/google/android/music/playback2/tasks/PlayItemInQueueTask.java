package com.google.android.music.playback2.tasks;

import com.google.android.music.log.Log;
import com.google.android.music.playback.PlaybackJustification;
import com.google.android.music.playback2.ExecutionContext;
import com.google.android.music.playback2.PlayQueueItem;
import com.google.android.music.playback2.PlaybackServiceState;
import com.google.android.music.playback2.callables.GetPlayContextCallable;
import com.google.android.music.playback2.callables.GetPlayQueueItemCallable;
import com.google.android.music.playback2.callables.GetSavedPodcastPositionCallable;
import com.google.android.music.playback2.runtime.Task;
import com.google.android.music.playback2.runtime.TaskMessage;
import com.google.android.music.utils.DebugUtils;

/* loaded from: classes2.dex */
public class PlayItemInQueueTask extends Task {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.PLAYBACK_SERVICE);
    private boolean mIsPlayingRemotely;
    private final boolean mIsPodcastMode;
    private boolean mIsStreamingAllowed;
    private final boolean mIsWoodstockMode;
    private PlaybackJustification mJustification;
    private PlayQueueItem mPlayQueueItem;
    private final boolean mPlayWhenReady;
    private final int mRequestedPositionInQueue;
    private final long mRequestedPositionMillis;

    public PlayItemInQueueTask(ExecutionContext executionContext, int requestedPositionInQueue, long requestedPositionMillis, boolean isWoodstockMode, boolean isPodcastMode, boolean playWhenReady, PlaybackJustification justification, boolean isPlayingRemotely) {
        super(executionContext);
        this.mIsStreamingAllowed = true;
        this.mRequestedPositionInQueue = requestedPositionInQueue;
        this.mRequestedPositionMillis = requestedPositionMillis;
        this.mIsWoodstockMode = isWoodstockMode;
        this.mIsPodcastMode = isPodcastMode;
        this.mPlayWhenReady = playWhenReady;
        this.mJustification = justification;
        this.mIsPlayingRemotely = isPlayingRemotely;
        if (LOGV) {
            String valueOf = String.valueOf(String.format("[requestedPositionInQueue=%s requestedPositionMillis=%s isWoodstockMode=%s isPodcastMode=%s, playWhenReady=%s, justification=%s mIsPlayingRemotely=%s]", Integer.valueOf(requestedPositionInQueue), Long.valueOf(requestedPositionMillis), Boolean.valueOf(isWoodstockMode), Boolean.valueOf(isPodcastMode), Boolean.valueOf(playWhenReady), justification, Boolean.valueOf(isPlayingRemotely)));
            logd(valueOf.length() != 0 ? "PlayItemInQueue ".concat(valueOf) : new String("PlayItemInQueue "));
        }
    }

    @Override // com.google.android.music.playback2.runtime.Task
    public void start(PlaybackServiceState state) {
        this.mIsStreamingAllowed = this.mExecutionContext.networkPolicyMonitor().isStreamingAvailable();
        submitToBackground(new GetPlayQueueItemCallable(this.mRequestedPositionInQueue, this.mExecutionContext.backendManager(), true, this.mExecutionContext.networkPolicyMonitor(), this.mExecutionContext.networkConnectivityManager(), this.mIsWoodstockMode, this.mJustification, this.mIsPlayingRemotely));
    }

    @Override // com.google.android.music.playback2.runtime.Task
    public void onMessage(TaskMessage m) {
        int i = m.mId;
        if (i == 24) {
            PlayQueueItem playQueueItem = (PlayQueueItem) m.mData;
            this.mPlayQueueItem = playQueueItem;
            if (playQueueItem == null) {
                if (this.mIsStreamingAllowed) {
                    submitToMainThread(new TaskMessage(25, Integer.valueOf(this.mRequestedPositionInQueue)));
                } else {
                    submitToMainThread(new TaskMessage(26, Integer.valueOf(this.mRequestedPositionInQueue)));
                }
                submitToMainThread(new TaskMessage(7, null));
            } else if (playQueueItem.getId().isPodcastDomain()) {
                submitToBackground(new GetSavedPodcastPositionCallable(this.mExecutionContext.backendManager(), this.mPlayQueueItem));
            } else {
                submitToBackground(new GetPlayContextCallable(this.mExecutionContext.context(), this.mRequestedPositionInQueue, this.mPlayQueueItem, this.mRequestedPositionMillis, false, this.mExecutionContext.backendManager(), this.mIsWoodstockMode, this.mIsPodcastMode, true, this.mIsPlayingRemotely, this.mJustification));
            }
        } else if (i == 27) {
            if (this.mPlayWhenReady) {
                submitToMainThread(new TaskMessage(9, m.mData));
            } else {
                submitToMainThread(new TaskMessage(10, m.mData));
            }
            submitToMainThread(new TaskMessage(7, null));
        } else if (i == 28) {
            submitToBackground(new GetPlayContextCallable(this.mExecutionContext.context(), this.mRequestedPositionInQueue, this.mPlayQueueItem, ((Long) m.mData).longValue(), false, this.mExecutionContext.backendManager(), this.mIsWoodstockMode, this.mIsPodcastMode, true, this.mIsPlayingRemotely, this.mJustification));
        } else {
            String valueOf = String.valueOf(m);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 22);
            sb.append("unhandled TaskMessage ");
            sb.append(valueOf);
            Log.w("PlayItemInQueue", sb.toString());
        }
    }
}
