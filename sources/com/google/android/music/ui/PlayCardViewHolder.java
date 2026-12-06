package com.google.android.music.ui;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.google.android.music.R;
import com.google.android.music.document.Document;
import com.google.android.music.eventlog.MusicEventLogger;
import com.google.android.music.innerjam.models.InnerjamDocument;
import com.google.android.music.innerjam.models.InnerjamPlayButton;
import com.google.android.music.playback2.client.PlaybackClient;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.ui.cardlib.layout.PlayCardView;
import com.google.android.music.ui.cardlib.model.DocumentClickHandler;
import com.google.android.play.animation.ShuffleAddItemAnimator;

/* loaded from: classes2.dex */
public class PlayCardViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener, ShuffleAddItemAnimator.AnimateAddProvider {
    public Document document;
    private final MusicEventLogger mMusicEventLogger;
    private final MusicPreferences mPreferences;
    public final PlayCardView playCardView;
    private Document topLevelSituationDoc;

    public PlayCardViewHolder(View itemView, MusicEventLogger logger, MusicPreferences prefs) {
        super(itemView);
        PlayCardView playCardView = (PlayCardView) itemView.findViewById(R.id.play_card);
        this.playCardView = playCardView;
        playCardView.setTag(this);
        this.mMusicEventLogger = logger;
        this.mPreferences = prefs;
    }

    public void setEnableInternalClickHandling(boolean enable) {
        this.playCardView.setOnClickListener(enable ? this : null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (this.document != null) {
            new DocumentClickHandler(this.playCardView.getContext(), this.document, null, this.mMusicEventLogger, this.mPreferences, PlaybackClient.getInstance(this.playCardView.getContext())).onClick(v);
        }
    }

    public void bind(Document document, PlayCardView.ContextMenuDelegate delegate) {
        this.document = document;
        this.playCardView.bind(document, delegate);
    }

    public void bind(InnerjamDocument innerjamDocument, PlayCardView.ContextMenuDelegate delegate, InnerjamPlayButton innerjamPlayButton) {
        if (innerjamDocument == null) {
            return;
        }
        this.document = innerjamDocument.getDocument();
        this.playCardView.bind(innerjamDocument, delegate);
        this.playCardView.setPlayButtonAppearance(innerjamPlayButton);
    }

    public void bind(Document document, PlayCardView.ContextMenuDelegate delegate, Document topLevelSituationDoc) {
        this.document = document;
        this.topLevelSituationDoc = topLevelSituationDoc;
        this.playCardView.bind(document, delegate, topLevelSituationDoc);
    }

    public void bindLoading() {
        this.document = null;
        this.playCardView.bindLoading();
    }

    @Override // com.google.android.play.animation.ShuffleAddItemAnimator.AnimateAddProvider
    public boolean shouldAnimateAdd() {
        if (getItemViewType() == 109 || getItemViewType() == 112 || getItemViewType() == 113) {
            return false;
        }
        return true;
    }
}
