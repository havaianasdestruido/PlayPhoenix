package com.google.android.music.playback2.client;

/* loaded from: classes2.dex */
public abstract class PlaybackStateListener {
    public void onPlaybackStateChanged(PlaybackState playbackState) {
    }

    public void onTrackChanged(PlaybackState playbackState) {
    }

    public void onRatingChanged(int rating) {
    }

    public void onQueueChanged() {
    }

    public void onSkipLimitReached(boolean isSkipLimitReached) {
    }

    public void onRefresh(boolean success) {
    }

    public void onMixGenerationFinished(boolean success) {
    }

    public void onMediaSessionTokenChanged() {
    }

    public void onPlayStateChanged(int playerState) {
    }
}
