package com.google.android.music.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.Adapter;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.google.android.music.R;
import com.google.android.music.log.Log;
import com.google.android.music.ui.utils.ViewUtils;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public class MultiAdaptersListAdapter extends BaseAdapter {
    private final ArrayList<HeaderAdapter> mSections;
    private final PositionInAdapter mPosHelper = new PositionInAdapter();
    private final int mHeadersLayoutId = R.layout.add_to_playlist_header_item;
    private final Map<Integer, Integer> mLayoutsToType = Maps.newHashMap();
    private boolean mLayoutsToTypeInvalid = true;

    /* loaded from: classes2.dex */
    public interface HeaderAdapter extends Adapter {
        void addLayoutIds(Set<Integer> ids);

        String getHeader();

        int getItemLayoutId(int position);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class PositionInAdapter {
        HeaderAdapter adapter;
        int position;

        private PositionInAdapter() {
        }
    }

    public MultiAdaptersListAdapter(int initialCapacity) {
        this.mSections = new ArrayList<>(initialCapacity);
    }

    public void setSection(int index, HeaderAdapter adapter) {
        this.mSections.set(index, adapter);
        this.mLayoutsToTypeInvalid = true;
        notifyDataSetChanged();
    }

    public void addSection(HeaderAdapter adapter) {
        this.mSections.add(adapter);
        this.mLayoutsToTypeInvalid = true;
    }

    public boolean hasAllAdapters() {
        Iterator<HeaderAdapter> it = this.mSections.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                return false;
            }
        }
        return true;
    }

    private void getPositionInAdapter(int position, PositionInAdapter result) {
        result.adapter = null;
        result.position = -1;
        Iterator<HeaderAdapter> it = this.mSections.iterator();
        while (it.hasNext()) {
            HeaderAdapter next = it.next();
            int count = next.getCount();
            if (count != 0) {
                if (next.getHeader() != null) {
                    position--;
                }
                if (position < count) {
                    result.adapter = next;
                    result.position = position;
                    return;
                }
                position -= count;
            }
        }
    }

    private Map<Integer, Integer> getLayoutsToType() {
        if (this.mLayoutsToTypeInvalid) {
            HashSet<Integer> newHashSet = Sets.newHashSet();
            Iterator<HeaderAdapter> it = this.mSections.iterator();
            while (it.hasNext()) {
                it.next().addLayoutIds(newHashSet);
            }
            newHashSet.add(Integer.valueOf(this.mHeadersLayoutId));
            this.mLayoutsToType.clear();
            int i = 0;
            for (Integer num : newHashSet) {
                this.mLayoutsToType.put(num, Integer.valueOf(i));
                i++;
            }
            this.mLayoutsToTypeInvalid = false;
        }
        return this.mLayoutsToType;
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        getPositionInAdapter(position, this.mPosHelper);
        if (this.mPosHelper.adapter != null) {
            if (this.mPosHelper.position >= 0) {
                return this.mPosHelper.adapter.getItem(this.mPosHelper.position);
            }
            return this.mPosHelper.adapter.getHeader();
        }
        return null;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        Iterator<HeaderAdapter> it = this.mSections.iterator();
        int i = 0;
        while (it.hasNext()) {
            HeaderAdapter next = it.next();
            int count = next.getCount();
            if (count != 0) {
                i += count;
                if (next.getHeader() != null) {
                    i++;
                }
            }
        }
        return i;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return getLayoutsToType().size();
    }

    protected int getItemLayoutId(int position) {
        getPositionInAdapter(position, this.mPosHelper);
        if (this.mPosHelper.adapter != null && this.mPosHelper.position >= 0) {
            return this.mPosHelper.adapter.getItemLayoutId(this.mPosHelper.position);
        }
        return this.mHeadersLayoutId;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        int itemLayoutId = getItemLayoutId(position);
        Integer num = getLayoutsToType().get(Integer.valueOf(itemLayoutId));
        if (num != null) {
            return num.intValue();
        }
        StringBuilder sb = new StringBuilder(32);
        sb.append("Unexpected layoutId: ");
        sb.append(itemLayoutId);
        Log.e("MultiAdaptersListAdapter", sb.toString());
        return -1;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean areAllItemsEnabled() {
        return true;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int position) {
        return getItemLayoutId(position) != this.mHeadersLayoutId;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        getPositionInAdapter(position, this.mPosHelper);
        if (this.mPosHelper.adapter != null) {
            if (this.mPosHelper.position >= 0) {
                return this.mPosHelper.adapter.getView(this.mPosHelper.position, convertView, parent);
            }
            TextView textView = (TextView) ViewUtils.createOrReuseView(convertView, parent, this.mHeadersLayoutId);
            textView.setText(this.mPosHelper.adapter.getHeader());
            return textView;
        }
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }
}
