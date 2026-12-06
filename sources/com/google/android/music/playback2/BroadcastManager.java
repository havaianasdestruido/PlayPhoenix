package com.google.android.music.playback2;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat;
import com.google.android.music.cast.CastNotificationLifecycle;
import com.google.android.music.download.TrackDownloadProgress;
import com.google.android.music.log.Log;
import com.google.android.music.playback2.MusicPlaybackService;
import com.google.android.music.playback2.players.PlayerConstants;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.sync.google.gcm.IntentUtils;
import com.google.android.music.utils.DebugUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class BroadcastManager implements MusicPlaybackService.Listener {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.PLAYBACK_SERVICE);
    private final Context mContext;

    /* JADX INFO: Access modifiers changed from: package-private */
    public BroadcastManager(Context context) {
        this.mContext = context;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onRadioStartResult(boolean success) {
        logv("com.google.android.music.mix.generationfinished");
        Intent createPlaybackReceiverIntent = createPlaybackReceiverIntent("com.google.android.music.mix.generationfinished");
        createPlaybackReceiverIntent.putExtra("com.google.android.music.mix.isMixSuccess", success);
        this.mContext.sendBroadcast(createPlaybackReceiverIntent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onBufferingProgress(TrackDownloadProgress progress) {
        logv("com.google.android.music.bufferprogresschanged");
        Intent createPlaybackReceiverIntent = createPlaybackReceiverIntent("com.google.android.music.bufferprogresschanged");
        IntentUtils.setParcelable(createPlaybackReceiverIntent, "trackdownloadprogress", progress);
        this.mContext.sendBroadcast(createPlaybackReceiverIntent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void broadcastMediaSessionToken(MediaSessionCompat.Token token) {
        logv("com.google.android.music.mediasessiontokenresponse");
        Intent createPlaybackReceiverIntent = createPlaybackReceiverIntent("com.google.android.music.mediasessiontokenresponse");
        IntentUtils.setParcelable(createPlaybackReceiverIntent, "mediaSessionToken", token);
        createPlaybackReceiverIntent.setPackage(this.mContext.getPackageName());
        this.mContext.sendBroadcast(createPlaybackReceiverIntent);
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onTrackChanged(final PlaybackServiceState state) {
        logv("com.android.music.metachanged");
        int queuePosition = state.getQueuePosition();
        long elapsedPlayPositionInMillis = state.getElapsedPlayPositionInMillis();
        Intent createPlaybackReceiverIntent = createPlaybackReceiverIntent("com.android.music.metachanged");
        setQueueItemExtras(createPlaybackReceiverIntent, state);
        setScrobblingExtras(createPlaybackReceiverIntent, state);
        createPlaybackReceiverIntent.putExtra("ListPosition", queuePosition);
        createPlaybackReceiverIntent.putExtra("position", elapsedPlayPositionInMillis);
        createPlaybackReceiverIntent.putExtra("isCurrentTrackFullyBuffered", state.isCurrentTrackFullyBuffered());
        if (state.getQueueItem() != null) {
            createPlaybackReceiverIntent.putExtra("duration", state.getQueueItem().getDuration());
        }
        this.mContext.sendBroadcast(createPlaybackReceiverIntent);
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onRatingChanged(final PlaybackServiceState state) {
        logv("com.google.android.music.ratingchanged");
        Intent createPlaybackReceiverIntent = createPlaybackReceiverIntent("com.google.android.music.ratingchanged");
        createPlaybackReceiverIntent.putExtra("rating", state.getQueueItem().getRating());
        this.mContext.sendBroadcast(createPlaybackReceiverIntent);
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onQueueChanged(final PlaybackServiceState state) {
        logv("com.android.music.queuechanged");
        Intent createPlaybackReceiverIntent = createPlaybackReceiverIntent("com.android.music.queuechanged");
        createPlaybackReceiverIntent.putExtra("isRadioMode", state.isPlayingRadio());
        createPlaybackReceiverIntent.putExtra("ListPosition", state.getQueuePosition());
        createPlaybackReceiverIntent.putExtra("routeType", state.getRouteType());
        createPlaybackReceiverIntent.putExtra("position", state.getElapsedPlayPositionInMillis());
        createPlaybackReceiverIntent.putExtra("shuffle", state.getShuffleMode());
        createPlaybackReceiverIntent.putExtra("repeat", state.getRepeatMode());
        createPlaybackReceiverIntent.putExtra("woodstock", state.isWoodstockMode());
        createPlaybackReceiverIntent.putExtra("isPodcast", state.isCurrentTrackPodcast());
        setQueueItemExtras(createPlaybackReceiverIntent, state);
        this.mContext.sendBroadcast(createPlaybackReceiverIntent);
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onPlayStateChanged(final PlaybackServiceState state) {
        logv("com.android.music.playstatechanged");
        Intent createPlaybackReceiverIntent = createPlaybackReceiverIntent("com.android.music.playstatechanged");
        int playerState = state.getPlayerState();
        createPlaybackReceiverIntent.putExtra("playerState", playerState);
        createPlaybackReceiverIntent.putExtra("position", state.getElapsedPlayPositionInMillis());
        setScrobblingExtras(createPlaybackReceiverIntent, state);
        if (PlayerConstants.isError(playerState)) {
            this.mContext.sendOrderedBroadcast(createPlaybackReceiverIntent, null);
        } else {
            this.mContext.sendBroadcast(createPlaybackReceiverIntent);
        }
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onRepeatModeChanged(int newMode) {
        logv("com.google.android.music.repeatmodechanged");
        Intent createPlaybackReceiverIntent = createPlaybackReceiverIntent("com.google.android.music.repeatmodechanged");
        createPlaybackReceiverIntent.putExtra("repeat", newMode);
        this.mContext.sendBroadcast(createPlaybackReceiverIntent);
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onShuffleModeChanged(int newMode, int newPosition, long playerPosition) {
        logv("com.google.android.music.shufflemodechanged");
        Intent createPlaybackReceiverIntent = createPlaybackReceiverIntent("com.google.android.music.shufflemodechanged");
        createPlaybackReceiverIntent.putExtra("shuffle", newMode);
        createPlaybackReceiverIntent.putExtra("ListPosition", newPosition);
        this.mContext.sendBroadcast(createPlaybackReceiverIntent);
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onSkipsDisabled() {
        logv("com.google.android.music.skiplimitreached");
        this.mContext.sendBroadcast(createPlaybackReceiverIntent("com.google.android.music.skiplimitreached"));
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onSkipsEnabled() {
        logv("com.google.android.music.skiplimitreset");
        this.mContext.sendBroadcast(createPlaybackReceiverIntent("com.google.android.music.skiplimitreset"));
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onAudioSessionIdChanged(int newSession) {
        logv("com.google.android.music.audiosessionidchanged");
        Intent createPlaybackReceiverIntent = createPlaybackReceiverIntent("com.google.android.music.audiosessionidchanged");
        createPlaybackReceiverIntent.putExtra("audiosessionid", newSession);
        this.mContext.sendBroadcast(createPlaybackReceiverIntent);
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onArtLoaded(final PlaybackServiceState state, final Bitmap unusedArt) {
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onCastNotificationStateChange(PlaybackServiceState state) {
        logv("com.google.android.music.castnotificationstatechanged");
        Intent createPlaybackReceiverIntent = createPlaybackReceiverIntent("com.google.android.music.castnotificationstatechanged");
        setCastNotificationStateExtras(createPlaybackReceiverIntent, state);
        this.mContext.sendBroadcast(createPlaybackReceiverIntent);
    }

    public void broadcastState(final PlaybackServiceState state, MediaSessionCompat.Token token) {
        logv("com.google.android.music.fullstateupdate");
        Intent createPlaybackReceiverIntent = createPlaybackReceiverIntent("com.google.android.music.fullstateupdate");
        setQueueItemExtras(createPlaybackReceiverIntent, state);
        setCastNotificationStateExtras(createPlaybackReceiverIntent, state);
        createPlaybackReceiverIntent.putExtra("playerState", state.getPlayerState());
        createPlaybackReceiverIntent.putExtra("isRadioMode", state.isPlayingRadio());
        createPlaybackReceiverIntent.putExtra("ListPosition", state.getQueuePosition());
        createPlaybackReceiverIntent.putExtra("routeType", state.getRouteType());
        createPlaybackReceiverIntent.putExtra("position", state.getElapsedPlayPositionInMillis());
        createPlaybackReceiverIntent.putExtra("repeat", state.getRepeatMode());
        createPlaybackReceiverIntent.putExtra("shuffle", state.getShuffleMode());
        createPlaybackReceiverIntent.putExtra("isSkipLimitReached", state.isSkipDisabled());
        createPlaybackReceiverIntent.putExtra("woodstock", state.isWoodstockMode());
        createPlaybackReceiverIntent.putExtra("isPodcast", state.isCurrentTrackPodcast());
        if (Build.VERSION.SDK_INT >= 21) {
            IntentUtils.setParcelable(createPlaybackReceiverIntent, "mediaSessionCompatToken", token);
        }
        this.mContext.sendBroadcast(createPlaybackReceiverIntent);
    }

    private void setCastNotificationStateExtras(Intent intent, PlaybackServiceState state) {
        CastNotificationLifecycle.NotificationState castNotificationState = state.getCastNotificationState();
        if (castNotificationState.getRouteName().isPresent()) {
            intent.putExtra("routeName", castNotificationState.getRouteName().get());
        }
        intent.putExtra("castStateAcked", castNotificationState.isAcknowledged());
        intent.putExtra("castStateType", castNotificationState.getState().ordinal());
    }

    private void setQueueItemExtras(Intent intent, PlaybackServiceState state) {
        PlayQueueItem queueItem = state.getQueueItem();
        if (state.isPlayingAudioAd()) {
            intent.putExtra("isDoubleclickAd", true);
            IntentUtils.setParcelable(intent, "adInfo", state.getAdInfo());
        }
        if (queueItem != null) {
            ContainerDescriptor containerDescriptor = queueItem.getContainerDescriptor();
            if (containerDescriptor != null) {
                intent.putExtra("currentContainerId", containerDescriptor.getLocalId());
                intent.putExtra("currentContainerName", containerDescriptor.getName());
                intent.putExtra("currentContainerTypeValue", containerDescriptor.getType().getDBValue());
                intent.putExtra("currentContainerExtId", containerDescriptor.getExternalId());
                intent.putExtra("currentContainerExtData", containerDescriptor.getExternalData());
            } else {
                String valueOf = String.valueOf(state);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 42);
                sb.append("setQueueItemExtras with a null container. ");
                sb.append(valueOf);
                Log.w("BroadcastManager", sb.toString());
            }
            if (state.getMixDescriptor() != null) {
                IntentUtils.setParcelable(intent, "containerStartContext", state.getMixDescriptor().getStartContext());
            }
            intent.putExtra("trackMetajamId", queueItem.getTrackMetajamId());
            intent.putExtra("songId", queueItem.getId().getId());
            intent.putExtra("domain", queueItem.getId().getDomain().getDBValue());
            intent.putExtra("duration", queueItem.getDuration());
            return;
        }
        String valueOf2 = String.valueOf(state);
        StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 42);
        sb2.append("setQueueItemExtras with a null queue item ");
        sb2.append(valueOf2);
        Log.w("BroadcastManager", sb2.toString());
    }

    private void setScrobblingExtras(Intent intent, PlaybackServiceState state) {
        PlayQueueItem queueItem = state.getQueueItem();
        if (queueItem != null) {
            intent.putExtra("artist", queueItem.getTrackArtist());
            intent.putExtra("album", queueItem.getAlbum());
            intent.putExtra("track", queueItem.getTitle());
            intent.putExtra("duration", queueItem.getDuration());
            intent.putExtra("playing", state.getPlayerState() == 3);
        }
    }

    private void logv(String msg) {
        if (LOGV) {
            Log.v("BroadcastManager", String.format("v2 %s", msg));
        }
    }

    private Intent createPlaybackReceiverIntent(String action) {
        Intent intent = new Intent(action);
        intent.addFlags(268435456);
        return intent;
    }
}
