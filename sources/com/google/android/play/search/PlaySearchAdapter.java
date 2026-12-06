package com.google.android.play.search;

import android.support.v7.widget.RecyclerView;
import com.google.android.play.image.BitmapLoader;
import java.util.List;

/* loaded from: classes2.dex */
public interface PlaySearchAdapter {
    RecyclerView.Adapter getRecyclerViewAdapter();

    void setBitmapLoader(BitmapLoader bitmapLoader);

    void setPlaySearchController(PlaySearchController playSearchController);

    void updateData(List<? extends PlaySearchSuggestionModel> suggestionModels);
}
