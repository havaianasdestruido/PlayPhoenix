package com.google.android.music.ui.ads;

import android.animation.ValueAnimator;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewGroup;
import com.google.ads.interactivemedia.v3.api.AdDisplayContainer;
import com.google.ads.interactivemedia.v3.api.AdErrorEvent;
import com.google.ads.interactivemedia.v3.api.AdEvent;
import com.google.ads.interactivemedia.v3.api.AdsLoader;
import com.google.ads.interactivemedia.v3.api.AdsManager;
import com.google.ads.interactivemedia.v3.api.AdsManagerLoadedEvent;
import com.google.ads.interactivemedia.v3.api.AdsRenderingSettings;
import com.google.ads.interactivemedia.v3.api.AdsRequest;
import com.google.ads.interactivemedia.v3.api.ImaSdkFactory;
import com.google.android.music.ads.AdUrls;
import com.google.android.music.ads.ContainerStartContext;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.playback2.AudioFocusManager;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.ui.ads.RestorableVideoAdPlayer;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.common.base.Optional;
import org.json.JSONException;

/* loaded from: classes2.dex */
public class VideoPlayerController implements AdErrorEvent.AdErrorListener, AdEvent.AdEventListener, AdsLoader.AdsLoadedListener {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.ADS);
    private AdDisplayContainer mAdDisplayContainer;
    private long mAdRequestTimeMillis;
    private final ViewGroup mAdUiContainer;
    private AdsLoader mAdsLoader;
    private AdsManager mAdsManager;
    private final AudioFocusManager mAudioFocusManager;
    private Optional<ContainerStartContext> mContainerStartContext;
    private final Context mContext;
    private final String mDefaultAdSize;
    private final ImaSdkFactory mImaSdkFactory;
    private boolean mIsAdStarted;
    private boolean mIsPauseTransient;
    private boolean mIsPaused;
    private boolean mIsTablet;
    private final MusicEventLogger mMusicEventLogger;
    private final MusicPreferences mMusicPreferences;
    private final VideoAdEventObserver mObserver;
    private CancelableTaskRunner mRunner;
    private final RestorableVideoAdPlayer mVideoPlayer;
    private final ValueAnimator mVolumeAnimator = ValueAnimator.ofFloat(1.0f, 0.2f);
    private final Runnable mAbortAdLoad = new Runnable() { // from class: com.google.android.music.ui.ads.VideoPlayerController.1
        @Override // java.lang.Runnable
        public void run() {
            Log.e("VideoPlayerController", "Aborting video ad load.");
            VideoPlayerController.this.mMusicEventLogger.logVideoAdEventTimeoutAsync(VideoPlayerController.this.mDefaultAdSize, MusicEventLogger.getAdLoadingLatency(VideoPlayerController.this.mAdRequestTimeMillis));
            VideoPlayerController.this.mAdsLoader = null;
            VideoPlayerController.this.mObserver.onVideoPlayerAdError();
        }
    };
    private final AudioFocusManager.AudioFocusChangeListener mAudioFocusListener = new AudioFocusManager.AudioFocusChangeListener() { // from class: com.google.android.music.ui.ads.VideoPlayerController.2
        @Override // com.google.android.music.playback2.AudioFocusManager.AudioFocusChangeListener
        public void onFocusLost() {
            if (VideoPlayerController.LOGV) {
                Log.v("VideoPlayerController", "AudioFocus: received AUDIOFOCUS_LOSS");
            }
            if (VideoPlayerController.this.mIsAdStarted) {
                VideoPlayerController.this.mIsPauseTransient = false;
                VideoPlayerController.this.pausePlay();
                VideoPlayerController.this.mAudioFocusManager.abandonAudioFocus();
            }
        }

        @Override // com.google.android.music.playback2.AudioFocusManager.AudioFocusChangeListener
        public void onFocusLostTransient() {
            if (VideoPlayerController.LOGV) {
                Log.v("VideoPlayerController", "AudioFocus: received AUDIOFOCUS_LOSS_TRANSIENT");
            }
            VideoPlayerController.this.mIsPauseTransient = true;
            VideoPlayerController.this.pausePlay();
        }

        @Override // com.google.android.music.playback2.AudioFocusManager.AudioFocusChangeListener
        public void onFocusGained() {
            if (VideoPlayerController.LOGV) {
                Log.v("VideoPlayerController", "AudioFocus: received AUDIOFOCUS_GAIN");
            }
            if (!VideoPlayerController.this.mIsPaused || !VideoPlayerController.this.mIsPauseTransient) {
                if (VideoPlayerController.this.mIsAdStarted) {
                    VideoPlayerController.this.mVolumeAnimator.reverse();
                    return;
                }
                return;
            }
            VideoPlayerController.this.mIsPauseTransient = false;
            VideoPlayerController.this.resumePlay();
        }

        @Override // com.google.android.music.playback2.AudioFocusManager.AudioFocusChangeListener
        public void onDuckAudio() {
            if (VideoPlayerController.LOGV) {
                Log.v("VideoPlayerController", "AudioFocus: received AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK");
            }
            if (VideoPlayerController.this.mIsAdStarted && !VideoPlayerController.this.mIsPaused) {
                if (VideoPlayerController.this.mVolumeAnimator.isRunning()) {
                    VideoPlayerController.this.mVolumeAnimator.reverse();
                } else {
                    VideoPlayerController.this.mVolumeAnimator.start();
                }
            }
        }
    };

    /* loaded from: classes2.dex */
    public interface CancelableTaskRunner {
        void cancel(Runnable callback);

        void postToCurrentLoopDelayed(Runnable callback, long ms);
    }

    public VideoPlayerController(Context context, MusicPreferences musicPreferences, RestorableVideoAdPlayer player, ViewGroup adUiContainer, VideoAdEventObserver observer, boolean isTablet, Optional<ContainerStartContext> containerStartContext, MusicEventLogger musicEventLogger, ImaSdkFactory imaSdkFactory, AdsLoader adsLoader, AudioFocusManager audioFocusManager, CancelableTaskRunner runner) {
        String str;
        this.mContext = context;
        this.mObserver = observer;
        this.mVideoPlayer = player;
        this.mRunner = runner;
        this.mAdUiContainer = adUiContainer;
        this.mMusicEventLogger = musicEventLogger;
        this.mImaSdkFactory = imaSdkFactory;
        this.mAdsLoader = adsLoader;
        adsLoader.addAdErrorListener(this);
        this.mAdsLoader.addAdsLoadedListener(this);
        this.mIsAdStarted = false;
        this.mIsPaused = false;
        this.mMusicPreferences = musicPreferences;
        this.mIsTablet = isTablet;
        this.mContainerStartContext = containerStartContext;
        this.mAudioFocusManager = audioFocusManager;
        audioFocusManager.addListener(this.mAudioFocusListener);
        this.mVolumeAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.music.ui.ads.VideoPlayerController.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                VideoPlayerController.this.mVideoPlayer.setVolume(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        this.mVideoPlayer.setListener(new RestorableVideoAdPlayer.Listener() { // from class: com.google.android.music.ui.ads.VideoPlayerController.4
            @Override // com.google.android.music.ui.ads.RestorableVideoAdPlayer.Listener
            public void onPrepared() {
                VideoPlayerController.this.mAudioFocusManager.requestAudioFocus();
            }
        });
        if (this.mIsTablet) {
            str = "640x480";
        } else {
            str = "400x300";
        }
        this.mDefaultAdSize = str;
    }

    public void start() {
        requestAds();
    }

    private void requestAds() {
        AdDisplayContainer createAdDisplayContainer = this.mImaSdkFactory.createAdDisplayContainer();
        this.mAdDisplayContainer = createAdDisplayContainer;
        createAdDisplayContainer.setPlayer(this.mVideoPlayer);
        this.mAdDisplayContainer.setAdContainer(this.mAdUiContainer);
        AdsRequest adsRequest = getAdsRequest();
        this.mAdRequestTimeMillis = System.currentTimeMillis();
        this.mAdsLoader.requestAds(adsRequest);
        this.mRunner.postToCurrentLoopDelayed(this.mAbortAdLoad, ConfigUtils.getVideoAdLoadTimeoutMillis());
    }

    private AdsRequest getAdsRequest() {
        AdsRequest createAdsRequest = this.mImaSdkFactory.createAdsRequest();
        createAdsRequest.setAdTagUrl(getAdTagUrl());
        createAdsRequest.setAdDisplayContainer(this.mAdDisplayContainer);
        createAdsRequest.setAdWillAutoPlay(true);
        return createAdsRequest;
    }

    private String getAdTagUrl() {
        Uri.Builder buildUpon = Uri.parse(AdUrls.getVideoAdTagUrl(this.mContext, this.mIsTablet)).buildUpon();
        AdUrls.ImaCustParamsBuilder imaCustParamsBuilder = new AdUrls.ImaCustParamsBuilder();
        try {
            imaCustParamsBuilder.addJson(ConfigUtils.getCustomTargetingJson());
        } catch (JSONException e) {
            Log.e("VideoPlayerController", "Unable to parse custom targeting JSON", e);
        }
        Optional<ContainerStartContext> optional = this.mContainerStartContext;
        if (optional != null && optional.isPresent() && !this.mMusicPreferences.isLimitAdTrackingEnabled()) {
            imaCustParamsBuilder.addKeyValue("sitid", this.mContainerStartContext.get().getTopLevelSituationId());
            imaCustParamsBuilder.addKeyValue("staid", this.mContainerStartContext.get().getStationId());
            imaCustParamsBuilder.addKeyValue("kw", this.mContainerStartContext.get().getContentCategory());
        }
        String buildQueryParam = imaCustParamsBuilder.buildQueryParam();
        if (!TextUtils.isEmpty(buildQueryParam)) {
            buildUpon.appendQueryParameter("cust_params", buildQueryParam);
        }
        String builder = buildUpon.toString();
        if (LOGV) {
            String valueOf = String.valueOf(builder);
            Log.d("VideoPlayerController", valueOf.length() != 0 ? "Ad tag: ".concat(valueOf) : new String("Ad tag: "));
        }
        return builder;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsLoader.AdsLoadedListener
    public void onAdsManagerLoaded(AdsManagerLoadedEvent adsManagerLoadedEvent) {
        this.mMusicEventLogger.logVideoAdEventLoadedAsync(this.mDefaultAdSize, MusicEventLogger.getAdLoadingLatency(this.mAdRequestTimeMillis));
        this.mRunner.cancel(this.mAbortAdLoad);
        this.mObserver.onVideoPlayerAdLoaded();
        AdsManager adsManager = adsManagerLoadedEvent.getAdsManager();
        this.mAdsManager = adsManager;
        adsManager.addAdErrorListener(this);
        this.mAdsManager.addAdEventListener(this);
        AdsRenderingSettings createAdsRenderingSettings = this.mImaSdkFactory.createAdsRenderingSettings();
        createAdsRenderingSettings.setBitrateKbps(1000);
        this.mAdsManager.init(createAdsRenderingSettings);
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdErrorEvent.AdErrorListener
    public void onAdError(AdErrorEvent adErrorEvent) {
        this.mRunner.cancel(this.mAbortAdLoad);
        String message = adErrorEvent.getError().getMessage();
        String valueOf = String.valueOf(adErrorEvent.getError().getErrorCode());
        StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 26 + String.valueOf(valueOf).length());
        sb.append("Ad Error: ");
        sb.append(message);
        sb.append(" Ad Error Code: ");
        sb.append(valueOf);
        Log.e("VideoPlayerController", sb.toString());
        this.mObserver.onVideoPlayerAdError();
        this.mMusicEventLogger.logVideoAdEventFailToLoadAsync(this.mDefaultAdSize, MusicEventLogger.getAdLoadingLatency(this.mAdRequestTimeMillis), adErrorEvent.getError().getErrorCode());
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdEvent.AdEventListener
    public void onAdEvent(AdEvent adEvent) {
        if (LOGV) {
            String valueOf = String.valueOf(adEvent.getType());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 7);
            sb.append("Event: ");
            sb.append(valueOf);
            Log.d("VideoPlayerController", sb.toString());
        }
        switch (AnonymousClass5.$SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType[adEvent.getType().ordinal()]) {
            case 1:
                this.mIsAdStarted = true;
                this.mObserver.onVideoPlayerAdStarted();
                return;
            case 2:
                if (!this.mIsPaused) {
                    this.mAdsManager.start();
                    return;
                }
                return;
            case 3:
                this.mAudioFocusManager.removeListener(this.mAudioFocusListener);
                this.mObserver.onVideoPlayerContentComplete();
                return;
            case 4:
                this.mIsAdStarted = false;
                AdsManager adsManager = this.mAdsManager;
                if (adsManager != null) {
                    adsManager.destroy();
                    this.mAdsManager = null;
                    AdsLoader adsLoader = this.mAdsLoader;
                    if (adsLoader != null) {
                        adsLoader.removeAdErrorListener(this);
                        this.mAdsLoader.removeAdsLoadedListener(this);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                if (LOGV) {
                    String valueOf2 = String.valueOf(adEvent.getAdData());
                    StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 14);
                    sb2.append("Ads Log Event:");
                    sb2.append(valueOf2);
                    Log.d("VideoPlayerController", sb2.toString());
                    return;
                }
                return;
            case 6:
            case 7:
                this.mIsAdStarted = false;
                this.mAudioFocusManager.abandonAudioFocus();
                this.mAudioFocusManager.removeListener(this.mAudioFocusListener);
                return;
            default:
                return;
        }
    }

    /* renamed from: com.google.android.music.ui.ads.VideoPlayerController$5  reason: invalid class name */
    /* loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType;

        static {
            int[] iArr = new int[AdEvent.AdEventType.values().length];
            $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType = iArr;
            try {
                iArr[AdEvent.AdEventType.STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType[AdEvent.AdEventType.LOADED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType[AdEvent.AdEventType.CONTENT_RESUME_REQUESTED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType[AdEvent.AdEventType.ALL_ADS_COMPLETED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType[AdEvent.AdEventType.LOG.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType[AdEvent.AdEventType.SKIPPED.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType[AdEvent.AdEventType.COMPLETED.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType[AdEvent.AdEventType.CONTENT_PAUSE_REQUESTED.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType[AdEvent.AdEventType.CLICKED.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType[AdEvent.AdEventType.PAUSED.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType[AdEvent.AdEventType.RESUMED.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType[AdEvent.AdEventType.FIRST_QUARTILE.ordinal()] = 12;
            } catch (NoSuchFieldError e12) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType[AdEvent.AdEventType.MIDPOINT.ordinal()] = 13;
            } catch (NoSuchFieldError e13) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType[AdEvent.AdEventType.THIRD_QUARTILE.ordinal()] = 14;
            } catch (NoSuchFieldError e14) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType[AdEvent.AdEventType.AD_BREAK_STARTED.ordinal()] = 15;
            } catch (NoSuchFieldError e15) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType[AdEvent.AdEventType.AD_BREAK_READY.ordinal()] = 16;
            } catch (NoSuchFieldError e16) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType[AdEvent.AdEventType.AD_BREAK_ENDED.ordinal()] = 17;
            } catch (NoSuchFieldError e17) {
            }
            try {
                $SwitchMap$com$google$ads$interactivemedia$v3$api$AdEvent$AdEventType[AdEvent.AdEventType.TAPPED.ordinal()] = 18;
            } catch (NoSuchFieldError e18) {
            }
        }
    }

    public void savePosition() {
        this.mVideoPlayer.savePosition();
    }

    public void restorePosition() {
        this.mVideoPlayer.restorePosition();
    }

    public void resumePlay() {
        this.mIsPaused = false;
        this.mIsPauseTransient = false;
        AdsManager adsManager = this.mAdsManager;
        if (adsManager != null) {
            if (this.mIsAdStarted) {
                this.mAudioFocusManager.requestAudioFocus();
                this.mAdsManager.resume();
                return;
            }
            adsManager.start();
        }
    }

    public void pausePlay() {
        this.mIsPaused = true;
        AdsManager adsManager = this.mAdsManager;
        if (adsManager != null && this.mIsAdStarted) {
            adsManager.pause();
        }
    }

    public void removeAdLoadListeners() {
        AdsLoader adsLoader = this.mAdsLoader;
        if (adsLoader != null) {
            adsLoader.removeAdErrorListener(this);
            this.mAdsLoader.removeAdsLoadedListener(this);
        }
    }

    public void destroy() {
        removeAdLoadListeners();
        this.mAudioFocusManager.abandonAudioFocus();
        this.mAudioFocusManager.removeListener(this.mAudioFocusListener);
    }
}
