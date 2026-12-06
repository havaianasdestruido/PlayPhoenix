package com.google.android.music.playback2.tasks;

import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.mix.PlayQueueFeeder;
import com.google.android.music.playback.PlaybackJustification;
import com.google.android.music.playback2.ExecutionContext;
import com.google.android.music.playback2.PlayQueueItem;
import com.google.android.music.playback2.PlaybackServiceState;
import com.google.android.music.playback2.callables.ClearWoodstockManagerCallable;
import com.google.android.music.playback2.callables.GetFeedCallable;
import com.google.android.music.playback2.callables.GetPlayContextCallable;
import com.google.android.music.playback2.callables.GetPlayQueueItemCallable;
import com.google.android.music.playback2.callables.QueueAtStartCallable;
import com.google.android.music.playback2.callables.SetShowFutureItemsCallable;
import com.google.android.music.playback2.runtime.Task;
import com.google.android.music.playback2.runtime.TaskCallable;
import com.google.android.music.playback2.runtime.TaskMessage;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.DebugUtils;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class StartRadioTask extends Task {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.PLAYBACK_SERVICE);
    private static final long TIMEOUT = TimeUnit.SECONDS.toMillis(30);
    private boolean mIsPlayingRemotely;
    private final boolean mIsPodcastMode;
    private final boolean mIsWoodstockMode;
    private final MixDescriptor mMixDescriptor;
    private final boolean mPlayWhenReady;
    private final int mPosition;
    private boolean mUseFastFirstTrack;

    public StartRadioTask(ExecutionContext executionContext, MixDescriptor mixDescriptor, int position, boolean playWhenReady, boolean isWoodstockMode, boolean isPodcastMode, boolean isPlayingRemotely, boolean useFastFirstTrack) {
        super(executionContext);
        this.mMixDescriptor = mixDescriptor;
        this.mPosition = position;
        this.mPlayWhenReady = playWhenReady;
        this.mIsWoodstockMode = isWoodstockMode;
        this.mIsPodcastMode = isPodcastMode;
        this.mIsPlayingRemotely = isPlayingRemotely;
        this.mUseFastFirstTrack = useFastFirstTrack;
        if (LOGV) {
            String valueOf = String.valueOf(String.format("[mixDescriptor=%s, position=%s, playWhenReady=%s, isWoodstockMode=%s, isPodcastMode=%s,isPlayingRemotely=%s, useFastFirstTrack=%s]", mixDescriptor, Integer.valueOf(position), Boolean.valueOf(playWhenReady), Boolean.valueOf(isWoodstockMode), Boolean.valueOf(isPodcastMode), Boolean.valueOf(isPlayingRemotely), Boolean.valueOf(useFastFirstTrack)));
            logd(valueOf.length() != 0 ? "StartRadioTask ".concat(valueOf) : new String("StartRadioTask "));
        }
    }

    @Override // com.google.android.music.playback2.runtime.Task
    public void start(PlaybackServiceState state) {
        TaskCallable getFeedCallable;
        if (ConfigUtils.isWoodstockUser()) {
            getFeedCallable = new ClearWoodstockManagerCallable(this.mExecutionContext.context(), this.mExecutionContext.woodstockManager());
        } else {
            getFeedCallable = new GetFeedCallable(this.mMixDescriptor, this.mExecutionContext.playQueueFeeder(), this.mExecutionContext.playQueue(), this.mExecutionContext.networkPolicyMonitor(), 0, this.mExecutionContext.networkConnectivityManager(), this.mUseFastFirstTrack);
        }
        submitToBackground(getFeedCallable);
    }

    @Override // com.google.android.music.playback2.runtime.Task
    public long getTimeout() {
        return TIMEOUT;
    }

    @Override // com.google.android.music.playback2.runtime.Task
    public void onMessage(TaskMessage m) {
        int i = m.mId;
        if (i == 3) {
            submitToBackground(new SetShowFutureItemsCallable(this.mExecutionContext.playQueue(), !this.mIsWoodstockMode));
        } else if (i == 8) {
            PlayQueueFeeder.FeedResult feedResult = (PlayQueueFeeder.FeedResult) m.mData;
            submitToMainThread(new TaskMessage(8, feedResult));
            if (feedResult == null) {
                submitToMainThread(new TaskMessage(7, null));
            } else {
                submitToBackground(new QueueAtStartCallable(feedResult.getSongList(), 0, this.mExecutionContext.playQueue(), false, true));
            }
        } else if (i == 13) {
            submitToBackground(new GetFeedCallable(this.mMixDescriptor, this.mExecutionContext.playQueueFeeder(), this.mExecutionContext.playQueue(), this.mExecutionContext.networkPolicyMonitor(), 0, this.mExecutionContext.networkConnectivityManager(), this.mUseFastFirstTrack));
        } else if (i == 20) {
            submitToBackground(new GetPlayQueueItemCallable(this.mPosition, this.mExecutionContext.backendManager(), true, this.mExecutionContext.networkPolicyMonitor(), this.mExecutionContext.networkConnectivityManager(), this.mIsWoodstockMode, PlaybackJustification.userExplicit(), this.mIsPlayingRemotely));
            submitToMainThread(new TaskMessage(3, null));
        } else if (i == 24) {
            PlayQueueItem playQueueItem = (PlayQueueItem) m.mData;
            if (playQueueItem == null) {
                submitToMainThread(new TaskMessage(25, 0));
                submitToMainThread(new TaskMessage(7, null));
                return;
            }
            submitToBackground(new GetPlayContextCallable(this.mExecutionContext.context(), this.mPosition, playQueueItem, 0L, false, this.mExecutionContext.backendManager(), this.mIsWoodstockMode, this.mIsPodcastMode, true, this.mIsPlayingRemotely, PlaybackJustification.firstInContainer()));
        } else {
            if (this.mPlayWhenReady) {
                submitToMainThread(new TaskMessage(9, m.mData));
            } else {
                submitToMainThread(new TaskMessage(10, m.mData));
            }
            submitToMainThread(new TaskMessage(7, null));
        }
    }
}
