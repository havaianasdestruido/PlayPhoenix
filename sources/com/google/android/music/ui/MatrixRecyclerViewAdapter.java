package com.google.android.music.ui;

import android.database.Cursor;
import android.support.v7.widget.RecyclerView;
import java.util.HashMap;

/* loaded from: classes2.dex */
public abstract class MatrixRecyclerViewAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private HashMap<Integer, Source> mSources = new HashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class Source {
        private Cursor mCursor;
        private int mCursorOffset;
        private long mId;
        private int mViewType;

        private Source() {
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mSources.size();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (this.mSources.get(Integer.valueOf(position)) == null) {
            return -1;
        }
        return this.mSources.get(Integer.valueOf(position)).mViewType;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setItemViewType(int viewType, int position) {
        getItem(position).mViewType = viewType;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        if (this.mSources.get(Integer.valueOf(position)) == null) {
            return -1L;
        }
        return this.mSources.get(Integer.valueOf(position)).mId;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setItemId(long id, int position) {
        getItem(position).mId = id;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Cursor getItemData(int position) {
        Source source = this.mSources.get(Integer.valueOf(position));
        if (source != null && source.mCursor != null) {
            source.mCursor.moveToPosition(source.mCursorOffset);
            return source.mCursor;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setItemData(Cursor cursor, int cursorOffset, int position) {
        Source item = getItem(position);
        item.mCursor = cursor;
        item.mCursorOffset = cursorOffset;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void clearItems() {
        this.mSources.clear();
    }

    private Source getItem(int position) {
        if (this.mSources.get(Integer.valueOf(position)) == null) {
            this.mSources.put(Integer.valueOf(position), new Source());
        }
        return this.mSources.get(Integer.valueOf(position));
    }
}
