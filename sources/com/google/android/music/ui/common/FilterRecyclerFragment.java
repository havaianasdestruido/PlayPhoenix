package com.google.android.music.ui.common;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import com.google.android.music.utils.MusicUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class FilterRecyclerFragment<T extends Parcelable> extends MediaListRecyclerFragment {
    private T mCurrentFilter;
    private final ArrayList<T> mAllFilters = new ArrayList<>();
    private int mCurrentPosition = -1;

    protected abstract void fetchFilterList();

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract String getSelectedFilterTitle();

    protected abstract void notifyFilterChanged(T newFilter);

    protected abstract void setupFilterView(List<T> filters, int currentPosition);

    /* JADX INFO: Access modifiers changed from: protected */
    public void setFilterList(List<T> filters) {
        if (!filters.isEmpty() && MusicUtils.isContextValid(getActivity())) {
            this.mAllFilters.clear();
            this.mAllFilters.addAll(filters);
            this.mCurrentFilter = this.mAllFilters.get(0);
            this.mCurrentPosition = 0;
            setupFilterView(this.mAllFilters, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void notifyFilterCleared() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment
    public void startLoading(boolean restore) {
        super.startLoading(restore);
        getEmptyScreen().showSpinner(true);
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState != null) {
            this.mCurrentPosition = savedInstanceState.getInt("state_filter_pos");
            this.mCurrentFilter = (T) savedInstanceState.getParcelable("state_filter");
            ArrayList<T> parcelableArrayList = savedInstanceState.getParcelableArrayList("state_all_filters");
            if (!validateSavedState()) {
                this.mAllFilters.clear();
                this.mCurrentPosition = -1;
                this.mCurrentFilter = null;
                return;
            }
            this.mAllFilters.clear();
            this.mAllFilters.addAll(parcelableArrayList);
        }
    }

    private boolean validateSavedState() {
        ArrayList<T> arrayList = this.mAllFilters;
        return arrayList != null && !arrayList.isEmpty() && this.mAllFilters.contains(this.mCurrentFilter) && this.mCurrentPosition >= 0 && this.mAllFilters.size() >= this.mCurrentPosition;
    }

    @Override // com.google.android.music.ui.common.MediaListRecyclerFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        if (this.mAllFilters.isEmpty()) {
            fetchFilterList();
        } else {
            setupFilterView(this.mAllFilters, this.mCurrentPosition);
        }
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        startLoading(savedInstanceState != null);
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        ArrayList<T> arrayList = this.mAllFilters;
        if (arrayList != null && !arrayList.isEmpty()) {
            outState.putInt("state_filter_pos", this.mCurrentPosition);
            outState.putParcelable("state_filter", this.mCurrentFilter);
            outState.putParcelableArrayList("state_all_filters", this.mAllFilters);
        }
    }

    public void setCurrentFilter(int position) {
        T t = this.mAllFilters.get(position);
        this.mCurrentFilter = t;
        this.mCurrentPosition = position;
        notifyFilterChanged(t);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final T getCurrentFilter() {
        return this.mCurrentFilter;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final int getCurrentPosition() {
        return this.mCurrentPosition;
    }
}
