package com.google.android.music.playback2.client;

import android.content.Intent;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.medialist.SongList;
import com.google.android.music.mix.MixDescriptor;

/* loaded from: classes2.dex */
public interface PlaybackClientInterface {
    void addToQueue(SongList list);

    void cancelRadio();

    void clearQueue();

    void deleteByQueueItemId(long id);

    void dismissNotification();

    long getElapsedTrackTimeMillis();

    PlaybackState getPlaybackState();

    void loadRadio(MixDescriptor mixDescriptor, boolean playWhenReady);

    void moveItem(int fromPos, int toPos);

    void next();

    void nextWakeful();

    void pause();

    void pauseWakeful();

    void play();

    void playNext(SongList list);

    void playSongList(SongList songList);

    void playSongList(SongList songList, int position);

    void playSongList(SongList songList, int position, boolean shuffleList, boolean clearQueue);

    void playWakeful();

    void previous();

    void previousWakeful();

    void refreshRadio();

    void registerBufferProgressListener(BufferProgressListener listener);

    void registerListener(PlaybackStateListener listener);

    void relativeSeek(long offsetMillis);

    void seek(long seekPosMillis);

    void setRating(int rating);

    void setRating(ContentIdentifier songId, int rating);

    void setRepeatMode(int repeatMode);

    void setShuffleMode(int shuffleMode);

    void shuffleAllSongs();

    void shuffleAllSongsOnDevice();

    void startService();

    void stop();

    void togglePlayPause();

    void togglePlayPauseWakeful();

    void unregisterBufferProgressListener(BufferProgressListener listener);

    void unregisterListener(PlaybackStateListener listener);

    void updateBufferProgress(Intent intent);

    String updatePlaybackState(Intent intent);
}
