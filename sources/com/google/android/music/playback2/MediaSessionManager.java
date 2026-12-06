package com.google.android.music.playback2;

import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import com.google.android.gsf.Gservices;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.activitymanagement.KeepOnManager;
import com.google.android.music.api.MediaSessionConstants;
import com.google.android.music.api.samsung.SamsungUtils;
import com.google.android.music.art.NowPlayingArt;
import com.google.android.music.browse.MediaId;
import com.google.android.music.browse.MediaIdUtil;
import com.google.android.music.cast.CastUtils;
import com.google.android.music.cloudclient.MusicCloud;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.CaqPlayQueueSongList;
import com.google.android.music.medialist.NautilusSingleSongList;
import com.google.android.music.net.NetworkConnectivityMonitor;
import com.google.android.music.playback.CustomActionBuilder;
import com.google.android.music.playback.ErrorInfo;
import com.google.android.music.playback.MediaSessionUtil;
import com.google.android.music.playback2.MusicPlaybackService;
import com.google.android.music.playback2.players.PlayerConstants;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.Store;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.SystemUtils;
import com.google.android.music.utils.async.AsyncWorkers;
import com.google.common.base.Preconditions;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class MediaSessionManager implements MusicPlaybackService.Listener {
    private final MediaSessionCallback mCallback;
    private final Context mContext;
    private final CustomActionBuilder mCustomActionBuilder;
    private final KeepOnManager mKeepOnManager;
    private final MediaButtonWakefulBroadcastReceiver mMediaButtonWakefulBroadcastReceiver;
    private final MediaSessionCompat mMediaSession;
    private final MusicCloud mMusicCloud;
    private final MusicPreferences mMusicPreferences;
    private final NetworkConnectivityMonitor mNetworkConnectivityMonitor;
    private final NowPlayingArt mNowPlayingArt;
    private final PlaybackManager mPlaybackManager;
    private final Bitmap mRCCBitmap;
    private final boolean mRemotePlaybackControlEnabled;
    private final Store mStore;
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.PLAYBACK_SERVICE);
    static final long ADS_LENGTH_MILLIS = TimeUnit.SECONDS.toMillis(30);
    private static final int MSG_QUEUE_UPDATE = AsyncWorkers.getUniqueMessageType(AsyncWorkers.getBackendServiceWorker());
    private List<MediaSessionCompat.QueueItem> mCurrentQueue = new ArrayList();
    private final PlaybackServiceState mState = new PlaybackServiceState();

    /* JADX INFO: Access modifiers changed from: package-private */
    public MediaSessionManager(MediaSessionCompat mediaSession, Service service, PlaybackManager playbackManager, MusicPreferences preferences, CustomActionBuilder customActionBuilder, NowPlayingArt art, KeepOnManager keepOnManager, NetworkConnectivityMonitor networkConnectivityMonitor, Store store, MediaButtonWakefulBroadcastReceiver receiver, MusicCloud musicCloud) {
        Log.i("MediaSessionManager", "MediaSessionManager created");
        this.mContext = service.getApplicationContext();
        this.mPlaybackManager = playbackManager;
        this.mMusicPreferences = preferences;
        this.mCustomActionBuilder = customActionBuilder;
        this.mNowPlayingArt = art;
        this.mKeepOnManager = keepOnManager;
        this.mNetworkConnectivityMonitor = networkConnectivityMonitor;
        this.mStore = store;
        this.mMediaButtonWakefulBroadcastReceiver = receiver;
        this.mMusicCloud = musicCloud;
        if (!useRCCBitmap()) {
            this.mRCCBitmap = null;
        } else {
            int i = 1024;
            i = (Build.VERSION.SDK_INT < 19 || SystemUtils.isLowMemory(this.mContext)) ? 256 : 256;
            this.mRCCBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.RGB_565);
        }
        this.mRemotePlaybackControlEnabled = Gservices.getBoolean(this.mContext.getContentResolver(), "music_enable_rcc_playback_position", true);
        this.mMediaSession = mediaSession;
        MediaSessionCallback mediaSessionCallback = new MediaSessionCallback(service, this, playbackManager, preferences, this.mKeepOnManager, this.mMediaSession, Factory.getMusicEventLogger(this.mContext), this.mStore, this.mMediaButtonWakefulBroadcastReceiver, this.mMusicCloud);
        this.mCallback = mediaSessionCallback;
        this.mMediaSession.setCallback(mediaSessionCallback);
        this.mKeepOnManager.registerItemStateChangedListener(this.mCallback);
        init();
    }

    void init() {
        if (LOGV) {
            Log.v("MediaSessionManager", "MediaSessionManager being initialized");
        }
        this.mMediaSession.setFlags(3);
        this.mMediaSession.setExtras(MediaSessionUtil.getSessionExtras(this.mState.getShuffleMode(), this.mState.getRepeatMode()));
        this.mMediaSession.setActive(true);
        this.mMediaSession.setRatingType(2);
        this.mMediaSession.setQueueTitle(this.mContext.getResources().getString(R.string.play_queue_title));
        setMediaSessionQueueAsync();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MediaSessionCompat.Token getMediaSessionCompatToken() {
        return this.mMediaSession.getSessionToken();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void destroy() {
        this.mKeepOnManager.unregisterItemStateChangedListener(this.mCallback);
        this.mMediaSession.setCallback(null);
        this.mMediaSession.setActive(false);
        this.mMediaSession.release();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setRating(RatingCompat rating) {
        int i;
        PlayQueueItem queueItem = this.mState.getQueueItem();
        ContentIdentifier id = queueItem == null ? null : queueItem.getId();
        if (id == null || rating.getRatingStyle() != 2) {
            return;
        }
        if (!rating.isRated()) {
            i = 0;
        } else if (rating.isThumbUp()) {
            i = 5;
        } else {
            i = 1;
        }
        this.mPlaybackManager.setRating(id, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void skipToQueueItem(long trackId) {
        int size = this.mCurrentQueue.size();
        for (int i = 0; i < size; i++) {
            MediaSessionCompat.QueueItem queueItem = this.mCurrentQueue.get(i);
            if (queueItem.getQueueId() == trackId) {
                if (this.mState.isWoodstockMode()) {
                    MediaId parseFromExportString = MediaId.parseFromExportString(queueItem.getDescription().getMediaId());
                    if (parseFromExportString == null) {
                        Log.e("MediaSessionManager", "Failed to start free radio on queue item. Media id is invalid.");
                        return;
                    }
                    String metajamId = parseFromExportString.getMetajamId();
                    String name = parseFromExportString.getName();
                    this.mPlaybackManager.startRadio(MusicUtils.getSongListRadioMixDescriptor(this.mContext, new NautilusSingleSongList(ContainerDescriptor.newNautilusSingleSongDescriptor(metajamId, name), metajamId, name)), true);
                    return;
                } else {
                    this.mPlaybackManager.playSongList(new CaqPlayQueueSongList(), i, false, false, true);
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setErrorPlaystate(final String errorMsg) {
        updateMediaSessionPlaystate(-1, 0L, errorMsg, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setNonFatalError(int errorCode, String errorMsg) {
        PlaybackStateCompat.Builder builder;
        PlaybackStateCompat playbackState = this.mMediaSession.getController().getPlaybackState();
        if (playbackState == null) {
            builder = new PlaybackStateCompat.Builder().setState(0, 0L, 0.0f);
        } else {
            builder = new PlaybackStateCompat.Builder(playbackState);
        }
        builder.setErrorMessage(errorCode, errorMsg);
        this.mMediaSession.setPlaybackState(builder.build());
    }

    private void updateMediaSessionPlaystate(int playerState, long positionMillis, final String errorMsg, final int toastMsgIdExtra) {
        int i;
        PlayQueueItem queueItem = this.mState.getQueueItem();
        float f = 0.0f;
        if (PlayerConstants.isError(playerState)) {
            if (!TextUtils.isEmpty(errorMsg)) {
                i = 7;
            } else {
                errorMsg = ErrorInfo.createErrorInfo(PlayerConstants.convertPlayerErrorToDownloadErrorType(playerState), this.mContext, this.mNetworkConnectivityMonitor.isUnmeteredWifiOrEthernetConnected()).getNotificationMessage();
                i = 7;
            }
        } else if (playerState != 0) {
            if (playerState != 1) {
                if (playerState == 3) {
                    f = 1.0f;
                    i = 3;
                } else if (playerState != 5) {
                    i = 2;
                }
            }
            i = 6;
        } else if (queueItem != null) {
            i = 1;
        } else {
            i = 0;
        }
        if (!this.mRemotePlaybackControlEnabled) {
            positionMillis = 0;
        }
        int repeatMode = this.mState.getRepeatMode();
        int shuffleMode = this.mState.getShuffleMode();
        this.mMediaSession.setRepeatMode(MediaSessionUtil.mapPlaybackServiceRepeatToPlaybackStateRepeat(repeatMode));
        this.mMediaSession.setShuffleMode(MediaSessionUtil.mapPlaybackServiceShuffleToPlaybackStateShuffle(shuffleMode));
        Bundle bundle = new Bundle();
        bundle.putBoolean("shuffle_mode", shuffleMode == 1);
        if (toastMsgIdExtra != 0) {
            bundle.putInt("EXTRA_TOAST_MESSAGE", toastMsgIdExtra);
        }
        int i2 = -1;
        if (queueItem != null) {
            i2 = (int) queueItem.getId().getId();
        }
        PlaybackStateCompat.Builder extras = new PlaybackStateCompat.Builder().setState(i, positionMillis, f).setActiveQueueItemId(i2).setActions(getMediaSessionTransportControlFlags()).setExtras(bundle);
        for (PlaybackStateCompat.CustomAction customAction : this.mCustomActionBuilder.getCurrentCustomActions(this.mState, this.mMusicPreferences.isDownloadedOnlyMode(), this.mPlaybackManager.canShuffle(), this.mPlaybackManager.isPodcastMode())) {
            if (customAction != null) {
                extras.addCustomAction(customAction);
            }
        }
        if (i == 7) {
            extras.setErrorMessage(errorMsg);
        }
        PlaybackStateCompat build = extras.build();
        if (LOGV) {
            String valueOf = String.valueOf(build);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 20);
            sb.append("new playback state: ");
            sb.append(valueOf);
            Log.d("MediaSessionManager", sb.toString());
        }
        this.mMediaSession.setPlaybackState(build);
    }

    private void updateMediaSessionNowPlayingMetadata(final PlaybackServiceState state, Bitmap bitmap) {
        Bitmap bitmap2;
        PlayQueueItem queueItem = state.getQueueItem();
        if (queueItem == null) {
            if (LOGV) {
                Log.d("MediaSessionManager", "Current track is null");
            }
            this.mMediaSession.setMetadata(null);
            return;
        }
        long queueLength = state.getQueueLength();
        long queuePosition = state.getQueuePosition();
        MediaMetadataCompat.Builder builder = new MediaMetadataCompat.Builder();
        boolean z = state.getCastNotificationState().shouldShowNotification() && !isAndroidAuto(this.mContext.getResources());
        builder.putString("android.media.metadata.MEDIA_ID", MediaIdUtil.createMediaId(state.getQueueItem()).exportAsString());
        if (z) {
            builder.putString("android.media.metadata.TITLE", CastUtils.getCastNotificationString(this.mContext, state.getCastNotificationState()));
        } else if (state.isPlayingAudioAd()) {
            builder.putString("android.media.metadata.TITLE", this.mContext.getResources().getString(R.string.audio_ad_notification_title)).putString("android.media.metadata.ARTIST", this.mContext.getResources().getString(R.string.upsell_music_resume_shortly)).putLong("android.media.metadata.DURATION", ADS_LENGTH_MILLIS);
        } else {
            builder.putString("android.media.metadata.TITLE", queueItem.getTitle()).putString("android.media.metadata.ARTIST", queueItem.getTrackArtist()).putString("android.media.metadata.ALBUM", queueItem.getAlbum()).putString("android.media.metadata.ALBUM_ARTIST", queueItem.getAlbumArtist()).putString("android.media.metadata.GENRE", queueItem.getGenre()).putLong("android.media.metadata.DURATION", queueItem.getDuration()).putLong("android.media.metadata.NUM_TRACKS", queueLength).putLong("android.media.metadata.TRACK_NUMBER", 1 + queuePosition).putLong(MediaSessionConstants.METADATA_KEY_QUEUE_SIZE, queueLength).putLong(MediaSessionConstants.METADATA_KEY_QUEUE_POSITION, queuePosition);
            if (Build.VERSION.SDK_INT >= 21) {
                builder.putRating("android.media.metadata.USER_RATING", mapInternalRatingToMediaSessionRating(queueItem.getRating()));
            }
        }
        if (!state.isPlayingAudioAd()) {
            bitmap2 = bitmap;
        } else {
            bitmap2 = BitmapFactory.decodeResource(this.mContext.getResources(), R.drawable.ad_default_square);
        }
        if (bitmap2 != null) {
            if (useRCCBitmap()) {
                Preconditions.checkNotNull(this.mRCCBitmap);
                new Canvas(this.mRCCBitmap).drawBitmap(bitmap2, (Rect) null, new Rect(0, 0, this.mRCCBitmap.getWidth(), this.mRCCBitmap.getHeight()), new Paint(3));
                bitmap2 = this.mRCCBitmap;
            }
            builder.putBitmap("android.media.metadata.ALBUM_ART", this.mMusicPreferences.getShowAlbumArtOnLockScreen() ? bitmap2 : null);
        }
        this.mMediaSession.setMetadata(builder.build());
        if (LOGV) {
            Log.d("MediaSessionManager", String.format("New metadata: title=%s, artist=%s, genre=%s", queueItem.getTitle(), queueItem.getTrackArtist(), queueItem.getGenre()));
        }
        if (z) {
            updateMediaSessionPlaystate(state.getPlayerState(), state.getElapsedPlayPositionInMillis(), null, 0);
        }
    }

    long getMediaSessionTransportControlFlags() {
        if (this.mState.getCastNotificationState().shouldShowNotification()) {
            return 0L;
        }
        long j = 147079;
        if (!this.mState.isWoodstockMode()) {
            j = 147383;
            if (!this.mState.isCurrentTrackPodcast() && !this.mState.isPlayingAudioAd() && !this.mState.isPlayingRadio()) {
                j = 2506679;
            }
        } else {
            if (!this.mState.isSkipDisabled()) {
                j = 147111;
            }
            if (this.mState.isPlayingAudioAd()) {
                j = j & (-129) & (-33);
            }
        }
        if (this.mState.isCurrentTrackPodcast()) {
            return j & (-129);
        }
        return j;
    }

    private void setMediaSessionQueueAsync() {
        final boolean isInCloudQueueMode = this.mPlaybackManager.isInCloudQueueMode();
        final boolean isWoodstockMode = this.mState.isWoodstockMode();
        AsyncWorkers.runAsync(AsyncWorkers.getBackendServiceWorker(), MSG_QUEUE_UPDATE, new Runnable(this, isInCloudQueueMode, isWoodstockMode) { // from class: com.google.android.music.playback2.MediaSessionManager$$Lambda$0
            private final MediaSessionManager arg$1;
            private final boolean arg$2;
            private final boolean arg$3;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = this;
                this.arg$2 = isInCloudQueueMode;
                this.arg$3 = isWoodstockMode;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.arg$1.lambda$setMediaSessionQueueAsync$0$MediaSessionManager(this.arg$2, this.arg$3);
            }
        }, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$setMediaSessionQueueAsync$0$MediaSessionManager(boolean z, boolean z2) {
        List<MediaSessionCompat.QueueItem> currentPlayQueue = MediaSessionUtil.getCurrentPlayQueue(this.mContext, z, z2);
        this.mCurrentQueue = currentPlayQueue;
        this.mMediaSession.setQueue(currentPlayQueue);
    }

    private static RatingCompat mapInternalRatingToMediaSessionRating(int rating) {
        if (rating != 1) {
            if (rating == 5) {
                return RatingCompat.newThumbRating(true);
            }
            return RatingCompat.newUnratedRating(2);
        }
        return RatingCompat.newThumbRating(false);
    }

    private boolean useRCCBitmap() {
        return Build.VERSION.SDK_INT < 21;
    }

    public void dump(PrintWriter writer) {
        writer.println("MediaSessionManager:");
        String valueOf = String.valueOf(this.mMediaSession);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 14);
        sb.append("mMediaSession=");
        sb.append(valueOf);
        writer.println(sb.toString());
        String valueOf2 = String.valueOf(this.mCurrentQueue);
        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 14);
        sb2.append("mCurrentQueue=");
        sb2.append(valueOf2);
        writer.println(sb2.toString());
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onTrackChanged(final PlaybackServiceState state) {
        this.mState.copy(state);
        if (state.isPlayingAudioAd()) {
            updateMediaSessionNowPlayingMetadata(state, null);
        }
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onQueueChanged(final PlaybackServiceState state) {
        this.mState.copy(state);
        setMediaSessionQueueAsync();
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onRatingChanged(final PlaybackServiceState state) {
        this.mState.copy(state);
        if (this.mNowPlayingArt.isArtReady()) {
            updateMediaSessionNowPlayingMetadata(state, this.mNowPlayingArt.getArt());
        }
        updateMediaSessionPlaystate(this.mState.getPlayerState(), this.mState.getElapsedPlayPositionInMillis(), null, 0);
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onPlayStateChanged(final PlaybackServiceState state) {
        this.mState.copy(state);
        if (this.mNowPlayingArt.isArtReady()) {
            updateMediaSessionPlaystate(this.mState.getPlayerState(), this.mState.getElapsedPlayPositionInMillis(), null, 0);
        }
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onRepeatModeChanged(int newMode) {
        this.mState.setRepeatMode(newMode);
        this.mMediaSession.setRepeatMode(MediaSessionUtil.mapPlaybackServiceRepeatToPlaybackStateRepeat(newMode));
        int shuffleMode = this.mState.getShuffleMode();
        this.mMediaSession.setExtras(MediaSessionUtil.getSessionExtras(shuffleMode, newMode));
        sendMediaSessionEventSamsungShuffleAndRepeatMode(shuffleMode, newMode);
        sendMediaSessionEventShuffleAndRepeatMode(shuffleMode, newMode);
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onShuffleModeChanged(int newMode, int queuePosition, long playerPosition) {
        this.mState.setShuffleMode(newMode);
        this.mState.setQueuePosition(queuePosition);
        this.mState.setElapsedPlayPositionInMillis(playerPosition);
        setMediaSessionQueueAsync();
        updateMediaSessionPlaystate(this.mState.getPlayerState(), this.mState.getElapsedPlayPositionInMillis(), null, 0);
        int repeatMode = this.mState.getRepeatMode();
        this.mMediaSession.setExtras(MediaSessionUtil.getSessionExtras(newMode, repeatMode));
        sendMediaSessionEventSamsungShuffleAndRepeatMode(newMode, repeatMode);
        sendMediaSessionEventShuffleAndRepeatMode(newMode, repeatMode);
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onSkipsDisabled() {
        this.mState.setSkipDisabled(true);
        updateMediaSessionPlaystate(this.mState.getPlayerState(), this.mState.getElapsedPlayPositionInMillis(), null, 0);
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onSkipsEnabled() {
        this.mState.setSkipDisabled(false);
        updateMediaSessionPlaystate(this.mState.getPlayerState(), this.mState.getElapsedPlayPositionInMillis(), null, 0);
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onAudioSessionIdChanged(int newSession) {
        updateAudioEffectsSession(newSession);
    }

    private void updateAudioEffectsSession(int newSession) {
        if (this.mState.getAudioSessionId() != newSession) {
            if (LOGV) {
                Log.i("MediaSessionManager", String.format("Updating audio effects session ID from %d to %d", Integer.valueOf(this.mState.getAudioSessionId()), Integer.valueOf(newSession)));
            }
            if (this.mState.getAudioSessionId() > 0) {
                Intent intent = new Intent("android.media.action.CLOSE_AUDIO_EFFECT_CONTROL_SESSION");
                intent.putExtra("android.media.extra.AUDIO_SESSION", this.mState.getAudioSessionId());
                intent.putExtra("android.media.extra.PACKAGE_NAME", this.mContext.getPackageName());
                this.mContext.sendBroadcast(intent);
            }
            if (newSession > 0) {
                Intent intent2 = new Intent("android.media.action.OPEN_AUDIO_EFFECT_CONTROL_SESSION");
                intent2.putExtra("android.media.extra.AUDIO_SESSION", newSession);
                intent2.putExtra("android.media.extra.PACKAGE_NAME", this.mContext.getPackageName());
                this.mContext.sendBroadcast(intent2);
            }
            this.mState.setAudioSessionId(newSession);
        }
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onArtLoaded(final PlaybackServiceState state, final Bitmap bitmap) {
        this.mState.copy(state);
        updateMediaSessionNowPlayingMetadata(state, bitmap);
        updateMediaSessionPlaystate(this.mState.getPlayerState(), this.mState.getElapsedPlayPositionInMillis(), null, 0);
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onCastNotificationStateChange(final PlaybackServiceState state) {
        this.mState.copy(state);
        if (this.mNowPlayingArt.isArtReady()) {
            updateMediaSessionNowPlayingMetadata(state, this.mNowPlayingArt.getArt());
        }
    }

    private void sendMediaSessionEventSamsungShuffleAndRepeatMode(int shuffle, int repeat) {
        Bundle bundle = new Bundle();
        int samsungRepeatMode = SamsungUtils.getSamsungRepeatMode(repeat);
        if (samsungRepeatMode != -1) {
            bundle.putInt("repeat", samsungRepeatMode);
        }
        int samsungShuffleMode = SamsungUtils.getSamsungShuffleMode(shuffle);
        if (samsungShuffleMode != -1) {
            bundle.putInt("shuffle", samsungShuffleMode);
        }
        this.mMediaSession.sendSessionEvent("com.samsung.android.bt.AVRCP", bundle);
    }

    private void sendMediaSessionEventShuffleAndRepeatMode(int shuffle, int repeat) {
        Bundle bundle = new Bundle();
        bundle.putInt(MediaSessionConstants.EXTRA_SHUFFLE_MODE, MediaSessionUtil.mapPlaybackServiceShuffleToMediaSessionShuffle(shuffle));
        bundle.putInt(MediaSessionConstants.EXTRA_REPEAT_MODE, MediaSessionUtil.mapPlaybackServiceRepeatToMediaSessionRepeat(repeat));
        this.mMediaSession.sendSessionEvent(MediaSessionConstants.ACTION_SHUFFLE_REPEAT, bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setSessionActivity(String sessionActivityClass, Bundle extras) {
        PendingIntent activity;
        if (sessionActivityClass == null) {
            activity = null;
        } else {
            try {
                Intent intent = new Intent(this.mContext, Class.forName(sessionActivityClass));
                if (extras != null) {
                    intent.putExtras(extras);
                }
                activity = PendingIntent.getActivity(this.mContext, 0, intent, 134217728);
            } catch (ClassNotFoundException e) {
                String valueOf = String.valueOf(sessionActivityClass);
                Log.w("MediaSessionManager", valueOf.length() != 0 ? "Cannot set session activity=".concat(valueOf) : new String("Cannot set session activity="), e);
                throw new IllegalStateException(e);
            }
        }
        setSessionActivity(activity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setSessionActivity(PendingIntent pendingIntent) {
        this.mMediaSession.setSessionActivity(pendingIntent);
    }

    private static boolean isAndroidAuto(final Resources resources) {
        return (resources.getConfiguration().uiMode & 15) == 3;
    }
}
