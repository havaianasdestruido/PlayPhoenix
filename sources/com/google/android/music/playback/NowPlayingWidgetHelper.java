package com.google.android.music.playback;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import android.widget.RemoteViews;
import com.google.android.music.R;
import com.google.android.music.art.ArtRequest;
import com.google.android.music.art.NowPlayingArt;
import com.google.android.music.navigation.AppNavigationHelper;
import com.google.android.music.playback2.PlayQueueItem;
import com.google.android.music.playback2.PlaybackServiceState;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.PodcastUtils;
import com.google.android.music.utils.RatingsUtil;
import com.google.common.base.Preconditions;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public class NowPlayingWidgetHelper {
    static NowPlayingArt sArt;
    static PlaybackServiceState sState;
    private final NowPlayingWidgetProvider mNowPlayingWidgetProvider;
    static final SparseArray<WeakReference<ArtRequest>> sWidgetIdsToRequests = new SparseArray<>();
    static final NowPlayingArt.ArtStatusListener sArtListener = new NowPlayingArt.ArtStatusListener() { // from class: com.google.android.music.playback.NowPlayingWidgetHelper.1
        @Override // com.google.android.music.art.NowPlayingArt.ArtStatusListener
        public void onArtLoaded(Context context) {
            context.sendBroadcast(new Intent("com.google.android.music.playback.FORCE_WIDGET_PROVIDER_REFRESH"));
        }

        @Override // com.google.android.music.art.NowPlayingArt.ArtStatusListener
        public void onArtCleared(Context context) {
            context.sendBroadcast(new Intent("com.google.android.music.playback.FORCE_WIDGET_PROVIDER_REFRESH"));
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public interface NowPlayingWidgetProvider {
        WidgetParams getWidgetParams(Context context, int widgetId, Bundle options);

        void updateManager(Context context, int widgetId, RemoteViews remoteViews);
    }

    private static void initializePlayingArt(final Context context) {
        if (sArt == null) {
            sArt = new NowPlayingArt(context, sArtListener);
        }
    }

    public NowPlayingWidgetHelper(Context context, NowPlayingWidgetProvider nowPlayingWidgetProvider) {
        this.mNowPlayingWidgetProvider = nowPlayingWidgetProvider;
        initializePlayingArt(context);
    }

    public void onUpdate(Context context, int[] widgetIds) {
        updateWidgets(context, widgetIds, null);
        PlaybackClient.getInstance(context.getApplicationContext()).startService();
    }

    public static void notifyChangePlaybackV2(Context context, PlaybackServiceState state) {
        sState = state;
        initializePlayingArt(context);
        sArt.loadArt(sState.getQueueItem());
    }

    public void updateWidgets(Context context, int[] widgetIds, Bundle bundle) {
        Preconditions.checkNotNull(widgetIds);
        for (int i : widgetIds) {
            RemoteViews createViews = createViews(context, i, bundle);
            if (createViews != null) {
                this.mNowPlayingWidgetProvider.updateManager(context, i, createViews);
            }
        }
    }

    private RemoteViews createViews(Context context, int widgetId, Bundle bundle) {
        MetaData metadata = getMetadata(context, bundle);
        WidgetParams widgetParams = this.mNowPlayingWidgetProvider.getWidgetParams(context, widgetId, bundle);
        return createViews(context, new RemoteViews(context.getPackageName(), widgetParams.layoutId), metadata, widgetId, widgetParams);
    }

    RemoteViews createViews(Context context, RemoteViews views, MetaData metadata, int widgetId, WidgetParams params) {
        if (metadata == null) {
            return null;
        }
        if (metadata == null || metadata.isEmpty) {
            showEmptyState(views, context);
        } else {
            if (metadata.isDoubleclickAd) {
                cancelOldArtRequest(widgetId);
                views.setImageViewResource(R.id.albumart, R.drawable.ad_default_square);
                displayTextViewsForDoubleclickAd(context, views, metadata);
            } else {
                views.setImageViewBitmap(R.id.albumart, metadata.bitmap);
                displayTextViews(views, metadata);
            }
            setupControls(views, metadata, context);
            setupSecondaryControls(views, metadata, context, params.hideOuterControls);
            views.setOnClickPendingIntent(R.id.widget_frame, metadata.state.launchIntent);
        }
        return views;
    }

    private void showEmptyState(RemoteViews views, Context context) {
        views.setImageViewResource(R.id.albumart, R.drawable.ic_widget_headphone);
        views.setTextViewText(R.id.trackname, context.getResources().getString(R.string.app_name));
        views.setViewVisibility(R.id.dash, 8);
        views.setTextViewText(R.id.artist, "");
        views.setTextViewText(R.id.album, "");
        views.setViewVisibility(R.id.disabled_frame, 0);
        views.setOnClickPendingIntent(R.id.widget_frame, AppNavigationHelper.createLaunchAppPendingIntent(context));
        views.setOnClickPendingIntent(R.id.trackname, AppNavigationHelper.createLaunchAppPendingIntent(context));
    }

    private void cancelOldArtRequest(int widgetId) {
        WeakReference<ArtRequest> weakReference = sWidgetIdsToRequests.get(widgetId);
        if (weakReference != null) {
            sWidgetIdsToRequests.remove(widgetId);
            ArtRequest artRequest = weakReference.get();
            if (artRequest != null) {
                artRequest.cancelRequest();
            }
        }
    }

    private void displayTextViews(final RemoteViews views, final MetaData metadata) {
        views.setTextViewText(R.id.trackname, metadata.track);
        views.setOnClickPendingIntent(R.id.trackname, metadata.state.launchIntent);
        views.setViewVisibility(R.id.trackname, 0);
        views.setTextViewText(R.id.artist, metadata.artist);
        views.setOnClickPendingIntent(R.id.artist, metadata.state.launchIntent);
        views.setViewVisibility(R.id.artist, 0);
        views.setViewVisibility(R.id.dash, 0);
        views.setTextViewText(R.id.album, metadata.album);
        views.setOnClickPendingIntent(R.id.album, metadata.state.launchIntent);
        views.setViewVisibility(R.id.album, 0);
    }

    private void displayTextViewsForDoubleclickAd(Context context, RemoteViews views, MetaData metadata) {
        views.setTextViewText(R.id.trackname, context.getResources().getText(R.string.audio_ad_notification_title));
        views.setOnClickPendingIntent(R.id.trackname, metadata.state.launchIntent);
        views.setViewVisibility(R.id.trackname, 0);
        views.setTextViewText(R.id.artist, context.getResources().getText(R.string.upsell_music_resume_shortly));
        views.setOnClickPendingIntent(R.id.artist, metadata.state.launchIntent);
        views.setViewVisibility(R.id.artist, 0);
        if (views.getLayoutId() == R.layout.music_widget_large) {
            views.setViewVisibility(R.id.dash, 8);
        }
        views.setViewVisibility(R.id.album, 8);
    }

    private void setupControls(final RemoteViews views, final MetaData metadata, final Context context) {
        if (metadata.isWoodstockMode) {
            views.setImageViewResource(R.id.prev, R.drawable.ic_rew_dark_translucent);
            if (metadata.isSkipLimitReached || metadata.isDoubleclickAd) {
                views.setBoolean(R.id.next, "setEnabled", false);
                views.setImageViewResource(R.id.next, R.drawable.ic_fwd_dark_translucent);
            } else {
                views.setImageViewResource(R.id.next, R.drawable.ic_fwd_dark);
                views.setOnClickPendingIntent(R.id.next, com.google.android.music.playback2.PendingIntentBuilder.getNextPendingIntent(context));
                views.setBoolean(R.id.next, "setEnabled", true);
            }
        } else {
            views.setImageViewResource(R.id.prev, R.drawable.ic_rew_dark);
            views.setOnClickPendingIntent(R.id.prev, com.google.android.music.playback2.PendingIntentBuilder.getPreviousPendingIntent(context));
            views.setImageViewResource(R.id.next, R.drawable.ic_fwd_dark);
            views.setOnClickPendingIntent(R.id.next, com.google.android.music.playback2.PendingIntentBuilder.getNextPendingIntent(context));
            views.setBoolean(R.id.next, "setEnabled", true);
        }
        views.setOnClickPendingIntent(R.id.play, com.google.android.music.playback2.PendingIntentBuilder.getTogglePendingIntent(context));
        views.setOnClickPendingIntent(R.id.pause, com.google.android.music.playback2.PendingIntentBuilder.getTogglePendingIntent(context));
        views.setViewVisibility(R.id.pause, metadata.state.isPlaying ? 0 : 8);
        views.setViewVisibility(R.id.play, metadata.state.isPlaying ? 8 : 0);
        views.setViewVisibility(R.id.disabled_frame, 8);
    }

    private void setupSecondaryControls(final RemoteViews views, final MetaData metadata, final Context context, final boolean hideOuterControls) {
        if (metadata.isPodcast) {
            views.setViewVisibility(R.id.skip_forward, 0);
            views.setViewVisibility(R.id.skip_backward, 0);
            views.setOnClickPendingIntent(R.id.skip_backward, com.google.android.music.playback2.PendingIntentBuilder.getRelativeSeekIntent(context, PodcastUtils.SKIP_BACK_MS));
            views.setOnClickPendingIntent(R.id.skip_forward, com.google.android.music.playback2.PendingIntentBuilder.getRelativeSeekIntent(context, PodcastUtils.SKIP_FWD_MS));
            views.setViewVisibility(R.id.thumbs_up, 8);
            views.setViewVisibility(R.id.thumbs_down, 8);
            if (hideOuterControls || metadata.isSoundAd) {
                views.setViewVisibility(R.id.prev, 8);
                views.setViewVisibility(R.id.next, 8);
                views.setFloat(R.id.button_row, "setWeightSum", 3.0f);
                return;
            }
            views.setViewVisibility(R.id.prev, 0);
            views.setViewVisibility(R.id.next, 0);
            views.setFloat(R.id.button_row, "setWeightSum", 5.0f);
            return;
        }
        views.setViewVisibility(R.id.skip_forward, 8);
        views.setViewVisibility(R.id.skip_backward, 8);
        views.setViewVisibility(R.id.prev, 0);
        views.setViewVisibility(R.id.next, 0);
        if (hideOuterControls || metadata.isSoundAd || metadata.isDoubleclickAd) {
            views.setViewVisibility(R.id.thumbs_up, 8);
            views.setViewVisibility(R.id.thumbs_down, 8);
            views.setFloat(R.id.button_row, "setWeightSum", 3.0f);
            return;
        }
        PendingIntent ratingButtonIntent = com.google.android.music.playback2.PendingIntentBuilder.getRatingButtonIntent(context, 5);
        PendingIntent ratingButtonIntent2 = com.google.android.music.playback2.PendingIntentBuilder.getRatingButtonIntent(context, 1);
        views.setOnClickPendingIntent(R.id.thumbs_up, ratingButtonIntent);
        views.setOnClickPendingIntent(R.id.thumbs_down, ratingButtonIntent2);
        views.setViewVisibility(R.id.thumbs_up, 0);
        views.setViewVisibility(R.id.thumbs_down, 0);
        views.setImageViewResource(R.id.thumbs_up, R.drawable.ic_thumbs_up_default);
        views.setImageViewResource(R.id.thumbs_down, R.drawable.ic_thumbs_down_default);
        if (metadata.rating != 5) {
            if (metadata.rating == 1) {
                views.setImageViewResource(R.id.thumbs_down, R.drawable.ic_thumbs_down_selected);
            }
        } else {
            views.setImageViewResource(R.id.thumbs_up, R.drawable.ic_thumbs_up_selected);
        }
        views.setFloat(R.id.button_row, "setWeightSum", 5.0f);
    }

    private MetaData getMetadata(Context context, Bundle bundle) {
        if (sArt == null) {
            Log.w("MusicWidgetUtils", "getMetadata while sArt is null - this should never happen");
            initializePlayingArt(context);
        }
        NowPlayingArt nowPlayingArt = sArt;
        if (nowPlayingArt != null && nowPlayingArt.isArtReady()) {
            return new MetaData(sState, sArt.getArt(), context);
        }
        PlaybackServiceState playbackServiceState = sState;
        if (playbackServiceState == null || playbackServiceState.getQueueLength() == 0) {
            return new MetaData(null, null, context);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class MetaData {
        public String album;
        public long albumId = -1;
        public String artist;
        public Bitmap bitmap;
        public boolean isDoubleclickAd;
        public boolean isEmpty;
        public boolean isPodcast;
        public boolean isSkipLimitReached;
        public boolean isSoundAd;
        public boolean isWoodstockMode;
        public int rating;
        public State state;
        public String track;

        public MetaData(final PlaybackServiceState serviceState, final Bitmap bitmap, final Context context) {
            PlayQueueItem playQueueItem;
            this.rating = -1;
            this.isEmpty = true;
            if (serviceState == null) {
                playQueueItem = null;
            } else {
                playQueueItem = serviceState.getQueueItem();
                if (playQueueItem != null) {
                    String title = playQueueItem.getTitle();
                    this.track = title;
                    this.isEmpty = MusicUtils.isUnknown(title);
                }
            }
            if (this.isEmpty) {
                return;
            }
            if (MusicUtils.isUnknown(playQueueItem.getTrackArtist())) {
                this.artist = context.getString(R.string.unknown_artist_name);
            } else {
                this.artist = playQueueItem.getTrackArtist();
            }
            if (MusicUtils.isUnknown(playQueueItem.getAlbum())) {
                this.album = context.getString(R.string.unknown_album_name);
            } else {
                this.album = playQueueItem.getAlbum();
            }
            this.bitmap = bitmap;
            this.state = new State(serviceState.getPlayerState() == 3, context);
            this.isWoodstockMode = serviceState.isWoodstockMode();
            this.rating = RatingsUtil.convertRatingToThumbs(playQueueItem.getRating());
            this.isSkipLimitReached = serviceState.isSkipDisabled();
            this.isPodcast = serviceState.isCurrentTrackPodcast();
            this.isSoundAd = serviceState.isPlayingAudioAd();
            this.isDoubleclickAd = serviceState.isPlayingAudioAd();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public static class State {
            public final boolean isPlaying;
            public final PendingIntent launchIntent;

            State(boolean isPlaying, final Context context) {
                this.launchIntent = AppNavigationHelper.createLaunchNowPlayingPendingIntent(context);
                this.isPlaying = isPlaying;
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class WidgetParams {
        public final int albumArtSize;
        public final boolean hideOuterControls;
        public final int layoutId;

        public WidgetParams(int layoutId, int albumArtSize, boolean hideOuterControls) {
            this.layoutId = layoutId;
            this.albumArtSize = albumArtSize;
            this.hideOuterControls = hideOuterControls;
        }
    }
}
