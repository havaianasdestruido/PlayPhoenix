package com.google.android.music.playback2.tasks;

import com.google.android.music.log.Log;
import com.google.android.music.medialist.SongList;
import com.google.android.music.playback.PlaybackJustification;
import com.google.android.music.playback2.ExecutionContext;
import com.google.android.music.playback2.PlayQueueItem;
import com.google.android.music.playback2.PlaybackServiceState;
import com.google.android.music.playback2.callables.GetPlayContextCallable;
import com.google.android.music.playback2.callables.GetPlayQueueItemCallable;
import com.google.android.music.playback2.callables.GetSavedPodcastPositionCallable;
import com.google.android.music.playback2.callables.QueueAtStartCallable;
import com.google.android.music.playback2.callables.SetShowFutureItemsCallable;
import com.google.android.music.playback2.runtime.Task;
import com.google.android.music.playback2.runtime.TaskMessage;
import com.google.android.music.utils.DebugUtils;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class PlaySongListTask extends Task {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.PLAYBACK_SERVICE);
    private static final long TIMEOUT = TimeUnit.SECONDS.toMillis(15);
    private final boolean mClearQueue;
    private boolean mIsPlayingRemotely;
    private final boolean mIsPodcastMode;
    private final boolean mIsWoodstockMode;
    private int mPlayPosition;
    private PlayQueueItem mPlayQueueItem;
    private boolean mPlayWhenReady;
    private final int mPosition;
    private final boolean mShuffleList;
    private final SongList mSongList;

    public PlaySongListTask(ExecutionContext executionContext, SongList songList, int position, boolean isWoodstockMode, boolean isPodcastMode, boolean shuffleList, boolean clearQueue, boolean playWhenReady, boolean isPlayingRemotely) {
        super(executionContext);
        this.mSongList = songList;
        this.mPosition = position;
        this.mIsWoodstockMode = isWoodstockMode;
        this.mIsPodcastMode = isPodcastMode;
        this.mShuffleList = shuffleList;
        this.mClearQueue = clearQueue;
        this.mPlayWhenReady = playWhenReady;
        this.mIsPlayingRemotely = isPlayingRemotely;
        if (LOGV) {
            String valueOf = String.valueOf(String.format("[songList=%s, position=%s isWoodstockMode=%s isPodcastMode=%s clearQueue=%s mIsPlayingRemotely=%s]", songList, Integer.valueOf(position), Boolean.valueOf(isWoodstockMode), Boolean.valueOf(isPodcastMode), Boolean.valueOf(clearQueue), Boolean.valueOf(isPlayingRemotely)));
            logd(valueOf.length() != 0 ? "PlaySongListTask ".concat(valueOf) : new String("PlaySongListTask "));
        }
    }

    @Override // com.google.android.music.playback2.runtime.Task
    public long getTimeout() {
        return TIMEOUT;
    }

    @Override // com.google.android.music.playback2.runtime.Task
    public void start(PlaybackServiceState state) {
        submitToBackground(new SetShowFutureItemsCallable(this.mExecutionContext.playQueue(), !this.mIsWoodstockMode));
    }

    @Override // com.google.android.music.playback2.runtime.Task
    public void onMessage(TaskMessage m) {
        int i = m.mId;
        if (i == 3) {
            Integer num = (Integer) m.mData;
            if (num.intValue() >= 0) {
                this.mPlayPosition = num.intValue();
                submitToBackground(new GetPlayQueueItemCallable(num.intValue(), this.mExecutionContext.backendManager(), true, this.mExecutionContext.networkPolicyMonitor(), this.mExecutionContext.networkConnectivityManager(), this.mIsWoodstockMode, PlaybackJustification.userExplicit(), this.mIsPlayingRemotely));
                return;
            }
            submitToMainThread(new TaskMessage(7, null));
        } else if (i == 20) {
            submitToBackground(new QueueAtStartCallable(this.mSongList, this.mPosition, this.mExecutionContext.playQueue(), this.mShuffleList, this.mClearQueue));
        } else if (i == 24) {
            PlayQueueItem playQueueItem = (PlayQueueItem) m.mData;
            this.mPlayQueueItem = playQueueItem;
            if (playQueueItem == null) {
                submitToMainThread(new TaskMessage(25, Integer.valueOf(this.mPlayPosition)));
                submitToMainThread(new TaskMessage(7, null));
            } else if (playQueueItem.getId().isPodcastDomain()) {
                submitToBackground(new GetSavedPodcastPositionCallable(this.mExecutionContext.backendManager(), this.mPlayQueueItem));
            } else {
                submitToBackground(new GetPlayContextCallable(this.mExecutionContext.context(), this.mPosition, this.mPlayQueueItem, 0L, false, this.mExecutionContext.backendManager(), this.mIsWoodstockMode, this.mIsPodcastMode, true, this.mIsPlayingRemotely, PlaybackJustification.firstInContainer()));
            }
        } else if (i == 27) {
            if (this.mPlayWhenReady) {
                submitToMainThread(new TaskMessage(9, m.mData));
            } else {
                submitToMainThread(new TaskMessage(10, m.mData));
            }
            submitToMainThread(new TaskMessage(7, null));
        } else if (i == 28) {
            submitToBackground(new GetPlayContextCallable(this.mExecutionContext.context(), this.mPosition, this.mPlayQueueItem, ((Long) m.mData).longValue(), false, this.mExecutionContext.backendManager(), this.mIsWoodstockMode, this.mIsPodcastMode, true, this.mIsPlayingRemotely, PlaybackJustification.firstInContainer()));
        } else {
            String valueOf = String.valueOf(m);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 22);
            sb.append("unhandled TaskMessage ");
            sb.append(valueOf);
            Log.w("PlaySongListTask", sb.toString());
        }
    }
}
