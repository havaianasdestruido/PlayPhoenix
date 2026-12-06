package com.google.android.exoplayer;

import com.google.android.exoplayer.ExoPlayer;
import com.google.android.exoplayer.util.Assertions;

/* loaded from: classes.dex */
public abstract class TrackRenderer implements ExoPlayer.ExoPlayerComponent {
    private int state;

    protected abstract boolean doPrepare(long positionUs) throws ExoPlaybackException;

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void doSomeWork(long positionUs, long elapsedRealtimeUs) throws ExoPlaybackException;

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract long getBufferedPositionUs();

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract long getDurationUs();

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract MediaFormat getFormat(int track);

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract int getTrackCount();

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract boolean isEnded();

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract boolean isReady();

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void maybeThrowError() throws ExoPlaybackException;

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void seekTo(long positionUs) throws ExoPlaybackException;

    /* JADX INFO: Access modifiers changed from: protected */
    public MediaClock getMediaClock() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int getState() {
        return this.state;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int prepare(long positionUs) throws ExoPlaybackException {
        Assertions.checkState(this.state == 0);
        boolean doPrepare = doPrepare(positionUs);
        this.state = doPrepare ? 1 : 0;
        return doPrepare ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void enable(int track, long positionUs, boolean joining) throws ExoPlaybackException {
        Assertions.checkState(this.state == 1);
        this.state = 2;
        onEnabled(track, positionUs, joining);
    }

    protected void onEnabled(int track, long positionUs, boolean joining) throws ExoPlaybackException {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void start() throws ExoPlaybackException {
        Assertions.checkState(this.state == 2);
        this.state = 3;
        onStarted();
    }

    protected void onStarted() throws ExoPlaybackException {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void stop() throws ExoPlaybackException {
        Assertions.checkState(this.state == 3);
        this.state = 2;
        onStopped();
    }

    protected void onStopped() throws ExoPlaybackException {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void disable() throws ExoPlaybackException {
        Assertions.checkState(this.state == 2);
        this.state = 1;
        onDisabled();
    }

    protected void onDisabled() throws ExoPlaybackException {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void release() throws ExoPlaybackException {
        int i = this.state;
        Assertions.checkState((i == 2 || i == 3 || i == -1) ? false : true);
        this.state = -1;
        onReleased();
    }

    protected void onReleased() throws ExoPlaybackException {
    }

    @Override // com.google.android.exoplayer.ExoPlayer.ExoPlayerComponent
    public void handleMessage(int what, Object object) throws ExoPlaybackException {
    }
}
