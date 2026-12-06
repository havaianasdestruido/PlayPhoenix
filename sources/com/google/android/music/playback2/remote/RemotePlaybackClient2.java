package com.google.android.music.playback2.remote;

import com.google.android.music.playback2.PlayQueueItem;
import com.google.android.music.playback2.players.PlayContext;
import com.google.android.music.playback2.players.PlayerListener;
import java.io.PrintWriter;

/* loaded from: classes2.dex */
public interface RemotePlaybackClient2 {
    void dump(PrintWriter writer);

    PlayQueueItem getCurrentPlayQueueItem();

    long getPositionMillis();

    int getState();

    void joinSession();

    void leaveSession();

    void loadCloudQueue(PlayContext playContext, boolean playOnCompletion, String trackUrl);

    void onQueueCleared();

    void pause();

    void play();

    void refreshCloudQueue();

    void registerListener(PlayerListener listener);

    void removeListener(PlayerListener listener);

    void reset();

    void seek(long positionMillis);

    void setVolume(double volume);

    void skipToNextItemInFreeRadioContext();
}
