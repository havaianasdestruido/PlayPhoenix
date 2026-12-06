package com.google.android.music.ui.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.google.android.music.Feature;
import com.google.android.music.R;
import com.google.android.music.activitymanagement.KeepOnManager;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.SongList;

/* loaded from: classes2.dex */
public class KeepOnStateBadgeView extends RelativeLayout {
    private View mDownloadCompleteIcon;
    private View mDownloadingIcon;
    private KeepOnManager.ItemState mItemState;
    private KeepOnManager.ItemStateChangedListener mItemStateChangedListener;
    private KeepOnManager mKeepOnManager;
    private ProgressBar mProgressBar;
    private SongList mSongList;

    public KeepOnStateBadgeView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public KeepOnStateBadgeView(Context context, AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, KeepOnManager.getInstance(context));
    }

    KeepOnStateBadgeView(Context context, AttributeSet attrs, int defStyleAttr, KeepOnManager keepOnManager) {
        super(context, attrs, defStyleAttr);
        inflate(context, R.layout.keep_on_state_badge, this);
        this.mDownloadingIcon = findViewById(R.id.downloading_icon);
        this.mDownloadCompleteIcon = findViewById(R.id.download_complete_icon);
        this.mProgressBar = (ProgressBar) findViewById(R.id.download_progress_bar);
        this.mKeepOnManager = keepOnManager;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mItemStateChangedListener == null) {
            KeepOnManager.ItemStateChangedListener itemStateChangedListener = new KeepOnManager.ItemStateChangedListener() { // from class: com.google.android.music.ui.common.KeepOnStateBadgeView.1
                @Override // com.google.android.music.activitymanagement.KeepOnManager.ItemStateChangedListener
                public void allItemStateInvalidated() {
                    KeepOnStateBadgeView.this.queryItemState();
                }
            };
            this.mItemStateChangedListener = itemStateChangedListener;
            this.mKeepOnManager.registerItemStateChangedListener(itemStateChangedListener);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        KeepOnManager.ItemStateChangedListener itemStateChangedListener = this.mItemStateChangedListener;
        if (itemStateChangedListener != null) {
            this.mKeepOnManager.unregisterItemStateChangedListener(itemStateChangedListener);
            this.mItemStateChangedListener = null;
        }
    }

    void setItemState(KeepOnManager.ItemState itemState) {
        this.mItemState = itemState;
        boolean isPinned = itemState.getIsPinned();
        setVisibility(isPinned ? 0 : 8);
        if (!isPinned) {
            return;
        }
        boolean isFullyDownloaded = this.mItemState.isFullyDownloaded();
        this.mDownloadingIcon.setVisibility(isFullyDownloaded ? 8 : 0);
        this.mDownloadCompleteIcon.setVisibility(isFullyDownloaded ? 0 : 8);
        this.mProgressBar.setProgress((int) Math.max(10.0f, itemState.getDownloadFraction() * 100.0f));
        if (isFullyDownloaded) {
            setContentDescription(getContext().getString(R.string.accessibility_downloaded));
            setImportantForAccessibility(1);
            return;
        }
        setContentDescription("");
        setImportantForAccessibility(2);
    }

    public void setSongList(SongList songList) {
        SongList songList2 = this.mSongList;
        if (songList2 != songList) {
            if (songList2 != null && songList2.equals(songList)) {
                return;
            }
            setVisibility(8);
            this.mSongList = songList;
            queryItemState();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void queryItemState() {
        SongList songList;
        if (Feature.get().isDownloadForOfflineUseAvailable(getContext()) && (songList = this.mSongList) != null && songList.supportsOfflineCaching(getContext())) {
            this.mKeepOnManager.queryItemStateForSongList(this.mSongList, new ItemStateCallback());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class ItemStateCallback implements KeepOnManager.QueryItemStateCallback {
        private ItemStateCallback() {
        }

        @Override // com.google.android.music.activitymanagement.KeepOnManager.QueryItemStateCallback
        public void onSuccess(SongList songList, KeepOnManager.ItemState itemState) {
            if (songList != KeepOnStateBadgeView.this.mSongList) {
                Log.w("KeepOnBadgeView", String.format("Ignoring ItemStateCallback for %s.  Event was associated with a previously bound SongList", songList));
            } else {
                KeepOnStateBadgeView.this.setItemState(itemState);
            }
        }

        @Override // com.google.android.music.activitymanagement.KeepOnManager.QueryItemStateCallback
        public void onError(Throwable throwable) {
        }
    }
}
