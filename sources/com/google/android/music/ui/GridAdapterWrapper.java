package com.google.android.music.ui;

import android.content.Context;
import android.database.DataSetObserver;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;

/* loaded from: classes2.dex */
public class GridAdapterWrapper extends BaseAdapter {
    private final Context mContext;
    private final int mNumColumns;
    private final ListAdapter mWrappedAdapter;

    public GridAdapterWrapper(Context context, ListAdapter adapter, int numColumns) {
        this.mContext = context;
        this.mWrappedAdapter = adapter;
        adapter.registerDataSetObserver(new DataSetObserver() { // from class: com.google.android.music.ui.GridAdapterWrapper.1
            @Override // android.database.DataSetObserver
            public void onChanged() {
                GridAdapterWrapper.this.notifyDataSetChanged();
            }
        });
        this.mNumColumns = numColumns <= 0 ? 1 : numColumns;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        double count = this.mWrappedAdapter.getCount();
        double d = this.mNumColumns;
        Double.isNaN(count);
        Double.isNaN(d);
        return (int) Math.ceil(count / d);
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View dummyView;
        int count = this.mWrappedAdapter.getCount();
        if (count == 0) {
            return null;
        }
        int i = 0;
        if (convertView == null) {
            LinearLayout linearLayout = new LinearLayout(this.mContext);
            linearLayout.setOrientation(0);
            while (true) {
                int i2 = this.mNumColumns;
                if (i < i2) {
                    int i3 = (i2 * position) + i;
                    if (i3 < count) {
                        dummyView = this.mWrappedAdapter.getView(i3, null, linearLayout);
                        dummyView.setLayoutParams(getCardLayoutParams());
                    } else {
                        dummyView = getDummyView();
                    }
                    linearLayout.addView(dummyView);
                    i++;
                } else {
                    return linearLayout;
                }
            }
        } else {
            ViewGroup viewGroup = (ViewGroup) convertView;
            for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                View childAt = viewGroup.getChildAt(i4);
                int i5 = (this.mNumColumns * position) + i4;
                if (i5 < count) {
                    if (childAt instanceof DummyView) {
                        viewGroup.removeViewAt(i4);
                        View view = this.mWrappedAdapter.getView(i5, null, viewGroup);
                        view.setLayoutParams(getCardLayoutParams());
                        viewGroup.addView(view, i4);
                    } else {
                        this.mWrappedAdapter.getView(i5, childAt, viewGroup);
                        childAt.setVisibility(0);
                    }
                } else if (!(childAt instanceof DummyView)) {
                    viewGroup.removeViewAt(i4);
                    viewGroup.addView(getDummyView(), i4);
                }
            }
            return viewGroup;
        }
    }

    private LinearLayout.LayoutParams getCardLayoutParams() {
        return new LinearLayout.LayoutParams(0, -2, 1.0f);
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean areAllItemsEnabled() {
        return false;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int position) {
        return false;
    }

    private View getDummyView() {
        DummyView dummyView = new DummyView(this.mContext);
        dummyView.setVisibility(4);
        dummyView.setLayoutParams(new LinearLayout.LayoutParams(0, -1, 1.0f));
        return dummyView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class DummyView extends FrameLayout {
        public DummyView(Context context) {
            super(context);
        }
    }
}
