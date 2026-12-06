package com.google.android.music.playback2.callables;

import com.google.android.music.playback2.runtime.TaskCallable;
import com.google.android.music.store.PlayQueue;

/* loaded from: classes2.dex */
public class SetShuffleModeCallable implements TaskCallable<Boolean> {
    private final PlayQueue mPlayQueue;
    private final int mShuffleMode;

    public SetShuffleModeCallable(PlayQueue playQueue, int mode) {
        this.mPlayQueue = playQueue;
        this.mShuffleMode = mode;
    }

    @Override // java.util.concurrent.Callable
    public Boolean call() throws Exception {
        boolean unshuffle;
        if (this.mShuffleMode == 1) {
            unshuffle = this.mPlayQueue.shuffle();
        } else {
            unshuffle = this.mPlayQueue.unshuffle();
        }
        return Boolean.valueOf(unshuffle);
    }

    @Override // com.google.android.music.playback2.runtime.TaskCallable
    public int getTaskMessageId() {
        return 3;
    }
}
