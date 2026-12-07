package com.google.android.music.playback2.players;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import com.google.android.music.playback2.PlayQueueItem;
import java.io.PrintWriter;

/* loaded from: classes2.dex */
public interface PlayerController {
    boolean canHandleNext();

    boolean canPrepareNext();

    boolean canSeek();

    void destroy();

    void dump(PrintWriter writer);

    long getCurrentBufferDurationMillis() throws PlayerControllerActionNotSupportedException;

    long getCurrentPlayPositionMillis();

    PlayContext getPlayContext();

    boolean getPlayWhenReady();

    PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer getPlayerType();

    int getState();

    void handleTrackError(PlayQueueItem item, int errorCode);

    void next();

    void open(PlayContext playContext, boolean playWhenReady);

    void pause();

    void play();

    void prepareNext(PlayContext playContext, boolean playWhenReady);

    void registerListener(PlayerListener listener);

    void removeListener(PlayerListener listener);

    void reset();

    void seek(long positionInMillis) throws UnsupportedOperationException;

    void setVolume(float volume);
}
