package com.google.android.music.playback2.tasks;

import com.google.android.music.playback.PlaybackJustification;
import com.google.android.music.playback2.ExecutionContext;
import com.google.android.music.playback2.PlayQueueItem;
import com.google.android.music.playback2.PlaybackServiceState;
import com.google.android.music.playback2.callables.GetPlayContextCallable;
import com.google.android.music.playback2.callables.GetPlayQueueItemCallable;
import com.google.android.music.playback2.runtime.Task;
import com.google.android.music.playback2.runtime.TaskMessage;
import com.google.android.music.utils.DebugUtils;

/* loaded from: classes2.dex */
public class PrepareNextTask extends Task {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.PLAYBACK_SERVICE);
    private boolean mIsPlayingRemotely;
    private final boolean mIsPodcastMode;
    private final boolean mIsWoodstockMode;
    private final int mPositionInQueue;
    private final long mPositionMillis;

    public PrepareNextTask(ExecutionContext executionContext, int positionInQueue, long positionMillis, boolean isWoodstockMode, boolean isPodcastMode, boolean isPlayingRemotely) {
        super(executionContext);
        this.mPositionInQueue = positionInQueue;
        this.mPositionMillis = positionMillis;
        this.mIsWoodstockMode = isWoodstockMode;
        this.mIsPodcastMode = isPodcastMode;
        this.mIsPlayingRemotely = isPlayingRemotely;
        if (LOGV) {
            String valueOf = String.valueOf(String.format("[positionInQueue=%s positionMillis=%s isWoodstockMode=%s isPodcastMode=%s isPlayingRemotely=%s]", Integer.valueOf(positionInQueue), Long.valueOf(positionMillis), Boolean.valueOf(isWoodstockMode), Boolean.valueOf(isPodcastMode), Boolean.valueOf(isPlayingRemotely)));
            logd(valueOf.length() != 0 ? "PrepareNextTask ".concat(valueOf) : new String("PrepareNextTask "));
        }
    }

    @Override // com.google.android.music.playback2.runtime.Task
    public void start(PlaybackServiceState state) {
        submitToBackground(new GetPlayQueueItemCallable(this.mPositionInQueue, this.mExecutionContext.backendManager(), false, this.mExecutionContext.networkPolicyMonitor(), this.mExecutionContext.networkConnectivityManager(), this.mIsWoodstockMode, PlaybackJustification.autoNext(0), this.mIsPlayingRemotely));
    }

    @Override // com.google.android.music.playback2.runtime.Task
    public void onMessage(TaskMessage m) {
        if (m.mId == 24) {
            PlayQueueItem playQueueItem = (PlayQueueItem) m.mData;
            if (playQueueItem == null) {
                submitToMainThread(new TaskMessage(7, null));
            } else {
                submitToBackground(new GetPlayContextCallable(this.mExecutionContext.context(), this.mPositionInQueue, playQueueItem, this.mPositionMillis, false, this.mExecutionContext.backendManager(), this.mIsWoodstockMode, this.mIsPodcastMode, false, this.mIsPlayingRemotely, PlaybackJustification.autoNext(0)));
            }
        } else if (m.mId == 27) {
            submitToMainThread(new TaskMessage(11, m.mData));
            submitToMainThread(new TaskMessage(7, null));
        }
    }
}
