package com.google.android.music.playback2.tasks;

import com.google.android.music.medialist.SongList;
import com.google.android.music.playback2.ExecutionContext;
import com.google.android.music.playback2.PlaybackServiceState;
import com.google.android.music.playback2.callables.QueueAfterCurrentCallable;
import com.google.android.music.playback2.runtime.Task;
import com.google.android.music.playback2.runtime.TaskMessage;
import com.google.android.music.utils.DebugUtils;

/* loaded from: classes2.dex */
public class PlayNextTask extends Task {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.PLAYBACK_SERVICE);
    private final SongList mSongList;

    public PlayNextTask(ExecutionContext executionContext, SongList list) {
        super(executionContext);
        this.mSongList = list;
        if (LOGV) {
            logd(String.format("PlayNextTask songlist=%s", list));
        }
    }

    @Override // com.google.android.music.playback2.runtime.Task
    public void start(PlaybackServiceState state) {
        submitToBackground(new QueueAfterCurrentCallable(this.mSongList, this.mExecutionContext.playQueue()));
    }

    @Override // com.google.android.music.playback2.runtime.Task
    public void onMessage(TaskMessage m) {
        if (m.mId == 3) {
            submitToMainThread(m);
            submitToMainThread(new TaskMessage(7, null));
        }
    }
}
