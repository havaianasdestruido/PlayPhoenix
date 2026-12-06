package com.google.android.music.ui.adaptivehome;

import android.support.v7.widget.RecyclerView;

/* loaded from: classes2.dex */
public class WideCuratedRadioCardViewHolder extends RecyclerView.ViewHolder {
    private final WideCuratedRadioPlayCard mRadioPlayCard;

    public WideCuratedRadioCardViewHolder(WideCuratedRadioPlayCard itemView) {
        super(itemView);
        this.mRadioPlayCard = itemView;
    }

    public void bind(ThrillerCardViewModel viewModel) {
        this.mRadioPlayCard.bind(viewModel);
    }

    public void setCardClickHandler(final InnerjamDocumentClickHandler handler) {
        this.mRadioPlayCard.setCardClickHandler(handler);
    }

    public void setContextMenuClickHandler(final InnerjamContextMenuClickHandler handler) {
        this.mRadioPlayCard.setContextMenuClickHandler(handler);
    }
}
