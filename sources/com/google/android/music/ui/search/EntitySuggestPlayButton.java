package com.google.android.music.ui.search;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.music.document.Document;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.playback2.client.PlaybackClientInterface;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.search.models.MusicSuggestionModel;
import com.google.android.music.ui.PlayButtonBase;
import com.google.android.music.ui.StateListPlayButton;
import com.google.android.music.ui.search.EntitySuggestDocumentBuilder;
import com.google.android.music.utils.MusicUtils;
import com.google.common.base.Optional;

/* loaded from: classes2.dex */
public class EntitySuggestPlayButton extends StateListPlayButton {
    private Optional<EntityPlaybackListener> mEntityPlaybackListener;
    private boolean mPlayRequested;
    private MusicSuggestionModel mSuggestionModel;

    /* loaded from: classes2.dex */
    public interface EntityPlaybackListener {
        void onEntityPlaybackRequested(MusicSuggestionModel suggestionEntry);

        void onEntityPlaybackStarted(MusicSuggestionModel suggestionEntry);
    }

    public EntitySuggestPlayButton(Context context, AttributeSet set) {
        super(context, set);
        this.mEntityPlaybackListener = Optional.absent();
    }

    public EntitySuggestPlayButton(Context context, AttributeSet set, int defStyle) {
        super(context, set, defStyle);
        this.mEntityPlaybackListener = Optional.absent();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.PlayButtonBase
    public void setVisualStateFromPlaybackState(int playerState) {
        if (this.mPlayRequested) {
            super.setVisualStateFromPlaybackState(playerState);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.PlayButtonBase
    public void setNewState(PlayButtonBase.State newState) {
        super.setNewState(newState);
        if (newState == PlayButtonBase.State.PLAY_REQUESTED) {
            this.mPlayRequested = true;
            if (this.mEntityPlaybackListener.isPresent()) {
                this.mEntityPlaybackListener.get().onEntityPlaybackRequested(this.mSuggestionModel);
            }
        } else if (newState == PlayButtonBase.State.PLAYING && this.mEntityPlaybackListener.isPresent()) {
            this.mEntityPlaybackListener.get().onEntityPlaybackStarted(this.mSuggestionModel);
        }
    }

    public void setEntityPlaybackListener(EntityPlaybackListener entityPlaybackListener) {
        this.mEntityPlaybackListener = Optional.of(entityPlaybackListener);
    }

    @Override // com.google.android.music.ui.PlayButtonBase
    public void reset() {
        super.reset();
        this.mPlayRequested = false;
    }

    public void bind(MusicSuggestionModel model, MusicEventLogger logger, PlaybackClientInterface playbackClient, MusicPreferences prefs) {
        this.mSuggestionModel = model;
        this.mPrefs = prefs;
        this.mLogger = logger;
        this.mPlaybackClient = playbackClient;
    }

    @Override // com.google.android.music.ui.PlayButtonBase, android.view.View.OnClickListener
    public void onClick(final View view) {
        final MusicSuggestionModel musicSuggestionModel = this.mSuggestionModel;
        new EntitySuggestDocumentBuilder(getContext(), this.mSuggestionModel.suggestionEntry, 2, new EntitySuggestDocumentBuilder.DocumentConsumer() { // from class: com.google.android.music.ui.search.EntitySuggestPlayButton.1
            @Override // com.google.android.music.ui.search.EntitySuggestDocumentBuilder.DocumentConsumer
            public void accept(Document document) {
                if (musicSuggestionModel != EntitySuggestPlayButton.this.mSuggestionModel || !MusicUtils.isContextValid(view.getContext())) {
                    return;
                }
                EntitySuggestPlayButton entitySuggestPlayButton = EntitySuggestPlayButton.this;
                entitySuggestPlayButton.bind(document, entitySuggestPlayButton.mLogger, EntitySuggestPlayButton.this.mPlaybackClient, Optional.absent(), EntitySuggestPlayButton.this.mPrefs);
                EntitySuggestPlayButton.this.playDocument();
            }
        }).build();
    }
}
