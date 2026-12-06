package com.google.android.music.playback2.runtime;

import java.io.PrintWriter;
import java.util.List;

/* loaded from: classes2.dex */
public interface TaskManager {

    /* loaded from: classes2.dex */
    public interface TaskSender {
        void sendStartNextTask();
    }

    void cancelTask(Task task);

    void clear();

    void dump(PrintWriter writer);

    Task getCurrentTask();

    void onStartNextTask();

    void onTaskFinished();

    void submit(Task task);

    void submit(List<Task> tasks);
}
