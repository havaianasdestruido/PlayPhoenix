package com.google.android.music.playback2.callables;

import com.google.android.music.playback2.runtime.TaskCallable;
import com.google.android.music.store.PlayQueue;

/* loaded from: classes2.dex */
public class DeleteQueueItemCallable implements TaskCallable<Boolean> {
    private final PlayQueue mPlayQueue;
    private final long mQueueItemId;

    public DeleteQueueItemCallable(PlayQueue playQueue, long queueItemId) {
        this.mPlayQueue = playQueue;
        this.mQueueItemId = queueItemId;
    }

    @Override // java.util.concurrent.Callable
    public Boolean call() throws Exception {
        return Boolean.valueOf(this.mPlayQueue.deleteItemByQueueItemId(this.mQueueItemId));
    }

    @Override // com.google.android.music.playback2.runtime.TaskCallable
    public int getTaskMessageId() {
        return 3;
    }
}
