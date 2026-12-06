package com.google.android.music.playback2.tasks;

import android.content.SharedPreferences;
import com.google.android.music.mix.WoodstockManager;
import com.google.android.music.playback2.CastAutoReconnectManager;
import com.google.android.music.playback2.ExecutionContext;
import com.google.android.music.playback2.PlaybackServiceState;
import com.google.android.music.playback2.callables.ReloadStateCallable;
import com.google.android.music.playback2.runtime.Task;
import com.google.android.music.playback2.runtime.TaskMessage;
import com.google.android.music.utils.DebugUtils;

/* loaded from: classes2.dex */
public class ReloadStateTask extends Task {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.PLAYBACK_SERVICE);
    private final CastAutoReconnectManager mCastAutoReconnectManager;
    private final SharedPreferences mPrefs;
    private final PlaybackServiceState mState;
    private final WoodstockManager mWoodstockManager;

    public ReloadStateTask(ExecutionContext executionContext, PlaybackServiceState state, SharedPreferences prefs, CastAutoReconnectManager castAutoReconnectManager, WoodstockManager woodstockManager) {
        super(executionContext);
        this.mState = state;
        this.mPrefs = prefs;
        this.mCastAutoReconnectManager = castAutoReconnectManager;
        this.mWoodstockManager = woodstockManager;
        if (LOGV) {
            logd("ReloadStateTask");
        }
    }

    @Override // com.google.android.music.playback2.runtime.Task
    public void start(PlaybackServiceState state) {
        submitToBackground(new ReloadStateCallable(this.mExecutionContext.context(), this.mState, this.mPrefs, this.mCastAutoReconnectManager, this.mWoodstockManager));
    }

    @Override // com.google.android.music.playback2.runtime.Task
    public void onMessage(TaskMessage m) {
        if (m.mId == 1) {
            submitToMainThread(m);
            submitToMainThread(new TaskMessage(7, null));
        }
    }
}
