package com.google.android.exoplayer;

/* loaded from: classes.dex */
public interface ExoPlayer {

    /* loaded from: classes.dex */
    public interface ExoPlayerComponent {
        void handleMessage(int messageType, Object message) throws ExoPlaybackException;
    }

    /* loaded from: classes.dex */
    public interface Listener {
        void onPlayWhenReadyCommitted();

        void onPlayerError(ExoPlaybackException error);

        void onPlayerStateChanged(boolean playWhenReady, int playbackState);
    }

    void addListener(Listener listener);

    long getCurrentPosition();

    boolean getPlayWhenReady();

    void prepare(TrackRenderer... renderers);

    void release();

    void seekTo(long positionMs);

    void sendMessage(ExoPlayerComponent target, int messageType, Object message);

    void setPlayWhenReady(boolean playWhenReady);

    /* loaded from: classes.dex */
    public static final class Factory {
        public static ExoPlayer newInstance(int rendererCount) {
            return new ExoPlayerImpl(rendererCount, 2500, 5000);
        }
    }
}
