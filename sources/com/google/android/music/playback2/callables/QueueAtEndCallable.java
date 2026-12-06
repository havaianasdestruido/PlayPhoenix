package com.google.android.music.playback2.callables;

import com.google.android.music.medialist.SongList;
import com.google.android.music.playback2.runtime.TaskCallable;
import com.google.android.music.store.PlayQueue;

/* loaded from: classes2.dex */
public class QueueAtEndCallable implements TaskCallable<Boolean> {
    private final boolean mIsRadio;
    private final PlayQueue mPlayQueue;
    private final SongList mSongList;

    public QueueAtEndCallable(SongList songList, PlayQueue playQueue, boolean isRadio) {
        this.mSongList = songList;
        this.mPlayQueue = playQueue;
        this.mIsRadio = isRadio;
    }

    @Override // java.util.concurrent.Callable
    public Boolean call() throws Exception {
        if (this.mIsRadio) {
            return Boolean.valueOf(this.mPlayQueue.queueAtEndAsPlayState(this.mSongList));
        }
        return Boolean.valueOf(this.mPlayQueue.queueAtEndAsQueueState(this.mSongList));
    }

    @Override // com.google.android.music.playback2.runtime.TaskCallable
    public int getTaskMessageId() {
        return 3;
    }
}
