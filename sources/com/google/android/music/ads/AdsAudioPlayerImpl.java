package com.google.android.music.ads;

import android.media.MediaPlayer;
import com.google.ads.interactivemedia.v3.api.AdPodInfo;
import com.google.ads.interactivemedia.v3.api.player.AdMediaInfo;
import com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import com.google.android.music.log.Log;
import com.google.android.music.utils.DebugUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class AdsAudioPlayerImpl implements RestorableAudioAdPlayer {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.ADS);
    private final List<VideoAdPlayer.VideoAdPlayerCallback> mAdCallbacks = new ArrayList(1);
    private AdMediaInfo mCurrentAdMediaInfo;
    private MediaPlayer mMediaPlayer;
    private float mVolume = 1.0f;
    private final List<AudioAdEventObserver> mObservers;
    private int mPlaybackState;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public enum NotifyEvent {
        PLAY,
        PAUSE,
        RESUME,
        ERROR,
        ENDED
    }

    public AdsAudioPlayerImpl(AudioAdEventObserver observer) {
        ArrayList arrayList = new ArrayList();
        this.mObservers = arrayList;
        arrayList.add(observer);
        init();
    }

    private void init() {
        logd("init");
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.mMediaPlayer = mediaPlayer;
        this.mPlaybackState = 1;
        mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.google.android.music.ads.AdsAudioPlayerImpl.1
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer2) {
                AdsAudioPlayerImpl.this.logi("Ad completed");
                AdsAudioPlayerImpl.this.mPlaybackState = 1;
                AdsAudioPlayerImpl.this.notifyEvent(NotifyEvent.ENDED);
                for (AudioAdEventObserver audioAdEventObserver : AdsAudioPlayerImpl.this.mObservers) {
                    audioAdEventObserver.onPlayerAdComplete();
                }
            }
        });
        this.mMediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.google.android.music.ads.AdsAudioPlayerImpl.2
            @Override // android.media.MediaPlayer.OnErrorListener
            public boolean onError(MediaPlayer mp, int what, int extra) {
                StringBuilder sb = new StringBuilder(39);
                sb.append("Playback error ");
                sb.append(what);
                sb.append(", ");
                sb.append(extra);
                Log.e("AdsAudioPlayerImpl", sb.toString());
                AdsAudioPlayerImpl.this.mPlaybackState = 1;
                AdsAudioPlayerImpl.this.notifyEvent(NotifyEvent.ERROR);
                return true;
            }
        });
        this.mMediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.google.android.music.ads.AdsAudioPlayerImpl.3
            @Override // android.media.MediaPlayer.OnPreparedListener
            public void onPrepared(MediaPlayer mp) {
                AdsAudioPlayerImpl.this.mPlaybackState = 0;
                for (AudioAdEventObserver audioAdEventObserver : AdsAudioPlayerImpl.this.mObservers) {
                    audioAdEventObserver.onPlayerPrepared();
                }
            }
        });
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public void playAd(AdMediaInfo adMediaInfo) {
        this.mCurrentAdMediaInfo = adMediaInfo;
        playAd();
    }

    public void playAd() {
        logd("playAd");
        this.mMediaPlayer.start();
        int i = this.mPlaybackState;
        this.mPlaybackState = 3;
        if (i == 1) {
            notifyEvent(NotifyEvent.PLAY);
        } else if (i == 2) {
            notifyEvent(NotifyEvent.RESUME);
        }
    }

    @Override // com.google.android.music.ads.RestorableAudioAdPlayer
    public void prepareAdDownloadAsync() {
        logd("prepareAdDownloadAsync");
        try {
            this.mMediaPlayer.prepareAsync();
        } catch (IllegalStateException e) {
            Log.w("AdsAudioPlayerImpl", "prepareAsync called in the wrong state", e);
            for (AudioAdEventObserver audioAdEventObserver : this.mObservers) {
                audioAdEventObserver.onPlayerAdPlayError();
            }
        }
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public void loadAd(AdMediaInfo adMediaInfo, AdPodInfo adPodInfo) {
        this.mCurrentAdMediaInfo = adMediaInfo;
        loadAd(adMediaInfo != null ? adMediaInfo.getUrl() : null);
    }

    public void loadAd(String url) {
        String valueOf = String.valueOf(url);
        logd(valueOf.length() != 0 ? "loadAd: url=".concat(valueOf) : new String("loadAd: url="));
        try {
            this.mMediaPlayer.reset();
            this.mMediaPlayer.setDataSource(url);
            this.mMediaPlayer.setAudioStreamType(3);
            for (AudioAdEventObserver audioAdEventObserver : this.mObservers) {
                audioAdEventObserver.onPlayerAdSetDataSource();
            }
        } catch (IOException e) {
            Log.w("AdsAudioPlayerImpl", "Error setting data source.", e);
        }
    }

    @Override // com.google.android.music.ads.RestorableAudioAdPlayer
    public int getAdDuration() {
        logv("getAdDuration");
        try {
            return this.mMediaPlayer.getDuration();
        } catch (IllegalStateException e) {
            Log.w("AdsAudioPlayerImpl", "getAdDuration called in wrong state", e);
            return -2;
        }
    }

    @Override // com.google.android.music.ads.RestorableAudioAdPlayer
    public void setVolume(float vol) {
        logv("setVolume");
        if (this.mPlaybackState == 1) {
            Log.i("AdsAudioPlayerImpl", "Attempted to set volume before media player was ready");
        } else {
            this.mVolume = vol;
        this.mMediaPlayer.setVolume(vol, vol);
        }
    }

    @Override // com.google.android.music.ads.RestorableAudioAdPlayer
    public void addAudioAdEventObserver(AudioAdEventObserver observer) {
        this.mObservers.add(observer);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VolumeProvider
    public int getVolume() {
        return Math.round(this.mVolume * 100.0f);
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public void stopAd(AdMediaInfo adMediaInfo) {
        stopAd();
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public void release() {
        this.mMediaPlayer.release();
    }

    @Override // com.google.android.music.ads.RestorableAudioAdPlayer
    public void stopAd() {
        logd("stopAd");
        this.mMediaPlayer.stop();
        this.mMediaPlayer.reset();
        this.mPlaybackState = 1;
    }

    @Override // com.google.ads.interactivemedia.v3.api.player.VideoAdPlayer
    public void pauseAd(AdMediaInfo adMediaInfo) {
        pauseAd();
    }

    public void pauseAd() {
        logd("pauseAd");
        this.mMediaPlayer.pause();
        this.mPlaybackState = 2;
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
        int i = this.mPlaybackState;
        if ((i == 3 || i == 2) && this.mMediaPlayer.getDuration() > 0) {
            return new VideoProgressUpdate(this.mMediaPlayer.getCurrentPosition(), this.mMediaPlayer.getDuration());
        }
        return VideoProgressUpdate.VIDEO_TIME_NOT_READY;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.ads.AdsAudioPlayerImpl$4  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$ads$AdsAudioPlayerImpl$NotifyEvent;

        static {
            int[] iArr = new int[NotifyEvent.values().length];
            $SwitchMap$com$google$android$music$ads$AdsAudioPlayerImpl$NotifyEvent = iArr;
            try {
                iArr[NotifyEvent.PLAY.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$ads$AdsAudioPlayerImpl$NotifyEvent[NotifyEvent.PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$ads$AdsAudioPlayerImpl$NotifyEvent[NotifyEvent.RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$android$music$ads$AdsAudioPlayerImpl$NotifyEvent[NotifyEvent.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$android$music$ads$AdsAudioPlayerImpl$NotifyEvent[NotifyEvent.ENDED.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyEvent(NotifyEvent event) {
        for (VideoAdPlayer.VideoAdPlayerCallback videoAdPlayerCallback : this.mAdCallbacks) {
            int i = AnonymousClass4.$SwitchMap$com$google$android$music$ads$AdsAudioPlayerImpl$NotifyEvent[event.ordinal()];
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

    private void logv(String message) {
        if (LOGV) {
            Log.v("AdsAudioPlayerImpl", String.format("msg=%s mPlaybackState=%d", message, Integer.valueOf(this.mPlaybackState)));
        }
    }

    private void logd(String message) {
        if (LOGV) {
            Log.d("AdsAudioPlayerImpl", String.format("msg=%s mPlaybackState=%d", message, Integer.valueOf(this.mPlaybackState)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logi(String message) {
        Log.i("AdsAudioPlayerImpl", String.format("msg=%s", message));
    }
}
