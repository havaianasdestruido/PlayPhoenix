package com.google.android.music.playback2.tasks;

import com.google.android.music.playback2.ExecutionContext;
import com.google.android.music.playback2.PlaybackServiceState;
import com.google.android.music.playback2.callables.SetShuffleModeCallable;
import com.google.android.music.playback2.runtime.Task;
import com.google.android.music.playback2.runtime.TaskMessage;
import com.google.android.music.utils.DebugUtils;

/* loaded from: classes2.dex */
public class SetShuffleModeTask extends Task {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.PLAYBACK_SERVICE);
    private final int mShuffleMode;

    public SetShuffleModeTask(ExecutionContext executionContext, int shuffleMode) {
        super(executionContext);
        this.mShuffleMode = shuffleMode;
        if (LOGV) {
            logd(String.format("SetShuffleModeTask shuffleMode=%d", Integer.valueOf(shuffleMode)));
        }
    }

    @Override // com.google.android.music.playback2.runtime.Task
    public void start(PlaybackServiceState state) {
        submitToBackground(new SetShuffleModeCallable(this.mExecutionContext.playQueue(), this.mShuffleMode));
    }

    @Override // com.google.android.music.playback2.runtime.Task
    public void onMessage(TaskMessage m) {
        if (m.mId == 3) {
            submitToMainThread(m);
            submitToMainThread(new TaskMessage(7, null));
        }
    }
}
