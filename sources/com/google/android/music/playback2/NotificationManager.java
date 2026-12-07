package com.google.android.music.playback2;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.support.v4.app.NotificationCompat;
import android.support.v4.content.ContextCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RemoteViews;
import com.google.android.gsf.Gservices;
import com.google.android.music.R;
import com.google.android.music.art.NowPlayingArt;
import com.google.android.music.cast.CastNotificationLifecycle;
import com.google.android.music.cast.CastUtils;
import com.google.android.music.navigation.AppNavigationHelper;
import com.google.android.music.playback.ErrorInfo;
import com.google.android.music.playback2.MusicPlaybackService;
import com.google.android.music.playback2.players.PlayerConstants;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.PodcastUtils;
import com.google.android.music.utils.RatingsUtil;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class NotificationManager implements MusicPlaybackService.Listener {
    private final Context mContext;
    private final PendingIntent mDismissedNotificationIntent;
    private final MediaSessionManager mMediaSessionManager;
    private final MusicPreferences mMusicPreferences;
    private final PendingIntent mNextSongIntent;
    private Notification mNotification;
    private boolean mNotificationHasButtons;
    private final NowPlayingArt mNowPlayingArt;
    private final PendingIntent mPlayPauseIntent;
    private final PendingIntent mPreviousSongIntent;
    private boolean mRetrievedNotificationHasButtons;
    private final MusicPlaybackService mService;
    private final PendingIntent mSkipBack30secIntent;
    private final PendingIntent mSkipFwd30secIntent;
    private final PendingIntent mThumbsDownIntent;
    private final PendingIntent mThumbsUpIntent;

    public NotificationManager(MusicPlaybackService service, MusicPreferences musicPreferences, NowPlayingArt nowPlayingArt, MediaSessionManager mediaSessionManager) {
        this(service, service, musicPreferences, nowPlayingArt, mediaSessionManager);
    }

    NotificationManager(MusicPlaybackService service, Context context, MusicPreferences musicPreferences, NowPlayingArt nowPlayingArt, MediaSessionManager mediaSessionManager) {
        this.mService = service;
        this.mContext = context;
        this.mNowPlayingArt = nowPlayingArt;
        this.mMusicPreferences = musicPreferences;
        this.mMediaSessionManager = mediaSessionManager;
        this.mThumbsUpIntent = PendingIntentBuilder.getRatingButtonIntent(context, 5);
        this.mThumbsDownIntent = PendingIntentBuilder.getRatingButtonIntent(this.mContext, 1);
        this.mSkipBack30secIntent = PendingIntentBuilder.getRelativeSeekIntent(this.mContext, PodcastUtils.SKIP_BACK_MS);
        this.mSkipFwd30secIntent = PendingIntentBuilder.getRelativeSeekIntent(this.mContext, PodcastUtils.SKIP_FWD_MS);
        this.mPreviousSongIntent = PendingIntentBuilder.getPreviousPendingIntent(this.mContext);
        this.mPlayPauseIntent = PendingIntentBuilder.getTogglePendingIntent(this.mContext);
        this.mNextSongIntent = PendingIntentBuilder.getNextPendingIntent(this.mContext);
        this.mDismissedNotificationIntent = PendingIntentBuilder.getNotificationVetoPendingIntent(this.mContext);
    }

    private Notification buildNotification(PlaybackServiceState state, Bitmap bitmap) {
        boolean z = true;
        if ((Build.VERSION.SDK_INT < 21 || !Gservices.getBoolean(this.mContext.getContentResolver(), "music_use_system_media_notificaion", true)) ? false : false) {
            return buildLNotification(state, bitmap);
        }
        return buildRemoteViewNotification(state, bitmap);
    }

    private Notification buildLNotification(PlaybackServiceState state, Bitmap bitmap) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        NotificationCompat.WearableExtender wearableExtender;
        String str;
        boolean z;
        int i6;
        String str2;
        String str3;
        int i7;
        int i8;
        int i9;
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this.mContext);
        boolean isCurrentTrackPodcast = state.isCurrentTrackPodcast();
        boolean isPlayingAudioAd = state.isPlayingAudioAd();
        boolean isSkipDisabled = state.isSkipDisabled();
        MediaSessionCompat.Token mediaSessionCompatToken = this.mMediaSessionManager.getMediaSessionCompatToken();
        CastNotificationLifecycle.NotificationState castNotificationState = state.getCastNotificationState();
        boolean z2 = state.isPlayingAudioAd() || isPlayingAudioAd;
        String castNotificationString = CastUtils.getCastNotificationString(this.mContext, castNotificationState);
        boolean z3 = !TextUtils.isEmpty(castNotificationString);
        boolean z4 = state.getPlayerState() == 3;
        if (isCurrentTrackPodcast || z2) {
            i = 1;
            i2 = 0;
            i3 = 2;
        } else {
            i = 2;
            i2 = 1;
            i3 = 3;
        }
        NotificationCompat.WearableExtender wearableExtender2 = new NotificationCompat.WearableExtender();
        PlayQueueItem queueItem = state.getQueueItem();
        int rating = queueItem != null ? queueItem.getRating() : 0;
        int i10 = R.drawable.ic_thumbs_up_default;
        int i11 = R.drawable.ic_thumbs_down_default;
        PendingIntent pendingIntent = this.mThumbsUpIntent;
        PendingIntent pendingIntent2 = this.mThumbsDownIntent;
        if (RatingsUtil.isThumbsUp(rating)) {
            i4 = R.drawable.ic_thumbs_up_selected;
            i5 = i11;
        } else if (!RatingsUtil.isThumbsDown(rating)) {
            i4 = i10;
            i5 = i11;
        } else {
            i5 = R.drawable.ic_thumbs_down_selected;
            i4 = i10;
        }
        if (z3 || isCurrentTrackPodcast || state.isPlayingAudioAd()) {
            wearableExtender = wearableExtender2;
            str = castNotificationString;
            z = isPlayingAudioAd;
            i6 = i;
        } else {
            wearableExtender = wearableExtender2;
            int i12 = i4;
            z = isPlayingAudioAd;
            i6 = i;
            str = castNotificationString;
            addLNotificationAction(builder, wearableExtender2, i12, 0, R.string.accessibility_thumbsUp, pendingIntent);
        }
        if (!z3) {
            if (isCurrentTrackPodcast) {
                addLNotificationAction(builder, wearableExtender, R.drawable.ic_10_previous, R.drawable.ic_10_previous_wear, R.string.accessibility_skip_time_back, this.mSkipBack30secIntent);
            } else if (!state.isWoodstockMode()) {
                addLNotificationAction(builder, wearableExtender, R.drawable.ic_rew_dark, R.drawable.ic_wear_full_previous, R.string.accessibility_prev, this.mPreviousSongIntent);
            } else {
                addLNotificationAction(builder, wearableExtender, R.drawable.ic_rew_dark_translucent, 0, R.string.accessibility_prev, null);
            }
        }
        if (!z3) {
            if (z4) {
                i7 = R.drawable.ic_pause_black_large;
                i8 = R.drawable.ic_wear_content_pause;
                i9 = R.string.accessibility_pause;
            } else {
                i7 = R.drawable.ic_play_black;
                i8 = R.drawable.ic_wear_content_play;
                i9 = R.string.accessibility_play;
            }
            addLNotificationAction(builder, wearableExtender, i7, i8, i9, this.mPlayPauseIntent);
        }
        NotificationCompat.WearableExtender wearableExtender3 = wearableExtender;
        wearableExtender3.setContentAction(i6).setHintHideIcon(true);
        if (!z3) {
            if (isCurrentTrackPodcast) {
                addLNotificationAction(builder, wearableExtender3, R.drawable.ic_30_forward, R.drawable.ic_30_forward_wear, R.string.accessibility_skip_time_forward, this.mSkipFwd30secIntent);
            } else if (!state.isWoodstockMode() || (!isSkipDisabled && !z2)) {
                addLNotificationAction(builder, wearableExtender3, R.drawable.ic_fwd_dark, R.drawable.ic_wear_full_next, R.string.accessibility_next, this.mNextSongIntent);
            } else {
                addLNotificationAction(builder, wearableExtender3, R.drawable.ic_fwd_dark_translucent, 0, R.string.accessibility_next, null);
            }
        }
        if (!z3 && !isCurrentTrackPodcast && !z2) {
            addLNotificationAction(builder, wearableExtender3, i5, 0, R.string.accessibility_thumbsDown, pendingIntent2);
        }
        android.support.v4.media.app.NotificationCompat.MediaStyle mediaStyle = new android.support.v4.media.app.NotificationCompat.MediaStyle();
        if (!z3) {
            mediaStyle.setShowActionsInCompactView(i2, i6, i3);
        }
        if (mediaSessionCompatToken != null) {
            mediaStyle.setMediaSession(mediaSessionCompatToken);
        }
        if (z3) {
            builder.setContentTitle(str);
        } else if (z) {
            builder.setContentTitle(this.mContext.getString(R.string.audio_ad_notification_title)).setContentText(this.mContext.getString(R.string.upsell_music_resume_shortly));
            ContainerDescriptor containerDescriptor = queueItem == null ? null : queueItem.getContainerDescriptor();
            if (containerDescriptor != null) {
                builder.setSubText(containerDescriptor.getName());
            }
        } else {
            String str4 = "";
            if (queueItem == null) {
                str2 = "";
                str3 = str2;
            } else {
                String title = queueItem.getTitle();
                String trackArtist = queueItem.getTrackArtist();
                str3 = queueItem.getAlbum();
                str2 = title;
                str4 = trackArtist;
            }
            if (MusicUtils.isUnknown(str4)) {
                str4 = this.mContext.getString(R.string.unknown_artist_name);
            }
            if (MusicUtils.isUnknown(str3) && !isCurrentTrackPodcast) {
                str3 = this.mContext.getString(R.string.unknown_album_name);
            }
            builder.setContentTitle(str2).setContentText(str4).setSubText(str3);
        }
        builder.setOngoing(z4 && !z3).setLargeIcon(bitmap).setShowWhen(false).setSmallIcon(R.drawable.stat_notify_musicplayer).setVisibility(1).setStyle(mediaStyle).setContentIntent(AppNavigationHelper.createLaunchNowPlayingPendingIntent(this.mContext)).setDeleteIntent(this.mDismissedNotificationIntent).extend(wearableExtender3).setChannelId("playback_v1");
        if (Build.VERSION.SDK_INT >= 26) {
            builder.setColor(ContextCompat.getColor(this.mContext, R.color.app_color));
        }
        return builder.build();
    }

    private void addLNotificationAction(NotificationCompat.Builder phoneBuilder, NotificationCompat.WearableExtender wearExtender, int phoneDrawableResId, int wearDrawableResId, int stringResId, PendingIntent pendingIntent) {
        String string = this.mContext.getString(stringResId);
        phoneBuilder.addAction(new NotificationCompat.Action.Builder(phoneDrawableResId, string, pendingIntent).build());
        if (wearDrawableResId != 0) {
            wearExtender.addAction(new NotificationCompat.Action(wearDrawableResId, string, pendingIntent));
        }
    }

    private Notification buildRemoteViewNotification(PlaybackServiceState state, Bitmap bitmap) {
        String packageName = this.mContext.getPackageName();
        RemoteViews remoteViews = new RemoteViews(packageName, R.layout.notification_view);
        boolean isPlayingAudioAd = state.isPlayingAudioAd();
        boolean isSkipDisabled = state.isSkipDisabled();
        boolean z = isPlayingAudioAd || state.isPlayingAudioAd();
        setNotificationDefaults(remoteViews);
        if (state.isWoodstockMode()) {
            remoteViews.setImageViewResource(R.id.prev, R.drawable.btn_playback_rew_normal_jb_dark_translucent);
            remoteViews.setBoolean(R.id.prev, "setEnabled", false);
            if (isSkipDisabled || z) {
                remoteViews.setImageViewResource(R.id.next, R.drawable.btn_playback_ff_normal_jb_dark_translucent);
                remoteViews.setBoolean(R.id.next, "setEnabled", false);
            } else {
                remoteViews.setImageViewResource(R.id.next, R.drawable.btn_playback_ff_normal_jb_dark);
                remoteViews.setBoolean(R.id.next, "setEnabled", true);
            }
        } else {
            remoteViews.setImageViewResource(R.id.prev, R.drawable.btn_playback_rew_normal_jb_dark);
            remoteViews.setBoolean(R.id.prev, "setEnabled", true);
            remoteViews.setImageViewResource(R.id.next, R.drawable.btn_playback_ff_normal_jb_dark);
            remoteViews.setBoolean(R.id.next, "setEnabled", true);
        }
        setUpNotification(remoteViews, state, bitmap, false);
        if (this.mNotification == null) {
            Notification notification = new Notification();
            this.mNotification = notification;
            notification.flags |= 2;
            this.mNotification.icon = R.drawable.stat_notify_musicplayer;
            this.mNotification.contentIntent = AppNavigationHelper.createLaunchNowPlayingPendingIntent(this.mContext);
        }
        this.mNotification.contentView = remoteViews;
        RemoteViews remoteViews2 = new RemoteViews(packageName, R.layout.notification_view_expanded);
        setNotificationDefaults(remoteViews2);
        if (!z) {
            remoteViews2.setViewVisibility(R.id.thumbs_up, 0);
            remoteViews2.setViewVisibility(R.id.thumbs_down, 0);
            PlayQueueItem queueItem = state.getQueueItem();
            int rating = queueItem != null ? queueItem.getRating() : 0;
            int i = R.drawable.ic_thumbs_up_playback_unselected;
            int i2 = R.drawable.ic_thumbs_down_playback_unselected;
            if (RatingsUtil.isThumbsUp(rating)) {
                i = R.drawable.ic_thumbs_up_playback_selected;
            } else if (RatingsUtil.isThumbsDown(rating)) {
                i2 = R.drawable.ic_thumbs_down_playback_selected;
            }
            remoteViews2.setImageViewResource(R.id.thumbs_up, i);
            remoteViews2.setImageViewResource(R.id.thumbs_down, i2);
        } else {
            remoteViews2.setViewVisibility(R.id.thumbs_up, 8);
            remoteViews2.setViewVisibility(R.id.thumbs_down, 8);
        }
        if (state.isWoodstockMode()) {
            remoteViews2.setImageViewResource(R.id.prev, R.drawable.btn_playback_rew_normal_jb_dark_translucent);
            remoteViews2.setBoolean(R.id.prev, "setEnabled", false);
            if (isSkipDisabled || z) {
                remoteViews2.setImageViewResource(R.id.next, R.drawable.btn_playback_ff_normal_jb_dark_translucent);
                remoteViews2.setBoolean(R.id.next, "setEnabled", false);
            } else {
                remoteViews2.setImageViewResource(R.id.next, R.drawable.btn_playback_ff_normal_jb_dark);
                remoteViews2.setBoolean(R.id.next, "setEnabled", true);
            }
        } else {
            remoteViews2.setImageViewResource(R.id.prev, R.drawable.btn_playback_rew_normal_jb_dark);
            remoteViews2.setBoolean(R.id.prev, "setEnabled", true);
            remoteViews2.setImageViewResource(R.id.next, R.drawable.btn_playback_ff_normal_jb_dark);
            remoteViews2.setBoolean(R.id.next, "setEnabled", true);
        }
        setUpNotification(remoteViews2, state, bitmap, true);
        setNotificationBigContentView(this.mNotification, remoteViews2);
        if (Build.VERSION.SDK_INT >= 21) {
            this.mNotification.visibility = 1;
        }
        return this.mNotification;
    }

    private void setUpNotification(RemoteViews notificationLayout, PlaybackServiceState state, Bitmap bitmap, boolean isExpanded) {
        String str;
        String str2;
        boolean isPlayingAudioAd = state.isPlayingAudioAd();
        boolean z = state.getPlayerState() == 3;
        String castNotificationString = CastUtils.getCastNotificationString(this.mContext, null);
        boolean z2 = !TextUtils.isEmpty(castNotificationString);
        PlayQueueItem queueItem = state.getQueueItem();
        notificationLayout.setOnClickPendingIntent(R.id.thumbs_up, this.mThumbsUpIntent);
        notificationLayout.setOnClickPendingIntent(R.id.prev, this.mPreviousSongIntent);
        notificationLayout.setOnClickPendingIntent(R.id.play_pause, this.mPlayPauseIntent);
        notificationLayout.setOnClickPendingIntent(R.id.next, this.mNextSongIntent);
        notificationLayout.setOnClickPendingIntent(R.id.veto, this.mDismissedNotificationIntent);
        notificationLayout.setOnClickPendingIntent(R.id.skip_backward, this.mSkipBack30secIntent);
        notificationLayout.setOnClickPendingIntent(R.id.skip_forward, this.mSkipFwd30secIntent);
        notificationLayout.setOnClickPendingIntent(R.id.thumbs_down, this.mThumbsDownIntent);
        if (z2) {
            notificationLayout.setTextViewText(R.id.trackname, castNotificationString);
        } else {
            String str3 = "";
            if (isPlayingAudioAd) {
                notificationLayout.setTextViewText(R.id.trackname, this.mContext.getString(R.string.audio_ad_notification_title));
                String string = this.mContext.getString(R.string.upsell_music_resume_shortly);
                ContainerDescriptor containerDescriptor = queueItem == null ? null : queueItem.getContainerDescriptor();
                if (containerDescriptor != null) {
                    str3 = containerDescriptor.getName();
                }
                if (isExpanded) {
                    notificationLayout.setTextViewText(R.id.artist, string);
                    notificationLayout.setTextViewText(R.id.album, str3);
                } else {
                    notificationLayout.setTextViewText(R.id.artistalbum, this.mContext.getString(R.string.notification_artist_album, string, str3));
                }
            } else {
                if (queueItem == null) {
                    str = "";
                    str2 = str;
                } else {
                    str3 = queueItem.getTitle();
                    str2 = queueItem.getTrackArtist();
                    str = queueItem.getAlbum();
                }
                notificationLayout.setTextViewText(R.id.trackname, str3);
                if (MusicUtils.isUnknown(str2)) {
                    str2 = this.mContext.getString(R.string.unknown_artist_name);
                }
                if (MusicUtils.isUnknown(str)) {
                    str = this.mContext.getString(R.string.unknown_album_name);
                }
                if (isExpanded) {
                    notificationLayout.setTextViewText(R.id.artist, str2);
                    notificationLayout.setTextViewText(R.id.album, str);
                } else {
                    notificationLayout.setTextViewText(R.id.artistalbum, this.mContext.getString(R.string.notification_artist_album, str2, str));
                }
            }
        }
        if (!this.mRetrievedNotificationHasButtons) {
            if (LayoutInflater.from(this.mContext).inflate(R.layout.notification_view, (ViewGroup) null).findViewById(R.id.next) != null) {
                this.mNotificationHasButtons = true;
            }
            this.mRetrievedNotificationHasButtons = true;
        }
        if (this.mNotificationHasButtons) {
            if (z2) {
                notificationLayout.setViewVisibility(R.id.prev, 8);
                notificationLayout.setViewVisibility(R.id.next, 8);
                notificationLayout.setViewVisibility(R.id.play_pause, 8);
                notificationLayout.setBoolean(R.id.prev, "setEnabled", false);
                notificationLayout.setBoolean(R.id.next, "setEnabled", false);
                notificationLayout.setBoolean(R.id.play_pause, "setEnabled", false);
                notificationLayout.setViewVisibility(R.id.artist, 8);
                notificationLayout.setViewVisibility(R.id.album, 8);
                notificationLayout.setViewVisibility(R.id.artistalbum, 8);
            } else {
                if (z) {
                    notificationLayout.setImageViewResource(R.id.play_pause, R.drawable.btn_playback_pause_normal_jb_dark);
                    notificationLayout.setContentDescription(R.id.play_pause, this.mContext.getString(R.string.accessibility_pause));
                } else {
                    notificationLayout.setImageViewResource(R.id.play_pause, R.drawable.btn_playback_play_normal_jb_dark);
                    notificationLayout.setContentDescription(R.id.play_pause, this.mContext.getString(R.string.accessibility_play));
                }
                boolean z3 = this.mContext.getResources().getConfiguration().orientation == 2;
                if (!isExpanded && !z3 && !this.mMusicPreferences.isTabletMusicExperience()) {
                    notificationLayout.setViewVisibility(R.id.prev, 8);
                } else {
                    notificationLayout.setViewVisibility(R.id.prev, 0);
                }
            }
        }
        if (bitmap != null) {
            notificationLayout.setImageViewBitmap(R.id.albumart, bitmap);
        }
    }

    private void setNotificationBigContentView(Notification notification, RemoteViews view) {
        notification.bigContentView = view;
    }

    private void setNotificationDefaults(RemoteViews notificationLayout) {
        notificationLayout.setViewVisibility(R.id.prev, 0);
        notificationLayout.setViewVisibility(R.id.next, 0);
        notificationLayout.setViewVisibility(R.id.play_pause, 0);
        notificationLayout.setViewVisibility(R.id.artist, 0);
        notificationLayout.setViewVisibility(R.id.album, 0);
        notificationLayout.setViewVisibility(R.id.artistalbum, 0);
        notificationLayout.setBoolean(R.id.prev, "setEnabled", true);
        notificationLayout.setBoolean(R.id.next, "setEnabled", true);
        notificationLayout.setBoolean(R.id.play_pause, "setEnabled", true);
        notificationLayout.setViewVisibility(R.id.skip_backward, 8);
        notificationLayout.setViewVisibility(R.id.skip_forward, 8);
    }

    private void update(final PlaybackServiceState state, Bitmap bitmap) {
        android.app.NotificationManager notificationManager = (android.app.NotificationManager) this.mContext.getSystemService("notification");
        if (state.isPlayingAudioAd()) {
            bitmap = BitmapFactory.decodeResource(this.mContext.getResources(), R.drawable.ad_default_square);
        }
        notificationManager.notify(1, buildNotification(state, bitmap));
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onTrackChanged(PlaybackServiceState state) {
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onArtLoaded(PlaybackServiceState state, Bitmap bitmap) {
        if (state.getPlayerState() == 0) {
            return;
        }
        update(state, bitmap);
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onRatingChanged(PlaybackServiceState state) {
        if (shouldUpdateNotification()) {
            update(state, this.mNowPlayingArt.getArt());
        }
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onCastNotificationStateChange(final PlaybackServiceState state) {
        if (shouldUpdateNotification()) {
            update(state, this.mNowPlayingArt.getArt());
        }
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onPlayStateChanged(final PlaybackServiceState state) {
        android.app.NotificationManager notificationManager = (android.app.NotificationManager) this.mContext.getSystemService("notification");
        int playerState = state.getPlayerState();
        if (!PlayerConstants.isError(playerState)) {
            notificationManager.cancel(2);
        }
        if (playerState == 0) {
            notificationManager.cancel(1);
            return;
        }
        boolean z = playerState == 3 && !this.mService.isForeground();
        boolean isArtReady = this.mNowPlayingArt.isArtReady();
        PlaybackServiceState playbackServiceState = this.mService.getPlaybackServiceState();
        Bitmap art = isArtReady ? this.mNowPlayingArt.getArt() : null;
        if (playbackServiceState.isPlayingAudioAd()) {
            art = BitmapFactory.decodeResource(this.mContext.getResources(), R.drawable.ad_default_square);
        }
        if (z) {
            this.mService.startForegroundService(1, buildNotification(this.mService.getPlaybackServiceState(), art));
        } else if (isArtReady || playbackServiceState.isPlayingAudioAd()) {
            notificationManager.notify(1, buildNotification(this.mService.getPlaybackServiceState(), art));
        }
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onQueueChanged(PlaybackServiceState state) {
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onRepeatModeChanged(int newMode) {
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onShuffleModeChanged(int newMode, int queuePosition, long playerPosition) {
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onSkipsDisabled() {
        if (shouldUpdateNotification()) {
            update(this.mService.getPlaybackServiceState(), this.mNowPlayingArt.getArt());
        }
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onSkipsEnabled() {
        if (shouldUpdateNotification()) {
            update(this.mService.getPlaybackServiceState(), this.mNowPlayingArt.getArt());
        }
    }

    @Override // com.google.android.music.playback2.MusicPlaybackService.Listener
    public void onAudioSessionIdChanged(int sessionId) {
    }

    private boolean shouldUpdateNotification() {
        return this.mNowPlayingArt.isArtReady();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void showErrorNotification(int errorType, boolean isUnmeteredWifiOrEthernetConnected) {
        ErrorInfo createErrorInfo = ErrorInfo.createErrorInfo(errorType, this.mContext, isUnmeteredWifiOrEthernetConnected);
        if (!createErrorInfo.canShowNotification()) {
            return;
        }
        ((android.app.NotificationManager) this.mContext.getSystemService("notification")).notify(2, createErrorInfo.createNotification(this.mContext));
    }
}
