package com.google.android.play.search;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class PlaySearchController {
    private int mCurrentSearchMode;
    private View.OnClickListener mNavigationClickListener;
    private final ArrayList<PlaySearchListener> mListeners = new ArrayList<>();
    private int mSteadyStateMode = 1;
    private String mCurrentQuery = "";

    private void notifyQueryChangeInternal(boolean z) {
        int size = this.mListeners.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            this.mListeners.get(size).onQueryChanged(this.mCurrentQuery, z);
        }
    }

    private void setQueryInternal(String str, boolean z) {
        if (this.mCurrentQuery.equals(str)) {
            return;
        }
        this.mCurrentQuery = str;
        notifyQueryChangeInternal(z);
    }

    public void addPlaySearchListener(PlaySearchListener playSearchListener) {
        this.mListeners.add(playSearchListener);
    }

    public int getMode() {
        return this.mCurrentSearchMode;
    }

    public String getQuery() {
        return this.mCurrentQuery;
    }

    public int getSteadyStateMode() {
        return this.mSteadyStateMode;
    }

    public boolean isInSteadyStateMode() {
        return this.mCurrentSearchMode == this.mSteadyStateMode;
    }

    public void notifyQueryChange() {
        notifyQueryChangeInternal(true);
    }

    public void onNavigationClicked(View view) {
        View.OnClickListener onClickListener = this.mNavigationClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public void onSearch() {
        int size = this.mListeners.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            this.mListeners.get(size).onSearch(this.mCurrentQuery);
        }
    }

    public void onSuggestionClicked(PlaySearchSuggestionModel playSearchSuggestionModel) {
        if (playSearchSuggestionModel.updateQueryOnClick) {
            setQueryInternal(playSearchSuggestionModel.displayText, false);
        }
        int size = this.mListeners.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            this.mListeners.get(size).onSuggestionClicked(playSearchSuggestionModel);
        }
    }

    public boolean onSuggestionLongClicked(PlaySearchSuggestionModel playSearchSuggestionModel) {
        boolean z = false;
        for (int size = this.mListeners.size() - 1; size >= 0; size--) {
            z |= this.mListeners.get(size).onSuggestionLongClicked(playSearchSuggestionModel);
        }
        return true == z;
    }

    public void removePlaySearchListener(PlaySearchListener playSearchListener) {
        this.mListeners.remove(playSearchListener);
    }

    public void setMode(int i) {
        if (this.mCurrentSearchMode == i) {
            return;
        }
        this.mCurrentSearchMode = i;
        int size = this.mListeners.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            this.mListeners.get(size).onModeChanged(i);
        }
    }

    public void setOnNavButtonClickListener(View.OnClickListener onClickListener) {
        this.mNavigationClickListener = onClickListener;
    }

    public void setQuery(String str) {
        setQueryInternal(str, true);
    }

    public void setSteadyStateMode(int i) {
        this.mSteadyStateMode = i;
    }

    public void switchToSteadyStateMode() {
        setMode(this.mSteadyStateMode);
    }
}
