package com.google.android.play.search;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.play.R;
import com.google.android.play.image.BitmapLoader;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class PlaySearchSuggestionAdapter extends RecyclerView.Adapter<PlaySearchSuggestionAdapter.ViewHolder> implements PlaySearchAdapter {
    private BitmapLoader mBitmapLoader;
    private PlaySearchController mController;
    private final List<PlaySearchSuggestionModel> mItems = new ArrayList();

    @Override // com.google.android.play.search.PlaySearchAdapter
    public RecyclerView.Adapter<ViewHolder> getRecyclerViewAdapter() {
        return this;
    }

    @Override // com.google.android.play.search.PlaySearchAdapter
    public void setPlaySearchController(PlaySearchController playSearchController) {
        this.mController = playSearchController;
    }

    @Override // com.google.android.play.search.PlaySearchAdapter
    public void setBitmapLoader(BitmapLoader bitmapLoader) {
        this.mBitmapLoader = bitmapLoader;
    }

    /* loaded from: classes2.dex */
    public static class ViewHolder extends RecyclerView.ViewHolder {
        public PlaySearchOneSuggestion oneSuggestionView;

        public ViewHolder(PlaySearchOneSuggestion v) {
            super(v);
            this.oneSuggestionView = v;
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new ViewHolder((PlaySearchOneSuggestion) LayoutInflater.from(parent.getContext()).inflate(getLayoutResId(viewType), parent, false));
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder holder, int position) {
        PlaySearchOneSuggestion playSearchOneSuggestion = holder.oneSuggestionView;
        final PlaySearchSuggestionModel playSearchSuggestionModel = this.mItems.get(position);
        playSearchOneSuggestion.bindSuggestion(playSearchSuggestionModel, this.mBitmapLoader, this.mController.getQuery());
        playSearchOneSuggestion.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.play.search.PlaySearchSuggestionAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (PlaySearchSuggestionAdapter.this.mController != null) {
                    PlaySearchSuggestionAdapter.this.mController.onSuggestionClicked(playSearchSuggestionModel);
                }
            }
        });
        playSearchOneSuggestion.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.google.android.play.search.PlaySearchSuggestionAdapter.2
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View v) {
                if (PlaySearchSuggestionAdapter.this.mController != null) {
                    return PlaySearchSuggestionAdapter.this.mController.onSuggestionLongClicked(playSearchSuggestionModel);
                }
                return false;
            }
        });
    }

    public int getLayoutResId(int viewType) {
        return R.layout.play_search_one_suggestion;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mItems.size();
    }

    @Override // com.google.android.play.search.PlaySearchAdapter
    public void updateData(List<? extends PlaySearchSuggestionModel> suggestionModels) {
        this.mItems.clear();
        this.mItems.addAll(suggestionModels);
        notifyDataSetChanged();
    }
}
