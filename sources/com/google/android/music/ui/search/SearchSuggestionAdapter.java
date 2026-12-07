package com.google.android.music.ui.search;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.music.R;
import com.google.android.music.art.ArtType;
import com.google.android.music.document.Document;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.log.Log;
import com.google.android.music.playback2.client.PlaybackClientInterface;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.search.models.MusicSuggestionModel;
import com.google.android.music.ui.art.SimpleArtView;
import com.google.android.music.ui.search.EntitySuggestPlayButton;
import com.google.android.play.image.BitmapLoader;
import com.google.android.play.search.PlaySearchAdapter;
import com.google.android.play.search.PlaySearchController;
import com.google.android.play.search.PlaySearchOneSuggestion;
import com.google.android.play.search.PlaySearchSuggestionModel;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class SearchSuggestionAdapter extends RecyclerView.Adapter<SearchSuggestionAdapter.SuggestionViewHolder> implements PlaySearchAdapter {
    private EntitySuggestPlayButton.EntityPlaybackListener mEntityPlaybackListener;
    private final List<MusicSuggestionModel> mItems = new ArrayList();
    private final MusicEventLogger mMusicEventLogger;
    private int mNumEntitySuggestions;
    private PlaySearchController mPlaySearchController;
    private final PlaybackClientInterface mPlaybackClient;
    private final MusicPreferences mPrefs;

    public SearchSuggestionAdapter(MusicEventLogger eventLogger, PlaybackClientInterface playbackClient, MusicPreferences musicPreferences) {
        this.mMusicEventLogger = eventLogger;
        this.mPlaybackClient = playbackClient;
        this.mPrefs = musicPreferences;
    }

    @Override // com.google.android.play.search.PlaySearchAdapter
    public void setPlaySearchController(PlaySearchController playSearchController) {
        this.mPlaySearchController = playSearchController;
    }

    @Override // com.google.android.play.search.PlaySearchAdapter
    public void setBitmapLoader(BitmapLoader bitmapLoader) {
    }

    @Override // com.google.android.play.search.PlaySearchAdapter
    public void updateData(List<? extends PlaySearchSuggestionModel> suggestionModels) {
        this.mItems.clear();
        Iterator<? extends PlaySearchSuggestionModel> it = suggestionModels.iterator();
        while (it.hasNext()) {
            this.mItems.add((MusicSuggestionModel) it.next());
        }
        this.mNumEntitySuggestions = 0;
        Iterator<? extends PlaySearchSuggestionModel> it2 = suggestionModels.iterator();
        while (it2.hasNext()) {
            if (((MusicSuggestionModel) it2.next()).suggestionEntry.category() == 2) {
                this.mNumEntitySuggestions++;
            }
        }
        notifyDataSetChanged();
    }

    public int getLayoutResId(int viewType) {
        if (viewType == 1) {
            return R.layout.search_suggest_entity_suggestion;
        }
        if (viewType == 2) {
            return R.layout.search_suggest_divider;
        }
        return R.layout.play_search_one_suggestion;
    }

    @Override // com.google.android.play.search.PlaySearchAdapter
    public RecyclerView.Adapter getRecyclerViewAdapter() {
        return this;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public SuggestionViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new SuggestionViewHolder(LayoutInflater.from(parent.getContext()).inflate(getLayoutResId(viewType), parent, false), viewType);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(SuggestionViewHolder holder, int position) {
        int i = holder.viewType;
        if (i == 0 || i == 1) {
            holder.bind(getModelForPosition(position));
        } else if (i != 2) {
            int i2 = holder.viewType;
            StringBuilder sb = new StringBuilder(29);
            sb.append("Invalid view type ");
            sb.append(i2);
            Log.w("SearchSuggestionAdapter", sb.toString());
        }
    }

    private MusicSuggestionModel getModelForPosition(int position) {
        int i = this.mNumEntitySuggestions;
        Preconditions.checkArgument(i == 0 || position != i, "Trying to request a MusicSuggestionModel for a divider row");
        int i2 = this.mNumEntitySuggestions;
        if (position < i2 || i2 == 0) {
            return this.mItems.get(position);
        }
        return this.mItems.get(position - 1);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        int size = this.mItems.size();
        if (this.mNumEntitySuggestions > 0) {
            return size + 1;
        }
        return size;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        int i = this.mNumEntitySuggestions;
        if (position < i) {
            return 1;
        }
        if (i > 0 && position == i) {
            return 2;
        }
        return 0;
    }

    public void setEntityPlaybackListener(EntitySuggestPlayButton.EntityPlaybackListener listener) {
        this.mEntityPlaybackListener = listener;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onViewRecycled(SuggestionViewHolder holder) {
        super.onViewRecycled((SearchSuggestionAdapter) holder);
        if (holder.playButton != null) {
            holder.playButton.reset();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class SuggestionViewHolder extends RecyclerView.ViewHolder {
        SimpleArtView artView;
        EntitySuggestPlayButton playButton;
        TextView suggestSubtext;
        TextView suggestText;
        int viewType;

        SuggestionViewHolder(View itemView, int type) {
            super(itemView);
            this.viewType = type;
            this.artView = (SimpleArtView) itemView.findViewById(R.id.entity_image);
            this.suggestText = (TextView) itemView.findViewById(R.id.suggest_text);
            this.suggestSubtext = (TextView) itemView.findViewById(R.id.suggest_subtext);
            this.playButton = (EntitySuggestPlayButton) itemView.findViewById(R.id.play_button);
        }

        public void bind(final MusicSuggestionModel model) {
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.music.ui.search.SearchSuggestionAdapter.SuggestionViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    SearchSuggestionAdapter.this.mPlaySearchController.onSuggestionClicked(model);
                }
            });
            this.itemView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.google.android.music.ui.search.SearchSuggestionAdapter.SuggestionViewHolder.2
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View v) {
                    return SearchSuggestionAdapter.this.mPlaySearchController.onSuggestionLongClicked(model);
                }
            });
            if (this.viewType == 1) {
                this.suggestText.setText(model.suggestionEntry.suggestion());
                this.suggestSubtext.setText(model.suggestionEntry.subtitle());
                Document document = new Document();
                document.setType(model.suggestionEntry.getDocumentType());
                document.setArtUrl(model.suggestionEntry.thumbnailUrl());
                this.artView.bind(document, ArtType.ENTITY_SUGGEST_THUMBNAIL);
                boolean isPlayable = model.suggestionEntry.isPlayable();
                this.playButton.setVisibility(isPlayable ? 0 : 8);
                this.playButton.reset();
                if (isPlayable) {
                    this.playButton.bind(model, SearchSuggestionAdapter.this.mMusicEventLogger, SearchSuggestionAdapter.this.mPlaybackClient, SearchSuggestionAdapter.this.mPrefs);
                    this.playButton.setEntityPlaybackListener(SearchSuggestionAdapter.this.mEntityPlaybackListener);
                    this.playButton.setContentDescription(this.itemView.getContext().getResources().getString(R.string.accessibility_play_with_title, model.suggestionEntry.suggestion()));
                    return;
                }
                return;
            }
            ((PlaySearchOneSuggestion) this.itemView).bindSuggestion(model, null, model.originalQuery);
        }
    }
}
