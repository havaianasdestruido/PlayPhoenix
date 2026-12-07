package com.google.android.music.playback2.players;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.content.Context;
import android.net.Uri;
import com.google.android.exoplayer.ExoPlaybackException;
import com.google.android.exoplayer.ExoPlayer;
import com.google.android.exoplayer.MediaCodecAudioTrackRenderer;
import com.google.android.exoplayer.MediaCodecSelector;
import com.google.android.exoplayer.SampleSource;
import com.google.android.exoplayer.drm.DrmSessionManager;
import com.google.android.exoplayer.extractor.Extractor;
import com.google.android.exoplayer.extractor.ExtractorSampleSource;
import com.google.android.exoplayer.upstream.DataSource;
import com.google.android.exoplayer.upstream.DefaultAllocator;
import com.google.android.exoplayer.upstream.DefaultHttpDataSource;
import com.google.android.exoplayer.upstream.DefaultUriDataSource;
import com.google.android.music.Factory;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.log.Log;
import com.google.android.music.playback2.AudioFocusManager;
import com.google.android.music.playback2.PlayQueueItem;
import com.google.android.music.utils.Clock;
import com.google.android.music.utils.DebugUtils;
import com.google.wireless.android.skyjam.proto.log.client.PlayerError;
import java.io.PrintWriter;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes2.dex */
public class ExoPlayerController implements PlayerController {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.PLAYBACK_SERVICE);
    private AudioFocusManager mAudioFocusManager;
    private final Context mContext;
    private final MusicEventLogger mEventLogger;
    private PlayContext mPlayContext;
    private ExoPlayer mPlayer;
    private MediaCodecAudioTrackRenderer mRenderer;
    private int mState = 0;
    private boolean mFirstPrepare = false;
    private long mStreamOffsetInMillis = 0;
    private final Clock mClock = Factory.getClock();
    private boolean mShouldLogPlayStartLatency = false;
    private final ExoPlayer.Listener mListener = new ExoPlayer.Listener() { // from class: com.google.android.music.playback2.players.ExoPlayerController.1
        @Override // com.google.android.exoplayer.ExoPlayer.Listener
        public void onPlayerStateChanged(boolean playWhenReady, int playbackState) {
            if (ExoPlayerController.LOGV) {
                StringBuilder sb = new StringBuilder(52);
                sb.append("onPlayerStateChanged ");
                sb.append(playbackState);
                sb.append(" playWhenReady ");
                sb.append(playWhenReady);
                Log.d("ExoPlayerController", sb.toString());
            }
            if (playbackState == 2) {
                ExoPlayerController.this.setStateAndNotify(1);
            } else if (playbackState == 3) {
                ExoPlayerController.this.setStateAndNotify(5);
                if (!ExoPlayerController.this.mFirstPrepare) {
                    ExoPlayerController.this.mEventLogger.logPlaybackError(ExoPlayerController.this.mPlayContext.getPlayQueueItem(), false, ExoPlayerController.this.getCurrentPlayPositionMillis(), PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer.ANDROID_EXO_PLAYER, PlayerError.Type.BUFFERING);
                }
            } else if (playbackState != 4) {
                if (playbackState == 5) {
                    ExoPlayerController.this.setStateAndNotify(6);
                    if (ExoPlayerController.this.mPlayContext != null) {
                        ExoPlayerController.this.notifyPlayCompleted(1);
                    }
                }
            } else {
                if (playWhenReady) {
                    if (ExoPlayerController.this.mAudioFocusManager.requestAudioFocus()) {
                        if (ExoPlayerController.this.mPlayContext != null && ExoPlayerController.this.mShouldLogPlayStartLatency) {
                            ExoPlayerController.this.mEventLogger.logPlaybackLatencyEvent(PlayMusicLogClient.PlaylogMusicClientExtension.PlaybackLatencyEventInfo.PlaybackLatencyEventType.ANDROID_EXO_PLAYER_CONTROLLER_SET_DATA_SOURCE_TO_START, (int) (ExoPlayerController.this.mClock.elapsedRealtimeInMilliseconds() - ExoPlayerController.this.mPlayContext.getSetDataSourceStartTime()), ExoPlayerController.this.mPlayContext.getLocalCopyType(), ExoPlayerController.this.mPlayContext.isContentProtected());
                        }
                        ExoPlayerController.this.setStateAndNotify(3);
                    } else {
                        ExoPlayerController.this.mPlayer.setPlayWhenReady(false);
                        ExoPlayerController.this.setStateAndNotify(2);
                    }
                } else if (ExoPlayerController.this.mFirstPrepare) {
                    ExoPlayerController.this.setStateAndNotify(2);
                } else {
                    ExoPlayerController.this.setStateAndNotify(4);
                }
                if (ExoPlayerController.this.mFirstPrepare) {
                    ExoPlayerController.this.mFirstPrepare = false;
                }
                ExoPlayerController.this.mShouldLogPlayStartLatency = false;
            }
        }

        @Override // com.google.android.exoplayer.ExoPlayer.Listener
        public void onPlayWhenReadyCommitted() {
        }

        @Override // com.google.android.exoplayer.ExoPlayer.Listener
        public void onPlayerError(ExoPlaybackException e) {
            ExoPlayerController.this.mShouldLogPlayStartLatency = false;
        }
    };
    private final HashSet<PlayerListener> mListeners = new HashSet<>();

    public ExoPlayerController(Context context, AudioFocusManager audioFocusManager) {
        this.mContext = context;
        this.mAudioFocusManager = audioFocusManager;
        this.mEventLogger = Factory.getMusicEventLogger(context);
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public void open(PlayContext playContext, boolean playWhenReady) {
        if (this.mPlayContext != null && getState() != 6) {
            if (!(playContext.getPlayQueueItem().getId().getId() == this.mPlayContext.getPlayQueueItem().getId().getId() && playContext.isSeek())) {
                notifyPlayCompleted(3);
            }
        }
        this.mPlayContext = playContext;
        if (playContext instanceof StreamingContentPlayContext) {
            this.mRenderer = getRendererForStreamingContent((StreamingContentPlayContext) playContext);
            if (playContext.getLocalCopyType() == 0) {
                this.mStreamOffsetInMillis = playContext.getPlayPositionMillis();
            }
        } else if (playContext instanceof UrlPlayContext) {
            this.mRenderer = getRendererForUrl((UrlPlayContext) playContext);
        } else {
            String valueOf = String.valueOf(playContext);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 71);
            sb.append("The provided PlayContext is not supported via the ExoPlayerController: ");
            sb.append(valueOf);
            throw new UnsupportedOperationException(sb.toString());
        }
        if (this.mPlayer == null) {
            this.mPlayer = ExoPlayer.Factory.newInstance(1);
        }
        if (playWhenReady) {
            this.mShouldLogPlayStartLatency = true;
        }
        this.mPlayer.setPlayWhenReady(playWhenReady);
        this.mPlayer.prepare(this.mRenderer);
        this.mPlayer.addListener(this.mListener);
        this.mPlayer.seekTo(playContext.getPlayPositionMillis() - this.mStreamOffsetInMillis);
        this.mFirstPrepare = true;
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public void handleTrackError(PlayQueueItem item, int errorCode) {
        String valueOf = String.valueOf(item);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 56);
        sb.append("handle track error for item ");
        sb.append(valueOf);
        sb.append(" with error code ");
        sb.append(errorCode);
        Log.d("ExoPlayerController", sb.toString());
        PlayContext playContext = this.mPlayContext;
        if (playContext != null && item.equals(playContext.getPlayQueueItem())) {
            clearState();
            setStateAndNotify(PlayerConstants.convertToPlayerError(errorCode));
        }
    }

    private MediaCodecAudioTrackRenderer getRendererForUrl(UrlPlayContext playContext) {
        DataSource defaultUriDataSource;
        if (playContext.getUrl().startsWith("https")) {
            defaultUriDataSource = new DefaultHttpDataSource("userAgent", null);
        } else {
            defaultUriDataSource = new DefaultUriDataSource(this.mContext, "userAgent");
        }
        return new SessionIdPropagatingMediaCodecAudioTrackRenderer(new ExtractorSampleSource(Uri.parse(playContext.getUrl()), defaultUriDataSource, new DefaultAllocator(65536), 262144, new Extractor[0]), null, true);
    }

    private MediaCodecAudioTrackRenderer getRendererForStreamingContent(StreamingContentPlayContext playContext) {
        return new SessionIdPropagatingMediaCodecAudioTrackRenderer(new ExtractorSampleSource(Uri.parse("DefaultUri"), new ExoPlayerDataSource(playContext.getStreamingContent()), new DefaultAllocator(65536), 262144, new Extractor[0]), null, true);
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public void reset() {
        if (this.mPlayContext != null) {
            notifyPlayCompleted(3);
        }
        clearState();
        setStateAndNotify(0);
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public void destroy() {
        clearState();
        setStateAndNotify(0);
        this.mAudioFocusManager = null;
        this.mListeners.clear();
    }

    private void clearState() {
        ExoPlayer exoPlayer = this.mPlayer;
        if (exoPlayer != null) {
            exoPlayer.release();
            this.mPlayer = null;
        }
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public void play() {
        ExoPlayer exoPlayer = this.mPlayer;
        if (exoPlayer != null) {
            exoPlayer.setPlayWhenReady(true);
        } else {
            Log.w("ExoPlayerController", "Start called with null player");
        }
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public void pause() {
        ExoPlayer exoPlayer = this.mPlayer;
        if (exoPlayer != null) {
            exoPlayer.setPlayWhenReady(false);
        } else {
            Log.w("ExoPlayerController", "Pause called with null player");
        }
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public boolean canSeek() {
        return this.mStreamOffsetInMillis == 0;
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public void seek(long positionInMillis) {
        if (!canSeek()) {
            throw new UnsupportedOperationException("Cannot seek within a server-side seek'd file");
        }
        ExoPlayer exoPlayer = this.mPlayer;
        if (exoPlayer != null) {
            exoPlayer.seekTo(positionInMillis);
        }
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public boolean canHandleNext() {
        return false;
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public void next() {
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public boolean canPrepareNext() {
        return false;
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public void prepareNext(PlayContext playContext, boolean playWhenReady) {
        throw new UnsupportedOperationException("Playback via ExoPlayerController does not support prepareNext.");
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public void registerListener(PlayerListener listener) {
        this.mListeners.add(listener);
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public void removeListener(PlayerListener listener) {
        this.mListeners.remove(listener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStateAndNotify(int state) {
        this.mState = state;
        notifyListeners();
    }

    private void notifyListeners() {
        Iterator<PlayerListener> it = this.mListeners.iterator();
        while (it.hasNext()) {
            it.next().onPlayerStateChanged(this.mState, this.mPlayContext);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyPlayCompleted(int reason) {
        long j;
        PlayContext playContext = this.mPlayContext;
        long currentPlayPositionMillis = getCurrentPlayPositionMillis();
        if (reason != 1) {
            j = currentPlayPositionMillis;
        } else {
            j = playContext.getPlayQueueItem().getDuration();
        }
        Iterator<PlayerListener> it = this.mListeners.iterator();
        while (it.hasNext()) {
            it.next().onPlayCompleted(playContext, j, reason, PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer.ANDROID_EXO_PLAYER);
        }
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public PlayContext getPlayContext() {
        return this.mPlayContext;
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public int getState() {
        return this.mState;
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public boolean getPlayWhenReady() {
        return this.mPlayer.getPlayWhenReady();
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public long getCurrentPlayPositionMillis() {
        ExoPlayer exoPlayer = this.mPlayer;
        if (exoPlayer != null) {
            return this.mStreamOffsetInMillis + exoPlayer.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public long getCurrentBufferDurationMillis() throws PlayerControllerActionNotSupportedException {
        throw new PlayerControllerActionNotSupportedException("not implemented");
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public void setVolume(float volume) {
        ExoPlayer exoPlayer = this.mPlayer;
        if (exoPlayer != null) {
            exoPlayer.sendMessage(this.mRenderer, 1, Float.valueOf(volume));
        }
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public void dump(PrintWriter writer) {
        writer.print("ExoPlayerController:");
        int i = this.mState;
        StringBuilder sb = new StringBuilder(18);
        sb.append("mState=");
        sb.append(i);
        writer.println(sb.toString());
        String valueOf = String.valueOf(this.mPlayer);
        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 8);
        sb2.append("mPlayer=");
        sb2.append(valueOf);
        writer.println(sb2.toString());
        boolean z = this.mFirstPrepare;
        StringBuilder sb3 = new StringBuilder(19);
        sb3.append("mFirstPrepare=");
        sb3.append(z);
        writer.println(sb3.toString());
        long j = this.mStreamOffsetInMillis;
        StringBuilder sb4 = new StringBuilder(42);
        sb4.append("mStreamOffsetInMillis=");
        sb4.append(j);
        writer.println(sb4.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class SessionIdPropagatingMediaCodecAudioTrackRenderer extends MediaCodecAudioTrackRenderer {
        public SessionIdPropagatingMediaCodecAudioTrackRenderer(SampleSource source, DrmSessionManager drmSessionManager, boolean playClearSamplesWithoutKeys) {
            super(source, MediaCodecSelector.DEFAULT, drmSessionManager, playClearSamplesWithoutKeys);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.exoplayer.MediaCodecAudioTrackRenderer
        public void onAudioSessionId(int audioSessionId) {
            super.onAudioSessionId(audioSessionId);
            Iterator it = ExoPlayerController.this.mListeners.iterator();
            while (it.hasNext()) {
                ((PlayerListener) it.next()).onAudioSessionIdChanged(audioSessionId);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.exoplayer.MediaCodecAudioTrackRenderer, com.google.android.exoplayer.MediaCodecTrackRenderer, com.google.android.exoplayer.SampleSourceTrackRenderer, com.google.android.exoplayer.TrackRenderer
        public void onDisabled() throws ExoPlaybackException {
            super.onDisabled();
            Iterator it = ExoPlayerController.this.mListeners.iterator();
            while (it.hasNext()) {
                ((PlayerListener) it.next()).onAudioSessionIdChanged(-1);
            }
        }
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer getPlayerType() {
        return PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer.ANDROID_EXO_PLAYER;
    }
}
