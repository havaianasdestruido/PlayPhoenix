package com.google.android.music.ui.common;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.music.document.Document;
import com.google.android.music.ui.PlayCardViewHolder;
import com.google.android.music.ui.cardlib.layout.PlayCardView;
import com.google.android.music.ui.common.SegmentedRecyclerAdapter;
import com.google.android.music.ui.common.viewholders.PlayClusterHeaderViewHolder;
import com.google.android.music.ui.utils.ViewUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async.AsyncRunner;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public abstract class MediaListRecyclerAdapter extends RecyclerView.Adapter implements SegmentedRecyclerAdapter.AdapterSegment {
    private ChangeObserver mChangeObserver;
    private String mClusterSubtitle;
    private String mClusterTitle;
    private final Context mContext;
    private PlayCardView.ContextMenuDelegate mContextMenuDelegate;
    private Cursor mCursor;
    private boolean mCursorIsAsync;
    private boolean mIsHidden;
    private int mLastNotifiedLength;
    private View.OnClickListener mMoreListener;
    private String mMoreString;
    private SegmentedRecyclerAdapter.AdapterSegmentObserver mObserver;
    private int mRequiredIdColumnIndex;
    private int mSegmentLength;
    private int mSegmentStart;
    private boolean mShowClusterHeader;

    protected abstract int getAdapterViewType();

    protected abstract Document getDocument(Cursor cursor, int position);

    public MediaListRecyclerAdapter(Context context) {
        this.mSegmentStart = 0;
        this.mSegmentLength = -1;
        this.mContext = context;
    }

    public MediaListRecyclerAdapter(Context context, String title, String subtitle, PlayCardView.ContextMenuDelegate menuDelegate) {
        this(context);
        if (!TextUtils.isEmpty(title)) {
            this.mShowClusterHeader = true;
            this.mClusterTitle = title;
            this.mClusterSubtitle = subtitle;
        }
        this.mContextMenuDelegate = menuDelegate;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Context getContext() {
        return this.mContext;
    }

    public void setContextMenuDelegate(PlayCardView.ContextMenuDelegate contextMenuDelegate) {
        this.mContextMenuDelegate = contextMenuDelegate;
    }

    public void setAsyncCursor(Cursor asyncCursor) {
        Cursor cursor = this.mCursor;
        if (cursor != null && this.mCursorIsAsync) {
            ChangeObserver changeObserver = this.mChangeObserver;
            if (changeObserver != null) {
                cursor.unregisterContentObserver(changeObserver);
            }
            this.mCursor.close();
        }
        if (asyncCursor != null) {
            ChangeObserver changeObserver2 = new ChangeObserver(new Handler(), asyncCursor);
            this.mChangeObserver = changeObserver2;
            asyncCursor.registerContentObserver(changeObserver2);
            this.mCursorIsAsync = true;
        }
        swapCursor(asyncCursor);
    }

    public void swapCursor(Cursor newCursor) {
        setRequiredIdColumnIndex(newCursor);
        this.mCursor = newCursor;
        sendChangeNotifications(getSegmentLength());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Cursor getCursor() {
        return this.mCursor;
    }

    public void setIsHidden(boolean isHidden) {
        if (isHidden == this.mIsHidden) {
            return;
        }
        this.mIsHidden = isHidden;
        if (this.mLastNotifiedLength > 0) {
            sendChangeNotifications(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendChangeNotifications(int newItemCount) {
        if (this.mIsHidden) {
            newItemCount = 0;
        }
        int i = this.mLastNotifiedLength;
        if (i > newItemCount) {
            notifyItemRangeRemoved(newItemCount, i - newItemCount);
            if (newItemCount > 0) {
                notifyItemRangeChanged(0, newItemCount);
            }
        } else if (newItemCount > i) {
            notifyItemRangeInserted(i, newItemCount - i);
            int i2 = this.mLastNotifiedLength;
            if (i2 > 0) {
                notifyItemRangeChanged(0, i2);
            }
        } else if (newItemCount > 0) {
            notifyItemRangeChanged(0, newItemCount);
        }
        this.mLastNotifiedLength = newItemCount;
    }

    private void setRequiredIdColumnIndex(Cursor cursor) {
        if (cursor != null) {
            this.mRequiredIdColumnIndex = cursor.getColumnIndexOrThrow("_id");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getRequiredIdColumnIndex() {
        return this.mRequiredIdColumnIndex;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean hasRowData(Cursor c) {
        if (c == null) {
            return false;
        }
        return !c.isNull(this.mRequiredIdColumnIndex);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return ViewTypes.createViewHolder(parent, viewType);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        bind(holder, position);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.mIsHidden) {
            return 0;
        }
        Cursor cursor = this.mCursor;
        int count = (cursor != null ? cursor.getCount() : 0) + 0;
        if (count > 0 && this.mShowClusterHeader) {
            return count + 1;
        }
        return count;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (this.mShowClusterHeader && position == 0) {
            return 2001;
        }
        return getAdapterViewType();
    }

    @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
    public int getSegmentStartIndex() {
        if (this.mShowClusterHeader) {
            Preconditions.checkState(this.mSegmentStart == 0, "Segment offsets cannot be used with a cluster header as it causes discontinuity in the segment range.");
        }
        return this.mSegmentStart;
    }

    @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
    public int getSegmentLength() {
        if (this.mCursor == null) {
            return 0;
        }
        int i = this.mSegmentLength;
        if (i == -1) {
            return getItemCount();
        }
        if (this.mShowClusterHeader) {
            i++;
        }
        return Math.min(getItemCount(), i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isShowingClusterHeader() {
        return this.mShowClusterHeader;
    }

    public void setClusterInformation(String title, String subtitle, String moreString, View.OnClickListener moreClickListener) {
        this.mShowClusterHeader = true;
        this.mClusterTitle = title;
        this.mClusterSubtitle = subtitle;
        this.mMoreString = moreString;
        this.mMoreListener = moreClickListener;
        this.mSegmentStart = 0;
        sendChangeNotifications(getItemCount());
    }

    public void setSegmentParameters(int startIndex, int length) {
        if (startIndex > 0) {
            Preconditions.checkState(this.mShowClusterHeader, "Cannot have an offset start index and a cluster header title at the same time");
        }
        this.mSegmentStart = startIndex;
        this.mSegmentLength = length;
    }

    public void bind(RecyclerView.ViewHolder holder, int position) {
        int i;
        Preconditions.checkArgument(position >= 0);
        Preconditions.checkNotNull(this.mCursor);
        if (!this.mShowClusterHeader) {
            i = position;
        } else if (position == 0) {
            bindClusterHeader(holder);
            return;
        } else {
            i = position - 1;
        }
        if (!this.mCursor.moveToPosition(i)) {
            String valueOf = String.valueOf(this.mCursor);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 63);
            sb.append("Unable to move cursor to position: cursor=");
            sb.append(valueOf);
            sb.append(" position=");
            sb.append(i);
            throw new IllegalStateException(sb.toString());
        } else if (hasRowData(this.mCursor)) {
            bindToMediaListItem(holder, i, this.mCursor, this.mCursor.getLong(this.mRequiredIdColumnIndex));
        } else {
            bindToLoadingItem(holder, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void bindClusterHeader(RecyclerView.ViewHolder holder) {
        PlayClusterHeaderViewHolder playClusterHeaderViewHolder = (PlayClusterHeaderViewHolder) holder;
        playClusterHeaderViewHolder.headerView.setContent(this.mClusterTitle, this.mClusterSubtitle, this.mMoreString);
        if (this.mMoreListener != null) {
            playClusterHeaderViewHolder.headerView.setMoreButtonClickHandler(this.mMoreListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void bindToMediaListItem(RecyclerView.ViewHolder holder, int position, Cursor cursor, long id) {
        int itemViewType = holder.getItemViewType();
        if (ViewTypes.isPlayCardViewType(itemViewType)) {
            ((PlayCardViewHolder) holder).bind(getDocument(cursor, position), this.mContextMenuDelegate);
            return;
        }
        StringBuilder sb = new StringBuilder(79);
        sb.append("Base MediaListRecyclerAdapter does not know how to handle view type ");
        sb.append(itemViewType);
        throw new UnsupportedOperationException(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void bindToLoadingItem(RecyclerView.ViewHolder holder, int position) {
        int itemViewType = holder.getItemViewType();
        if (ViewTypes.isPlayCardViewType(itemViewType)) {
            ((PlayCardViewHolder) holder).bindLoading();
            return;
        }
        StringBuilder sb = new StringBuilder(79);
        sb.append("Base MediaListRecyclerAdapter does not know how to handle view type ");
        sb.append(itemViewType);
        throw new UnsupportedOperationException(sb.toString());
    }

    @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
    public void registerAdapterSegmentObserver(SegmentedRecyclerAdapter.AdapterSegmentObserver observer) {
        Preconditions.checkState(this.mObserver == null);
        this.mObserver = observer;
        registerAdapterDataObserver(observer);
    }

    @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
    public void unregisterAdapterSegmentObserver(SegmentedRecyclerAdapter.AdapterSegmentObserver observer) {
        Preconditions.checkState(this.mObserver == observer);
        this.mObserver = null;
        unregisterAdapterDataObserver(observer);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int getScreenColumns() {
        return ViewUtils.getScreenColumnCount(getContext().getResources());
    }

    /* loaded from: classes2.dex */
    private class ChangeObserver extends ContentObserver {
        private final Cursor mCursor;

        public ChangeObserver(Handler handler, Cursor cursor) {
            super(handler);
            this.mCursor = cursor;
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange) {
            MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.common.MediaListRecyclerAdapter.ChangeObserver.1
                @Override // com.google.android.music.utils.async.AsyncRunner
                public void backgroundTask() {
                    ChangeObserver.this.mCursor.requery();
                }

                @Override // com.google.android.music.utils.async.AsyncRunner
                public void taskCompleted() {
                    MediaListRecyclerAdapter.this.sendChangeNotifications(MediaListRecyclerAdapter.this.getSegmentLength());
                }
            });
        }
    }
}
