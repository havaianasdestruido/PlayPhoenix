package com.google.android.music.playback2.runtime;

import android.os.PowerManager;
import com.google.android.music.playback2.runtime.TaskMessage;
import com.google.android.music.utils.DebugUtils;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* loaded from: classes2.dex */
class CustomFutureTask<V extends TaskMessage> extends FutureTask<V> {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.PLAYBACK_SERVICE);
    private final TaskHandler mTaskHandler;
    private final int mTaskMessageId;

    public CustomFutureTask(PowerManager.WakeLock wakeLock, TaskHandler taskHandler, TaskCallable<V> callable) {
        super(new CallableWrapper(wakeLock, callable));
        this.mTaskHandler = taskHandler;
        this.mTaskMessageId = callable.getTaskMessageId();
    }

    @Override // java.util.concurrent.FutureTask
    protected void done() {
        try {
            if (!isCancelled()) {
                this.mTaskHandler.deliverBackgroundResult(new TaskMessage(this.mTaskMessageId, get()));
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
    }
}
