package com.google.android.play.search;

/* loaded from: classes2.dex */
public interface PlaySearchListener {
    void onModeChanged(int searchMode);

    void onQueryChanged(String query, boolean canUpdateSuggestions);

    void onSearch(String query);

    void onSuggestionClicked(PlaySearchSuggestionModel model);

    boolean onSuggestionLongClicked(PlaySearchSuggestionModel model);
}
