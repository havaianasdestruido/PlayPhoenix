package com.google.android.music.store;

import android.database.Cursor;
import android.os.CancellationSignal;
import com.google.android.music.medialist.SongList;
import com.google.android.music.playback2.PlayQueueItem;
import java.io.PrintWriter;

/* loaded from: classes2.dex */
public interface PlayQueue {

    /* loaded from: classes2.dex */
    public interface Listener {
        void onQueueChanged(PlayQueueState newState);

        void onQueuePositionChanged(int newQueuePosition, PlayQueueItem queueItem);

        void onShuffleModeChanged(int shuffleMode, int newQueuePosition);
    }

    void clearQueue(boolean notifyListeners);

    boolean clearQueueAfterPosition(int position);

    void copyFromPlayQueue(PlayQueue playQueue);

    boolean deleteItemByQueueItemId(long queueItemId);

    void dump(PrintWriter writer);

    int getCurrentPosition();

    PlayQueueItem getPlayQueueItem(int position);

    PlayQueueState getPlayQueueState();

    Cursor getQueueCursor(String[] projectionIn, int filter, String containerType, String containerId, String containerExtId, CancellationSignal cancellationSignal, boolean internalQuery);

    Cursor getQueueItemCursor(String[] projectionIn, long id, CancellationSignal cancellationSignal);

    int getQueueLength();

    boolean getShowFutureItems();

    int getShuffleMode();

    boolean moveItem(int fromPos, int toPos);

    boolean queueAfterCurrent(SongList songList);

    boolean queueAtEndAsPlayState(SongList songList);

    boolean queueAtEndAsQueueState(SongList songList);

    boolean queueAtStart(SongList songList, int containerPosition, boolean shuffleList);

    void registerOnQueueChangedListener(Listener listener);

    boolean setCurrentPosition(int position);

    boolean setShowFutureItems(boolean show);

    boolean shuffle();

    void unregisterOnQueueChangedListener(Listener listener);

    boolean unshuffle();

    /* loaded from: classes2.dex */
    public static class PlayQueueState {
        public static final PlayQueueState EMPTY = new PlayQueueState(0, 0, null, -1);
        public final PlayQueueItem currentItem;
        public final int currentPosition;
        public final int length;
        public final int shuffleMode;

        public PlayQueueState(int currentPosition, int length, PlayQueueItem currentItem, int shuffleMode) {
            this.currentPosition = currentPosition;
            this.length = length;
            this.currentItem = currentItem;
            this.shuffleMode = shuffleMode;
        }

        public String toString() {
            return "[PlayQueueState: position=" + this.currentPosition + ", length=" + this.length + ", currentItem=" + this.currentItem + ", shuffleMode=" + this.shuffleMode + "]";
        }
    }
}
