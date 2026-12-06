package com.google.android.music.playback2.runtime;

import com.google.android.music.log.Log;
import com.google.android.music.playback2.PlaybackServiceState;
import com.google.android.music.playback2.runtime.TaskManager;
import com.google.android.music.utils.Clock;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.FeedbackBucketType;
import com.google.android.music.utils.SilentFeedbackHandler;
import com.google.android.music.utils.SilentFeedbackType;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class TaskManagerImpl implements TaskManager {
    private static Clock sClock;
    private static boolean sIsProfilerEnabled = DebugUtils.isLoggable(DebugUtils.MusicTag.PROFILER);
    private Task mCurrentTask;
    private final List<Task> mPendingTasks = new ArrayList();
    private final SilentFeedbackHandler mSilentFeedbackHandler;
    private long mStartTimeMillis;
    private final PlaybackServiceState mState;
    private final TaskManager.TaskSender mTaskSender;

    public TaskManagerImpl(TaskManager.TaskSender taskSender, PlaybackServiceState state, Clock clock, SilentFeedbackHandler silentFeedbackHandler) {
        this.mTaskSender = taskSender;
        this.mState = state;
        sClock = clock;
        this.mSilentFeedbackHandler = silentFeedbackHandler;
    }

    @Override // com.google.android.music.playback2.runtime.TaskManager
    public void dump(PrintWriter writer) {
        writer.println("TaskManagerImpl:");
        String valueOf = String.valueOf(this.mCurrentTask);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 13);
        sb.append("mCurrentTask=");
        sb.append(valueOf);
        writer.println(sb.toString());
        String valueOf2 = String.valueOf(this.mPendingTasks);
        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 14);
        sb2.append("mPendingTasks=");
        sb2.append(valueOf2);
        writer.println(sb2.toString());
    }

    @Override // com.google.android.music.playback2.runtime.TaskManager
    public void submit(List<Task> tasks) {
        this.mPendingTasks.addAll(tasks);
        this.mTaskSender.sendStartNextTask();
    }

    @Override // com.google.android.music.playback2.runtime.TaskManager
    public void submit(Task task) {
        this.mPendingTasks.add(task);
        this.mTaskSender.sendStartNextTask();
    }

    @Override // com.google.android.music.playback2.runtime.TaskManager
    public Task getCurrentTask() {
        return this.mCurrentTask;
    }

    @Override // com.google.android.music.playback2.runtime.TaskManager
    public void cancelTask(Task task) {
        Iterator<Task> it = this.mPendingTasks.iterator();
        while (it.hasNext()) {
            if (it.next() == task) {
                it.remove();
            }
        }
        Task task2 = this.mCurrentTask;
        if (task2 == task) {
            task2.cancel();
            onTaskFinished();
        }
    }

    @Override // com.google.android.music.playback2.runtime.TaskManager
    public void onStartNextTask() {
        String valueOf = String.valueOf(this.mCurrentTask);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 30);
        sb.append("onStartNextTask current task: ");
        sb.append(valueOf);
        Log.i("TaskManagerImpl", sb.toString());
        if (!this.mPendingTasks.isEmpty()) {
            if (this.mCurrentTask == null) {
                this.mCurrentTask = this.mPendingTasks.remove(0);
                this.mStartTimeMillis = sClock.elapsedRealtimeInMilliseconds();
                String valueOf2 = String.valueOf(this.mCurrentTask);
                long j = this.mStartTimeMillis;
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 49);
                sb2.append("starting next task: ");
                sb2.append(valueOf2);
                sb2.append(" at time ");
                sb2.append(j);
                Log.i("TaskManagerImpl", sb2.toString());
                PlaybackServiceState playbackServiceState = new PlaybackServiceState();
                playbackServiceState.copy(this.mState);
                this.mCurrentTask.start(playbackServiceState);
                return;
            }
            long elapsedRealtimeInMilliseconds = sClock.elapsedRealtimeInMilliseconds() - this.mStartTimeMillis;
            if (elapsedRealtimeInMilliseconds > this.mCurrentTask.getTimeout()) {
                this.mSilentFeedbackHandler.reportError(SilentFeedbackType.TASK_TIMEOUT, FeedbackBucketType.OTHER_REPORT);
                String valueOf3 = String.valueOf(this.mCurrentTask);
                StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf3).length() + 54);
                sb3.append("cancelling task ");
                sb3.append(valueOf3);
                sb3.append(" exceeded timeout ");
                sb3.append(elapsedRealtimeInMilliseconds);
                Log.i("TaskManagerImpl", sb3.toString());
                cancelTask(this.mCurrentTask);
            }
        }
    }

    @Override // com.google.android.music.playback2.runtime.TaskManager
    public void onTaskFinished() {
        String valueOf = String.valueOf(this.mCurrentTask);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 15);
        sb.append("Task finished: ");
        sb.append(valueOf);
        Log.i("TaskManagerImpl", sb.toString());
        if (sIsProfilerEnabled) {
            Log.d(DebugUtils.MusicTag.PROFILER.toString(), String.format("%s duration=%04dms task=%s", "TaskManagerImpl", Long.valueOf(sClock.elapsedRealtimeInMilliseconds() - this.mStartTimeMillis), this.mCurrentTask));
        }
        this.mCurrentTask = null;
        onStartNextTask();
    }

    @Override // com.google.android.music.playback2.runtime.TaskManager
    public void clear() {
        Task task = this.mCurrentTask;
        if (task != null) {
            task.cancel();
        }
        this.mPendingTasks.clear();
    }
}
