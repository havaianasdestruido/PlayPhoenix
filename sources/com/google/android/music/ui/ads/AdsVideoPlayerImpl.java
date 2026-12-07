package com.google.android.music.ui.ads;

import android.media.MediaPlayer;
import android.widget.MediaController;
import android.widget.VideoView;
import com.google.ads.interactivemedia.v3.api.AdPodInfo;
import com.google.ads.interactivemedia.v3.api.player.AdMediaInfo;
import com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import com.google.android.music.log.Log;
import com.google.android.music.ui.ads.RestorableVideoAdPlayer;
import com.google.android.music.utils.DebugUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class AdsVideoPlayerImpl implements RestorableVideoAdPlayer {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.ADS);
    private final List<VideoAdPlayer.VideoAdPlayerCallback> mAdCallbacks = new ArrayList(1);
    private AdMediaInfo mCurrentAdMediaInfo;
    private RestorableVideoAdPlayer.Listener mListener;
    private MediaController mMediaController;
    private MediaPlayer mMediaPlayer;
    private PlaybackState mPlaybackState;
    private int mSavedVideoPosition;
    private VideoView mView;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public enum NotifyEvent {
        PLAY,
        PAUSE,
        RESUME,
        ERROR,
        ENDED
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public enum PlaybackState {
        STOPPED,
        PAUSED,
        PLAYING
    }

    public AdsVideoPlayerImpl(VideoView view) {
        this.mView = view;
        init();
    }

    private void init() {
        this.mPlaybackState = PlaybackState.STOPPED;
        MediaController mediaController = new MediaController(this.mView.getContext());
        this.mMediaController = mediaController;
        mediaController.setAnchorView(this.mView);
        this.mView.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.google.android.music.ui.ads.AdsVideoPlayerImpl.1
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer) {
                AdsVideoPlayerImpl.this.mView.setMediaController(null);
                mediaPlayer.reset();
                mediaPlayer.setDisplay(AdsVideoPlayerImpl.this.mView.getHolder());
                AdsVideoPlayerImpl.this.mPlaybackState = PlaybackState.STOPPED;
                AdsVideoPlayerImpl.this.notifyEvent(NotifyEvent.ENDED);
            }
        });
        this.mView.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.google.android.music.ui.ads.AdsVideoPlayerImpl.2
            @Override // android.media.MediaPlayer.OnErrorListener
            public boolean onError(MediaPlayer mp, int what, int extra) {
                AdsVideoPlayerImpl.this.mPlaybackState = PlaybackState.STOPPED;
                AdsVideoPlayerImpl.this.notifyEvent(NotifyEvent.ERROR);
                return true;
            }
        });
        this.mView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.google.android.music.ui.ads.AdsVideoPlayerImpl.3
            @Override // android.media.MediaPlayer.OnPreparedListener
            public void onPrepared(MediaPlayer mediaPlayer) {
                if (AdsVideoPlayerImpl.this.mMediaPlayer == null) {
                    AdsVideoPlayerImpl.this.mMediaPlayer = mediaPlayer;
                }
                if (AdsVideoPlayerImpl.this.mListener != null) {
                    AdsVideoPlayerImpl.this.mListener.onPrepared();
                }
            }
        });
    }

    @Override // com.google.android.music.ui.ads.RestorableVideoAdPlayer
    public void savePosition() {
        this.mSavedVideoPosition = this.mView.getCurrentPosition();
    }

    @Override // com.google.android.music.ui.ads.RestorableVideoAdPlayer
    public void restorePosition() {
        this.mView.seekTo(this.mSavedVideoPosition);
    }

    @Override // com.google.android.music.ui.ads.RestorableVideoAdPlayer
    public void setVolume(float vol) {
        try {
            if (this.mMediaPlayer != null && this.mMediaPlayer.isPlaying()) {
                this.mMediaPlayer.setVolume(vol, vol);
                return;
            }
            Log.i("AdsVideoPlayerImpl", "Attempted to set volume while media player was not playing");
        } catch (IllegalStateException e) {
            Log.w("AdsVideoPlayerImpl", "Attempted to set volume in wrong MediaPlayer state", e);
        }
    }

    @Override // com.google.android.music.ui.ads.RestorableVideoAdPlayer
    public void setListener(RestorableVideoAdPlayer.Listener listener) {
        this.mListener = listener;
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public void playAd(AdMediaInfo adMediaInfo) {
        this.mCurrentAdMediaInfo = adMediaInfo;
        playAd();
    }

    public void playAd() {
        Log.i("AdsVideoPlayerImpl", "playAd");
        this.mView.setMediaController(null);
        this.mView.start();
        PlaybackState playbackState = this.mPlaybackState;
        this.mPlaybackState = PlaybackState.PLAYING;
        int i = AnonymousClass4.$SwitchMap$com$google$android$music$ui$ads$AdsVideoPlayerImpl$PlaybackState[playbackState.ordinal()];
        if (i == 1) {
            notifyEvent(NotifyEvent.PLAY);
        } else if (i == 2) {
            notifyEvent(NotifyEvent.RESUME);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public void loadAd(AdMediaInfo adMediaInfo, AdPodInfo adPodInfo) {
        this.mCurrentAdMediaInfo = adMediaInfo;
        loadAd(adMediaInfo != null ? adMediaInfo.getUrl() : null);
    }

    public void loadAd(String url) {
        if (LOGV) {
            String valueOf = String.valueOf(url);
            Log.i("AdsVideoPlayerImpl", valueOf.length() != 0 ? "loadedAd with URL=".concat(valueOf) : new String("loadedAd with URL="));
        }
        this.mView.setVideoPath(url);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VolumeProvider
    public int getVolume() {
        return 100;
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public void stopAd(AdMediaInfo adMediaInfo) {
        stopAd();
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public void release() {
        stopAd();
    }

    public void stopAd() {
        this.mView.stopPlayback();
        this.mPlaybackState = PlaybackState.STOPPED;
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public void pauseAd(AdMediaInfo adMediaInfo) {
        pauseAd();
    }

    public void pauseAd() {
        this.mView.pause();
        this.mPlaybackState = PlaybackState.PAUSED;
        notifyEvent(NotifyEvent.PAUSE);
    }

    public void resumeAd() {
        playAd();
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public void addCallback(VideoAdPlayer.VideoAdPlayerCallback videoAdPlayerCallback) {
        this.mAdCallbacks.add(videoAdPlayerCallback);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public void removeCallback(VideoAdPlayer.VideoAdPlayerCallback videoAdPlayerCallback) {
        this.mAdCallbacks.remove(videoAdPlayerCallback);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.AdProgressProvider
    public VideoProgressUpdate getAdProgress() {
        if (this.mView.getDuration() <= 0) {
            return VideoProgressUpdate.VIDEO_TIME_NOT_READY;
        }
        return new VideoProgressUpdate(this.mView.getCurrentPosition(), this.mView.getDuration());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.ui.ads.AdsVideoPlayerImpl$4  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$ui$ads$AdsVideoPlayerImpl$NotifyEvent;
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$ui$ads$AdsVideoPlayerImpl$PlaybackState;

        static {
            int[] iArr = new int[NotifyEvent.values().length];
            $SwitchMap$com$google$android$music$ui$ads$AdsVideoPlayerImpl$NotifyEvent = iArr;
            try {
                iArr[NotifyEvent.PLAY.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$ui$ads$AdsVideoPlayerImpl$NotifyEvent[NotifyEvent.PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$ui$ads$AdsVideoPlayerImpl$NotifyEvent[NotifyEvent.RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$android$music$ui$ads$AdsVideoPlayerImpl$NotifyEvent[NotifyEvent.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$android$music$ui$ads$AdsVideoPlayerImpl$NotifyEvent[NotifyEvent.ENDED.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            int[] iArr2 = new int[PlaybackState.values().length];
            $SwitchMap$com$google$android$music$ui$ads$AdsVideoPlayerImpl$PlaybackState = iArr2;
            try {
                iArr2[PlaybackState.STOPPED.ordinal()] = 1;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$android$music$ui$ads$AdsVideoPlayerImpl$PlaybackState[PlaybackState.PAUSED.ordinal()] = 2;
            } catch (NoSuchFieldError e7) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyEvent(NotifyEvent event) {
        for (VideoAdPlayer.VideoAdPlayerCallback videoAdPlayerCallback : this.mAdCallbacks) {
            int i = AnonymousClass4.$SwitchMap$com$google$android$music$ui$ads$AdsVideoPlayerImpl$NotifyEvent[event.ordinal()];
            if (i == 1) {
                videoAdPlayerCallback.onPlay(this.mCurrentAdMediaInfo);
            } else if (i == 2) {
                videoAdPlayerCallback.onPause(this.mCurrentAdMediaInfo);
            } else if (i == 3) {
                videoAdPlayerCallback.onResume(this.mCurrentAdMediaInfo);
            } else if (i == 4) {
                videoAdPlayerCallback.onError(this.mCurrentAdMediaInfo);
            } else if (i == 5) {
                videoAdPlayerCallback.onEnded(this.mCurrentAdMediaInfo);
            } else {
                throw new UnsupportedOperationException();
            }
        }
    }
}
