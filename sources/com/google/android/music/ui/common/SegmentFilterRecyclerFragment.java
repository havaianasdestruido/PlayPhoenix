package com.google.android.music.ui.common;

import android.content.Context;
import android.os.Parcelable;
import android.support.v4.app.LoaderManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import com.google.android.music.R;
import com.google.android.music.ui.common.SegmentedRecyclerAdapter;
import com.google.android.music.utils.MusicUtils;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Sets;
import com.google.common.primitives.Ints;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class SegmentFilterRecyclerFragment<T extends Parcelable> extends FilterRecyclerFragment<T> {
    private FilterDropdownAdapterSegment mFilterSegment;
    private boolean mInitialized = false;

    protected abstract int[] getFilteredSegmentIds();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.common.FilterRecyclerFragment, com.google.android.music.ui.common.MediaListRecyclerFragment
    public void startLoading(boolean restore) {
        int[] segmentIds;
        if (!this.mInitialized) {
            LoaderManager loaderManager = getLoaderManager();
            HashSet newHashSet = Sets.newHashSet(Ints.asList(getFilteredSegmentIds()));
            for (int i : getSegmentIds()) {
                if (!newHashSet.contains(Integer.valueOf(i))) {
                    if (loaderManager.getLoader(i) != null) {
                        loaderManager.destroyLoader(i);
                    }
                    if (newHashSet.contains(Integer.valueOf(i))) {
                        loaderManager.initLoader(i, null, this);
                    }
                } else if (loaderManager.getLoader(i) != null) {
                    loaderManager.destroyLoader(i);
                }
            }
            return;
        }
        super.startLoading(restore);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.common.FilterRecyclerFragment
    public void setFilterList(List<T> filters) {
        if (MusicUtils.isContextValid(getActivity())) {
            this.mInitialized = true;
            if (!filters.isEmpty()) {
                super.setFilterList(filters);
                return;
            }
            FilterDropdownAdapterSegment filterDropdownAdapterSegment = this.mFilterSegment;
            if (filterDropdownAdapterSegment != null) {
                filterDropdownAdapterSegment.clear();
            }
            notifyFilterCleared();
        }
    }

    @Override // com.google.android.music.ui.common.FilterRecyclerFragment
    protected void setupFilterView(List<T> filters, int currentPosition) {
        FilterDropdownAdapterSegment filterDropdownAdapterSegment = this.mFilterSegment;
        if (filterDropdownAdapterSegment != null) {
            filterDropdownAdapterSegment.setFilters(filters, currentPosition);
        }
        setCurrentFilter(currentPosition);
    }

    public SegmentedRecyclerAdapter.AdapterSegment getFilterSegment(int segmentId) {
        if (this.mFilterSegment == null) {
            this.mFilterSegment = new FilterDropdownAdapterSegment(getContext(), segmentId, this);
        }
        return this.mFilterSegment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class FilterDropdownAdapterSegment<T> extends SegmentedRecyclerAdapter.BaseAdapterSegment implements AdapterView.OnItemSelectedListener {
        private Context mContext;
        private SegmentFilterRecyclerFragment mFilterFragment;
        private List<T> mFilters;
        private int mPosition;
        private int mSegmentId;
        private Spinner mSpinner;

        public FilterDropdownAdapterSegment(Context context, int segmentId, SegmentFilterRecyclerFragment filterFragment) {
            super(context);
            this.mPosition = -1;
            this.mContext = context;
            this.mFilterFragment = filterFragment;
            this.mSegmentId = segmentId;
        }

        @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
        public int getSegmentId() {
            return this.mSegmentId;
        }

        @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
        public int getItemViewType(int position) {
            return 2012;
        }

        @Override // com.google.android.music.ui.common.SegmentedRecyclerAdapter.AdapterSegment
        public void bind(RecyclerView.ViewHolder holder, int position) {
            Preconditions.checkNotNull(this.mFilters, "Attempting to bind filter spinner without filters.");
            Spinner spinner = (Spinner) holder.itemView.findViewById(R.id.header_spinner);
            this.mSpinner = spinner;
            spinner.setOnItemSelectedListener(this);
            ArrayAdapter arrayAdapter = new ArrayAdapter(this.mContext, R.layout.play_card_cluster_header_spinner_item, 16908308, this.mFilters);
            arrayAdapter.setDropDownViewResource(17367043);
            this.mSpinner.setAdapter((SpinnerAdapter) arrayAdapter);
            this.mSpinner.setSelection(this.mPosition);
        }

        public void clear() {
            setFilters(ImmutableList.of(), -1);
        }

        public void setFilters(List<T> filters, int currentPosition) {
            this.mFilters = filters;
            this.mPosition = currentPosition;
            sendChangeNotifications(!filters.isEmpty() ? 1 : 0);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> parent, View view, int newPosition, long id) {
            if (this.mPosition != newPosition) {
                this.mPosition = newPosition;
                this.mFilterFragment.setCurrentFilter(newPosition);
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> parent) {
        }
    }
}
