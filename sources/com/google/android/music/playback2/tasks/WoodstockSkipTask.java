package com.google.android.music.playback2.tasks;

import com.google.android.music.log.Log;
import com.google.android.music.playback.PlaybackJustification;
import com.google.android.music.playback2.ExecutionContext;
import com.google.android.music.playback2.PlayQueueItem;
import com.google.android.music.playback2.PlaybackServiceState;
import com.google.android.music.playback2.callables.GetPlayContextCallable;
import com.google.android.music.playback2.callables.GetPlayQueueItemCallable;
import com.google.android.music.playback2.callables.WoodstockSkipCallable;
import com.google.android.music.playback2.runtime.Task;
import com.google.android.music.playback2.runtime.TaskMessage;
import com.google.android.music.utils.DebugUtils;

/* loaded from: classes2.dex */
public class WoodstockSkipTask extends Task {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.PLAYBACK_SERVICE);
    private boolean mIsPlayingRemotely;
    private final int mPositionInQueue;
    private final long mPositionMillis;
    private final PlayQueueItem mQueueItem;

    public WoodstockSkipTask(ExecutionContext executionContext, PlayQueueItem item, int positionInQueue, long positionMillis, boolean isPlayingRemotely) {
        super(executionContext);
        this.mQueueItem = item;
        this.mPositionInQueue = positionInQueue;
        this.mPositionMillis = positionMillis;
        this.mIsPlayingRemotely = isPlayingRemotely;
        if (LOGV) {
            String valueOf = String.valueOf(String.format("[queueItem = %s, positionInQueue=%s positionMillis=%s mIsPlayingRemotely=%s]", item, Integer.valueOf(positionInQueue), Long.valueOf(this.mPositionMillis), Boolean.valueOf(this.mIsPlayingRemotely)));
            logd(valueOf.length() != 0 ? "WoodstockSkipTask ".concat(valueOf) : new String("WoodstockSkipTask "));
        }
    }

    @Override // com.google.android.music.playback2.runtime.Task
    public void start(PlaybackServiceState state) {
        submitToBackground(new WoodstockSkipCallable(this.mExecutionContext.context(), this.mExecutionContext.woodstockManager(), this.mQueueItem));
    }

    @Override // com.google.android.music.playback2.runtime.Task
    public void onMessage(TaskMessage m) {
        int i = m.mId;
        if (i != 14) {
            if (i == 24) {
                if (m.mData == null) {
                    submitToMainThread(new TaskMessage(25, Integer.valueOf(this.mPositionInQueue)));
                    submitToMainThread(new TaskMessage(7, null));
                    return;
                }
                submitToBackground(new GetPlayContextCallable(this.mExecutionContext.context(), this.mPositionInQueue, (PlayQueueItem) m.mData, this.mPositionMillis, false, this.mExecutionContext.backendManager(), true, false, true, this.mIsPlayingRemotely, PlaybackJustification.userNext()));
                return;
            } else if (i == 27) {
                submitToMainThread(new TaskMessage(9, m.mData));
                submitToMainThread(new TaskMessage(7, null));
                return;
            } else {
                String valueOf = String.valueOf(m);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 22);
                sb.append("unhandled TaskMessage ");
                sb.append(valueOf);
                Log.w("WoodstockSkipTask", sb.toString());
                return;
            }
        }
        Integer num = (Integer) m.mData;
        int intValue = num.intValue();
        if (intValue == -3) {
            submitToMainThread(new TaskMessage(32, null));
            submitToMainThread(new TaskMessage(7, null));
        } else if (intValue == -2 || intValue == -1) {
            submitToMainThread(new TaskMessage(15, null));
            submitToMainThread(new TaskMessage(7, null));
        } else if (intValue == 0) {
            submitToBackground(new GetPlayQueueItemCallable(this.mPositionInQueue, this.mExecutionContext.backendManager(), true, this.mExecutionContext.networkPolicyMonitor(), this.mExecutionContext.networkConnectivityManager(), true, PlaybackJustification.userExplicit(), this.mIsPlayingRemotely));
        } else {
            String valueOf2 = String.valueOf(num);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 31);
            sb2.append("Unexpected skip attempt result ");
            sb2.append(valueOf2);
            Log.w("WoodstockSkipTask", sb2.toString());
            submitToMainThread(new TaskMessage(15, null));
            submitToMainThread(new TaskMessage(7, null));
        }
    }
}
