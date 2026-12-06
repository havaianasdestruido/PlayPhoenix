package com.google.android.music.playback2.players;

import android.content.Context;
import androidx.mediarouter.media.MediaRouter;
import com.google.android.music.cast.CastSessionManager;
import com.google.android.music.cast.CastTokenClient;
import com.google.android.music.cast.CastUtilsV2;
import com.google.android.music.mix.WoodstockManager;
import com.google.android.music.playback2.AudioFocusManager;
import com.google.android.music.playback2.mediarouter.MediaRouterClient;
import com.google.android.music.playback2.remote.RemotePlaybackClient2;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.utils.SilentFeedbackHandler;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public class PlayerControllerFactory {
    private final AudioFocusManager mAudioFocusManager;
    private final CastSessionManager mCastSessionManager;
    private final CastTokenClient mCastTokenClient;
    private final CastUtilsV2 mCastUtils;
    private final Context mContext;
    private final MediaRouterClient mMediaRouterClient;
    private final MusicPreferences mMusicPreferences;
    private final RouteInfoTypeParser mRouteInfoTypeParser;
    private final SilentFeedbackHandler mSilentFeedbackHandler;
    private final WoodstockManager mWoodstockManager;

    public PlayerControllerFactory(Context context, MusicPreferences musicPreferences, AudioFocusManager audioFocusManager, RouteInfoTypeParser routeInfoTypeParser, CastTokenClient castTokenClient, MediaRouterClient mediaRouterClient, WoodstockManager woodstockManager, CastSessionManager castSessionManager, CastUtilsV2 castUtils, SilentFeedbackHandler silentFeedbackHandler) {
        this.mContext = (Context) Preconditions.checkNotNull(context);
        this.mMusicPreferences = (MusicPreferences) Preconditions.checkNotNull(musicPreferences);
        this.mAudioFocusManager = (AudioFocusManager) Preconditions.checkNotNull(audioFocusManager);
        this.mRouteInfoTypeParser = (RouteInfoTypeParser) Preconditions.checkNotNull(routeInfoTypeParser);
        this.mCastTokenClient = (CastTokenClient) Preconditions.checkNotNull(castTokenClient);
        this.mCastSessionManager = (CastSessionManager) Preconditions.checkNotNull(castSessionManager);
        this.mMediaRouterClient = (MediaRouterClient) Preconditions.checkNotNull(mediaRouterClient);
        this.mWoodstockManager = (WoodstockManager) Preconditions.checkNotNull(woodstockManager);
        this.mCastUtils = (CastUtilsV2) Preconditions.checkNotNull(castUtils);
        this.mSilentFeedbackHandler = (SilentFeedbackHandler) Preconditions.checkNotNull(silentFeedbackHandler);
    }

    public Optional<? extends PlayerController> newLocalPlayerController() {
        int playerType = this.mMusicPreferences.getPlayerType();
        if (playerType != 0) {
            if (playerType == 1) {
                return Optional.of(new ExoPlayerController(this.mContext, this.mAudioFocusManager));
            }
            return Optional.absent();
        }
        return Optional.of(new MediaPlayerController(this.mContext, this.mAudioFocusManager, this.mSilentFeedbackHandler));
    }

    public Optional<? extends PlayerController> newRemotePlayerController(MediaRouter.RouteInfo routeInfo, Optional<? extends RemotePlaybackClient2> remotePlaybackClient2) {
        if (this.mRouteInfoTypeParser.isCastRoute(routeInfo)) {
            return getCloudQueuePlayerController(remotePlaybackClient2);
        }
        if (this.mRouteInfoTypeParser.isSmartSpeakerRoute(routeInfo) && remotePlaybackClient2.isPresent()) {
            return getCloudQueuePlayerController(remotePlaybackClient2);
        }
        if (this.mRouteInfoTypeParser.isLegacyMrpRoute(routeInfo)) {
            return Optional.of(new MrpPlayerController(this.mCastTokenClient, this.mMediaRouterClient, routeInfo, this.mWoodstockManager, this.mCastSessionManager, this.mCastUtils, this.mContext));
        }
        return newLocalPlayerController();
    }

    private Optional<? extends PlayerController> getCloudQueuePlayerController(Optional<? extends RemotePlaybackClient2> remotePlaybackClient2) {
        if (remotePlaybackClient2.isPresent()) {
            return Optional.of(new CloudQueuePlayerController(this.mCastUtils, this.mContext, remotePlaybackClient2.get(), this.mWoodstockManager));
        }
        return Optional.absent();
    }
}
