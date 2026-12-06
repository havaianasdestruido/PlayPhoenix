package com.google.android.play.headerlist;

import android.database.DataSetObserver;
import android.widget.Adapter;
import com.google.android.play.headerlist.PlayScrollableContentView;

/* loaded from: classes2.dex */
public class PlayHeaderScrollableContentListener implements PlayScrollableContentView.OnScrollListener {
    private Adapter mAdapter;
    private final PlayHeaderListLayout mLayout;
    protected int mScrollState;
    private int mAbsoluteY = -1;
    private final DataSetObserver mObserver = new DataSetObserver() { // from class: com.google.android.play.headerlist.PlayHeaderScrollableContentListener.1
        @Override // android.database.DataSetObserver
        public void onChanged() {
            PlayHeaderScrollableContentListener.this.reset(false);
            PlayHeaderScrollableContentListener.this.mLayout.syncCurrentListViewOnNextScroll();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            onChanged();
        }
    };

    public PlayHeaderScrollableContentListener(PlayHeaderListLayout layout) {
        this.mLayout = layout;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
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
}
