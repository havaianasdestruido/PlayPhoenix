package com.google.android.music.playback2.tasks;

import com.google.android.music.playback2.ExecutionContext;
import com.google.android.music.playback2.PlaybackServiceState;
import com.google.android.music.playback2.callables.MoveQueueItemCallable;
import com.google.android.music.playback2.runtime.Task;
import com.google.android.music.playback2.runtime.TaskMessage;
import com.google.android.music.utils.DebugUtils;

/* loaded from: classes2.dex */
public class MoveQueueItemTask extends Task {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.PLAYBACK_SERVICE);
    private final int mFromPos;
    private final int mToPos;

    public MoveQueueItemTask(ExecutionContext executionContext, int fromPos, int toPos) {
        super(executionContext);
        this.mFromPos = fromPos;
        this.mToPos = toPos;
        if (LOGV) {
            logd(String.format("MoveQueueItemTask [fromPos=%s, toPos=%s]", Integer.valueOf(fromPos), Integer.valueOf(toPos)));
        }
    }

    @Override // com.google.android.music.playback2.runtime.Task
    public void start(PlaybackServiceState state) {
        submitToBackground(new MoveQueueItemCallable(this.mExecutionContext.playQueue(), this.mFromPos, this.mToPos));
    }

    @Override // com.google.android.music.playback2.runtime.Task
    public void onMessage(TaskMessage m) {
        if (m.mId == 3) {
            submitToMainThread(m);
            if (((Boolean) m.mData).booleanValue()) {
                submitToMainThread(new TaskMessage(3, null));
            }
            submitToMainThread(new TaskMessage(7, null));
        }
    }
}
