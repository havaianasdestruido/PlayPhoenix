package com.google.android.music.playback2.runtime;

import com.google.android.music.log.Log;
import com.google.android.music.playback2.ExecutionContext;
import com.google.android.music.playback2.PlaybackServiceState;
import com.google.android.music.utils.DebugUtils;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public abstract class Task {
    protected CustomFutureTask<TaskMessage> mCurrentTask;
    protected ExecutionContext mExecutionContext;
    protected State mState = State.INIT;
    protected TaskHandler mTaskHandler = new TaskHandler(this);
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.PLAYBACK_SERVICE);
    private static final long DEFAULT_TIMEOUT = TimeUnit.SECONDS.toMillis(5);

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes2.dex */
    public enum State {
        INIT,
        CANCELED
    }

    public abstract void onMessage(TaskMessage r);

    public abstract void start(PlaybackServiceState state);

    public Task(ExecutionContext executionContext) {
        this.mExecutionContext = executionContext;
    }

    protected void transition(State newState) {
        this.mState = newState;
    }

    public void cancel() {
        CustomFutureTask<TaskMessage> customFutureTask = this.mCurrentTask;
        if (customFutureTask != null) {
            customFutureTask.cancel(true);
        }
        transition(State.CANCELED);
    }

    public long getTimeout() {
        return DEFAULT_TIMEOUT;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void submitToBackground(TaskCallable callable) {
        CustomFutureTask<TaskMessage> customFutureTask = new CustomFutureTask<>(this.mExecutionContext.wakeLock(), this.mTaskHandler, callable);
        if (LOGV) {
            String valueOf = String.valueOf(callable);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 29);
            sb.append("submitToBackground: callable=");
            sb.append(valueOf);
            logd(sb.toString());
        }
        this.mCurrentTask = customFutureTask;
        if (!this.mExecutionContext.executorService().isShutdown()) {
            this.mExecutionContext.executorService().submit(customFutureTask);
        } else {
            Log.e("MusicServiceTask", "Execution service has been shutdown. Not submitting task.");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void submitToMainThread(TaskMessage message) {
        if (LOGV) {
            String valueOf = String.valueOf(message);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 28);
            sb.append("submitToMainThread: message=");
            sb.append(valueOf);
            logd(sb.toString());
        }
        TaskMessenger taskMessenger = this.mExecutionContext.getTaskMessenger();
        if (taskMessenger != null) {
            taskMessenger.sendMainThreadRequest(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void logd(String msg) {
        Log.d("MusicServiceTask", String.format("%s %s", getClass().getSimpleName(), msg));
    }
}
