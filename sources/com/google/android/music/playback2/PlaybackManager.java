package com.google.android.music.playback2;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.animation.ValueAnimator;
import android.content.Intent;
import android.support.v4.util.ObjectsCompat;
import com.google.android.gsf.Gservices;
import com.google.android.music.Factory;
import com.google.android.music.Feature;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.download.DownloadErrorConstants;
import com.google.android.music.download.DownloadState;
import com.google.android.music.download.TrackDownloadProgress;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.CaqPlayQueueSongList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.mix.MixDescriptor;
import com.google.android.music.mix.PlayQueueFeeder;
import com.google.android.music.playback.PlaybackJustification;
import com.google.android.music.playback2.AudioFocusManager;
import com.google.android.music.playback2.PlayPositionManager;
import com.google.android.music.playback2.players.AdPlayerController;
import com.google.android.music.playback2.players.PlayContext;
import com.google.android.music.playback2.players.PlayerConstants;
import com.google.android.music.playback2.players.PlayerController;
import com.google.android.music.playback2.players.PlayerControllerActionNotSupportedException;
import com.google.android.music.playback2.players.PlayerListener;
import com.google.android.music.playback2.runtime.Task;
import com.google.android.music.playback2.runtime.TaskManager;
import com.google.android.music.playback2.runtime.TaskMessage;
import com.google.android.music.playback2.tasks.AddToQueueTask;
import com.google.android.music.playback2.tasks.CheckWoodstockExpiredTask;
import com.google.android.music.playback2.tasks.ClearQueueTask;
import com.google.android.music.playback2.tasks.DeleteQueueItemTask;
import com.google.android.music.playback2.tasks.FeedQueueTask;
import com.google.android.music.playback2.tasks.GetPodcastPositionForResumeTask;
import com.google.android.music.playback2.tasks.MoveQueueItemTask;
import com.google.android.music.playback2.tasks.PlayItemInQueueTask;
import com.google.android.music.playback2.tasks.PlayNextTask;
import com.google.android.music.playback2.tasks.PlaySongListTask;
import com.google.android.music.playback2.tasks.PlayTask;
import com.google.android.music.playback2.tasks.PlayerNextTask;
import com.google.android.music.playback2.tasks.PrepareNextTask;
import com.google.android.music.playback2.tasks.ServerSeekTask;
import com.google.android.music.playback2.tasks.SetQueuePositionTask;
import com.google.android.music.playback2.tasks.SetRatingTask;
import com.google.android.music.playback2.tasks.SetShuffleModeTask;
import com.google.android.music.playback2.tasks.StartRadioTask;
import com.google.android.music.playback2.tasks.WoodstockSkipTask;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.Store;
import com.google.android.music.sync.google.gcm.IntentUtils;
import com.google.android.music.utils.Clock;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.FeedbackBucketType;
import com.google.android.music.utils.SilentFeedbackHandler;
import com.google.android.music.utils.SilentFeedbackType;
import com.google.android.play.utils.collections.Lists;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.wireless.android.skyjam.proto.log.client.PlayerError;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class PlaybackManager {
    private static final long PREV_THRESHOLD = TimeUnit.SECONDS.toMillis(3);
    private static boolean mIsGaplessEnabled = true;
    private final Optional<AdPlayerController> mAdPlayerController;
    private final AudioFocusManager mAudioFocusManager;
    private final ChangeNotifier mChangeNotifier;
    private final Clock mClock;
    private final MusicEventLogger mEventLogger;
    private final ExecutionContext mExecutionContext;
    private final Feature mFeature;
    private PlayerController mMusicPlayerController;
    private final Offloader mOffloader;
    private final PlayPositionManager mPlayPositionManager;
    private PlayerController mPlayerController;
    private final SilentFeedbackHandler mSilentFeedbackHandler;
    private PlaybackServiceState mState;
    private final TaskManager mTaskManager;
    private long mLastUserExplicitPlayTime = 0;
    private long mLastUserInteractionTime = 0;
    private int mOpenFailedCounter = 0;
    private boolean mPausedByTransientLossOfFocus = false;
    private final ValueAnimator mVolumeAnimator = ValueAnimator.ofFloat(1.0f, 0.2f);
    private boolean mHasAdStartedPlaying = false;
    private boolean mIsEndOfFeed = false;
    private Set<PlaybackListener> mListeners = new HashSet();
    private final AudioFocusManager.AudioFocusChangeListener mAudioFocusChangeListener = new AudioFocusManager.AudioFocusChangeListener() { // from class: com.google.android.music.playback2.PlaybackManager.1
        @Override // com.google.android.music.playback2.AudioFocusManager.AudioFocusChangeListener
        public void onFocusLost() {
            if (PlaybackManager.this.isPlaying()) {
                PlaybackManager.this.pause();
                PlaybackManager.this.mPausedByTransientLossOfFocus = false;
            }
            PlaybackManager.this.mAudioFocusManager.abandonAudioFocus();
        }

        @Override // com.google.android.music.playback2.AudioFocusManager.AudioFocusChangeListener
        public void onFocusLostTransient() {
            if (PlaybackManager.this.isPlaying()) {
                PlaybackManager.this.pause(true);
                PlaybackManager.this.mPausedByTransientLossOfFocus = true;
            }
        }

        @Override // com.google.android.music.playback2.AudioFocusManager.AudioFocusChangeListener
        public void onFocusGained() {
            boolean z = PlaybackManager.this.mPausedByTransientLossOfFocus;
            StringBuilder sb = new StringBuilder(56);
            sb.append("onFocusGained with mPausedByTransientLossOfFocus = ");
            sb.append(z);
            Log.d("PlaybackManager", sb.toString());
            if (!PlaybackManager.this.mPausedByTransientLossOfFocus) {
                if (PlaybackManager.this.isPlaying()) {
                    PlaybackManager.this.mVolumeAnimator.reverse();
                    return;
                }
                return;
            }
            PlaybackManager.this.start();
            PlaybackManager.this.mPausedByTransientLossOfFocus = false;
        }

        @Override // com.google.android.music.playback2.AudioFocusManager.AudioFocusChangeListener
        public void onDuckAudio() {
            if (PlaybackManager.this.isPlaying()) {
                if (PlaybackManager.this.isPodcastMode()) {
                    PlaybackManager.this.mPausedByTransientLossOfFocus = true;
                    PlaybackManager.this.pause(true);
                } else if (PlaybackManager.this.mVolumeAnimator.isRunning()) {
                    PlaybackManager.this.mVolumeAnimator.reverse();
                } else {
                    PlaybackManager.this.mVolumeAnimator.start();
                }
            }
        }
    };
    private final PlayerListener mPlayerListener = new PlayerListener() { // from class: com.google.android.music.playback2.PlaybackManager.2
        @Override // com.google.android.music.playback2.players.PlayerListener
        public void onPlayerStateChanged(int playerState, PlayContext context) {
            boolean z = false;
            if (PlayerConstants.isError(playerState)) {
                z = PlaybackManager.this.handlePlaybackError(playerState);
            } else if (playerState == 3) {
                PlaybackManager.this.mOpenFailedCounter = 0;
            }
            if (!z) {
                PlaybackManager.this.notifyPlaybackStateChanged(playerState, context);
            }
        }

        @Override // com.google.android.music.playback2.players.PlayerListener
        public void onAudioSessionIdChanged(int sessionId) {
            for (PlaybackListener playbackListener : PlaybackManager.this.mListeners) {
                playbackListener.onAudioSessionIdChanged(sessionId);
            }
        }

        @Override // com.google.android.music.playback2.players.PlayerListener
        public void onPlayCompleted(PlayContext context, long elapsedPlayPosition, int reason, PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer playerType) {
            for (PlaybackListener playbackListener : PlaybackManager.this.mListeners) {
                playbackListener.onPlayCompleted(context, elapsedPlayPosition, reason, playerType);
            }
        }
    };

    public PlaybackManager(PlaybackServiceState state, AudioFocusManager audioFocusManager, PlayerController playerController, Optional<AdPlayerController> adPlayerController, TaskManager backgroundWork, Offloader offloader, ExecutionContext executionContext, ChangeNotifier changeNotifier, MusicEventLogger logger, PlayPositionManager playPositionManager, Clock clock, Feature feature, SilentFeedbackHandler silentFeedbackHandler) {
        Preconditions.checkNotNull(state);
        Preconditions.checkNotNull(audioFocusManager);
        Preconditions.checkNotNull(playerController);
        Preconditions.checkNotNull(backgroundWork);
        Preconditions.checkNotNull(offloader);
        Preconditions.checkNotNull(executionContext);
        Preconditions.checkNotNull(changeNotifier);
        Preconditions.checkNotNull(logger);
        Preconditions.checkNotNull(playPositionManager);
        Preconditions.checkNotNull(clock);
        Preconditions.checkNotNull(feature);
        Preconditions.checkNotNull(silentFeedbackHandler);
        this.mState = state;
        this.mAudioFocusManager = audioFocusManager;
        audioFocusManager.addListener(this.mAudioFocusChangeListener);
        this.mPlayerController = playerController;
        playerController.registerListener(this.mPlayerListener);
        this.mMusicPlayerController = playerController;
        this.mAdPlayerController = adPlayerController;
        this.mTaskManager = backgroundWork;
        this.mOffloader = offloader;
        this.mExecutionContext = executionContext;
        this.mChangeNotifier = changeNotifier;
        this.mEventLogger = logger;
        this.mPlayPositionManager = playPositionManager;
        this.mClock = clock;
        this.mFeature = feature;
        this.mSilentFeedbackHandler = silentFeedbackHandler;
        this.mVolumeAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.music.playback2.PlaybackManager.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                PlaybackManager.this.mPlayerController.setVolume(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
    }

    public void setPlayerController(PlayerController player) {
        switchPlayerController(player);
        this.mMusicPlayerController = player;
    }

    private void switchPlayerController(PlayerController player) {
        Preconditions.checkNotNull(player);
        PlayerController playerController = this.mPlayerController;
        if (playerController != null) {
            playerController.removeListener(this.mPlayerListener);
        }
        String valueOf = String.valueOf(player);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 23);
        sb.append("switchPlayerController ");
        sb.append(valueOf);
        logi(sb.toString());
        this.mPlayerController = player;
        player.registerListener(this.mPlayerListener);
        this.mPlayPositionManager.setPlayerController(player);
    }

    private void playAudioAd(int reason) {
        if (reason == 0) {
            Log.wtf("PlaybackManager", "Play audio ad called with unhandled reason");
            return;
        }
        StringBuilder sb = new StringBuilder(52);
        sb.append("Switching to audio ad player with reason ");
        sb.append(reason);
        logi(sb.toString());
        PlayerController playerController = this.mPlayerController;
        switchPlayerController(this.mAdPlayerController.get());
        this.mAdPlayerController.get().setStationStartContext(this.mState.getMixDescriptor().getStartContext());
        this.mState.setAdPlaybackReason(reason);
        this.mHasAdStartedPlaying = false;
        this.mPlayerController.play();
        playerController.reset();
    }

    private void switchToMusicPlayer() {
        this.mState.setAdPlaybackReason(0);
        this.mPlayerController.reset();
        setPlayerController(this.mMusicPlayerController);
    }

    public void registerListener(PlaybackListener listener) {
        if (!this.mListeners.add(listener)) {
            Log.w("PlaybackManager", String.format("PlaybackListener %s has already been registered", listener));
        }
    }

    public void removeListener(PlaybackListener listener) {
        this.mListeners.remove(listener);
    }

    public void start() {
        PlayQueueItem queueItem = this.mState.getQueueItem();
        String valueOf = String.valueOf(queueItem);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 21);
        sb.append("start, currentItem = ");
        sb.append(valueOf);
        logi(sb.toString());
        if (queueItem != null && isWoodstockMode()) {
            this.mTaskManager.submit(new CheckWoodstockExpiredTask(this.mExecutionContext, queueItem, this.mClock));
            return;
        }
        startInternal();
    }

    private void startInternal() {
        int state = this.mPlayerController.getState();
        String valueOf = String.valueOf(PlayerConstants.stateToString(state));
        logi(valueOf.length() != 0 ? "startInternal called with state ".concat(valueOf) : new String("startInternal called with state "));
        if (state == 2 || state == 4) {
            resume();
        } else if (state == 5) {
            TrackDownloadProgress trackDownloadProgress = this.mState.getTrackDownloadProgress();
            String valueOf2 = String.valueOf(trackDownloadProgress);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf2).length() + 29);
            sb.append("Start called while buffering ");
            sb.append(valueOf2);
            logi(sb.toString());
            if (trackDownloadProgress != null && trackDownloadProgress.getState() == DownloadState.State.COMPLETED) {
                this.mTaskManager.submit(new PlayItemInQueueTask(this.mExecutionContext, this.mState.getQueuePosition(), this.mPlayerController.getCurrentPlayPositionMillis(), isWoodstockMode(), isPodcastMode(), true, PlaybackJustification.userExplicit(), isPlayingRemotely()));
            }
        } else {
            this.mTaskManager.submit(new PlayTask(this.mExecutionContext, PlaybackJustification.userExplicit()));
        }
        this.mLastUserExplicitPlayTime = this.mClock.nowAsDate().getTime();
        this.mLastUserInteractionTime = this.mClock.nowAsDate().getTime();
    }

    private void resume() {
        int state = this.mPlayerController.getState();
        String valueOf = String.valueOf(PlayerConstants.stateToString(state));
        logi(valueOf.length() != 0 ? "resume called with state ".concat(valueOf) : new String("resume called with state "));
        if (state == 2 || state == 4) {
            if (isPlayingRemotely() || this.mAudioFocusManager.requestAudioFocus()) {
                if (isPodcastMode() && !this.mPausedByTransientLossOfFocus) {
                    this.mTaskManager.submit(new GetPodcastPositionForResumeTask(this.mExecutionContext, this.mState.getQueueItem()));
                    return;
                } else {
                    this.mPlayerController.play();
                    return;
                }
            }
            return;
        }
        String valueOf2 = String.valueOf(PlayerConstants.stateToString(state));
        logd(valueOf2.length() != 0 ? "resume in unsupported state ".concat(valueOf2) : new String("resume in unsupported state "));
    }

    public void pause() {
        pause(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pause(boolean pausedByTransientLossOfFocus) {
        logi("pause");
        if (this.mState == null) {
            if (Feature.get().isSilentFeedbackEnabled()) {
                Factory.getSilentFeedbackHandler(this.mExecutionContext.context()).reportError(SilentFeedbackType.PLAYBACK_MANAGER_PAUSE_NULL_STATE, FeedbackBucketType.OTHER_REPORT);
                return;
            }
            return;
        }
        if (!pausedByTransientLossOfFocus) {
            this.mPlayPositionManager.updatePlayPosition(PlayPositionManager.Event.PAUSE);
        }
        this.mPlayerController.pause();
        this.mPausedByTransientLossOfFocus = pausedByTransientLossOfFocus;
        this.mLastUserInteractionTime = this.mClock.nowAsDate().getTime();
        this.mState.setElapsedPlayPositionInMillis(this.mPlayerController.getCurrentPlayPositionMillis());
        logStopEvent(!pausedByTransientLossOfFocus);
        Object obj = new Object();
        try {
            MusicPreferences.getMusicPreferences(this.mExecutionContext.context(), obj).setLastUserInteraction();
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }

    public void stop() {
        logi("stop");
        logStopEvent(true);
        this.mPausedByTransientLossOfFocus = false;
        this.mPlayerController.reset();
        this.mLastUserInteractionTime = this.mClock.nowAsDate().getTime();
    }

    private void logStopEvent(boolean isUserExplicit) {
        long j;
        PlayQueueItem queueItem = this.mState.getQueueItem();
        if (queueItem != null) {
            try {
                j = this.mPlayerController.getCurrentPlayPositionMillis();
            } catch (IllegalStateException e) {
                String valueOf = String.valueOf(e.getMessage());
                logw(valueOf.length() != 0 ? "logStopEvent: can't retrieve current play position, media player in bad state ".concat(valueOf) : new String("logStopEvent: can't retrieve current play position, media player in bad state "));
                j = 0;
            }
            this.mEventLogger.logStopEventAsync(this.mState.isPlayingRemotely(), queueItem.getId().getId(), queueItem.getContainerDescriptor(), j, isUserExplicit, getPlayerType());
        }
    }

    public void nextExternal() {
        if (isPlayingAudioAd()) {
            Log.w("PlaybackManager", "Next (external) called while playing audio ad");
        } else if (shouldPlayAudioAd()) {
            playAudioAd(1);
        } else {
            skip();
        }
    }

    private void skip() {
        PlayQueueItem queueItem;
        logi("skip");
        this.mPlayPositionManager.updatePlayPosition(PlayPositionManager.Event.BEFORE_NEXT);
        long currentPlayPositionMillis = this.mPlayerController.getCurrentPlayPositionMillis();
        if (this.mPlayerController.canHandleNext() && this.mState.getRepeatMode() != 1) {
            this.mPlayerController.next();
        } else {
            this.mPlayerController.pause();
            if (isWoodstockMode()) {
                logi("woodstockSkip");
                int queuePosition = this.mState.getQueuePosition() + 1;
                PlayQueueItem queueItem2 = this.mState.getQueueItem();
                if (queueItem2 != null) {
                    this.mTaskManager.submit(new WoodstockSkipTask(this.mExecutionContext, queueItem2, queuePosition, 0L, isPlayingRemotely()));
                    feedQueueIfNeeded(this.mState.getQueueLength(), queuePosition);
                } else {
                    notifyPlaybackStateChanged(-1, null);
                }
            } else {
                if (this.mState.isPlayingRadio() && (queueItem = this.mState.getQueueItem()) != null) {
                    this.mOffloader.storeSkipEvent(queueItem.getContainerDescriptor(), queueItem.getId());
                }
                PlaybackJustification userNext = PlaybackJustification.userNext();
                playAtPosition(getNextPlayPosition(userNext), userNext, true);
            }
        }
        logSkipEvent(currentPlayPositionMillis);
    }

    private void logSkipEvent(long currentPlayerPosition) {
        PlayQueueItem queueItem = this.mState.getQueueItem();
        if (queueItem != null) {
            this.mEventLogger.logSkipForwardEventAsync(this.mState.isPlayingRemotely(), queueItem.getId().getId(), queueItem.getContainerDescriptor(), currentPlayerPosition, this.mLastUserExplicitPlayTime, getPlayerType());
        }
        this.mLastUserExplicitPlayTime = this.mClock.nowAsDate().getTime();
        this.mLastUserInteractionTime = this.mClock.nowAsDate().getTime();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void handleTrackEnded() {
        logi("handleTrackEnded");
        if (!isPlayingAudioAd() && shouldPlayAudioAd()) {
            playAudioAd(2);
            return;
        }
        int adReason = this.mState.getAdReason();
        if (isPlayingAudioAd()) {
            switchToMusicPlayer();
        }
        if (adReason == 1) {
            skip();
        } else {
            nextInternal();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void nextInternal() {
        logi("nextInternal");
        PlaybackJustification autoNext = PlaybackJustification.autoNext(0);
        playAtPosition(getNextPlayPosition(autoNext), autoNext, true);
    }

    private void playAtPosition(int position, PlaybackJustification justification, boolean playWhenReady) {
        int queueLength = this.mState.getQueueLength();
        StringBuilder sb = new StringBuilder(51);
        sb.append("playAtPosition ");
        sb.append(position);
        sb.append(" queue length ");
        sb.append(queueLength);
        logi(sb.toString());
        if (position == queueLength) {
            logi("reached end of songlist");
            logStopEvent(false);
            this.mPlayerController.reset();
            return;
        }
        this.mState.setElapsedPlayPositionInMillis(0L);
        this.mTaskManager.submit(new PlayItemInQueueTask(this.mExecutionContext, position, 0L, isWoodstockMode(), isPodcastMode(), playWhenReady, justification, isPlayingRemotely()));
        feedQueueIfNeeded(queueLength, position);
    }

    int getNextPlayPosition(PlaybackJustification justification) {
        int i;
        int queueLength = this.mState.getQueueLength();
        int queuePosition = this.mState.getQueuePosition();
        if (queueLength <= 0) {
            return queueLength;
        }
        int repeatMode = this.mState.getRepeatMode();
        if (repeatMode != 1) {
            if (repeatMode == 2) {
                i = (queuePosition + 1) % queueLength;
            } else if (justification.isUserExplicit()) {
                i = (queuePosition + 1) % queueLength;
            } else {
                i = queuePosition + 1;
                if (i > queueLength) {
                    i = queueLength;
                }
            }
        } else if (justification.isUserExplicit()) {
            i = (queuePosition + 1) % queueLength;
        } else {
            i = queuePosition;
        }
        String valueOf = String.valueOf(justification);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 115);
        sb.append("getNextPlayPosition current position: ");
        sb.append(queuePosition);
        sb.append(" queue length ");
        sb.append(queueLength);
        sb.append(" justification ");
        sb.append(valueOf);
        sb.append(" next position ");
        sb.append(i);
        logi(sb.toString());
        return i;
    }

    public void previous() {
        if (isWoodstockMode()) {
            logw("previous called in woodstock mode");
            return;
        }
        logi("previous");
        this.mLastUserExplicitPlayTime = this.mClock.nowAsDate().getTime();
        this.mLastUserInteractionTime = this.mClock.nowAsDate().getTime();
        long currentPlayPositionMillis = this.mPlayerController.getCurrentPlayPositionMillis();
        if (this.mState.getPlayerState() == 0) {
            currentPlayPositionMillis = this.mState.getElapsedPlayPositionInMillis();
        }
        if (currentPlayPositionMillis >= PREV_THRESHOLD) {
            logi("handlePreviousRequest - seeking to beginning of current track");
            this.mPlayPositionManager.updatePlayPosition(PlayPositionManager.Event.BEFORE_PREV);
            seekToInternal(0L);
            return;
        }
        this.mPlayPositionManager.cancelPendingPositionUpdates();
        this.mPlayPositionManager.ignoreNextUpdate(PlayPositionManager.Event.PLAY_COMPLETED);
        int queuePosition = this.mState.getQueuePosition();
        if (queuePosition > 0) {
            playAtPosition(queuePosition - 1, PlaybackJustification.userExplicit(), true);
        } else {
            logi("handlePreviousRequest - playing the first track in the list");
        }
    }

    public void handlePlayerNext(PlayContext context) {
        int nextPlayPosition = getNextPlayPosition(PlaybackJustification.autoNext(0));
        StringBuilder sb = new StringBuilder(28);
        sb.append("handlePlayerNext ");
        sb.append(nextPlayPosition);
        logi(sb.toString());
        if (this.mTaskManager.getCurrentTask() instanceof StartRadioTask) {
            this.mPlayerController.pause();
            return;
        }
        this.mTaskManager.submit(new PlayerNextTask(this.mExecutionContext, nextPlayPosition, context));
    }

    public void handlePlayerNextCompleted() {
        logi("handlePlayerNextCompleted");
        prepareNextTrack();
        feedQueueIfNeeded(this.mState.getQueueLength(), this.mState.getQueuePosition());
    }

    public void handleContainerAwareChange(PlayQueueItem oldItem, int oldItemPosition, int oldQueueLength, PlayQueueItem newItem, int newItemPosition, int newQueueLength, boolean isRadio) {
        if (oldItem != null && newItem != null) {
            if (ObjectsCompat.equals(newItem.getContainerDescriptor(), oldItem.getContainerDescriptor()) && !isRadio && !isPodcastMode() && oldQueueLength != newQueueLength && newItem.getId().getId() != oldItem.getId().getId() && oldItemPosition == newItemPosition) {
                logi("handleContainerAwareChange: currently playing item removed");
                playAtPosition(oldItemPosition, PlaybackJustification.autoNext(0), isPlaying());
            }
        } else if (newItem == null && oldItemPosition == newQueueLength && oldItem != null) {
            logi("handleContainerAwareChange: last item in queue was removed");
            stop();
            int i = newQueueLength - 1;
            if (newQueueLength == 0) {
                i = -1;
            }
            setQueuePosition(i);
        }
    }

    public void setQueuePosition(int position) {
        this.mTaskManager.submit(new SetQueuePositionTask(this.mExecutionContext, position));
    }

    public int getState() {
        int state = this.mPlayerController.getState();
        String valueOf = String.valueOf(PlayerConstants.stateToString(state));
        logi(valueOf.length() != 0 ? "getState: state=".concat(valueOf) : new String("getState: state="));
        return state;
    }

    public void openTrack(PlayContext playContext, boolean playWhenReady) {
        String valueOf = String.valueOf(playContext);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 23);
        sb.append("openTrack: playContext=");
        sb.append(valueOf);
        logi(sb.toString());
        Preconditions.checkNotNull(playContext);
        this.mPlayerController.open(playContext, playWhenReady);
    }

    public void prepareNextTrack() {
        if (isGaplessEnabled()) {
            int nextPlayPosition = getNextPlayPosition(PlaybackJustification.autoNext(0));
            StringBuilder sb = new StringBuilder(41);
            sb.append("prepareNextTrack for position ");
            sb.append(nextPlayPosition);
            logi(sb.toString());
            if (nextPlayPosition == this.mState.getQueueLength()) {
                logi("prepareNextTrack - end of songlist");
                this.mPlayerController.prepareNext(null, false);
                return;
            }
            this.mTaskManager.submit(new PrepareNextTask(this.mExecutionContext, nextPlayPosition, 0L, isWoodstockMode(), isPodcastMode(), isPlayingRemotely()));
        }
        preDownloadNextTrackArt();
    }

    public void prepareCurrentTrack() {
        if (this.mState.getQueueLength() > 0) {
            this.mTaskManager.submit(new PlayItemInQueueTask(this.mExecutionContext, this.mState.getQueuePosition(), this.mState.getElapsedPlayPositionInMillis(), isWoodstockMode(), isPodcastMode(), false, PlaybackJustification.firstInContainer(), isPlayingRemotely()));
        }
    }

    public void playSongList(SongList songlist, int position, boolean shuffleList, boolean clearQueue, boolean playWhenReady) {
        boolean z;
        logi(String.format("playSongList: songlist=%s position=%s playWhenReady=%s", songlist, Integer.valueOf(position), Boolean.valueOf(playWhenReady)));
        Preconditions.checkNotNull(songlist);
        if (isPlayingAudioAd()) {
            switchToMusicPlayer();
        }
        this.mLastUserExplicitPlayTime = this.mClock.nowAsDate().getTime();
        this.mLastUserInteractionTime = this.mClock.nowAsDate().getTime();
        int i = position;
        if (i == -1) {
            i = 0;
        }
        if (songlist instanceof CaqPlayQueueSongList) {
            Preconditions.checkArgument(!clearQueue, "Cannot clear queue before playing existing queue item");
            playAtPosition(i, PlaybackJustification.userExplicit(), true);
        } else {
            this.mState.setElapsedPlayPositionInMillis(0L);
            clearMixDescriptor();
            this.mPlayerController.reset();
            if (!ContentIdentifier.Domain.PODCASTS.equals(songlist.getDomain())) {
                z = clearQueue;
            } else {
                this.mState.setRepeatMode(0);
                this.mChangeNotifier.notifyRepeatModeChanged();
                z = true;
            }
            if (i < 0) {
                this.mSilentFeedbackHandler.reportError(SilentFeedbackType.PLAY_SONG_LIST_INVALID_PLAY_POSITION, FeedbackBucketType.PLAYBACK);
                i = 0;
            }
            this.mTaskManager.submit(new PlaySongListTask(this.mExecutionContext, songlist, i, isWoodstockMode(), isPodcastMode(), shuffleList, z, playWhenReady, isPlayingRemotely()));
        }
        this.mEventLogger.flush();
    }

    public void seek(long positionMillis) {
        long j;
        StringBuilder sb = new StringBuilder(36);
        sb.append("handleSeek seek=");
        sb.append(positionMillis);
        logi(sb.toString());
        PlayQueueItem queueItem = this.mState.getQueueItem();
        if (queueItem == null) {
            j = 0;
        } else {
            j = queueItem.getDuration();
        }
        if (positionMillis >= j) {
            nextInternal();
        } else {
            if (positionMillis < 0) {
                StringBuilder sb2 = new StringBuilder(52);
                sb2.append("Received negative seek position ");
                sb2.append(positionMillis);
                Log.wtf("PlaybackManager", sb2.toString());
                positionMillis = 0;
            }
            seekToInternal(positionMillis);
        }
        this.mLastUserInteractionTime = this.mClock.nowAsDate().getTime();
    }

    public void relativeSeek(long offsetMillis) {
        if (offsetMillis == 0) {
            return;
        }
        long elapsedPlayPositionInMillis = this.mState.getElapsedPlayPositionInMillis();
        if (isPlaying()) {
            elapsedPlayPositionInMillis = this.mPlayerController.getCurrentPlayPositionMillis();
        }
        if (elapsedPlayPositionInMillis < 0) {
            return;
        }
        long j = elapsedPlayPositionInMillis + offsetMillis;
        if (this.mState.isCurrentTrackPodcast() && (j < 0 || j >= this.mState.getQueueItem().getDuration())) {
            StringBuilder sb = new StringBuilder(56);
            sb.append("ignoring relative seek to position= ");
            sb.append(j);
            logi(sb.toString());
            return;
        }
        seek(j);
    }

    public void startRadio(MixDescriptor mix, boolean playWhenReady) {
        String valueOf = String.valueOf(mix);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 49);
        sb.append("startRadio: mixDescriptor=");
        sb.append(valueOf);
        sb.append(", playWhenReady = ");
        sb.append(playWhenReady);
        logd(sb.toString());
        Preconditions.checkNotNull(mix);
        if (isPlayingAudioAd()) {
            switchToMusicPlayer();
        }
        this.mState.setMixDescriptor(mix);
        this.mState.setElapsedPlayPositionInMillis(0L);
        this.mState.setQueuePosition(0);
        this.mState.setRepeatMode(0);
        this.mChangeNotifier.notifyRepeatModeChanged();
        this.mChangeNotifier.notifyShuffleModeChanged();
        this.mTaskManager.submit(new StartRadioTask(this.mExecutionContext, mix, 0, playWhenReady, isWoodstockMode(), isPodcastMode(), isPlayingRemotely(), !isInCloudQueueMode()));
        this.mLastUserExplicitPlayTime = this.mClock.nowAsDate().getTime();
        this.mLastUserInteractionTime = this.mClock.nowAsDate().getTime();
        this.mEventLogger.flush();
    }

    public void cancelRadio() {
        String valueOf = String.valueOf(this.mState.getMixDescriptor());
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 17);
        sb.append("cancelRadio: mix=");
        sb.append(valueOf);
        logd(sb.toString());
        if (this.mState.isPlayingRadio()) {
            Task currentTask = this.mTaskManager.getCurrentTask();
            if (currentTask instanceof StartRadioTask) {
                this.mTaskManager.cancelTask(currentTask);
            }
            clearMixDescriptor();
        }
    }

    public void refreshRadio() {
        String valueOf = String.valueOf(this.mState.getMixDescriptor());
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 18);
        sb.append("refreshRadio: mix=");
        sb.append(valueOf);
        logd(sb.toString());
        if (this.mState.getMixDescriptor() != null) {
            this.mLastUserExplicitPlayTime = this.mClock.nowAsDate().getTime();
            this.mLastUserInteractionTime = this.mClock.nowAsDate().getTime();
            this.mPlayerController.reset();
            this.mTaskManager.submit(new StartRadioTask(this.mExecutionContext, this.mState.getMixDescriptor(), 0, true, isWoodstockMode(), isPodcastMode(), isPlayingRemotely(), !isInCloudQueueMode()));
            this.mEventLogger.logRefreshRadioAsync(this.mState.getQueueItem().getContainerDescriptor());
            return;
        }
        Log.w("PlaybackManager", "refresh radio received while mix was null");
    }

    public void deleteQueueItem(Intent intent) {
        PlayQueueItem queueItem;
        String valueOf = String.valueOf(DebugUtils.intentToString(intent));
        logi(valueOf.length() != 0 ? "deleteQueueItem: ".concat(valueOf) : new String("deleteQueueItem: "));
        Preconditions.checkNotNull(intent);
        long longExtra = intent.getLongExtra("deleteQueueItemId", -1L);
        if (this.mState.getPlayerState() == 3 && (queueItem = this.mState.getQueueItem()) != null && queueItem.getQueueItemId() == longExtra) {
            nextInternal();
        }
        this.mTaskManager.submit(new DeleteQueueItemTask(this.mExecutionContext, longExtra));
    }

    public void moveQueueItem(Intent intent) {
        String valueOf = String.valueOf(DebugUtils.intentToString(intent));
        logi(valueOf.length() != 0 ? "moveQueueItem: ".concat(valueOf) : new String("moveQueueItem: "));
        Preconditions.checkNotNull(intent);
        this.mTaskManager.submit(new MoveQueueItemTask(this.mExecutionContext, intent.getIntExtra("moveItemFromPosition", -1), intent.getIntExtra("moveItemToPosition", -1)));
    }

    public void playNext(Intent intent) {
        String valueOf = String.valueOf(DebugUtils.intentToString(intent));
        logi(valueOf.length() != 0 ? "playNext: ".concat(valueOf) : new String("playNext: "));
        if (isWoodstockMode() || isPodcastMode()) {
            logw(String.format("playNext called in %s mode", isWoodstockMode() ? "woodstock" : "podcast"));
            return;
        }
        Preconditions.checkNotNull(intent);
        Preconditions.checkArgument(intent.hasExtra("songlist"));
        this.mTaskManager.submit(new PlayNextTask(this.mExecutionContext, (SongList) IntentUtils.getParcelable(intent, "songlist")));
    }

    public void addToQueue(Intent intent) {
        String valueOf = String.valueOf(DebugUtils.intentToString(intent));
        logi(valueOf.length() != 0 ? "addToQueue: ".concat(valueOf) : new String("addToQueue: "));
        if (isWoodstockMode() || isPodcastMode()) {
            logw(String.format("addToQueue called in %s mode", isWoodstockMode() ? "woodstock" : "podcast"));
            return;
        }
        Preconditions.checkNotNull(intent);
        Preconditions.checkArgument(intent.hasExtra("songlist"));
        ArrayList newArrayList = Lists.newArrayList();
        newArrayList.add(new AddToQueueTask(this.mExecutionContext, (SongList) IntentUtils.getParcelable(intent, "songlist")));
        if (this.mState.getQueueLength() == 0) {
            newArrayList.add(new PlayItemInQueueTask(this.mExecutionContext, 0, this.mState.getElapsedPlayPositionInMillis(), isWoodstockMode(), isPodcastMode(), false, PlaybackJustification.firstInContainer(), isPlayingRemotely()));
        }
        this.mTaskManager.submit(newArrayList);
    }

    public void clearQueue() {
        logi("clearQueue");
        clearMixDescriptor();
        this.mPlayPositionManager.updatePlayPosition(PlayPositionManager.Event.BEFORE_CLEAR_QUEUE);
        this.mPlayerController.reset();
        this.mTaskManager.submit(new ClearQueueTask(this.mExecutionContext));
    }

    public void setRating(ContentIdentifier trackId, int rating) {
        logi(String.format("setRating: trackId=%s rating=%s", trackId, Integer.valueOf(rating)));
        if (trackId == null) {
            logw("Set rating with null trackId");
            return;
        }
        this.mTaskManager.submit(new SetRatingTask(this.mExecutionContext, trackId, rating));
        long id = trackId.getId();
        this.mLastUserInteractionTime = this.mClock.nowAsDate().getTime();
        PlayQueueItem queueItem = this.mState.getQueueItem();
        if (queueItem == null) {
            logw("Set rating with null queueItem");
            return;
        }
        ContainerDescriptor containerDescriptor = queueItem.getContainerDescriptor();
        this.mOffloader.reportRating(id, rating, containerDescriptor);
        this.mEventLogger.logSongRatingAsync(rating, containerDescriptor, id, this.mState.isPlayingRemotely(), getPlayerType());
    }

    public void setRatingByButton(int ratingButton) {
        logi(String.format(Locale.US, "setRatingByButton: ratingButton=%d", Integer.valueOf(ratingButton)));
        if (ratingButton != 5 && ratingButton != 1) {
            return;
        }
        PlayQueueItem queueItem = this.mState.getQueueItem();
        ContentIdentifier id = queueItem == null ? null : queueItem.getId();
        if (id == null) {
            return;
        }
        if (queueItem.getRating() == ratingButton) {
            ratingButton = 0;
        }
        setRating(id, ratingButton);
    }

    public void onTaskMessage(TaskMessage taskMessage) {
        String valueOf = String.valueOf(taskMessage);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 26);
        sb.append("onTaskMessage taskMessage=");
        sb.append(valueOf);
        logi(sb.toString());
        Preconditions.checkNotNull(taskMessage);
        int i = taskMessage.mId;
        if (i == 3) {
            if (this.mState.getQueueLength() == 0) {
                this.mPlayerController.reset();
                this.mState.setQueueItem(null);
                clearMixDescriptor();
            }
        } else if (i == 19) {
            startInternal();
        } else if (i == 15) {
            logi("skip limit reached");
            this.mState.setSkipDisabled(true);
            this.mChangeNotifier.notifySkipsDisabled();
        } else if (i == 16) {
            Boolean bool = (Boolean) taskMessage.mData;
            String valueOf2 = String.valueOf(bool);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 34);
            sb2.append("reset woodstock radio: moveToNext ");
            sb2.append(valueOf2);
            logi(sb2.toString());
            if (bool.booleanValue()) {
                nextInternal();
            }
        } else if (i == 25) {
            String valueOf3 = String.valueOf((Integer) taskMessage.mData);
            StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf3).length() + 33);
            sb3.append("Queue item not found at position ");
            sb3.append(valueOf3);
            Log.e("PlaybackManager", sb3.toString());
            if (this.mState.isWoodstockMode()) {
                nextInternal();
            } else {
                notifyPlaybackStateChanged(-201, null);
            }
        } else {
            boolean z = false;
            if (i != 26) {
                switch (i) {
                    case 8:
                        PlayQueueFeeder.FeedResult feedResult = (PlayQueueFeeder.FeedResult) taskMessage.mData;
                        if (feedResult != null) {
                            this.mChangeNotifier.notifyRadioStart(true);
                            if (feedResult.getNewMix() != null) {
                                this.mState.setMixDescriptor(feedResult.getNewMix());
                            }
                            this.mIsEndOfFeed = feedResult.isEndOfFeed();
                            return;
                        }
                        this.mChangeNotifier.notifyRadioStart(false);
                        this.mIsEndOfFeed = false;
                        return;
                    case 9:
                        PlayContext playContext = (PlayContext) taskMessage.mData;
                        if (playContext.getStatusCode() != 0) {
                            int convertToPlayerError = PlayerConstants.convertToPlayerError(playContext.getStatusCode());
                            notifyPlaybackStateChanged(convertToPlayerError, playContext);
                            if (convertToPlayerError == -1) {
                                this.mSilentFeedbackHandler.reportError(SilentFeedbackType.DOWNLOAD_ERROR, FeedbackBucketType.PLAYBACK);
                                return;
                            }
                            return;
                        }
                        PlayContext playContext2 = this.mPlayerController.getPlayContext();
                        if (playContext2 != null) {
                            PlayQueueItem playQueueItem = playContext2.getPlayQueueItem();
                            PlayQueueItem playQueueItem2 = playContext.getPlayQueueItem();
                            if (playQueueItem.getId() != null && playQueueItem.getId().equals(playQueueItem2.getId())) {
                                z = true;
                            }
                            if (z && !playQueueItem.getContainerDescriptor().equals(playQueueItem2.getContainerDescriptor())) {
                                if (this.mState.getPlayerState() == 4 || this.mState.getPlayerState() == 0) {
                                    start();
                                    return;
                                }
                                return;
                            }
                        }
                        openTrack(playContext, true);
                        this.mState.setQueueItem(playContext.getPlayQueueItem());
                        notifyDataChanged(taskMessage);
                        return;
                    case 10:
                        PlayContext playContext3 = (PlayContext) taskMessage.mData;
                        if (playContext3.getStatusCode() != 0) {
                            int statusCode = playContext3.getStatusCode();
                            StringBuilder sb4 = new StringBuilder(53);
                            sb4.append("Prepare track with playContext with error ");
                            sb4.append(statusCode);
                            logi(sb4.toString());
                            return;
                        }
                        openTrack(playContext3, false);
                        this.mState.setQueueItem(playContext3.getPlayQueueItem());
                        notifyDataChanged(taskMessage);
                        return;
                    case 11:
                        PlayContext playContext4 = (PlayContext) taskMessage.mData;
                        if (playContext4.getStatusCode() != 0) {
                            int statusCode2 = playContext4.getStatusCode();
                            StringBuilder sb5 = new StringBuilder(53);
                            sb5.append("Prepare track with playContext with error ");
                            sb5.append(statusCode2);
                            logi(sb5.toString());
                            return;
                        } else if (this.mPlayerController.canPrepareNext()) {
                            String valueOf4 = String.valueOf(playContext4);
                            StringBuilder sb6 = new StringBuilder(String.valueOf(valueOf4).length() + 12);
                            sb6.append("prepareNext ");
                            sb6.append(valueOf4);
                            logi(sb6.toString());
                            this.mPlayerController.prepareNext(playContext4, false);
                            return;
                        } else {
                            Log.w("PlaybackManager", "Prepared next track for a player that doesn't support it");
                            return;
                        }
                    case 12:
                        PlayQueueItem playQueueItem3 = (PlayQueueItem) taskMessage.mData;
                        if (playQueueItem3 == null) {
                            Log.e("PlaybackManager", "Invalid now playing item");
                            return;
                        }
                        this.mState.setQueueItem(playQueueItem3);
                        notifyDataChanged(taskMessage);
                        ContainerDescriptor containerDescriptor = playQueueItem3.getContainerDescriptor();
                        if (containerDescriptor != null && containerDescriptor.getType() != ContainerDescriptor.Type.THUMBS_UP_PLAYLIST && playQueueItem3.getRating() == 1 && !this.mState.isSkipDisabled()) {
                            nextExternal();
                            return;
                        }
                        return;
                    default:
                        switch (i) {
                            case 29:
                                Long l = (Long) taskMessage.mData;
                                this.mState.setElapsedPlayPositionInMillis(l.longValue());
                                if (canSeekInBufferedAudio(l.longValue())) {
                                    this.mPlayerController.play();
                                    this.mPlayerController.seek(l.longValue());
                                    return;
                                }
                                this.mTaskManager.submit(new ServerSeekTask(this.mExecutionContext, this.mState.getQueuePosition(), this.mState.getQueueItem(), l.longValue(), isWoodstockMode(), isPodcastMode(), true, isPlayingRemotely()));
                                return;
                            case 30:
                                resume();
                                return;
                            case 31:
                                notifyPlaybackStateChanged(8, null);
                                return;
                            case 32:
                                notifyPlaybackStateChanged(-311, null);
                                return;
                            default:
                                String valueOf5 = String.valueOf(taskMessage);
                                StringBuilder sb7 = new StringBuilder(String.valueOf(valueOf5).length() + 23);
                                sb7.append("Unhandled task message ");
                                sb7.append(valueOf5);
                                Log.e("PlaybackManager", sb7.toString());
                                return;
                        }
                }
            }
            logStopEvent(false);
            this.mPlayerController.reset();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyPlaybackStateChanged(int playerState, PlayContext context) {
        if (!this.mHasAdStartedPlaying && isPlayingAudioAd() && playerState == 3) {
            this.mState.setAdInfo(this.mAdPlayerController.get().getAdInfo());
            this.mChangeNotifier.notifyTrackChanged();
            this.mHasAdStartedPlaying = true;
        }
        if ((playerState == 3 || playerState == 2) && !this.mPlayerController.canHandleNext()) {
            prepareNextTrack();
        }
        for (PlaybackListener playbackListener : this.mListeners) {
            playbackListener.onPlayStateChanged(playerState, context);
        }
    }

    private void notifyDataChanged(TaskMessage taskMessage) {
        this.mState.setElapsedPlayPositionInMillis(getCurrentPlayPositionMillis());
        int i = taskMessage.mId;
        if (i == 9 || i == 10) {
            this.mChangeNotifier.notifyTrackChanged();
        } else if (i == 12) {
            this.mChangeNotifier.notifyRatingChanged();
        } else {
            Log.wtf("PlaybackManager", "Unhandled task message");
        }
    }

    private void preDownloadNextTrackArt() {
        if (this.mState.getQueueLength() > 0) {
            this.mOffloader.preDownloadArt(getNextPlayPosition(PlaybackJustification.userNext()));
        }
    }

    public boolean isRadio() {
        return this.mState.isPlayingRadio();
    }

    public boolean isPlayingRemotely() {
        return this.mState.isPlayingRemotely();
    }

    public boolean isInCloudQueueMode() {
        return this.mState.isInCloudQueue();
    }

    public boolean isWoodstockMode() {
        return this.mState.isWoodstockMode();
    }

    public boolean isPodcastMode() {
        return this.mState.isCurrentTrackPodcast();
    }

    public boolean isPlayingAudioAd() {
        return this.mState.isPlayingAudioAd();
    }

    public void setShuffleMode(int shuffleMode) {
        StringBuilder sb = new StringBuilder(27);
        sb.append("setShuffleMode: ");
        sb.append(shuffleMode);
        logi(sb.toString());
        this.mTaskManager.submit(new SetShuffleModeTask(this.mExecutionContext, shuffleMode));
        this.mLastUserInteractionTime = this.mClock.nowAsDate().getTime();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void toggleShuffleMode() {
        logi("toggleShuffleMode");
        if (canShuffle()) {
            if (this.mState.getShuffleMode() == 1) {
                setShuffleMode(0);
            } else {
                setShuffleMode(1);
            }
        }
    }

    public void setRepeatMode(int repeatMode) {
        if (this.mState.isPlayingRadio() || this.mState.getRepeatMode() == repeatMode) {
            return;
        }
        this.mState.setRepeatMode(repeatMode);
        this.mChangeNotifier.notifyRepeatModeChanged();
        prepareNextTrack();
        this.mLastUserInteractionTime = this.mClock.nowAsDate().getTime();
    }

    public long getCurrentPlayPositionMillis() {
        if (this.mPlayerController.getState() != 0) {
            return this.mPlayerController.getCurrentPlayPositionMillis();
        }
        return this.mState.getElapsedPlayPositionInMillis();
    }

    public int getPlayerState() {
        return this.mPlayerController.getState();
    }

    public PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer getPlayerType() {
        return this.mPlayerController.getPlayerType();
    }

    public boolean canShuffle() {
        return (isRadio() || isPodcastMode() || isPlayingAudioAd()) ? false : true;
    }

    private void seekToInternal(long positionMillis) {
        StringBuilder sb = new StringBuilder(50);
        sb.append("seekToInternal positionMillis=");
        sb.append(positionMillis);
        logi(sb.toString());
        PlayQueueItem queueItem = this.mState.getQueueItem();
        if (queueItem == null) {
            logw("seekToInternal called without a valid queue item");
            return;
        }
        long id = queueItem.getId().getId();
        if (this.mPlayerController.getState() == 4) {
            if (positionMillis == 0) {
                this.mPlayPositionManager.updatePlayPosition(PlayPositionManager.Event.PAUSED_SEEK_DELAYED, Long.valueOf(positionMillis), queueItem);
            } else {
                this.mPlayPositionManager.updatePlayPosition(PlayPositionManager.Event.PAUSED_SEEK, Long.valueOf(positionMillis), queueItem);
            }
        }
        this.mEventLogger.logSeekEventAsync(this.mState.isPlayingRemotely(), id, this.mPlayerController.getCurrentPlayPositionMillis(), positionMillis, getPlayerType());
        if (canSeekInBufferedAudio(positionMillis)) {
            this.mPlayerController.seek(positionMillis);
            return;
        }
        boolean isPlaying = isPlaying();
        int queuePosition = this.mState.getQueuePosition();
        this.mState.setElapsedPlayPositionInMillis(positionMillis);
        this.mTaskManager.submit(new ServerSeekTask(this.mExecutionContext, queuePosition, queueItem, positionMillis, isWoodstockMode(), isPodcastMode(), isPlaying, isPlayingRemotely()));
    }

    private boolean canSeekInBufferedAudio(long seekPos) {
        try {
            if (this.mPlayerController.canSeek()) {
                if (this.mPlayerController.getCurrentBufferDurationMillis() > seekPos) {
                    return true;
                }
            }
            return false;
        } catch (PlayerControllerActionNotSupportedException e) {
            PlayContext playContext = this.mPlayerController.getPlayContext();
            if (playContext != null && playContext.getLocalCopyType() != 0) {
                return true;
            }
            if (this.mState.getTrackDownloadProgress() == null) {
                return false;
            }
            double downloadedRatio = this.mState.getTrackDownloadProgress().getDownloadedRatio();
            double duration = this.mState.getQueueItem().getDuration();
            Double.isNaN(duration);
            return this.mPlayerController.canSeek() && ((double) seekPos) < downloadedRatio * duration;
        }
    }

    public void setSystemGaplessEnabled(boolean isSystemGaplessEnabled) {
        mIsGaplessEnabled = isSystemGaplessEnabled;
    }

    private boolean isGaplessEnabled() {
        if (isWoodstockMode() || isPodcastMode() || !this.mPlayerController.canPrepareNext() || !mIsGaplessEnabled) {
            return false;
        }
        return Gservices.getBoolean(this.mExecutionContext.context().getApplicationContext().getContentResolver(), "music_gapless_enabled", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isPlaying() {
        int state = this.mPlayerController.getState();
        if (state != 1) {
            return state == 3 || state == 5 || state == 7;
        }
        return this.mPlayerController.getPlayWhenReady();
    }

    private boolean shouldPlayAudioAd() {
        return this.mFeature.isAudioAdsEnabled(this.mExecutionContext.context()) && this.mAdPlayerController.isPresent() && isWoodstockMode() && !isPlayingRemotely() && this.mExecutionContext.networkPolicyMonitor().isStreamingAvailable();
    }

    public void updateTrackDownloadProgress(TrackDownloadProgress progress) {
        ContentIdentifier contentIdentifier;
        if (this.mState.getQueueItem() == null) {
            contentIdentifier = null;
        } else {
            contentIdentifier = this.mState.getQueueItem().getId();
        }
        if (!progress.getId().equals(contentIdentifier)) {
            return;
        }
        if (progress.getState() == DownloadState.State.FAILED) {
            handleDownloadFailure(progress);
        }
        String valueOf = String.valueOf(progress);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 34);
        sb.append("Updating track download progress: ");
        sb.append(valueOf);
        logi(sb.toString());
        this.mState.setTrackDownloadProgress(progress);
    }

    private void handleDownloadFailure(TrackDownloadProgress progress) {
        this.mPlayerController.handleTrackError(this.mState.getQueueItem(), progress.getError());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void feedQueueIfNeeded(int queueLength, int currentPosition) {
        boolean isInCloudQueueMode = isInCloudQueueMode();
        boolean z = this.mIsEndOfFeed;
        boolean isRadio = isRadio();
        StringBuilder sb = new StringBuilder(111);
        sb.append("attempt feedQueueIfNeeded queueLength=");
        sb.append(queueLength);
        sb.append(" isInCloudQueueMode()=");
        sb.append(isInCloudQueueMode);
        sb.append(" mIsEndOfFeed=");
        sb.append(z);
        sb.append(" isRadio()=");
        sb.append(isRadio);
        logd(sb.toString());
        if (queueLength != 0 && !isInCloudQueueMode() && !this.mIsEndOfFeed && isRadio() && queueLength - currentPosition <= getFeedQueueLimit()) {
            logi("feedQueueIfNeeded - feeding queue");
            this.mTaskManager.submit(new FeedQueueTask(this.mExecutionContext, this.mState.getMixDescriptor(), !isInCloudQueueMode()));
        }
    }

    private int getFeedQueueLimit() {
        return Gservices.getInt(this.mExecutionContext.context().getApplicationContext().getContentResolver(), "music_min_infinite_mix_tail_size", 5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setIsEndOfFeed(boolean isEndOfFeed) {
        this.mIsEndOfFeed = isEndOfFeed;
    }

    private void clearMixDescriptor() {
        logi("clearMixDescriptor");
        this.mState.setMixDescriptor(null);
        this.mIsEndOfFeed = false;
        this.mOpenFailedCounter = 0;
    }

    boolean handlePlaybackError(int playerError) {
        logPlaybackErrorEvent(PlayerConstants.stateToPlayerErrorType(playerError));
        if (playerError == -207 || playerError == -209) {
            return false;
        }
        boolean z = (DownloadErrorConstants.isServerError(PlayerConstants.convertPlayerErrorToDownloadErrorType(playerError)) || isInCloudQueueMode()) ? false : true;
        this.mOpenFailedCounter++;
        if (this.mState.getRepeatMode() == 1) {
            z = false;
        }
        if (!z || this.mOpenFailedCounter >= 10) {
            if (this.mOpenFailedCounter >= 10) {
                logPlaybackErrorEvent(PlayerError.Type.MAX_CONSECUTIVE_FAILURES_REACHED);
            }
            return false;
        }
        nextInternal();
        return true;
    }

    private void logPlaybackErrorEvent(final PlayerError.Type errorCode) {
        long j;
        PlayQueueItem queueItem = this.mState.getQueueItem();
        if (queueItem != null) {
            try {
                j = getCurrentPlayPositionMillis();
            } catch (IllegalStateException e) {
                j = 0;
            }
            this.mEventLogger.logPlaybackErrorAsync(Store.getInstance(this.mExecutionContext.context()), queueItem.getId(), this.mState.isPlayingRemotely(), j, getPlayerType(), errorCode);
            return;
        }
        logi("player error with missing item");
    }

    public void destroy() {
        this.mAudioFocusManager.removeListener(this.mAudioFocusChangeListener);
        this.mVolumeAnimator.removeAllUpdateListeners();
        this.mPlayerController.reset();
        this.mPlayerController.removeListener(this.mPlayerListener);
        this.mListeners.clear();
        this.mState = null;
    }

    private void logi(String msg) {
        Log.i("PlaybackManager", String.format("v2 %s", msg));
    }

    private void logd(String msg) {
        Log.d("PlaybackManager", String.format("v2 %s", msg));
    }

    private void logw(String msg) {
        Log.w("PlaybackManager", String.format("v2 %s", msg));
    }

    public void dump(PrintWriter writer) {
        writer.println("PlaybackManager:");
        String valueOf = String.valueOf(this.mState);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 7);
        sb.append("mState=");
        sb.append(valueOf);
        writer.println(sb.toString());
        this.mPlayerController.dump(writer);
    }
}
