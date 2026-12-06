package com.google.android.play.headerlist;

import android.database.DataSetObserver;
import android.util.SparseIntArray;
import android.widget.AbsListView;
import android.widget.Adapter;

/* loaded from: classes2.dex */
public class PlayHeaderListOnScrollListener implements AbsListView.OnScrollListener {
    private Adapter mAdapter;
    private final PlayHeaderListLayout mLayout;
    private int mPreviousRelativeTopIndex;
    protected int mScrollState;
    private final SparseIntArray[] mRelativeTops = {new SparseIntArray(), new SparseIntArray()};
    private int mAbsoluteY = -1;
    private final DataSetObserver mObserver = new DataSetObserver() { // from class: com.google.android.play.headerlist.PlayHeaderListOnScrollListener.1
        @Override // android.database.DataSetObserver
        public void onChanged() {
            PlayHeaderListOnScrollListener.this.reset(false);
            PlayHeaderListOnScrollListener.this.mLayout.syncCurrentListViewOnNextScroll();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            onChanged();
        }
    };

    public PlayHeaderListOnScrollListener(PlayHeaderListLayout layout) {
        this.mLayout = layout;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void reset() {
        reset(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reset(boolean resetAdapter) {
        previousRelativeTops().clear();
        this.mAbsoluteY = -1;
        if (resetAdapter) {
            updateAdapter(null);
        }
        this.mScrollState = 0;
    }

    private void updateAdapter(Adapter adapter) {
        Adapter adapter2 = this.mAdapter;
        if (adapter2 == adapter) {
            return;
        }
        if (adapter2 != null) {
            adapter2.unregisterDataSetObserver(this.mObserver);
        }
        this.mAdapter = adapter;
        if (adapter != null) {
            adapter.registerDataSetObserver(this.mObserver);
        }
        reset(false);
    }

    private SparseIntArray previousRelativeTops() {
        return this.mRelativeTops[this.mPreviousRelativeTopIndex];
    }

    private SparseIntArray currentRelativeTops() {
        return this.mRelativeTops[(this.mPreviousRelativeTopIndex + 1) % 2];
    }

    private SparseIntArray computeRelativeTops(AbsListView view, int firstVisibleItem, int visibleItemCount, SparseIntArray relativeTops) {
        relativeTops.clear();
        for (int i = firstVisibleItem; i < firstVisibleItem + visibleItemCount; i++) {
            relativeTops.put(i, view.getChildAt(i - firstVisibleItem).getTop());
        }
        return relativeTops;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView view, int scrollState) {
        updateAdapter(view.getAdapter());
        this.mScrollState = scrollState;
        this.mLayout.onScrollStateChanged(scrollState);
        if (this.mLayout.mAppListViewOnScrollListener != null) {
            this.mLayout.mAppListViewOnScrollListener.onScrollStateChanged(view, this.mScrollState);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        int i;
        int min = Math.min(visibleItemCount, totalItemCount);
        updateAdapter(view.getAdapter());
        SparseIntArray previousRelativeTops = previousRelativeTops();
        SparseIntArray currentRelativeTops = currentRelativeTops();
        computeRelativeTops(view, firstVisibleItem, min, currentRelativeTops);
        int i2 = firstVisibleItem;
        int i3 = -1;
        while (true) {
            if (i2 >= firstVisibleItem + min) {
                i = 0;
                break;
            }
            i3 = previousRelativeTops.get(i2, -1);
            if (i3 == -1) {
                i2++;
            } else {
                i = i3 - currentRelativeTops.get(i2);
                break;
            }
        }
        this.mPreviousRelativeTopIndex = (this.mPreviousRelativeTopIndex + 1) % 2;
        int i4 = this.mAbsoluteY;
        if (i4 == -1 || i3 == -1) {
            this.mAbsoluteY = this.mLayout.tryGetCollectionViewAbsoluteY(view);
        } else {
            this.mAbsoluteY = i4 + i;
        }
        this.mLayout.onScroll(this.mScrollState, i, view.getChildCount() != 0 ? this.mAbsoluteY : 0);
        if (this.mLayout.mAppListViewOnScrollListener != null) {
            this.mLayout.mAppListViewOnScrollListener.onScroll(view, firstVisibleItem, min, totalItemCount);
        }
    }
}
