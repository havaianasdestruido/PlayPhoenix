package com.google.android.music.playback2.tasks;

import com.google.android.music.playback2.ExecutionContext;
import com.google.android.music.playback2.PlaybackServiceState;
import com.google.android.music.playback2.callables.SetQueuePositionCallable;
import com.google.android.music.playback2.runtime.Task;
import com.google.android.music.playback2.runtime.TaskMessage;
import com.google.android.music.utils.DebugUtils;

/* loaded from: classes2.dex */
public class SetQueuePositionTask extends Task {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.PLAYBACK_SERVICE);
    private final int mPosition;

    public SetQueuePositionTask(ExecutionContext executionContext, int position) {
        super(executionContext);
        this.mPosition = position;
        if (LOGV) {
            StringBuilder sb = new StringBuilder(32);
            sb.append("SetQueuePositionTask=");
            sb.append(position);
            logd(sb.toString());
        }
    }

    @Override // com.google.android.music.playback2.runtime.Task
    public void start(PlaybackServiceState state) {
        submitToBackground(new SetQueuePositionCallable(this.mExecutionContext.playQueue(), this.mPosition, null));
    }

    @Override // com.google.android.music.playback2.runtime.Task
    public void onMessage(TaskMessage m) {
        if (m.mId == 3) {
            submitToMainThread(new TaskMessage(7, null));
        }
    }
}
