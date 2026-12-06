package com.google.android.music.playback2.tasks;

import android.content.SharedPreferences;
import com.google.android.music.playback2.ExecutionContext;
import com.google.android.music.playback2.PlaybackServiceState;
import com.google.android.music.playback2.callables.SaveStateCallable;
import com.google.android.music.playback2.runtime.Task;
import com.google.android.music.playback2.runtime.TaskMessage;
import com.google.android.music.utils.DebugUtils;

/* loaded from: classes2.dex */
public class SaveStateTask extends Task {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.PLAYBACK_SERVICE);
    private final SharedPreferences mPrefs;
    private final PlaybackServiceState mState;

    public SaveStateTask(ExecutionContext executionContext, PlaybackServiceState state, SharedPreferences prefs) {
        super(executionContext);
        this.mState = state;
        this.mPrefs = prefs;
        if (LOGV) {
            logd("SaveStateTask");
        }
    }

    @Override // com.google.android.music.playback2.runtime.Task
    public void start(PlaybackServiceState state) {
        submitToBackground(new SaveStateCallable(this.mExecutionContext.context(), this.mState, this.mExecutionContext.woodstockManager(), this.mPrefs));
    }

    @Override // com.google.android.music.playback2.runtime.Task
    public void onMessage(TaskMessage m) {
        if (m.mId == 2) {
            submitToMainThread(new TaskMessage(7, null));
        }
    }
}
