package com.google.android.play.headerlist;

import android.support.v7.widget.RecyclerView;

/* loaded from: classes2.dex */
public class PlayHeaderListRecyclerViewListener extends RecyclerView.OnScrollListener {
    private RecyclerView.Adapter<?> mAdapter;
    private final PlayHeaderListLayout mLayout;
    protected int mScrollState;
    private int mAbsoluteY = -1;
    private final RecyclerView.AdapterDataObserver mObserver = new RecyclerView.AdapterDataObserver() { // from class: com.google.android.play.headerlist.PlayHeaderListRecyclerViewListener.1
        @Override // android.support.v7.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            PlayHeaderListRecyclerViewListener.this.reset(false);
            PlayHeaderListRecyclerViewListener.this.mLayout.syncCurrentListViewOnNextScroll();
        }

        @Override // android.support.v7.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int positionStart, int itemCount) {
            onChanged();
        }

        @Override // android.support.v7.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int positionStart, int itemCount) {
            onChanged();
        }

        @Override // android.support.v7.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int fromPosition, int toPosition, int itemCount) {
            onChanged();
        }

        @Override // android.support.v7.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int positionStart, int itemCount) {
            onChanged();
        }
    };

    public PlayHeaderListRecyclerViewListener(PlayHeaderListLayout layout) {
        this.mLayout = layout;
    }

    public void reset() {
        reset(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reset(boolean resetAdapter) {
        this.mAbsoluteY = -1;
        if (resetAdapter) {
            updateAdapter(null);
        }
        this.mScrollState = 0;
    }

    private void updateAdapter(RecyclerView.Adapter<?> adapter) {
        RecyclerView.Adapter<?> adapter2 = this.mAdapter;
        if (adapter2 == adapter) {
            return;
        }
        if (adapter2 != null) {
            adapter2.unregisterAdapterDataObserver(this.mObserver);
        }
        this.mAdapter = adapter;
        if (adapter != null) {
            adapter.registerAdapterDataObserver(this.mObserver);
        }
        reset(false);
    }

    @Override // android.support.v7.widget.RecyclerView.OnScrollListener
    public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
        updateAdapter(recyclerView.getAdapter());
        this.mScrollState = newState;
        this.mLayout.onScrollStateChanged(newState);
        if (this.mLayout.mAppRecyclerViewOnScrollListener != null) {
            this.mLayout.mAppRecyclerViewOnScrollListener.onScrollStateChanged(recyclerView, newState);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.OnScrollListener
    public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
        updateAdapter(recyclerView.getAdapter());
        int tryGetCollectionViewAbsoluteY = this.mLayout.tryGetCollectionViewAbsoluteY(recyclerView);
        if (tryGetCollectionViewAbsoluteY == -1) {
            if (dy == 0) {
                this.mAbsoluteY = -1;
            } else {
                int i = this.mAbsoluteY;
                if (i != -1) {
                    this.mAbsoluteY = i + dy;
                }
            }
        } else {
            this.mAbsoluteY = tryGetCollectionViewAbsoluteY;
        }
        this.mLayout.onScroll(this.mScrollState, dy, recyclerView.getChildCount() == 0 ? 0 : this.mAbsoluteY);
        if (this.mLayout.mAppRecyclerViewOnScrollListener != null) {
            this.mLayout.mAppRecyclerViewOnScrollListener.onScrolled(recyclerView, dx, dy);
        }
    }
}
