package com.google.android.music.ui;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.music.R;
import com.google.android.music.document.Document;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.medialist.CaqPlayQueueSongList;
import com.google.android.music.medialist.MediaList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.net.NetworkPolicyMonitor;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.playback2.client.PlaybackState;
import com.google.android.music.projection.Projection;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.ui.BaseTrackListView;
import com.google.android.music.ui.art.SimpleArtView;
import com.google.android.music.ui.common.CircularProgressView;
import com.google.android.music.ui.common.KeepOnStateBadgeView;
import com.google.android.music.ui.common.MediaListCursorAdapter;
import com.google.android.music.ui.common.PlayingIndicator;
import com.google.android.music.ui.common.StatefulShadowTextView;
import com.google.android.music.ui.utils.ViewUtils;
import com.google.android.music.utils.ConfigUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async.AsyncRunner;
import com.google.android.music.utils.async.AsyncWorkers;

/* loaded from: classes2.dex */
public abstract class PlayableObjectListAdapter extends MediaListCursorAdapter {
    private BaseTrackListView.OnContentChangedCallback mCallback;
    private Boolean mCanShowPlayIndicator;
    protected ContentIdentifier mCurrentAudioId;
    protected int mCurrentPlayPosition;
    protected String mCurrentTrackMetajamId;
    protected boolean mEditMode;
    protected String mHighlightTrackMetajamId;
    protected long mHighlightTrackSongId;
    protected boolean mIsContainerCurrentlyPlaying;
    private boolean mIsInInfiniteMix;
    private final NetworkPolicyMonitor mNetworkPolicyMonitor;
    private int mRemovedItemsCount;
    protected boolean mShowAlbumArt;
    protected boolean mShowTrackArtist;
    protected SongList mSongList;
    private SparseIntArray mTempRowMapping;
    protected String mUnknownAlbum;
    protected String mUnknownArtist;

    protected abstract Projection getProjectionObject();

    protected abstract boolean isCurrentlyPlaying(Cursor cursor);

