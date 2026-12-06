package com.google.android.music.ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.google.android.music.R;
import com.google.android.music.art.ArtType;
import com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver;
import com.google.android.music.ui.art.SimpleArtView;
import com.google.android.music.ui.common.MarqueeTextView;
import com.google.android.music.utils.NowPlayingUtils;

/* loaded from: classes2.dex */
public class NowPlayingTabletHeaderView extends RelativeLayout implements View.OnClickListener {
    private SimpleArtView mAlbumSmall;
    private TextView mArtistNameView;
    private ProgressBar mBufferingProgress;
    private int mClosedWidth;
    private boolean mIsClosed;
    private View mMetadataView;
    private View mNotAvailableOverlay;
    private int mOpenHeaderRightPadding;
    private BroadcastReceiver mStatusListener;
    private MarqueeTextView mTrackNameView;
    private ImageView mVideoIcon;

    public NowPlayingTabletHeaderView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mClosedWidth = -2;
        this.mIsClosed = false;
        this.mStatusListener = new LifecycleLoggedBroadcastReceiver() { // from class: com.google.android.music.ui.NowPlayingTabletHeaderView.1
            @Override // com.google.android.music.lifecycle.LifecycleLoggedBroadcastReceiver, android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                super.onReceive(context2, intent);
                NowPlayingTabletHeaderView.this.updateStreaming(intent.getBooleanExtra("inErrorState", false), intent.getBooleanExtra("streaming", false), intent.getBooleanExtra("preparing", false));
            }
        };
        View.inflate(context, R.layout.nowplaying_header_view, this);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.android.music.playstatechanged");
        intentFilter.addAction("com.android.music.metachanged");
        intentFilter.addAction("com.android.music.asyncopencomplete");
        intentFilter.addAction("com.android.music.asyncopenstart");
        intentFilter.addAction("com.android.music.playbackfailed");
        context.registerReceiver(this.mStatusListener, intentFilter);
        this.mOpenHeaderRightPadding = getResources().getDimensionPixelSize(R.dimen.nowplaying_screen_header_title_right_padding);
        initializeView();
    }

    private void initializeView() {
        this.mAlbumSmall = (SimpleArtView) findViewById(R.id.album_small);
        this.mNotAvailableOverlay = findViewById(R.id.overlay);
        this.mTrackNameView = (MarqueeTextView) findViewById(R.id.trackname);
        this.mArtistNameView = (TextView) findViewById(R.id.artistname);
        this.mBufferingProgress = (ProgressBar) findViewById(R.id.loading_progress);
        this.mVideoIcon = (ImageView) findViewById(R.id.youtube_tiny_icon);
        this.mMetadataView = findViewById(R.id.header_metadata);
        setOnClickListener(this);
        this.mMetadataView.setOnClickListener(this);
    }

    public void updateView(String title, String artistName, Long albumId, String artUrl, String videoId, String trackMetajamId) {
        this.mAlbumSmall.bind(NowPlayingUtils.createNowPlayingArtDocument(trackMetajamId, albumId.longValue(), artUrl), ArtType.PLAY_CARD);
        this.mTrackNameView.setText(title);
        this.mArtistNameView.setText(artistName);
        ImageView imageView = this.mVideoIcon;
        if (imageView != null) {
            imageView.setVisibility(TextUtils.isEmpty(videoId) ? 8 : 0);
        }
    }

    public void onDestroyView() {
        getContext().unregisterReceiver(this.mStatusListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateStreaming(boolean isInErrorState, boolean isStreaming, boolean isPreparing) {
        if (isInErrorState) {
            this.mNotAvailableOverlay.setVisibility(0);
            this.mBufferingProgress.setVisibility(8);
        } else if (!isPreparing || !isStreaming) {
            this.mNotAvailableOverlay.setVisibility(8);
            this.mBufferingProgress.setVisibility(8);
        } else {
            this.mNotAvailableOverlay.setVisibility(0);
            this.mBufferingProgress.setVisibility(0);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        Intent intent = new Intent();
        intent.setAction("com.google.android.music.nowplaying.HEADER_CLICKED");
        LocalBroadcastManager.getInstance(getContext()).sendBroadcast(intent);
    }

    public void setMetadataViewWidth(int width) {
        if (width == -2 || width == -1 || width == -1) {
            this.mClosedWidth = width;
        } else {
            this.mClosedWidth = (int) (width * 0.3f);
        }
        updateWidth();
    }

    public void setIsClosed(boolean closed) {
        this.mIsClosed = closed;
        this.mMetadataView.setNextFocusRightId(closed ? R.id.prev : R.id.queue_switcher);
        this.mMetadataView.setNextFocusDownId(closed ? -1 : R.id.pause);
        updateWidth();
        this.mTrackNameView.doMarquee(!closed);
    }

    private void updateWidth() {
        ViewGroup.LayoutParams layoutParams = this.mMetadataView.getLayoutParams();
        layoutParams.width = this.mIsClosed ? this.mClosedWidth : -2;
        this.mMetadataView.setLayoutParams(layoutParams);
        this.mMetadataView.setPadding(0, 0, this.mIsClosed ? 0 : this.mOpenHeaderRightPadding, 0);
    }
}
