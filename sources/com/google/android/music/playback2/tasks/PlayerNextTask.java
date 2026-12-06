package com.google.android.music.playback2.tasks;

import com.google.android.music.log.Log;
import com.google.android.music.playback2.ExecutionContext;
import com.google.android.music.playback2.PlaybackServiceState;
import com.google.android.music.playback2.callables.SetQueuePositionCallable;
import com.google.android.music.playback2.players.PlayContext;
import com.google.android.music.playback2.runtime.Task;
import com.google.android.music.playback2.runtime.TaskMessage;
import com.google.android.music.utils.DebugUtils;

/* loaded from: classes2.dex */
public class PlayerNextTask extends Task {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.PLAYBACK_SERVICE);
    private final PlayContext mPlayContext;
    private final int mPosition;

    public PlayerNextTask(ExecutionContext executionContext, int position, PlayContext playContext) {
        super(executionContext);
        this.mPosition = position;
        this.mPlayContext = playContext;
        if (LOGV) {
            String valueOf = String.valueOf(playContext);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 39);
            sb.append("PlayerNextTask=");
            sb.append(position);
            sb.append(" PlayContext=");
            sb.append(valueOf);
            logd(sb.toString());
        }
    }

    @Override // com.google.android.music.playback2.runtime.Task
    public void start(PlaybackServiceState state) {
        submitToBackground(new SetQueuePositionCallable(this.mExecutionContext.playQueue(), this.mPosition, this.mPlayContext));
    }

    @Override // com.google.android.music.playback2.runtime.Task
    public void onMessage(TaskMessage m) {
        if (m.mId == 3) {
            if (((Boolean) m.mData).booleanValue()) {
                submitToMainThread(new TaskMessage(22, null));
            } else {
                Log.w("PlayerNextTask", "Setting the queue position failed");
            }
            submitToMainThread(new TaskMessage(7, null));
        }
    }
}
