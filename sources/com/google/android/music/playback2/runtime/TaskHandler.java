package com.google.android.music.playback2.runtime;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.music.log.Log;
import com.google.android.music.utils.DebugUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class TaskHandler extends Handler {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.PLAYBACK_SERVICE);
    private final Task mTask;

    public TaskHandler(Task task) {
        super(Looper.getMainLooper());
        this.mTask = task;
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        if (msg.what == 1) {
            if (LOGV) {
                Task task = this.mTask;
                String valueOf = String.valueOf(msg.obj);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 29);
                sb.append("Deliver message: taskMessage=");
                sb.append(valueOf);
                task.logd(sb.toString());
            }
            this.mTask.onMessage((TaskMessage) msg.obj);
            return;
        }
        String valueOf2 = String.valueOf(msg);
        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 19);
        sb2.append("Unhandled message: ");
        sb2.append(valueOf2);
        Log.wtf("TaskHandler", sb2.toString());
    }

    public void deliverBackgroundResult(TaskMessage result) {
        sendMessage(obtainMessage(1, result));
    }
}
