package com.google.android.music.ui;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.music.ui.common.MediaListCardAdapter;

/* loaded from: classes2.dex */
public abstract class FakeNthCardMediaListCardAdapter extends MediaListCardAdapter {
    private boolean mDisableFake;
    private final int mFakeItemIndex;
    private final int mFakeItemLayout;
    private final int mLayoutId;
    private LayoutInflater mLayoutInflater;
    private boolean mShowFakeEvenIfEmpty;

    public abstract View getFakeView(int position, View convertView, ViewGroup parent);

    /* JADX INFO: Access modifiers changed from: protected */
    public FakeNthCardMediaListCardAdapter(MusicFragment musicFragment, int layout, int fakeLayout, int fakeItemIndex) {
        super(musicFragment, layout);
        this.mShowFakeEvenIfEmpty = false;
        this.mDisableFake = false;
        this.mFakeItemLayout = fakeLayout;
        this.mFakeItemIndex = fakeItemIndex;
        this.mLayoutId = layout;
        this.mLayoutInflater = musicFragment.getFragment().getLayoutInflater();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public FakeNthCardMediaListCardAdapter(MusicFragment musicFragment, int layout, int fakeLayout, int fakeItemIndex, Cursor cursor) {
        super(musicFragment, layout, cursor);
        this.mShowFakeEvenIfEmpty = false;
        this.mDisableFake = false;
        this.mFakeItemLayout = fakeLayout;
        this.mFakeItemIndex = fakeItemIndex;
        this.mLayoutId = layout;
        this.mLayoutInflater = musicFragment.getFragment().getLayoutInflater();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return (!this.mDisableFake && this.mFakeItemLayout == this.mLayoutId) ? 2 : 1;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        if (this.mDisableFake) {
            return super.getItemViewType(position);
        }
        if (position == this.mFakeItemIndex && this.mFakeItemLayout != this.mLayoutId) {
            return 1;
        }
        return 0;
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        if (this.mDisableFake) {
            return super.getView(position, convertView, parent);
        }
        int i = this.mFakeItemIndex;
        if (i > super.getCount()) {
            i = 0;
        }
        if (position < i) {
            return super.getView(position, convertView, parent);
        }
        if (i == position) {
            if (convertView == null) {
                convertView = newFakeView(getContext(), parent);
            }
            return getFakeView(position, convertView, parent);
        }
        return super.getView(position - 1, convertView, parent);
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, android.widget.Adapter
    public long getItemId(int position) {
        if (this.mDisableFake) {
            return super.getItemId(position);
        }
        int i = this.mFakeItemIndex;
        if (position < i) {
            return super.getItemId(position);
        }
        if (i == position) {
            return getFakeItemId(position);
        }
        return super.getItemId(position - 1);
    }

    @Override // androidx.cursoradapter.widget.CursorAdapter, android.widget.Adapter
    public Object getItem(int position) {
        if (this.mDisableFake) {
            return super.getItem(position);
        }
        int i = this.mFakeItemIndex;
        if (position < i) {
            return super.getItem(position);
        }
        if (i == position) {
            return getFakeItem(position);
        }
        return super.getItem(position - 1);
    }

    @Override // com.google.android.music.ui.common.MediaListCursorAdapter, androidx.cursoradapter.widget.CursorAdapter, android.widget.Adapter
    public int getCount() {
        int count = super.getCount();
        if (this.mDisableFake) {
            return count;
        }
        if (count > 0 || this.mShowFakeEvenIfEmpty) {
            return count + 1;
        }
        return count;
    }

    protected Object getFakeItem(int position) {
        return null;
    }

    protected long getFakeItemId(int position) {
        return Long.MIN_VALUE;
    }

    protected View newFakeView(Context context, ViewGroup parent) {
        return this.mLayoutInflater.inflate(this.mFakeItemLayout, parent, false);
    }

    public void setDisableFake(boolean disableFake) {
        if (this.mDisableFake == disableFake) {
            return;
        }
        this.mDisableFake = disableFake;
        notifyDataSetChanged();
    }
}