    protected abstract Document newDocumentFromCursor(Cursor cursor);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class ViewHolder {
        View content;
        View contextMenu;
        Document document;
        StatefulShadowTextView duration;
        View explicitIcon;
        boolean hasRemote;
        SimpleArtView icon;
        View infoButton;
        boolean isAvailable;
        KeepOnStateBadgeView keepon;
        View notAvailableOverlay;
        View overlay;
        PlayingIndicator playIndicator;
        CircularProgressView progressView;
        View root;
        StatefulShadowTextView subtitle;
        StatefulShadowTextView subtitleDurationSeparator;
        StatefulShadowTextView title;
        StatefulShadowTextView trackNumber;

        ViewHolder() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void fadeView(float alpha) {
            if (this.overlay != null) {
                if (Math.abs(alpha - 1.0f) < 0.01f) {
                    this.overlay.setBackgroundDrawable(null);
                    return;
                }
                this.overlay.setBackgroundDrawable(new ColorDrawable(Color.argb(Math.round((1.0f - alpha) * 255.0f), 255, 255, 255)));
                return;
            }
            this.root.setAlpha(alpha);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void fadeViewForPosition(int size, int viewPosition, int numToFade) {
            View view = this.overlay;
            if (view != null) {
                ViewUtils.fadeOverlayViewForPosition(view, size, viewPosition, numToFade);
            } else {
                ViewUtils.fadeViewForPosition(this.root, size, viewPosition, numToFade);
            }
        }
    }

    protected View.OnClickListener getContextClickListener() {
        return null;
    }

    protected View.OnClickListener getInfoClickListener() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PlayableObjectListAdapter(MusicFragment musicFragment, int layout, MediaList medialist, Cursor cursor, NetworkPolicyMonitor networkPolicyMonitor) {
        super(musicFragment, layout, cursor);
        this.mCanShowPlayIndicator = null;
        this.mCurrentPlayPosition = -1;
        this.mShowTrackArtist = false;
        this.mEditMode = false;
        this.mTempRowMapping = new SparseIntArray();
        this.mRemovedItemsCount = 0;
        this.mHighlightTrackSongId = -1L;
        this.mHighlightTrackMetajamId = null;
        init(medialist);
        getColumnIndices(cursor);
        this.mNetworkPolicyMonitor = networkPolicyMonitor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PlayableObjectListAdapter(MusicFragment musicFragment, int layout, MediaList medialist, NetworkPolicyMonitor networkPolicyMonitor) {
        super(musicFragment, layout);
        this.mCanShowPlayIndicator = null;
        this.mCurrentPlayPosition = -1;
        this.mShowTrackArtist = false;
        this.mEditMode = false;
        this.mTempRowMapping = new SparseIntArray();
        this.mRemovedItemsCount = 0;
        this.mHighlightTrackSongId = -1L;
        this.mHighlightTrackMetajamId = null;
        init(medialist);
        this.mNetworkPolicyMonitor = networkPolicyMonitor;
    }

    private void init(MediaList medialist) {
        this.mShowAlbumArt = medialist.supportsArt();
        this.mSongList = medialist instanceof SongList ? (SongList) medialist : null;
        Context context = getContext();
        this.mUnknownArtist = context.getString(R.string.unknown_artist_name);
        this.mUnknownAlbum = context.getString(R.string.unknown_album_name);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void enablePlaybackIndicator() {
        Boolean bool = this.mCanShowPlayIndicator;
        if (bool == null || !bool.booleanValue()) {
            this.mCanShowPlayIndicator = true;
            notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void disablePlaybackIndicator() {
        Boolean bool = this.mCanShowPlayIndicator;
        if (bool == null || bool.booleanValue()) {
            this.mCanShowPlayIndicator = false;
            notifyDataSetChanged();
        }
    }

    boolean canShowPlaybackIndicator() {
        Boolean bool = this.mCanShowPlayIndicator;
        return bool == null || bool.booleanValue();
    }

    protected void getColumnIndices(Cursor cursor) {
        getProjectionObject().mapCursorIndices(cursor);
    }

    @Override // androidx.cursoradapter.widget.ResourceCursorAdapter, androidx.cursoradapter.widget.CursorAdapter
    public View newView(Context context, Cursor cursor, ViewGroup parent) {
        View newView = super.newView(context, cursor, parent);
        ViewHolder viewHolder = new ViewHolder();
        viewHolder.root = newView;
        newView.setTag(viewHolder);
        viewHolder.content = newView.findViewById(R.id.content);
        viewHolder.document = new Document();
        viewHolder.title = (StatefulShadowTextView) newView.findViewById(R.id.li_title);
        viewHolder.subtitle = (StatefulShadowTextView) newView.findViewById(R.id.li_subtitle);
        viewHolder.duration = (StatefulShadowTextView) newView.findViewById(R.id.li_duration);
        viewHolder.subtitleDurationSeparator = (StatefulShadowTextView) newView.findViewById(R.id.subtitle_duration_separator);
        viewHolder.contextMenu = newView.findViewById(R.id.list_context_menu);
        if (viewHolder.contextMenu != null) {
            viewHolder.contextMenu.setOnClickListener(getContextClickListener());
            viewHolder.contextMenu.setTag(viewHolder);
        }
        viewHolder.infoButton = newView.findViewById(R.id.info_button);
        if (viewHolder.infoButton != null) {
            viewHolder.infoButton.setOnClickListener(getInfoClickListener());
            viewHolder.infoButton.setTag(viewHolder);
        }
        viewHolder.icon = (SimpleArtView) newView.findViewById(R.id.icon);
        viewHolder.notAvailableOverlay = newView.findViewById(R.id.overlay);
        viewHolder.playIndicator = (PlayingIndicator) newView.findViewById(R.id.play_indicator);
        viewHolder.progressView = (CircularProgressView) newView.findViewById(R.id.progress_indicator);
        viewHolder.trackNumber = (StatefulShadowTextView) newView.findViewById(R.id.track_number);
        viewHolder.overlay = newView.findViewById(R.id.fade_overlay);
        viewHolder.explicitIcon = newView.findViewById(R.id.li_explicit_icon);
        viewHolder.keepon = (KeepOnStateBadgeView) newView.findViewById(R.id.li_keepon);
        return newView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isUnownedContentFadeable(Document doc) {
        return ConfigUtils.isWoodstockUser() && doc.isNautilus();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void updateViews(final ViewHolder vh, final Cursor cursor) {
        updateViews(this.mIsContainerCurrentlyPlaying && isCurrentlyPlaying(cursor), vh, cursor);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void updateViews(boolean isThisItemPlaying, ViewHolder vh, Cursor cursor) {
        boolean z = true;
        if (isThisItemPlaying) {
            vh.title.setTypeface(null, 1);
        } else {
            vh.title.setTypeface(null, 0);
        }
        if (vh.playIndicator == null) {
            z = false;
        } else {
            z = (isThisItemPlaying && canShowPlaybackIndicator()) ? false : false;
            vh.playIndicator.setVisibility(z ? 0 : 8);
            if (vh.progressView != null) {
                vh.progressView.setVisibility(z ? 8 : 0);
            }
        }
        int i = z ? 8 : 0;
        if (vh.trackNumber != null) {
            vh.trackNumber.setVisibility(i);
        }
        if (vh.icon != null) {
            vh.icon.setVisibility(i);
        }
    }

    @Override // com.google.android.music.ui.common.MediaListCursorAdapter, androidx.cursoradapter.widget.CursorAdapter, android.widget.Adapter
    public int getCount() {
        if (!hasValidCursor()) {
            return 0;
        }
        return super.getCount() - this.mRemovedItemsCount;
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, android.widget.Adapter
    public Object getItem(int position) {
        return super.getItem(this.mTempRowMapping.get(position, position));
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, android.widget.Adapter
    public long getItemId(int position) {
        return super.getItemId(this.mTempRowMapping.get(position, position));
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int position, View convertView, ViewGroup parent) {
        return super.getDropDownView(this.mTempRowMapping.get(position, position), convertView, parent);
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        return super.getView(this.mTempRowMapping.get(position, position), convertView, parent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getCurrentPlayPosition() {
        return this.mCurrentPlayPosition;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void resetTempState() {
        this.mTempRowMapping.clear();
        this.mRemovedItemsCount = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void updatePlaybackState() {
        if (!isActivityValid()) {
            return;
        }
        final Context applicationContext = getContext().getApplicationContext();
        final SongList songList = this.mSongList;
        if (songList == null) {
            return;
        }
        AsyncWorkers.runAsyncWithCallback(AsyncWorkers.getUIBackgroundWorker(), new AsyncRunner() { // from class: com.google.android.music.ui.PlayableObjectListAdapter.1
            private volatile ContentIdentifier mTmpAudioId;
            private volatile boolean mTmpIsInfiniteMix;
            private volatile boolean mTmpIsPlaying;
            private volatile int mTmpPosition = -1;
            private volatile String mTmpTrackMetajamId;

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void backgroundTask() {
                boolean z = false;
                this.mTmpIsInfiniteMix = false;
                SongList songList2 = songList;
                if (songList2 instanceof CaqPlayQueueSongList) {
                    this.mTmpIsInfiniteMix = PlaybackClient.getInstance(PlayableObjectListAdapter.this.mContext).getPlaybackState().isRadio;
                    this.mTmpIsPlaying = true;
                } else {
                    ContainerDescriptor containerDescriptor = songList2.getContainerDescriptor(applicationContext);
                    PlaybackState playbackState = PlaybackClient.getInstance(PlayableObjectListAdapter.this.mContext).getPlaybackState();
                    ContainerDescriptor containerDescriptor2 = playbackState.containerDescriptor;
                    this.mTmpTrackMetajamId = playbackState.metajamId;
                    if (containerDescriptor != null && containerDescriptor.equals(containerDescriptor2)) {
                        z = true;
                    }
                    this.mTmpIsPlaying = z;
                }
                if (this.mTmpIsPlaying) {
                    this.mTmpPosition = PlaybackClient.getInstance(PlayableObjectListAdapter.this.mContext).getPlaybackState().queuePosition;
                } else {
                    this.mTmpPosition = -1;
                }
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void taskCompleted() {
                if (!songList.equals(PlayableObjectListAdapter.this.mSongList) || !PlayableObjectListAdapter.this.isActivityValid()) {
                    return;
                }
                PlayableObjectListAdapter.this.mIsInInfiniteMix = this.mTmpIsInfiniteMix;
                PlayableObjectListAdapter.this.mIsContainerCurrentlyPlaying = this.mTmpIsPlaying;
                PlayableObjectListAdapter.this.mCurrentPlayPosition = this.mTmpPosition;
                PlayableObjectListAdapter.this.mCurrentAudioId = this.mTmpAudioId;
                PlayableObjectListAdapter.this.mCurrentTrackMetajamId = this.mTmpTrackMetajamId;
                if (PlayableObjectListAdapter.this.mTempRowMapping.size() == 0) {
                    PlayableObjectListAdapter.this.notifyDataSetChanged();
                }
            }
        });
    }

    @Override // com.google.android.music.ui.common.MediaListCursorAdapter, androidx.cursoradapter.widget.CursorAdapter, androidx.cursoradapter.widget.CursorFilter.CursorFilterClient
    public void changeCursor(Cursor cursor) {
        super.changeCursor(cursor);
    }

    @Override // com.google.android.music.ui.common.MediaListCursorAdapter, androidx.cursoradapter.widget.SimpleCursorAdapter, androidx.cursoradapter.widget.CursorAdapter
    public Cursor swapCursor(Cursor cursor) {
        resetTempState();
        updatePlaybackState();
        if (cursor != null) {
            getColumnIndices(cursor);
        }
        return super.swapCursor(cursor);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.cursoradapter.widget.CursorAdapter
    public void onContentChanged() {
        resetTempState();
        updatePlaybackState();
        if (this.mCursor != null) {
            getColumnIndices(this.mCursor);
        }
        super.onContentChanged();
        BaseTrackListView.OnContentChangedCallback onContentChangedCallback = this.mCallback;
        if (onContentChangedCallback != null) {
            onContentChangedCallback.onContentChanged();
        }
    }

    @Override // com.google.android.music.ui.common.MediaListCursorAdapter
    protected void bindViewToLoadingItem(View view, Context context) {
        ViewHolder viewHolder = (ViewHolder) view.getTag();
        if (viewHolder.content != null) {
            viewHolder.content.setVisibility(4);
            view.setBackgroundColor(context.getResources().getColor(R.color.material_container_bg));
        }
    }

    public void setSongList(SongList songlist) {
        this.mSongList = songlist;
        this.mIsContainerCurrentlyPlaying = false;
        notifyDataSetChanged();
    }

    public void showTrackArtist(boolean show) {
        if (this.mCursor != null && !this.mCursor.isClosed() && this.mShowTrackArtist != show) {
            this.mShowTrackArtist = show;
            notifyDataSetChanged();
            return;
        }
        this.mShowTrackArtist = show;
    }

    public void showAlbumArt(boolean show) {
        if (this.mCursor != null && !this.mCursor.isClosed() && show != this.mShowAlbumArt) {
            this.mShowAlbumArt = show;
            notifyDataSetChanged();
            return;
        }
        this.mShowAlbumArt = show;
    }

    public void moveItemTemp(int from, int to) {
        if (from != to) {
            int i = this.mTempRowMapping.get(from, from);
            if (from > to) {
                while (from > to) {
                    SparseIntArray sparseIntArray = this.mTempRowMapping;
                    int i2 = from - 1;
                    sparseIntArray.put(from, sparseIntArray.get(i2, i2));
                    from--;
                }
            } else {
                while (from < to) {
                    SparseIntArray sparseIntArray2 = this.mTempRowMapping;
                    int i3 = from + 1;
                    sparseIntArray2.put(from, sparseIntArray2.get(i3, i3));
                    from = i3;
                }
            }
            this.mTempRowMapping.put(to, i);
        }
    }

    public void removeItemTemp(int position) {
        this.mRemovedItemsCount++;
        int count = getCount();
        while (position < count) {
            SparseIntArray sparseIntArray = this.mTempRowMapping;
            int i = position + 1;
            sparseIntArray.put(position, sparseIntArray.get(i, i));
            position = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getItemTempPosition(int position) {
        return this.mTempRowMapping.get(position, position);
    }

    public void setEditMode(boolean editmode) {
        this.mEditMode = editmode;
    }

    public void setOnContentChangedCallback(BaseTrackListView.OnContentChangedCallback cb) {
        this.mCallback = cb;
    }

    public Document getDocument(int position) {
        MusicUtils.assertUiThread();
        Document document = new Document();
        if (position < 0 || position > getCount()) {
            Log.w("MusicPOListAdapter", String.format("Position out of range. pos=%d, count=%d", Integer.valueOf(position), Integer.valueOf(getCount())));
            return document;
        }
        Cursor cursor = getCursor();
        if (cursor != null && !cursor.isClosed() && MusicUtils.hasCount(cursor)) {
            int position2 = cursor.getPosition();
            if (cursor.moveToPosition(position)) {
                document = newDocumentFromCursor(cursor);
            }
            if (!cursor.moveToPosition(position2)) {
                StringBuilder sb = new StringBuilder(66);
                sb.append("Failed to restore the cursor to the original position: ");
                sb.append(position2);
                Log.w("MusicPOListAdapter", sb.toString());
            }
        }
        return document;
    }

    public void setHighlightTrack(long highlightTrackSongId) {
        this.mHighlightTrackSongId = highlightTrackSongId;
    }

    public void setHighlightTrack(String highlightTrackMetajamId) {
        this.mHighlightTrackMetajamId = highlightTrackMetajamId;
    }

    public void clearHighlight() {
        this.mHighlightTrackSongId = -1L;
        this.mHighlightTrackMetajamId = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public NetworkPolicyMonitor getNetworkPolicyMonitor() {
        return this.mNetworkPolicyMonitor;
    }
}
