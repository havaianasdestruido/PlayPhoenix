package com.google.android.music.playback2.callables;

import com.google.android.music.medialist.SongList;
import com.google.android.music.playback2.runtime.TaskCallable;
import com.google.android.music.store.PlayQueue;

/* loaded from: classes2.dex */
public class QueueAtStartCallable implements TaskCallable<Integer> {
    private final boolean mClearQueue;
    private final int mContainerPosition;
    private final PlayQueue mPlayQueue;
    private final boolean mRandomize;
    private final SongList mSongList;

    public QueueAtStartCallable(SongList songList, int containerPosition, PlayQueue playQueue, boolean randomize, boolean clearQueue) {
        this.mSongList = songList;
        this.mContainerPosition = containerPosition;
        this.mPlayQueue = playQueue;
        this.mRandomize = randomize;
        this.mClearQueue = clearQueue;
    }

    @Override // java.util.concurrent.Callable
    public Integer call() throws Exception {
        if (this.mClearQueue) {
            this.mPlayQueue.clearQueue(false);
        }
        if (this.mPlayQueue.queueAtStart(this.mSongList, this.mContainerPosition, this.mRandomize)) {
            return Integer.valueOf(this.mPlayQueue.getCurrentPosition());
        }
        return -1;
    }

    @Override // com.google.android.music.playback2.runtime.TaskCallable
    public int getTaskMessageId() {
        return 3;
    }
}
