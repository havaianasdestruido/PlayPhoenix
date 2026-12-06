package com.google.android.music.playback2.tasks;

import com.google.android.music.playback2.ExecutionContext;
import com.google.android.music.playback2.PlaybackServiceState;
import com.google.android.music.playback2.callables.DeleteQueueItemCallable;
import com.google.android.music.playback2.runtime.Task;
import com.google.android.music.playback2.runtime.TaskMessage;
import com.google.android.music.utils.DebugUtils;

/* loaded from: classes2.dex */
public class DeleteQueueItemTask extends Task {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.PLAYBACK_SERVICE);
    private final long mQueueItemId;

    public DeleteQueueItemTask(ExecutionContext executionContext, long queueItemId) {
        super(executionContext);
        this.mQueueItemId = queueItemId;
        if (LOGV) {
            logd(String.format("DeleteQueueItem=%s", Long.valueOf(queueItemId)));
        }
    }

    @Override // com.google.android.music.playback2.runtime.Task
    public void start(PlaybackServiceState state) {
        submitToBackground(new DeleteQueueItemCallable(this.mExecutionContext.playQueue(), this.mQueueItemId));
    }

    @Override // com.google.android.music.playback2.runtime.Task
    public void onMessage(TaskMessage m) {
        if (m.mId == 3) {
            submitToMainThread(m);
            submitToMainThread(new TaskMessage(7, null));
            return;
        }
        String valueOf = String.valueOf(m);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 25);
        sb.append("Unsupported TaskMessage: ");
        sb.append(valueOf);
        throw new IllegalArgumentException(sb.toString());
    }
}
