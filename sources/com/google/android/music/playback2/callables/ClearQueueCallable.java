package com.google.android.music.playback2.callables;

import com.google.android.music.playback2.runtime.TaskCallable;
import com.google.android.music.store.PlayQueue;

/* loaded from: classes2.dex */
public class ClearQueueCallable implements TaskCallable<Void> {
    private final PlayQueue mPlayQueue;

    public ClearQueueCallable(PlayQueue playQueue) {
        this.mPlayQueue = playQueue;
    }

    @Override // java.util.concurrent.Callable
    public Void call() throws Exception {
        this.mPlayQueue.clearQueue(true);
        return null;
    }

    @Override // com.google.android.music.playback2.runtime.TaskCallable
    public int getTaskMessageId() {
        return 3;
    }
}
