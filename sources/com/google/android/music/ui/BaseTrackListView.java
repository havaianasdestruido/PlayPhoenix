package com.google.android.music.ui;

import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.os.Build;
import android.support.v4.app.FragmentActivity;
import android.support.v4.view.ViewCompat;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Toast;
import com.google.android.gsf.Gservices;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.document.Document;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.CaqPlayQueueSongList;
import com.google.android.music.medialist.MediaList;
import com.google.android.music.medialist.PlaylistSongList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.playback2.client.PlaybackState;
import com.google.android.music.playback2.client.PlaybackStateListener;
import com.google.android.music.ui.PlayableObjectListAdapter;
import com.google.android.music.ui.dialogs.UndoDialog;
import com.google.android.music.ui.utils.UpsellDialogUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async.AsyncRunner;
import com.google.common.base.Preconditions;
import com.mobeta.android.dslv.DragSortController;
import com.mobeta.android.dslv.DragSortListView;
import java.lang.reflect.Field;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public class BaseTrackListView extends DragSortListView {
    private int mAbsoluteY;
    private PlayableObjectListAdapter mAdapter;
    private final AtomicBoolean mDestroyed;
    private final CustomDSController mDragSortController;
    private boolean mEditable;
    private DragSortListView.DropListener mOnDrop;
    private DragSortListView.RemoveListener mOnRemove;
    private UndoDialog.UndoClickListener mOnUndoClick;
    private PlaybackStateListener mPlaybackStateListener;
    private int mPositionToCenter;
    private boolean mScrollToNowPlaying;
    private SongList mSongList;
    private UndoDialog mUndoDialog;
    private boolean mUndoEnabled;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public interface OnContentChangedCallback {
        void onContentChanged();
    }

    public BaseTrackListView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mAbsoluteY = -1;
        this.mOnDrop = new DragSortListView.DropListener() { // from class: com.google.android.music.ui.BaseTrackListView.1
            @Override // com.mobeta.android.dslv.DragSortListView.DropListener
            public void drop(int from, int to) {
                Cursor cursor;
                if (BaseTrackListView.this.mAdapter != null && (cursor = BaseTrackListView.this.mAdapter.getCursor()) != null) {
                    BaseTrackListView.this.mAdapter.moveItemTemp(from, to);
                    BaseTrackListView.this.invalidateViews();
                    if (!(cursor instanceof MediaList.MediaCursor)) {
                        if (BaseTrackListView.this.mSongList instanceof CaqPlayQueueSongList) {
                            MusicUtils.moveQueueItem(BaseTrackListView.this.getContext(), from, to);
                            return;
                        } else {
                            MusicUtils.movePlaylistItem(BaseTrackListView.this.getContext(), cursor, (PlaylistSongList) BaseTrackListView.this.mSongList, from, to);
                            return;
                        }
                    }
                    ((MediaList.MediaCursor) cursor).moveItem(from, to);
                }
            }
        };
        this.mOnRemove = new DragSortListView.RemoveListener() { // from class: com.google.android.music.ui.BaseTrackListView.2
            @Override // com.mobeta.android.dslv.DragSortListView.RemoveListener
            public void remove(int position) {
                Cursor cursor;
                if (BaseTrackListView.this.mAdapter != null && (cursor = BaseTrackListView.this.mAdapter.getCursor()) != null) {
                    int columnIndexOrThrow = cursor.getColumnIndexOrThrow("_id");
                    if (!cursor.moveToPosition(BaseTrackListView.this.mAdapter.getItemTempPosition(position))) {
                        int count = cursor.getCount();
                        StringBuilder sb = new StringBuilder(84);
                        sb.append("Failed to move item. Invalid \"remove\" position: ");
                        sb.append(position);
                        sb.append(". Cursor size:");
                        sb.append(count);
                        Log.e("BaseTrackListView", sb.toString());
                    }
                    long j = cursor.getLong(columnIndexOrThrow);
                    BaseTrackListView.this.mAdapter.removeItemTemp(position);
                    BaseTrackListView.this.invalidateViews();
                    if (BaseTrackListView.this.mUndoEnabled) {
                        BaseTrackListView.this.mUndoDialog.show(j);
                    } else {
                        MusicUtils.performDelete(Long.valueOf(j), true, BaseTrackListView.this.mSongList, BaseTrackListView.this.getContext());
                    }
                }
            }
        };
        this.mOnUndoClick = new UndoDialog.UndoClickListener() { // from class: com.google.android.music.ui.BaseTrackListView.3
            @Override // com.google.android.music.ui.dialogs.UndoDialog.UndoClickListener
            public void undoClicked() {
                BaseTrackListView.this.mAdapter.resetTempState();
                BaseTrackListView.this.invalidateViews();
            }
        };
        this.mPositionToCenter = -1;
        this.mDestroyed = new AtomicBoolean();
        setDragEnabled(false);
        setVerticalFadingEdgeEnabled(false);
        setFastScrollEnabled(true);
        if (!isInEditMode()) {
            this.mUndoDialog = new UndoDialog(this.mOnUndoClick, context);
        }
        CustomDSController customDSController = new CustomDSController(this, this.mUndoDialog, context);
        this.mDragSortController = customDSController;
        setFloatViewManager(customDSController);
        setOnTouchListener(this.mDragSortController);
        this.mUndoEnabled = Gservices.getBoolean(context.getContentResolver(), "music_enable_undo_removal", true);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mPlaybackStateListener = new PlaybackStateListener() { // from class: com.google.android.music.ui.BaseTrackListView.4
            @Override // com.google.android.music.playback2.client.PlaybackStateListener
            public void onPlaybackStateChanged(PlaybackState playbackState) {
                if (BaseTrackListView.this.mAdapter != null) {
                    BaseTrackListView.this.mAdapter.updatePlaybackState();
                }
            }

            @Override // com.google.android.music.playback2.client.PlaybackStateListener
            public void onTrackChanged(PlaybackState playbackState) {
                if (BaseTrackListView.this.mAdapter != null) {
                    BaseTrackListView.this.mAdapter.updatePlaybackState();
                }
            }

            @Override // com.google.android.music.playback2.client.PlaybackStateListener
            public void onQueueChanged() {
                if (BaseTrackListView.this.mAdapter != null) {
                    BaseTrackListView.this.mAdapter.updatePlaybackState();
                }
            }
        };
        PlaybackClient.getInstance(getContext()).registerListener(this.mPlaybackStateListener);
        PlayableObjectListAdapter playableObjectListAdapter = this.mAdapter;
        if (playableObjectListAdapter != null) {
            playableObjectListAdapter.updatePlaybackState();
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.mUndoDialog.dismiss();
        if (this.mPlaybackStateListener != null) {
            PlaybackClient.getInstance(getContext()).unregisterListener(this.mPlaybackStateListener);
        }
        super.onDetachedFromWindow();
    }

    @Override // com.mobeta.android.dslv.DragSortListView, android.widget.AdapterView
    public void setAdapter(ListAdapter adapter) {
        super.setAdapter(adapter);
        if (adapter == null) {
            this.mAdapter = null;
            return;
        }
        PlayableObjectListAdapter findPlayableObjectListAdapter = findPlayableObjectListAdapter(adapter);
        this.mAdapter = findPlayableObjectListAdapter;
        if (findPlayableObjectListAdapter == null) {
            throw new IllegalArgumentException("The adapter must be a PlayableObjectListAdapter");
        }
        findPlayableObjectListAdapter.setOnContentChangedCallback(new OnContentChangedCallback() { // from class: com.google.android.music.ui.BaseTrackListView.5
            @Override // com.google.android.music.ui.BaseTrackListView.OnContentChangedCallback
            public void onContentChanged() {
                BaseTrackListView.this.doScroll();
            }
        });
    }

    public void scrollToNowPlaying() {
        this.mScrollToNowPlaying = true;
        doScroll();
    }

    public void scrollToPositionAsCentered(int positionToCenter) {
        this.mPositionToCenter = positionToCenter;
        doScroll();
    }

    public SongList getSongList() {
        return this.mSongList;
    }

    public void setSongList(SongList songlist) {
        this.mSongList = songlist;
        this.mUndoDialog.dismiss();
        this.mUndoDialog.setSongList(songlist);
        boolean isEditable = this.mSongList.isEditable();
        this.mEditable = isEditable;
        if (isEditable) {
            enableDragDrop();
        } else {
            disableDragDrop();
        }
        this.mAdapter.setSongList(this.mSongList);
        MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.BaseTrackListView.6
            private boolean mShowTrackArtists;

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void backgroundTask() {
                this.mShowTrackArtists = BaseTrackListView.this.mSongList.hasDifferentTrackArtists(BaseTrackListView.this.getContext());
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void taskCompleted() {
                BaseTrackListView.this.showTrackArtist(this.mShowTrackArtists);
            }
        });
    }

    public void showTrackArtist(boolean show) {
        PlayableObjectListAdapter playableObjectListAdapter = this.mAdapter;
        if (playableObjectListAdapter == null) {
            throw new IllegalStateException("The adapter wasn't set");
        }
        playableObjectListAdapter.showTrackArtist(show);
    }

    public void handleItemClick(ListView l, View v, int position, long id) {
        int headerViewsCount = l.getHeaderViewsCount();
        if (position < headerViewsCount) {
            return;
        }
        if (this.mSongList == null) {
            Log.w("BaseTrackListView", "The SongList is null.");
            return;
        }
        Object tag = getTag(v);
        if (tag instanceof PlayableObjectListAdapter.ViewHolder) {
            PlayableObjectListAdapter.ViewHolder viewHolder = (PlayableObjectListAdapter.ViewHolder) tag;
            Document document = viewHolder.document;
            if (viewHolder.isAvailable) {
                if (UIStateManager.getInstance(getContext()).getPrefs().isEligibleForSubscription() && !document.isOwned(Factory.getMusicPreferences(getContext()))) {
                    if (!MusicUtils.isSoundAd(document.getTrackMetajamId())) {
                        Preconditions.checkState(getContext() instanceof FragmentActivity, "BaseTrackListView being used outside of the context of a BaseTrackListFragment, we cannot show playback error dialog");
                        UpsellDialogUtils.showUpsellDialogForTracks(document, (FragmentActivity) getContext());
                    }
                } else {
                    SongList songList = this.mSongList;
                    int i = position - headerViewsCount;
                    if (songList.shouldEnqueueItemsIndividually()) {
                        songList = document.getSongList(getContext());
                        i = 0;
                    }
                    PlaybackClient.getInstance(getContext()).playSongList(songList, i);
                }
            } else if (UIStateManager.getInstance().getPrefs().isStreamOnlyOnWifi()) {
                Toast.makeText(getContext(), R.string.stream_error_only_on_wifi, 1).show();
            } else {
                Toast.makeText(getContext(), R.string.stream_error_no_connection, 1).show();
            }
        } else {
            Log.w("BaseTrackListView", "The tag on the view wasn't a ViewHolder. The underlying adapter probably is not PlayableObjectListAdapter.");
            PlaybackClient.getInstance(getContext()).playSongList(this.mSongList, position - headerViewsCount);
        }
        this.mAdapter.clearHighlight();
        this.mUndoDialog.dismiss();
    }

    public void disableFlingRemove() {
        this.mDragSortController.setRemoveEnabled(false);
    }

    private Object getTag(View v) {
        Object tag = v.getTag();
        if (tag == null && (v instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) v;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                tag = getTag(viewGroup.getChildAt(i));
                if (tag != null) {
                    return tag;
                }
            }
        }
        return tag;
    }

    private PlayableObjectListAdapter findPlayableObjectListAdapter(ListAdapter adapter) {
        if (adapter instanceof PlayableObjectListAdapter) {
            return (PlayableObjectListAdapter) adapter;
        }
        if (adapter instanceof HeaderViewListAdapter) {
            return findPlayableObjectListAdapter(((HeaderViewListAdapter) adapter).getWrappedAdapter());
        }
        return null;
    }

    private void enableDragDrop() {
        setDragEnabled(true);
        setDropListener(this.mOnDrop);
        setRemoveListener(this.mOnRemove);
        setMaxScrollSpeed(5.0f);
        PlayableObjectListAdapter playableObjectListAdapter = this.mAdapter;
        if (playableObjectListAdapter != null) {
            playableObjectListAdapter.setEditMode(true);
        } else {
            Log.w("BaseTrackListView", "Enable drag drop called while the adapter is null.");
        }
    }

    public void disableDragDrop() {
        setDragEnabled(false);
        PlayableObjectListAdapter playableObjectListAdapter = this.mAdapter;
        if (playableObjectListAdapter != null) {
            playableObjectListAdapter.setEditMode(false);
        } else {
            Log.w("BaseTrackListView", "Disable drag drop called while the adapter is null.");
        }
    }

    public void resetDragDropState() {
        if (this.mEditable) {
            enableDragDrop();
        } else {
            disableDragDrop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doScroll() {
        int i;
        if ((!this.mScrollToNowPlaying && this.mPositionToCenter == -1) || this.mAdapter == null) {
            return;
        }
        int i2 = this.mPositionToCenter;
        if (i2 != -1) {
            i = getHeight() / 2;
        } else {
            i2 = PlaybackClient.getInstance(getContext()).getPlaybackState().queuePosition;
            i = 0;
        }
        int count = this.mAdapter.getCount();
        if (i2 > count) {
            StringBuilder sb = new StringBuilder(86);
            sb.append("Need to scroll to: ");
            sb.append(i2);
            sb.append(" which is larger than the current list size: ");
            sb.append(count);
            Log.i("BaseTrackListView", sb.toString());
            return;
        }
        setSelectionFromTop(i2 + getHeaderViewsCount(), i);
        this.mPositionToCenter = -1;
        this.mScrollToNowPlaying = false;
    }

    public void setAbsoluteY(int y) {
        this.mAbsoluteY = y;
    }

    public int getAbsoluteY() {
        return this.mAbsoluteY;
    }

    public void onDestroyView() {
        if (!this.mDestroyed.compareAndSet(false, true)) {
            throw new IllegalStateException("Already destroyed");
        }
        if (Build.VERSION.SDK_INT <= 25) {
            String[] strArr = {"mHeaderViewInfos", "mFooterViewInfos"};
            for (int i = 0; i < 2; i++) {
                try {
                    Field declaredField = ListView.class.getDeclaredField(strArr[i]);
                    declaredField.setAccessible(true);
                    List list = (List) declaredField.get(this);
                    for (int i2 = 0; i2 < list.size(); i2++) {
                        View view = ((ListView.FixedViewInfo) list.get(i2)).view;
                        if (ViewCompat.isAttachedToWindow(view) && view.getParent() == null) {
                            removeDetachedView(view, false);
                        }
                    }
                } catch (IllegalAccessException e) {
                    throw new SecurityException(e);
                } catch (NoSuchFieldException e2) {
                    throw new IllegalStateException(e2);
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    private static class CustomDSController extends DragSortController {
        private int mGrabHandleWidth;
        private boolean mLongPressReorderEnabled;
        private boolean mLongPressed;
        private UndoDialog mUndoDialog;

        public CustomDSController(DragSortListView dslv, UndoDialog dialog, Context context) {
            super(dslv);
            Resources resources = context.getResources();
            this.mGrabHandleWidth = resources.getDimensionPixelSize(R.dimen.grab_handle_width);
            setBackgroundColor(resources.getColor(R.color.app_background_light));
            setRemoveEnabled(true);
            setRemoveMode(1);
            this.mLongPressReorderEnabled = Gservices.getBoolean(context.getContentResolver(), "music_enable_longpress_reorder", true);
            this.mUndoDialog = dialog;
        }

        @Override // com.mobeta.android.dslv.DragSortController
        public int startDragPosition(MotionEvent ev) {
            int dragHandleHitPosition = super.dragHandleHitPosition(ev);
            if (((int) ev.getX()) < this.mGrabHandleWidth || this.mLongPressed) {
                this.mLongPressed = false;
                UndoDialog undoDialog = this.mUndoDialog;
                if (undoDialog != null && undoDialog.isShowing()) {
                    this.mUndoDialog.dismiss();
                }
                return dragHandleHitPosition;
            }
            return -1;
        }

        @Override // com.mobeta.android.dslv.DragSortController, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent e1, MotionEvent e2, float distanceX, float distanceY) {
            if (e1 == null || e2 == null) {
                Log.w("BaseTrackListView", "onScroll called with null MotionEvents!");
                return false;
            }
            return super.onScroll(e1, e2, distanceX, distanceY);
        }

        @Override // com.mobeta.android.dslv.DragSortController, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent ev) {
            if (this.mLongPressReorderEnabled) {
                this.mLongPressed = true;
                onDown(ev);
                return;
            }
            super.onLongPress(ev);
        }
    }
}
