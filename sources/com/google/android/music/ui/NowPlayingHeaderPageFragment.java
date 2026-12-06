package com.google.android.music.ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.mediarouter.media.MediaRouteSelector;
import androidx.mediarouter.media.MediaRouter;
import com.google.android.music.Feature;
import com.google.android.music.R;
import com.google.android.music.art.ArtType;
import com.google.android.music.cast.CastUtils;
import com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.playback2.client.PlaybackStateListener;
import com.google.android.music.playback2.players.PlayerConstants;
import com.google.android.music.ui.art.SimpleArtView;
import com.google.android.music.ui.common.ExpandingScrollView;
import com.google.android.music.ui.common.MarqueeTextView;
import com.google.android.music.utils.MediaRouterWrapper;
import com.google.android.music.utils.NowPlayingUtils;
import com.google.android.music.utils.TrackQualityHelper;

/* loaded from: classes2.dex */
public class NowPlayingHeaderPageFragment extends NowPlayingBaseHeaderPageFragment implements View.OnClickListener, TrackQualityHelper.TrackQualityTaskListener {
    private long mAlbumId;
    private SimpleArtView mAlbumSmall;
    private String mArtUrl;
    private String mArtistName;
    private TextView mArtistNameView;
    private ProgressBar mBufferingProgress;
    private MediaRouteSelector mMediaRouteSelector;
    private MediaRouter mMediaRouter;
    private View mMetadataView;
    private View mNotAvailableOverlay;
    private View mRootView;
    private String mTitle;
    private String mTrackMetajamId;
    private MarqueeTextView mTrackNameView;
    private ImageView mUhqView;
    private ImageView mVideoIcon;
    private String mVideoId;
    private int mQueuePosition = -1;
    private boolean mIsCurrentlySelected = false;
    private PlaybackStateListener mPlaybackStateListener = new PlaybackStateListener() { // from class: com.google.android.music.ui.NowPlayingHeaderPageFragment.1
        @Override // com.google.android.music.playback2.client.PlaybackStateListener
        public void onPlayStateChanged(int playerState) {
            if (PlayerConstants.isError(playerState)) {
                NowPlayingHeaderPageFragment.this.mNotAvailableOverlay.setVisibility(0);
                NowPlayingHeaderPageFragment.this.mBufferingProgress.setVisibility(8);
            } else if (playerState == 1 || playerState == 5) {
                NowPlayingHeaderPageFragment.this.mNotAvailableOverlay.setVisibility(0);
                NowPlayingHeaderPageFragment.this.mBufferingProgress.setVisibility(0);
            } else {
                NowPlayingHeaderPageFragment.this.mNotAvailableOverlay.setVisibility(8);
                NowPlayingHeaderPageFragment.this.mBufferingProgress.setVisibility(8);
            }
        }
    };
    private BroadcastReceiver mNowPlayingDrawerListener = new LifecycleLoggedBroadcastReceiver() { // from class: com.google.android.music.ui.NowPlayingHeaderPageFragment.2
        @Override // com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver, android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            super.onReceive(context, intent);
            if ("com.google.android.music.nowplaying.DRAWER_STATE_CHANGED_ACTION".equals(intent.getAction())) {
                NowPlayingHeaderPageFragment.this.updateMetadataMarquee();
            }
        }
    };
    private final MediaRouter.Callback mMediaRouteCallback = new MediaRouter.Callback() { // from class: com.google.android.music.ui.NowPlayingHeaderPageFragment.3
        @Override // androidx.mediarouter.media.MediaRouter.Callback
        public void onRouteSelected(MediaRouter router, MediaRouter.RouteInfo route) {
            NowPlayingHeaderPageFragment nowPlayingHeaderPageFragment = NowPlayingHeaderPageFragment.this;
            nowPlayingHeaderPageFragment.updateVideoIcon(CastUtils.isSystemRoute(nowPlayingHeaderPageFragment.mMediaRouter, route) && !TextUtils.isEmpty(NowPlayingHeaderPageFragment.this.mVideoId));
        }
    };

    public static NowPlayingHeaderPageFragment newInstance(int position, String title, String albumName, String artistName, long albumId, String artUrl, String videoId, String trackMetajamId, long sourceId, boolean isSideLoaded) {
        NowPlayingHeaderPageFragment nowPlayingHeaderPageFragment = new NowPlayingHeaderPageFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("position", position);
        bundle.putString("title", title);
        bundle.putString("albumName", albumName);
        bundle.putString("artistName", artistName);
        bundle.putLong("albumId", albumId);
        bundle.putString("artUrl", artUrl);
        bundle.putString("videoId", videoId);
        bundle.putString("trackMetajamId", trackMetajamId);
        bundle.putLong("sourceId", sourceId);
        bundle.putBoolean("isSideLoaded", isSideLoaded);
        nowPlayingHeaderPageFragment.setArguments(bundle);
        return nowPlayingHeaderPageFragment;
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        super.onCreateView(inflater, container, savedInstanceState);
        this.mRootView = inflater.inflate(R.layout.nowplaying_header_page, container, false);
        PlaybackClient.getInstance(getContext()).registerListener(this.mPlaybackStateListener);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.google.android.music.nowplaying.DRAWER_STATE_CHANGED_ACTION");
        LocalBroadcastManager.getInstance(getActivity()).registerReceiver(this.mNowPlayingDrawerListener, intentFilter);
        Bundle arguments = getArguments();
        this.mQueuePosition = arguments.getInt("position");
        this.mTitle = arguments.getString("title");
        this.mArtistName = arguments.getString("artistName");
        this.mAlbumId = arguments.getLong("albumId");
        this.mArtUrl = arguments.getString("artUrl");
        this.mTrackMetajamId = arguments.getString("trackMetajamId");
        if (Feature.get().isYouTubeContentAvailableAndNotCasting(getActivity())) {
            this.mVideoId = arguments.getString("videoId");
            if (getPreferences().isMediaRouteSupportEnabled()) {
                this.mMediaRouter = MediaRouterWrapper.getInstance().getMediaRouter(getActivity());
                MediaRouteSelector mediaRouteSelector = CastUtils.getMediaRouteSelector(getActivity());
                this.mMediaRouteSelector = mediaRouteSelector;
                this.mMediaRouter.addCallback(mediaRouteSelector, this.mMediaRouteCallback, 4);
            }
        }
        initializeView();
        updateTrackInfo();
        TrackQualityHelper.startUhqTask(getContext(), arguments.getLong("sourceId"), arguments.getBoolean("isSideLoaded"), this);
        this.mAlbumSmall.bind(NowPlayingUtils.createNowPlayingArtDocument(this.mTrackMetajamId, this.mAlbumId, this.mArtUrl), ArtType.PLAY_CARD);
        return this.mRootView;
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onStart() {
        super.onStart();
        updateMetadataMarquee();
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        MediaRouter mediaRouter = this.mMediaRouter;
        if (mediaRouter != null) {
            mediaRouter.addCallback(this.mMediaRouteSelector, this.mMediaRouteCallback);
        }
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        MediaRouter mediaRouter = this.mMediaRouter;
        if (mediaRouter != null) {
            mediaRouter.removeCallback(this.mMediaRouteCallback);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroyView() {
        PlaybackClient.getInstance(getContext()).unregisterListener(this.mPlaybackStateListener);
        LocalBroadcastManager.getInstance(getActivity()).unregisterReceiver(this.mNowPlayingDrawerListener);
        this.mAlbumSmall.reset();
        super.onDestroyView();
    }

    private void initializeView() {
        this.mAlbumSmall = (SimpleArtView) findViewById(R.id.album_small);
        this.mNotAvailableOverlay = findViewById(R.id.overlay);
        this.mTrackNameView = (MarqueeTextView) findViewById(R.id.trackname);
        this.mArtistNameView = (TextView) findViewById(R.id.artistname);
        this.mBufferingProgress = (ProgressBar) findViewById(R.id.loading_progress);
        this.mVideoIcon = (ImageView) findViewById(R.id.youtube_tiny_icon);
        this.mMetadataView = findViewById(R.id.header_metadata);
        this.mUhqView = (ImageView) findViewById(R.id.uhq);
        this.mMetadataView.setOnClickListener(this);
    }

    private View findViewById(int id) {
        return this.mRootView.findViewById(id);
    }

    private void updateTrackInfo() {
        this.mTrackNameView.setText(this.mTitle);
        this.mArtistNameView.setText(this.mArtistName);
        updateVideoIcon(shouldShowVideoIcon());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateVideoIcon(boolean isAvailable) {
        ImageView imageView = this.mVideoIcon;
        if (imageView != null) {
            imageView.setVisibility(isAvailable ? 0 : 8);
        }
    }

    private boolean shouldShowVideoIcon() {
        boolean z = !TextUtils.isEmpty(this.mVideoId);
        MediaRouter mediaRouter = this.mMediaRouter;
        if (mediaRouter != null) {
            return z && CastUtils.isSystemRoute(mediaRouter, mediaRouter.getSelectedRoute());
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateMetadataMarquee() {
        if (this.mTrackNameView == null) {
            return;
        }
        ExpandingScrollView bottomDrawer = getBottomDrawer();
        boolean z = true;
        this.mTrackNameView.doMarquee(((bottomDrawer != null && bottomDrawer.getExpandingState() == ExpandingScrollView.ExpandingState.FULLY_EXPANDED) && this.mIsCurrentlySelected) ? false : false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        Intent intent = new Intent();
        intent.setAction("com.google.android.music.nowplaying.HEADER_CLICKED");
        LocalBroadcastManager.getInstance(getActivity()).sendBroadcast(intent);
    }

    @Override // com.google.android.music.ui.NowPlayingBaseHeaderPageFragment
    public void setIsCurrentlySelected(boolean isCurrentlyPlaying) {
        this.mIsCurrentlySelected = isCurrentlyPlaying;
        updateMetadataMarquee();
    }

    @Override // com.google.android.music.utils.TrackQualityHelper.TrackQualityTaskListener
    public void onUhqTaskCompleted(boolean isUhq) {
        this.mUhqView.setVisibility(isUhq ? 0 : 8);
    }
}
