package com.google.android.music.store;

import android.database.Cursor;
import android.os.CancellationSignal;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.SongList;
import com.google.android.music.playback2.PlayQueueItem;
import com.google.android.music.store.PlayQueue;
import com.google.common.base.Preconditions;
import java.io.PrintWriter;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes2.dex */
public class DelegatingPlayQueue implements PlayQueue {
    private PlayQueue mActivePlayQueue = null;
    private Set<PlayQueue.Listener> mListeners = new HashSet();
    private PlayQueue.Listener mPlayQueueListener = new PlayQueue.Listener() { // from class: com.google.android.music.store.DelegatingPlayQueue.1
        @Override // com.google.android.music.store.PlayQueue.Listener
        public void onQueueChanged(PlayQueue.PlayQueueState newState) {
            for (PlayQueue.Listener listener : DelegatingPlayQueue.this.mListeners) {
                listener.onQueueChanged(newState);
            }
        }

        @Override // com.google.android.music.store.PlayQueue.Listener
        public void onQueuePositionChanged(int newQueuePosition, PlayQueueItem queueItem) {
            for (PlayQueue.Listener listener : DelegatingPlayQueue.this.mListeners) {
                listener.onQueuePositionChanged(newQueuePosition, queueItem);
            }
        }

        @Override // com.google.android.music.store.PlayQueue.Listener
        public void onShuffleModeChanged(int shuffleMode, int newQueuePosition) {
            for (PlayQueue.Listener listener : DelegatingPlayQueue.this.mListeners) {
                listener.onShuffleModeChanged(shuffleMode, newQueuePosition);
            }
        }
    };

    public void setPlayQueue(PlayQueue playQueue) {
        Preconditions.checkNotNull(playQueue);
        if (playQueue.equals(this.mActivePlayQueue)) {
            String valueOf = String.valueOf(playQueue);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 32);
            sb.append("SetPlayQueue: ");
            sb.append(valueOf);
            sb.append(" is already active");
            Log.d("DelegatingPlayQueue", sb.toString());
            return;
        }
        PlayQueue playQueue2 = this.mActivePlayQueue;
        if (playQueue2 != null) {
            playQueue2.unregisterOnQueueChangedListener(this.mPlayQueueListener);
        }
        this.mActivePlayQueue = playQueue;
        playQueue.registerOnQueueChangedListener(this.mPlayQueueListener);
    }

    public PlayQueue getPlayQueue() {
        return this.mActivePlayQueue;
    }

    public void destroy() {
        PlayQueue playQueue = this.mActivePlayQueue;
        if (playQueue != null) {
            playQueue.unregisterOnQueueChangedListener(this.mPlayQueueListener);
            this.mActivePlayQueue = null;
        }
        this.mListeners.clear();
    }

    @Override // com.google.android.music.store.PlayQueue
    public boolean queueAtStart(SongList songList, int containerPosition, boolean shuffleList) {
        return this.mActivePlayQueue.queueAtStart(songList, containerPosition, shuffleList);
    }

    @Override // com.google.android.music.store.PlayQueue
    public boolean queueAfterCurrent(SongList songList) {
        return this.mActivePlayQueue.queueAfterCurrent(songList);
    }

    @Override // com.google.android.music.store.PlayQueue
    public boolean queueAtEndAsQueueState(SongList songList) {
        return this.mActivePlayQueue.queueAtEndAsQueueState(songList);
    }

    @Override // com.google.android.music.store.PlayQueue
    public boolean queueAtEndAsPlayState(SongList songList) {
        return this.mActivePlayQueue.queueAtEndAsPlayState(songList);
    }

    @Override // com.google.android.music.store.PlayQueue
    public boolean shuffle() {
        return this.mActivePlayQueue.shuffle();
    }

    @Override // com.google.android.music.store.PlayQueue
    public boolean unshuffle() {
        return this.mActivePlayQueue.unshuffle();
    }

    @Override // com.google.android.music.store.PlayQueue
    public int getShuffleMode() {
        return this.mActivePlayQueue.getShuffleMode();
    }

    @Override // com.google.android.music.store.PlayQueue
    public int getCurrentPosition() {
        return this.mActivePlayQueue.getCurrentPosition();
    }

    @Override // com.google.android.music.store.PlayQueue
    public boolean moveItem(int fromPos, int toPos) {
        return this.mActivePlayQueue.moveItem(fromPos, toPos);
    }

    @Override // com.google.android.music.store.PlayQueue
    public boolean deleteItemByQueueItemId(long queueItemId) {
        return this.mActivePlayQueue.deleteItemByQueueItemId(queueItemId);
    }

    @Override // com.google.android.music.store.PlayQueue
    public void clearQueue(boolean notifyListeners) {
        this.mActivePlayQueue.clearQueue(notifyListeners);
    }

    @Override // com.google.android.music.store.PlayQueue
    public boolean clearQueueAfterPosition(int position) {
        return this.mActivePlayQueue.clearQueueAfterPosition(position);
    }

    @Override // com.google.android.music.store.PlayQueue
    public PlayQueueItem getPlayQueueItem(int position) {
        return this.mActivePlayQueue.getPlayQueueItem(position);
    }

    @Override // com.google.android.music.store.PlayQueue
    public int getQueueLength() {
        return this.mActivePlayQueue.getQueueLength();
    }

    @Override // com.google.android.music.store.PlayQueue
    public PlayQueue.PlayQueueState getPlayQueueState() {
        return this.mActivePlayQueue.getPlayQueueState();
    }

    @Override // com.google.android.music.store.PlayQueue
    public boolean setCurrentPosition(int position) {
        return this.mActivePlayQueue.setCurrentPosition(position);
    }

    @Override // com.google.android.music.store.PlayQueue
    public Cursor getQueueCursor(String[] projectionIn, int filter, String containerType, String containerId, String containerExtId, CancellationSignal cancellationSignal, boolean internalQuery) {
        return this.mActivePlayQueue.getQueueCursor(projectionIn, filter, containerType, containerId, containerExtId, cancellationSignal, internalQuery);
    }

    @Override // com.google.android.music.store.PlayQueue
    public Cursor getQueueItemCursor(String[] projectionIn, long id, CancellationSignal cancellationSignal) {
        return this.mActivePlayQueue.getQueueItemCursor(projectionIn, id, cancellationSignal);
    }

    @Override // com.google.android.music.store.PlayQueue
    public void registerOnQueueChangedListener(PlayQueue.Listener listener) {
        Preconditions.checkNotNull(listener);
        this.mListeners.add(listener);
    }

    @Override // com.google.android.music.store.PlayQueue
    public void unregisterOnQueueChangedListener(PlayQueue.Listener listener) {
        Preconditions.checkNotNull(listener);
        this.mListeners.add(listener);
    }

    @Override // com.google.android.music.store.PlayQueue
    public boolean getShowFutureItems() {
        return this.mActivePlayQueue.getShowFutureItems();
    }

    @Override // com.google.android.music.store.PlayQueue
    public boolean setShowFutureItems(boolean show) {
        return this.mActivePlayQueue.setShowFutureItems(show);
    }

    @Override // com.google.android.music.store.PlayQueue
    public void copyFromPlayQueue(PlayQueue playQueue) {
        Preconditions.checkNotNull(playQueue);
        this.mActivePlayQueue.copyFromPlayQueue(playQueue);
    }

    @Override // com.google.android.music.store.PlayQueue
    public void dump(PrintWriter writer) {
        PlayQueue playQueue = this.mActivePlayQueue;
        if (playQueue != null) {
            playQueue.dump(writer);
        }
    }
}
