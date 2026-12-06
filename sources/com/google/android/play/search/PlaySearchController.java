package com.google.android.play.search;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class PlaySearchController {
    private int mCurrentSearchMode;
    private View.OnClickListener mNavigationClickListener;
    private final ArrayList<PlaySearchListener> mListeners = new ArrayList<>();
    private int mSteadyStateMode = 1;
    private String mCurrentQuery = "";

    public void addPlaySearchListener(PlaySearchListener listener) {
        this.mListeners.add(listener);
    }

    public void removePlaySearchListener(PlaySearchListener listener) {
        this.mListeners.remove(listener);
    }

    public void setOnNavButtonClickListener(View.OnClickListener listener) {
        this.mNavigationClickListener = listener;
    }

    public int getMode() {
        return this.mCurrentSearchMode;
    }

    public boolean isInSteadyStateMode() {
        return this.mCurrentSearchMode == this.mSteadyStateMode;
    }

    public String getQuery() {
        return this.mCurrentQuery;
    }

    public void setSteadyStateMode(int searchBoxSteadyStateMode) {
        this.mSteadyStateMode = searchBoxSteadyStateMode;
    }

    public int getSteadyStateMode() {
        return this.mSteadyStateMode;
    }

    public void switchToSteadyStateMode() {
        setMode(this.mSteadyStateMode);
    }

    public void setMode(int searchMode) {
        if (this.mCurrentSearchMode == searchMode) {
            return;
        }
        this.mCurrentSearchMode = searchMode;
        for (int size = this.mListeners.size() - 1; size >= 0; size--) {
            this.mListeners.get(size).onModeChanged(searchMode);
        }
    }

    public void setQuery(String query) {
        setQueryInternal(query, true);
    }

    public void notifyQueryChange() {
        notifyQueryChangeInternal(true);
    }

    public void onSuggestionClicked(PlaySearchSuggestionModel model) {
        if (model.updateQueryOnClick) {
            setQueryInternal(model.displayText, false);
        }
        for (int size = this.mListeners.size() - 1; size >= 0; size--) {
            this.mListeners.get(size).onSuggestionClicked(model);
        }
    }

    public boolean onSuggestionLongClicked(PlaySearchSuggestionModel model) {
        boolean z = false;
        for (int size = this.mListeners.size() - 1; size >= 0; size--) {
            z |= this.mListeners.get(size).onSuggestionLongClicked(model);
        }
        return z;
    }

    public void onSearch() {
        for (int size = this.mListeners.size() - 1; size >= 0; size--) {
            this.mListeners.get(size).onSearch(this.mCurrentQuery);
        }
    }

    public void onNavigationClicked(View view) {
        View.OnClickListener onClickListener = this.mNavigationClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    private void setQueryInternal(String query, boolean canUpdateSuggestions) {
        if (this.mCurrentQuery.equals(query)) {
            return;
        }
        this.mCurrentQuery = query;
        notifyQueryChangeInternal(canUpdateSuggestions);
    }

    private void notifyQueryChangeInternal(boolean canUpdateSuggestions) {
        for (int size = this.mListeners.size() - 1; size >= 0; size--) {
            this.mListeners.get(size).onQueryChanged(this.mCurrentQuery, canUpdateSuggestions);
        }
    }
}
