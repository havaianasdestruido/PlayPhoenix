package com.google.android.music.playback2.players;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import com.google.android.music.Factory;
import com.google.android.music.Feature;
import com.google.android.music.download.TrackDownloadProgress;
import com.google.android.music.download.stream2.StreamingContent;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.log.Log;
import com.google.android.music.playback.PlaybackJustification;
import com.google.android.music.playback2.AudioFocusManager;
import com.google.android.music.playback2.PlayQueueItem;
import com.google.android.music.store.MediaStoreImportHelper;
import com.google.android.music.utils.Clock;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.FeedbackBucketType;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.PermissionUtils;
import com.google.android.music.utils.SilentFeedbackHandler;
import com.google.android.music.utils.SilentFeedbackType;
import com.google.wireless.android.skyjam.proto.log.client.PlayMusicLogClient;
import com.google.wireless.android.skyjam.proto.log.client.PlayerError;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class MediaPlayerController implements PlayerController {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.PLAYBACK_SERVICE);
    private AudioFocusManager mAudioFocusManager;
    private Context mContext;
    private final MusicEventLogger mEventLogger;
    private boolean mIsNextContentDownloaded;
    private boolean mIsNextPlayerPrepared;
    private boolean mIsNextPlayerReady;
    private boolean mIsNextStreaming;
    private boolean mIsStreaming;
    private final MediaStoreImportHelper mMediaStoreImportHelper;
    private PlayContext mNextPlayContext;
    private MediaPlayerWrapper mNextPlayer;
    private int mNextPlayerBufferPercentage;
    private PlayContext mPlayContext;
    private MediaPlayerWrapper mPlayer;
    private final SilentFeedbackHandler mSilentFeedbackHandler;
    private int mState = 0;
    private float mPlayerVolume = 1.0f;
    private boolean mPlayWhenReady = false;
    private long mStreamOffsetInMillis = 0;
    private final Clock mClock = Factory.getClock();
    private boolean mShouldLogPlayStartLatency = false;
    private List<PlayerListener> mListeners = new ArrayList();
    private MediaPlayer.OnPreparedListener mPreparedListener = new MediaPlayer.OnPreparedListener() { // from class: com.google.android.music.playback2.players.MediaPlayerController.1
        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mp) {
            if (MediaPlayerController.LOGV) {
                boolean z = MediaPlayerController.this.mPlayWhenReady;
                StringBuilder sb = new StringBuilder(31);
                sb.append("onPrepared: playWhenReady=");
                sb.append(z);
                Log.v("MediaPlayerController", sb.toString());
            }
            if (mp != MediaPlayerController.this.mPlayer) {
                MediaPlayerController.this.mSilentFeedbackHandler.reportError(SilentFeedbackType.PLAYBACK_UNEXPECTED_PLAYER_PREPARED, FeedbackBucketType.PLAYBACK);
                String valueOf = String.valueOf(mp);
                String valueOf2 = String.valueOf(MediaPlayerController.this.mPlayer);
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 25 + String.valueOf(valueOf2).length());
                sb2.append("Unexpected mp=");
                sb2.append(valueOf);
                sb2.append(", expected=");
                sb2.append(valueOf2);
                Log.wtf("MediaPlayerController", sb2.toString());
            }
            if (MediaPlayerController.this.mPlayWhenReady) {
                if (MediaPlayerController.this.mAudioFocusManager.requestAudioFocus()) {
                    MediaPlayerController.this.setStateAndNotify(3);
                    if (!MediaPlayerController.this.mIsStreaming) {
                        MediaPlayerController.this.mPlayer.seekTo((int) MediaPlayerController.this.mStreamOffsetInMillis);
                        MediaPlayerController.this.mStreamOffsetInMillis = 0L;
                    }
                    MediaPlayerController.this.mPlayer.start();
                    MediaPlayerController.this.mPlayWhenReady = false;
                    if (MediaPlayerController.this.mPlayContext != null && MediaPlayerController.this.mShouldLogPlayStartLatency) {
                        MediaPlayerController.this.mEventLogger.logPlaybackLatencyEvent(PlayMusicLogClient.PlaylogMusicClientExtension.PlaybackLatencyEventInfo.PlaybackLatencyEventType.ANDROID_MEDIA_PLAYER_CONTROLLER_SET_DATA_SOURCE_TO_START, (int) (MediaPlayerController.this.mClock.elapsedRealtimeInMilliseconds() - MediaPlayerController.this.mPlayContext.getSetDataSourceStartTime()), MediaPlayerController.this.mPlayContext.getLocalCopyType(), MediaPlayerController.this.mPlayContext.isContentProtected());
                    }
                } else {
                    MediaPlayerController.this.setStateAndNotify(2);
                }
            } else {
                MediaPlayerController.this.setStateAndNotify(2);
            }
            MediaPlayerController.this.mShouldLogPlayStartLatency = false;
        }
    };
    private MediaPlayer.OnInfoListener mInfoListener = new MediaPlayer.OnInfoListener() { // from class: com.google.android.music.playback2.players.MediaPlayerController.2
        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int what, int extra) {
            if (what != 701) {
                if (what != 702) {
                    return false;
                }
                if (MediaPlayerController.this.getState() == 5) {
                    if (MediaPlayerController.LOGV) {
                        Log.v("MediaPlayerController", "buffering ended while buffering");
                    }
                    MediaPlayerController.this.setStateAndNotify(3);
                } else {
                    int state = MediaPlayerController.this.getState();
                    StringBuilder sb = new StringBuilder(86);
                    sb.append("Received buffering end event when not in buffering state. Current state is ");
                    sb.append(state);
                    Log.w("MediaPlayerController", sb.toString());
                }
                return true;
            }
            if (MediaPlayerController.LOGV) {
                int state2 = MediaPlayerController.this.getState();
                StringBuilder sb2 = new StringBuilder(39);
                sb2.append("buffering start - state was ");
                sb2.append(state2);
                Log.v("MediaPlayerController", sb2.toString());
            }
            if (MediaPlayerController.this.getState() == 3) {
                MediaPlayerController.this.setStateAndNotify(5);
                if (MediaPlayerController.this.mPlayContext != null) {
                    MediaPlayerController.this.mEventLogger.logPlaybackError(MediaPlayerController.this.mPlayContext.getPlayQueueItem(), false, MediaPlayerController.this.getCurrentPlayPositionMillis(), PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer.ANDROID_MEDIA_PLAYER, PlayerError.Type.BUFFERING);
                }
                return true;
            }
            int state3 = MediaPlayerController.this.getState();
            StringBuilder sb3 = new StringBuilder(80);
            sb3.append("Received buffering start while player was not playing. Current state ");
            sb3.append(state3);
            Log.w("MediaPlayerController", sb3.toString());
            return false;
        }
    };
    private MediaPlayer.OnCompletionListener mOnCompletionListener = new MediaPlayer.OnCompletionListener() { // from class: com.google.android.music.playback2.players.MediaPlayerController.3
        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            if (MediaPlayerController.LOGV) {
                int i = MediaPlayerController.this.mState;
                int currentPosition = MediaPlayerController.this.mPlayer.getCurrentPosition();
                StringBuilder sb = new StringBuilder(60);
                sb.append("onCompletion ");
                sb.append(i);
                sb.append(" current player position ");
                sb.append(currentPosition);
                Log.v("MediaPlayerController", sb.toString());
            }
            if (!PlayerConstants.isError(MediaPlayerController.this.mState)) {
                if (MediaPlayerController.this.mPlayContext != null) {
                    MediaPlayerController.this.notifyPlayCompleted(1);
                }
                if (!MediaPlayerController.this.mIsNextPlayerReady || MediaPlayerController.this.mNextPlayContext == null) {
                    MediaPlayerController.this.setStateAndNotify(6);
                } else {
                    MediaPlayerController.this.switchToNextPlayer();
                }
            }
        }
    };
    private MediaPlayer.OnErrorListener mOnErrorListener = new MediaPlayer.OnErrorListener() { // from class: com.google.android.music.playback2.players.MediaPlayerController.4
        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int what, int extra) {
            SilentFeedbackType silentFeedbackType;
            StringBuilder sb = new StringBuilder(43);
            sb.append("MediaPlayer onError ");
            sb.append(what);
            sb.append(" ");
            sb.append(extra);
            Log.w("MediaPlayerController", sb.toString());
            if (!PlayerConstants.isError(MediaPlayerController.this.mState)) {
                int i = -1;
                if (MediaPlayerController.this.mPlayContext != null) {
                    int statusCode = MediaPlayerController.this.mPlayContext.getStatusCode();
                    if (what == 100) {
                        i = MediaPlayerController.this.mState == 3 ? -208 : -209;
                    } else if (statusCode != -1) {
                        i = PlayerConstants.convertToPlayerError(statusCode);
                    } else if (extra == -1010) {
                        i = -205;
                    } else if (extra == -1007) {
                        i = -204;
                    } else if (extra == -1004) {
                        i = -203;
                    } else if (extra == -110) {
                        i = -206;
                    } else if (extra == 1) {
                        i = -207;
                    }
                }
                MediaPlayerController.this.setStateAndNotify(i);
                SilentFeedbackHandler silentFeedbackHandler = MediaPlayerController.this.mSilentFeedbackHandler;
                if (what == 100) {
                    silentFeedbackType = SilentFeedbackType.PLAYBACK_ERROR_SERVER_DIED;
                } else {
                    silentFeedbackType = SilentFeedbackType.PLAYBACK_ERROR;
                }
                silentFeedbackHandler.reportError(silentFeedbackType, FeedbackBucketType.PLAYBACK);
            }
            MediaPlayerController.this.mShouldLogPlayStartLatency = false;
            return false;
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public interface OnDataSourceError {
        void onError(Exception e);
    }

    public MediaPlayerController(Context context, AudioFocusManager audioFocusManager, SilentFeedbackHandler silentFeedbackHandler) {
        this.mContext = context;
        this.mAudioFocusManager = audioFocusManager;
        this.mEventLogger = Factory.getMusicEventLogger(context);
        this.mMediaStoreImportHelper = Factory.getMediaStoreImportHelper(context);
        this.mSilentFeedbackHandler = silentFeedbackHandler;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.music.playback2.players.PlayerController
    public void open(PlayContext playContext, boolean playWhenReady) {
        String url;
        if (this.mPlayContext != null && getState() != 6) {
            if (!(playContext.getPlayQueueItem().getId().getId() == this.mPlayContext.getPlayQueueItem().getId().getId() && playContext.isSeek())) {
                notifyPlayCompleted(3);
            }
        }
        String valueOf = String.valueOf(playContext);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 18);
        sb.append("open with context ");
        sb.append(valueOf);
        Log.d("MediaPlayerController", sb.toString());
        if (playContext instanceof StreamingContentPlayContext) {
            url = ((StreamingContentPlayContext) playContext).getStreamingContent().getUrl();
            this.mIsStreaming = playContext.getLocalCopyType() == 0;
        } else if (!(playContext instanceof UrlPlayContext)) {
            String valueOf2 = String.valueOf(playContext);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 73);
            sb2.append("The provided PlayContext is not supported via the MediaPlayerController: ");
            sb2.append(valueOf2);
            throw new UnsupportedOperationException(sb2.toString());
        } else {
            url = ((UrlPlayContext) playContext).getUrl();
            this.mIsStreaming = false;
        }
        MediaPlayerWrapper mediaPlayerWrapper = this.mPlayer;
        java.io.Closeable mediaPlayerDataSource = null;
        if (mediaPlayerWrapper == null) {
            this.mPlayer = new MediaPlayerWrapper();
            if (Build.VERSION.SDK_INT >= 26) {
                setMediaPlayerAudioAttribute(this.mPlayer, playContext.getPlayQueueItem());
            } else {
                this.mPlayer.setAudioStreamType(3);
            }
        } else {
            try {
                mediaPlayerWrapper.setNextMediaPlayer(null);
            } catch (Exception e) {
                String valueOf3 = String.valueOf(e);
                StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf3).length() + 10);
                sb3.append("Exception ");
                sb3.append(valueOf3);
                Log.e("MediaPlayerController", sb3.toString());
            }
            this.mPlayer.reset();
            clearNextPlayer();
        }
        this.mPlayer.setOnPreparedListener(this.mPreparedListener);
        this.mPlayer.setOnInfoListener(this.mInfoListener);
        this.mPlayer.setOnCompletionListener(this.mOnCompletionListener);
        this.mPlayer.setOnErrorListener(this.mOnErrorListener);
        this.mPlayWhenReady = playWhenReady;
        this.mStreamOffsetInMillis = playContext.getPlayPositionMillis();
        this.mPlayContext = playContext;
        this.mShouldLogPlayStartLatency = true;
        if (url.startsWith("http")) {
            try {
                mediaPlayerDataSource = setDataSource(this.mPlayer, (StreamingContentPlayContext) playContext);
            } catch (IOException e2) {
                String valueOf4 = String.valueOf(e2);
                StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf4).length() + 12);
                sb4.append("IOException ");
                sb4.append(valueOf4);
                Log.w("MediaPlayerController", sb4.toString());
                handleException(e2);
                return;
            } catch (IllegalArgumentException e3) {
                String valueOf5 = String.valueOf(e3);
                StringBuilder sb5 = new StringBuilder(String.valueOf(valueOf5).length() + 25);
                sb5.append("IllegalArgumentException ");
                sb5.append(valueOf5);
                Log.w("MediaPlayerController", sb5.toString());
                handleException(e3);
                return;
            } catch (IllegalStateException e4) {
                String valueOf6 = String.valueOf(e4);
                StringBuilder sb6 = new StringBuilder(String.valueOf(valueOf6).length() + 22);
                sb6.append("IllegalStateException ");
                sb6.append(valueOf6);
                Log.w("MediaPlayerController", sb6.toString());
                handleException(e4);
                return;
            }
        } else if (url.startsWith("content://")) {
            try {
                this.mPlayer.setDataSource(this.mContext, Uri.parse(url));
            } catch (IOException e5) {
                String valueOf7 = String.valueOf(e5);
                StringBuilder sb7 = new StringBuilder(String.valueOf(valueOf7).length() + 12);
                sb7.append("IOException ");
                sb7.append(valueOf7);
                Log.w("MediaPlayerController", sb7.toString());
                if (!isPlayingSideloadedFile()) {
                    setStateAndNotify(-1);
                } else if (PermissionUtils.checkReadStoragePermission(this.mContext)) {
                    triggerMediaStoreImport();
                    setStateAndNotify(-1);
                } else {
                    if (LOGV) {
                        Log.v("MediaPlayerController", "Trying to play sideloaded without storage permissions, show error message");
                    }
                    Factory.getMusicEventLogger(this.mContext).logAndroidDebugEvent(PlayMusicLogClient.PlaylogMusicClientExtension.AndroidDebugEventInfo.AndroidDebugEventType.STORAGE_PERMISSIONS_PLAYBACK_ERROR);
                    setStateAndNotify(-100);
                }
                this.mSilentFeedbackHandler.reportError(SilentFeedbackType.PLAYBACK_ERROR, e5, FeedbackBucketType.PLAYBACK);
                return;
            } catch (IllegalArgumentException e6) {
                String valueOf8 = String.valueOf(e6);
                StringBuilder sb8 = new StringBuilder(String.valueOf(valueOf8).length() + 25);
                sb8.append("IllegalArgumentException ");
                sb8.append(valueOf8);
                Log.w("MediaPlayerController", sb8.toString());
                handleException(e6);
                return;
            } catch (IllegalStateException e7) {
                String valueOf9 = String.valueOf(e7);
                StringBuilder sb9 = new StringBuilder(String.valueOf(valueOf9).length() + 22);
                sb9.append("IllegalStateException ");
                sb9.append(valueOf9);
                Log.w("MediaPlayerController", sb9.toString());
                handleException(e7);
                return;
            } catch (NullPointerException e8) {
                String valueOf10 = String.valueOf(e8);
                StringBuilder sb10 = new StringBuilder(String.valueOf(valueOf10).length() + 21);
                sb10.append("NullPointerException ");
                sb10.append(valueOf10);
                Log.w("MediaPlayerController", sb10.toString());
                handleException(e8);
                return;
            }
        } else {
            try {
                try {
                    FileInputStream fileInputStream = new FileInputStream(url);
                    try {
                        this.mPlayer.setDataSource(fileInputStream.getFD());
                        IOUtils.safeClose(fileInputStream);
                    } catch (IOException e9) {
                        mediaPlayerDataSource = fileInputStream;
                        String valueOf11 = String.valueOf(e9);
                        StringBuilder sb11 = new StringBuilder(String.valueOf(valueOf11).length() + 12);
                        sb11.append("IOException ");
                        sb11.append(valueOf11);
                        Log.w("MediaPlayerController", sb11.toString());
                        if (isPlayingSideloadedFile()) {
                            triggerMediaStoreImport();
                        }
                        handleException(e9);
                        IOUtils.safeClose(mediaPlayerDataSource);
                        return;
                    } catch (IllegalArgumentException e10) {
                        mediaPlayerDataSource = fileInputStream;
                        String valueOf12 = String.valueOf(e10);
                        StringBuilder sb12 = new StringBuilder(String.valueOf(valueOf12).length() + 25);
                        sb12.append("IllegalArgumentException ");
                        sb12.append(valueOf12);
                        Log.w("MediaPlayerController", sb12.toString());
                        handleException(e10);
                        IOUtils.safeClose(mediaPlayerDataSource);
                        return;
                    } catch (IllegalStateException e11) {
                        mediaPlayerDataSource = fileInputStream;
                        String valueOf13 = String.valueOf(e11);
                        StringBuilder sb13 = new StringBuilder(String.valueOf(valueOf13).length() + 22);
                        sb13.append("IllegalStateException ");
                        sb13.append(valueOf13);
                        Log.w("MediaPlayerController", sb13.toString());
                        handleException(e11);
                        IOUtils.safeClose(mediaPlayerDataSource);
                        return;
                    } catch (Throwable th) {
                        th = th;
                        mediaPlayerDataSource = fileInputStream;
                        IOUtils.safeClose(mediaPlayerDataSource);
                        throw th;
                    }
                } catch (IOException e12) {
                    /* JADX unused: e = e12; */
                } catch (IllegalArgumentException e13) {
                    /* JADX unused: e = e13; */
                } catch (IllegalStateException e14) {
                    /* JADX unused: e = e14; */
                }
            } catch (Throwable th2) {
                /* JADX unused: th = th2; */
            }
        }
        if (LOGV) {
            Log.v("MediaPlayerController", "starting prepare");
        }
        setStateAndNotify(1);
        notifyAudioSessionChange(this.mPlayer.getAudioSessionId());
        if (mediaPlayerDataSource != null) {
            try {
                if (Build.VERSION.SDK_INT >= 23) {
                    ((MediaPlayerDataSource) mediaPlayerDataSource).prepareAsync(this.mPlayer, new OnDataSourceError() { // from class: com.google.android.music.playback2.players.MediaPlayerController.5
                        @Override // com.google.android.music.playback2.players.MediaPlayerController.OnDataSourceError
                        public void onError(Exception e15) {
                            MediaPlayerController.this.handleException(e15);
                        }
                    });
                    return;
                }
            } catch (Exception e15) {
                String valueOf14 = String.valueOf(e15);
                StringBuilder sb14 = new StringBuilder(String.valueOf(valueOf14).length() + 30);
                sb14.append("prepare failed with exception ");
                sb14.append(valueOf14);
                Log.e("MediaPlayerController", sb14.toString());
                handleException(e15);
                return;
            }
        }
        this.mPlayer.prepareAsync();
    }

    private MediaPlayerDataSource setDataSource(MediaPlayer player, StreamingContentPlayContext playContext) throws IOException {
        if (Build.VERSION.SDK_INT >= 23 && ConfigUtils.isMediaDataSourceEnabled()) {
            MediaPlayerDataSource mediaPlayerDataSource = new MediaPlayerDataSource(this.mContext, playContext.getStreamingContent());
            player.setDataSource(mediaPlayerDataSource);
            return mediaPlayerDataSource;
        }
        player.setDataSource(playContext.getStreamingContent().getUrl());
        return null;
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public void handleTrackError(PlayQueueItem item, int errorCode) {
        String valueOf = String.valueOf(item);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 56);
        sb.append("handle track error for item ");
        sb.append(valueOf);
        sb.append(" with error code ");
        sb.append(errorCode);
        Log.d("MediaPlayerController", sb.toString());
        PlayContext playContext = this.mPlayContext;
        if (playContext != null && item.equals(playContext.getPlayQueueItem())) {
            clearState();
            int convertToPlayerError = PlayerConstants.convertToPlayerError(errorCode);
            setStateAndNotify(convertToPlayerError);
            if (convertToPlayerError == -1) {
                this.mSilentFeedbackHandler.reportError(SilentFeedbackType.PLAYBACK_ERROR, FeedbackBucketType.PLAYBACK);
            }
        }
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
        this.mListeners.clear();
    }

    private void clearNextPlayer() {
        MediaPlayerWrapper mediaPlayerWrapper = this.mNextPlayer;
        if (mediaPlayerWrapper != null) {
            mediaPlayerWrapper.release();
            this.mNextPlayer.setOnPreparedListener(null);
            this.mNextPlayer.setOnBufferingUpdateListener(null);
            this.mNextPlayer = null;
        }
        this.mNextPlayContext = null;
        this.mIsNextPlayerPrepared = false;
        this.mIsNextPlayerReady = false;
        this.mNextPlayerBufferPercentage = 0;
        this.mIsNextContentDownloaded = false;
        this.mIsNextStreaming = false;
    }

    private void clearState() {
        MediaPlayerWrapper mediaPlayerWrapper = this.mPlayer;
        if (mediaPlayerWrapper != null) {
            if (mediaPlayerWrapper.isPlaying()) {
                this.mPlayer.pause();
            }
            notifyAudioSessionChange(0);
            try {
                this.mPlayer.setNextMediaPlayer(null);
            } catch (Exception e) {
                String valueOf = String.valueOf(e);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 10);
                sb.append("Exception ");
                sb.append(valueOf);
                Log.e("MediaPlayerController", sb.toString());
            }
            this.mPlayer.setOnCompletionListener(null);
            this.mPlayer.setOnPreparedListener(null);
            this.mPlayer.setOnInfoListener(null);
            this.mPlayer.setOnErrorListener(null);
            this.mPlayer.release();
            this.mPlayer = null;
        }
        clearNextPlayer();
        this.mPlayContext = null;
        this.mIsStreaming = false;
        this.mPlayWhenReady = false;
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public void play() {
        if (this.mPlayer != null) {
            int i = this.mState;
            if (i != 1) {
                if (i == 2 || i == 4) {
                    setStateAndNotify(3);
                    this.mPlayer.start();
                    this.mPlayWhenReady = false;
                    return;
                } else if (i != 5) {
                    StringBuilder sb = new StringBuilder(45);
                    sb.append("play called in an unhandled state ");
                    sb.append(i);
                    Log.w("MediaPlayerController", sb.toString());
                    return;
                }
            }
            this.mPlayWhenReady = true;
        }
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public void pause() {
        if (this.mPlayer != null) {
            if (LOGV) {
                String valueOf = String.valueOf(PlayerConstants.stateToString(this.mState));
                Log.d("MediaPlayerController", valueOf.length() != 0 ? "pause in state ".concat(valueOf) : new String("pause in state "));
            }
            int i = this.mState;
            if (i == 1) {
                this.mPlayWhenReady = false;
            } else if (i == 3 || i == 4 || i == 5 || i == 6 || i == 7) {
                this.mPlayer.pause();
                if (this.mState != 4) {
                    setStateAndNotify(4);
                }
            } else {
                StringBuilder sb = new StringBuilder(46);
                sb.append("pause called in an unhandled state ");
                sb.append(i);
                Log.w("MediaPlayerController", sb.toString());
            }
        }
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public boolean canHandleNext() {
        return this.mIsNextPlayerReady;
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public void next() {
        PlayContext playContext;
        if (this.mIsNextPlayerReady && (playContext = this.mNextPlayContext) != null) {
            if (LOGV) {
                String valueOf = String.valueOf(playContext);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 5);
                sb.append("next ");
                sb.append(valueOf);
                Log.d("MediaPlayerController", sb.toString());
            }
            if (this.mPlayContext != null) {
                notifyPlayCompleted(2);
            }
            PlayContext playContext2 = this.mNextPlayContext;
            if (playContext2 != null) {
                playContext2.setJustification(PlaybackJustification.userNext());
            }
            switchToNextPlayer();
            if (this.mAudioFocusManager.requestAudioFocus()) {
                this.mPlayer.start();
                return;
            } else {
                setStateAndNotify(2);
                return;
            }
        }
        Log.w("MediaPlayerController", "next player isn't ready");
        setStateAndNotify(-1);
        this.mSilentFeedbackHandler.reportError(SilentFeedbackType.NEXT_PLAYER_NOT_READY, FeedbackBucketType.PLAYBACK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void switchToNextPlayer() {
        PlayContext playContext;
        if (this.mIsNextPlayerReady && (playContext = this.mNextPlayContext) != null) {
            if (LOGV) {
                String valueOf = String.valueOf(playContext);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 49);
                sb.append("setting mPlayer to nextPlayer and playContext to ");
                sb.append(valueOf);
                Log.d("MediaPlayerController", sb.toString());
            }
            this.mPlayContext = this.mNextPlayContext;
            setStateAndNotify(7);
            this.mState = 3;
            MediaPlayerWrapper mediaPlayerWrapper = this.mPlayer;
            if (mediaPlayerWrapper != null) {
                mediaPlayerWrapper.pause();
                this.mPlayer.release();
            }
            MediaPlayerWrapper mediaPlayerWrapper2 = this.mNextPlayer;
            this.mPlayer = mediaPlayerWrapper2;
            float f = this.mPlayerVolume;
            mediaPlayerWrapper2.setVolume(f, f);
            this.mStreamOffsetInMillis = this.mPlayContext.getPlayPositionMillis();
            this.mIsStreaming = this.mIsNextStreaming;
            this.mPlayer.setOnInfoListener(this.mInfoListener);
            this.mPlayer.setOnCompletionListener(this.mOnCompletionListener);
            this.mPlayer.setOnErrorListener(this.mOnErrorListener);
            notifyAudioSessionChange(this.mPlayer.getAudioSessionId());
            this.mNextPlayer = null;
            clearNextPlayer();
        }
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public boolean canPrepareNext() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.music.playback2.players.PlayerController
    public void prepareNext(PlayContext playContext, boolean playWhenReady) {
        String url;
        this.mNextPlayContext = playContext;
        boolean z = false;
        this.mIsNextPlayerPrepared = false;
        this.mIsNextPlayerReady = false;
        this.mNextPlayerBufferPercentage = 0;
        this.mIsNextContentDownloaded = false;
        if (LOGV) {
            String valueOf = String.valueOf(playContext);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 12);
            sb.append("prepareNext ");
            sb.append(valueOf);
            Log.d("MediaPlayerController", sb.toString());
        }
        if (playContext != null) {
            if (playContext instanceof StreamingContentPlayContext) {
                StreamingContent streamingContent = ((StreamingContentPlayContext) playContext).getStreamingContent();
                url = streamingContent.getUrl();
                int localCopyType = playContext.getLocalCopyType();
                this.mIsNextContentDownloaded = (streamingContent.isCompleted() || (localCopyType == 100 || localCopyType == 200)) ? true : true;
                this.mIsNextStreaming = true;
            } else if (!(playContext instanceof UrlPlayContext)) {
                String valueOf2 = String.valueOf(playContext);
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 73);
                sb2.append("The provided PlayContext is not supported via the MediaPlayerController: ");
                sb2.append(valueOf2);
                throw new UnsupportedOperationException(sb2.toString());
            } else {
                url = ((UrlPlayContext) playContext).getUrl();
                this.mIsNextStreaming = false;
            }
            MediaPlayerWrapper mediaPlayerWrapper = this.mNextPlayer;
            if (mediaPlayerWrapper == null) {
                this.mNextPlayer = new MediaPlayerWrapper();
                if (Build.VERSION.SDK_INT >= 26) {
                    setMediaPlayerAudioAttribute(this.mNextPlayer, playContext.getPlayQueueItem());
                } else {
                    this.mNextPlayer.setAudioStreamType(3);
                }
            } else {
                mediaPlayerWrapper.reset();
            }
            MediaPlayerWrapper mediaPlayerWrapper2 = this.mPlayer;
            if (mediaPlayerWrapper2 != null) {
                this.mNextPlayer.setAudioSessionId(mediaPlayerWrapper2.getAudioSessionId());
            }
            java.io.Closeable mediaPlayerDataSource = null;
            if (url.startsWith("http")) {
                try {
                    mediaPlayerDataSource = setDataSource(this.mNextPlayer, (StreamingContentPlayContext) playContext);
                } catch (IOException e) {
                    String valueOf3 = String.valueOf(e);
                    StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf3).length() + 12);
                    sb3.append("IOException ");
                    sb3.append(valueOf3);
                    Log.w("MediaPlayerController", sb3.toString());
                    return;
                }
            } else if (url.startsWith("content://")) {
                try {
                    this.mNextPlayer.setDataSource(this.mContext, Uri.parse(url));
                } catch (IOException e2) {
                    String valueOf4 = String.valueOf(e2);
                    StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf4).length() + 12);
                    sb4.append("IOException ");
                    sb4.append(valueOf4);
                    Log.w("MediaPlayerController", sb4.toString());
                    return;
                } catch (NullPointerException e3) {
                    String valueOf5 = String.valueOf(e3);
                    StringBuilder sb5 = new StringBuilder(String.valueOf(valueOf5).length() + 21);
                    sb5.append("NullPointerException ");
                    sb5.append(valueOf5);
                    Log.w("MediaPlayerController", sb5.toString());
                    return;
                }
            } else {
                try {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(url);
                        try {
                            this.mNextPlayer.setDataSource(fileInputStream.getFD());
                            IOUtils.safeClose(fileInputStream);
                        } catch (IOException e4) {
                            mediaPlayerDataSource = fileInputStream;
                            String valueOf6 = String.valueOf(e4);
                            StringBuilder sb6 = new StringBuilder(String.valueOf(valueOf6).length() + 12);
                            sb6.append("IOException ");
                            sb6.append(valueOf6);
                            Log.w("MediaPlayerController", sb6.toString());
                            IOUtils.safeClose(mediaPlayerDataSource);
                            return;
                        } catch (Throwable th) {
                            th = th;
                            mediaPlayerDataSource = fileInputStream;
                            IOUtils.safeClose(mediaPlayerDataSource);
                            throw th;
                        }
                    } catch (IOException e5) {
                        /* JADX unused: e = e5; */
                    }
                } catch (Throwable th2) {
                    /* JADX unused: th = th2; */
                }
            }
            final MediaPlayerWrapper mediaPlayerWrapper3 = this.mNextPlayer;
            mediaPlayerWrapper3.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.google.android.music.playback2.players.MediaPlayerController.6
                @Override // android.media.MediaPlayer.OnPreparedListener
                public void onPrepared(MediaPlayer mediaPlayer) {
                    if (MediaPlayerController.LOGV) {
                        Log.d("MediaPlayerController", "nextPlayer onPrepared");
                    }
                    MediaPlayerController.this.setNextPlayer(mediaPlayerWrapper3);
                }
            });
            try {
                if (LOGV) {
                    Log.v("MediaPlayerController", "starting prepare on next player");
                }
                if (mediaPlayerDataSource == null || Build.VERSION.SDK_INT < 23) {
                    this.mNextPlayer.prepareAsync();
                } else {
                    ((MediaPlayerDataSource) mediaPlayerDataSource).prepareAsync(this.mNextPlayer, new OnDataSourceError() { // from class: com.google.android.music.playback2.players.MediaPlayerController.7
                        @Override // com.google.android.music.playback2.players.MediaPlayerController.OnDataSourceError
                        public void onError(Exception e6) {
                            Log.w("MediaPlayerController", "next player failed to prepare because of exception ", e6);
                        }
                    });
                }
            } catch (Exception e6) {
                Log.w("MediaPlayerController", "next player failed to prepare because of exception ", e6);
            }
        }
    }

    private void setMediaPlayerAudioAttribute(MediaPlayer player, PlayQueueItem playQueueItem) {
        int i;
        if (!playQueueItem.getId().isPodcastDomain()) {
            i = 2;
        } else {
            i = 1;
        }
        player.setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(i).build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNextPlayer(MediaPlayerWrapper mediaplayer) {
        if (this.mPlayer != null && this.mNextPlayer != null && mediaplayer.getId() == this.mNextPlayer.getId() && !PlayerConstants.isError(this.mState)) {
            this.mPlayer.setNextMediaPlayer(this.mNextPlayer);
            this.mIsNextPlayerReady = true;
        }
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public boolean canSeek() {
        int i;
        boolean z = (this.mStreamOffsetInMillis != 0 || (i = this.mState) == 0 || i == 1) ? false : true;
        if (z && Feature.get().isAndroidSeekFixEnabled(this.mContext)) {
            MediaPlayerWrapper mediaPlayerWrapper = this.mPlayer;
            int duration = mediaPlayerWrapper != null ? mediaPlayerWrapper.getDuration() : -1;
            if (LOGV && duration <= 0) {
                Log.d("MediaPlayerController", "Seek with duration 0 is not possible.");
            }
            return duration > 0;
        }
        return z;
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public void seek(long positionInMillis) {
        if (!canSeek()) {
            throw new UnsupportedOperationException("Cannot seek within a server-side seek'd file");
        }
        if (LOGV) {
            StringBuilder sb = new StringBuilder(28);
            sb.append("seek ms=");
            sb.append(positionInMillis);
            Log.d("MediaPlayerController", sb.toString());
        }
        final MediaPlayerWrapper mediaPlayerWrapper = this.mPlayer;
        if (mediaPlayerWrapper != null) {
            final int i = this.mState;
            setStateAndNotify(5);
            mediaPlayerWrapper.seekTo((int) positionInMillis);
            mediaPlayerWrapper.setOnSeekCompleteListener(new MediaPlayer.OnSeekCompleteListener() { // from class: com.google.android.music.playback2.players.MediaPlayerController$$Lambda$0
                private final MediaPlayerController arg$1;
                private final MediaPlayerWrapper arg$2;
                private final int arg$3;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.arg$1 = MediaPlayerController.this;
                    this.arg$2 = mediaPlayerWrapper;
                    this.arg$3 = i;
                }

                @Override // android.media.MediaPlayer.OnSeekCompleteListener
                public void onSeekComplete(MediaPlayer mediaPlayer) {
                    this.arg$1.lambda$seek$0$MediaPlayerController(this.arg$2, this.arg$3, mediaPlayer);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$seek$0$MediaPlayerController(MediaPlayerWrapper mediaPlayerWrapper, int i, MediaPlayer mediaPlayer) {
        mediaPlayerWrapper.setOnSeekCompleteListener(null);
        if (!this.mPlayWhenReady) {
            if (i == 5 && mediaPlayerWrapper.isPlaying()) {
                i = 3;
            }
            setStateAndNotify(i);
            return;
        }
        setStateAndNotify(2);
        play();
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public void registerListener(PlayerListener listener) {
        this.mListeners.add(listener);
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public void removeListener(PlayerListener listener) {
        this.mListeners.remove(listener);
    }

    private boolean isPlayingSideloadedFile() {
        PlayQueueItem playQueueItem;
        PlayContext playContext = this.mPlayContext;
        return (playContext == null || (playQueueItem = playContext.getPlayQueueItem()) == null || playQueueItem.getSourceAccount() != 0) ? false : true;
    }

    private void triggerMediaStoreImport() {
        if (LOGV) {
            Log.i("MediaPlayerController", "Requesting import of media store due to error opening sideloaded content");
        }
        this.mMediaStoreImportHelper.requestImport(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStateAndNotify(int state) {
        this.mState = state;
        notifyListeners();
    }

    private void notifyListeners() {
        for (PlayerListener playerListener : this.mListeners) {
            playerListener.onPlayerStateChanged(this.mState, this.mPlayContext);
        }
    }

    private void notifyAudioSessionChange(int audioSesssionId) {
        for (PlayerListener playerListener : this.mListeners) {
            playerListener.onAudioSessionIdChanged(audioSesssionId);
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
        for (PlayerListener playerListener : this.mListeners) {
            playerListener.onPlayCompleted(playContext, j, reason, PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer.ANDROID_MEDIA_PLAYER);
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
        return this.mPlayWhenReady;
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public long getCurrentPlayPositionMillis() {
        PlayContext playContext;
        if (this.mPlayer != null) {
            if (this.mState == 1 && (playContext = this.mPlayContext) != null) {
                return playContext.getPlayPositionMillis();
            }
            if (this.mState == 6) {
                PlayContext playContext2 = this.mPlayContext;
                if (playContext2 != null) {
                    return playContext2.getPlayQueueItem().getDuration();
                }
                Log.w("MediaPlayerController", "getCurrentPlayPositionMillis in state ENDED, but no play context");
                return 0L;
            }
            return this.mStreamOffsetInMillis + this.mPlayer.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public long getCurrentBufferDurationMillis() throws PlayerControllerActionNotSupportedException {
        throw new PlayerControllerActionNotSupportedException("not implemented");
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public void setVolume(float volume) {
        int i;
        this.mPlayerVolume = volume;
        if (this.mPlayer != null && ((i = this.mState) == 2 || i == 3 || i == 4 || i == 5)) {
            this.mPlayer.setVolume(volume, volume);
            return;
        }
        int i2 = this.mState;
        StringBuilder sb = new StringBuilder(40);
        sb.append("setVolume in unhandled state ");
        sb.append(i2);
        Log.w("MediaPlayerController", sb.toString());
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public void dump(PrintWriter writer) {
        writer.println("MediaPlayerController:");
        String valueOf = String.valueOf(this.mPlayer);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 8);
        sb.append("mPlayer=");
        sb.append(valueOf);
        writer.println(sb.toString());
        MediaPlayerWrapper mediaPlayerWrapper = this.mPlayer;
        if (mediaPlayerWrapper != null) {
            int currentPosition = mediaPlayerWrapper.getCurrentPosition();
            StringBuilder sb2 = new StringBuilder(40);
            sb2.append("mPlayer.getCurrentPosition()=");
            sb2.append(currentPosition);
            writer.println(sb2.toString());
        }
        String valueOf2 = String.valueOf(this.mNextPlayer);
        StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf2).length() + 12);
        sb3.append("mNextPlayer=");
        sb3.append(valueOf2);
        writer.println(sb3.toString());
        int i = this.mState;
        StringBuilder sb4 = new StringBuilder(18);
        sb4.append("mState=");
        sb4.append(i);
        writer.println(sb4.toString());
        boolean z = this.mPlayWhenReady;
        StringBuilder sb5 = new StringBuilder(20);
        sb5.append("mPlayWhenReady=");
        sb5.append(z);
        writer.println(sb5.toString());
        long j = this.mStreamOffsetInMillis;
        StringBuilder sb6 = new StringBuilder(42);
        sb6.append("mStreamOffsetInMillis=");
        sb6.append(j);
        writer.println(sb6.toString());
    }

    @Override // com.google.android.music.playback2.players.PlayerController
    public PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer getPlayerType() {
        TrackDownloadProgress downloadProgress;
        PlayContext playContext = this.mPlayContext;
        if (playContext != null && (playContext instanceof StreamingContentPlayContext) && (downloadProgress = ((StreamingContentPlayContext) playContext).getStreamingContent().getDownloadProgress()) != null && "audio/mp4".equalsIgnoreCase(downloadProgress.getHttpContentType())) {
            return PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer.ANDROID_AAC_MEDIA_PLAYER;
        }
        return PlayMusicLogClient.PlaylogMusicClientExtension.AudioPlayer.ANDROID_MEDIA_PLAYER;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleException(Exception e) {
        setStateAndNotify(-1);
        this.mSilentFeedbackHandler.reportError(SilentFeedbackType.PLAYBACK_ERROR, e, FeedbackBucketType.PLAYBACK);
    }
}
