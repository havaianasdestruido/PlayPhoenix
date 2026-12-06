package com.google.android.music.playback2.tasks;

import com.google.android.music.log.Log;
import com.google.android.music.medialist.AllSongsList;
import com.google.android.music.playback.PlaybackJustification;
import com.google.android.music.playback2.ExecutionContext;
import com.google.android.music.playback2.PlayQueueItem;
import com.google.android.music.playback2.PlaybackServiceState;
import com.google.android.music.playback2.callables.GetPlayContextCallable;
import com.google.android.music.playback2.callables.GetPlayQueueItemCallable;
import com.google.android.music.playback2.callables.GetSavedPodcastPositionCallable;
import com.google.android.music.playback2.callables.QueueAtStartCallable;
import com.google.android.music.playback2.runtime.Task;
import com.google.android.music.playback2.runtime.TaskMessage;
import com.google.android.music.utils.DebugUtils;

/* loaded from: classes2.dex */
public class PlayTask extends Task {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.PLAYBACK_SERVICE);
    private boolean mIsPlayingRemotely;
    private boolean mIsPodcastMode;
    private boolean mIsStreamingAllowed;
    private boolean mIsWoodstockMode;
    private PlaybackJustification mJustification;
    private PlayQueueItem mPlayQueueItem;
    private long mPlayerPositionMillis;
    private int mQueuePosition;

    public PlayTask(ExecutionContext executionContext, PlaybackJustification justification) {
        super(executionContext);
        this.mIsStreamingAllowed = true;
        this.mJustification = justification;
    }

    @Override // com.google.android.music.playback2.runtime.Task
    public void start(PlaybackServiceState state) {
        if (LOGV) {
            String valueOf = String.valueOf(state);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 24);
            sb.append("start called with state ");
            sb.append(valueOf);
            Log.d("PlayTask", sb.toString());
        }
        int playerState = state.getPlayerState();
        this.mIsStreamingAllowed = this.mExecutionContext.networkPolicyMonitor().isStreamingAvailable();
        int queueLength = state.getQueueLength();
        this.mQueuePosition = state.getQueuePosition();
        this.mPlayerPositionMillis = state.getElapsedPlayPositionInMillis();
        this.mIsWoodstockMode = state.isWoodstockMode();
        this.mIsPodcastMode = state.isCurrentTrackPodcast();
        this.mIsPlayingRemotely = state.isPlayingRemotely();
        if (playerState == 2 || playerState == 4) {
            submitToMainThread(new TaskMessage(30, null));
            submitToMainThread(new TaskMessage(7, null));
        } else if (queueLength >= 1) {
            if (this.mQueuePosition < 0) {
                this.mQueuePosition = 0;
                this.mPlayerPositionMillis = 0L;
            }
            submitToBackground(new GetPlayQueueItemCallable(this.mQueuePosition, this.mExecutionContext.backendManager(), true, this.mExecutionContext.networkPolicyMonitor(), this.mExecutionContext.networkConnectivityManager(), this.mIsWoodstockMode, this.mJustification, this.mIsPlayingRemotely));
        } else {
            submitToMainThread(new TaskMessage(31, null));
            submitToMainThread(new TaskMessage(7, null));
        }
    }

    @Override // com.google.android.music.playback2.runtime.Task
    public void onMessage(TaskMessage m) {
        int i = m.mId;
        if (i == 3) {
            if (((Integer) m.mData).intValue() == -1) {
                submitToMainThread(new TaskMessage(7, null));
            } else {
                submitToBackground(new GetPlayQueueItemCallable(0, this.mExecutionContext.backendManager(), true, this.mExecutionContext.networkPolicyMonitor(), this.mExecutionContext.networkConnectivityManager(), this.mIsWoodstockMode, this.mJustification, this.mIsPlayingRemotely));
            }
        } else if (i == 20) {
            submitToBackground(new QueueAtStartCallable(new AllSongsList(0), 0, this.mExecutionContext.playQueue(), true, true));
        } else if (i != 24) {
            if (i == 27) {
                submitToMainThread(new TaskMessage(9, m.mData));
                submitToMainThread(new TaskMessage(7, null));
            } else if (i == 28) {
                submitToBackground(new GetPlayContextCallable(this.mExecutionContext.context(), this.mQueuePosition, this.mPlayQueueItem, ((Long) m.mData).longValue(), false, this.mExecutionContext.backendManager(), this.mIsWoodstockMode, this.mIsPodcastMode, true, this.mIsPlayingRemotely, this.mJustification));
            } else {
                String valueOf = String.valueOf(m);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 22);
                sb.append("unhandled TaskMessage ");
                sb.append(valueOf);
                Log.w("PlayTask", sb.toString());
            }
        } else {
            PlayQueueItem playQueueItem = (PlayQueueItem) m.mData;
            this.mPlayQueueItem = playQueueItem;
            if (playQueueItem == null) {
                if (this.mIsStreamingAllowed) {
                    submitToMainThread(new TaskMessage(25, Integer.valueOf(this.mQueuePosition)));
                } else {
                    submitToMainThread(new TaskMessage(26, Integer.valueOf(this.mQueuePosition)));
                }
                submitToMainThread(new TaskMessage(7, null));
            } else if (playQueueItem.getId().isPodcastDomain()) {
                submitToBackground(new GetSavedPodcastPositionCallable(this.mExecutionContext.backendManager(), this.mPlayQueueItem));
            } else {
                submitToBackground(new GetPlayContextCallable(this.mExecutionContext.context(), this.mQueuePosition, this.mPlayQueueItem, this.mPlayerPositionMillis, false, this.mExecutionContext.backendManager(), this.mIsWoodstockMode, this.mIsPodcastMode, true, this.mIsPlayingRemotely, this.mJustification));
            }
        }
    }
}
