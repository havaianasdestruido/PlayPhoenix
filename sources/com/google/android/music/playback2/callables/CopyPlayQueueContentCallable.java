package com.google.android.music.playback2.callables;

import com.google.android.music.playback2.runtime.TaskCallable;
import com.google.android.music.store.PlayQueue;

/* loaded from: classes2.dex */
public class CopyPlayQueueContentCallable implements TaskCallable<Void> {
    private final PlayQueue mNewPlayQueue;
    private final PlayQueue mOldPlayQueue;

    public CopyPlayQueueContentCallable(PlayQueue oldPlayQueue, PlayQueue newPlayQueue) {
        this.mNewPlayQueue = newPlayQueue;
        this.mOldPlayQueue = oldPlayQueue;
    }

    @Override // java.util.concurrent.Callable
    public Void call() throws Exception {
        if (!this.mNewPlayQueue.equals(this.mOldPlayQueue)) {
            this.mNewPlayQueue.copyFromPlayQueue(this.mOldPlayQueue);
            return null;
        }
        return null;
    }

    @Override // com.google.android.music.playback2.runtime.TaskCallable
    public int getTaskMessageId() {
        return 6;
    }
}
