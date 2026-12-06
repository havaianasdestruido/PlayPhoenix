package com.google.android.music.ui.adaptivehome;

import android.support.v7.widget.RecyclerView;

/* loaded from: classes2.dex */
public class BestGuessCardViewHolder extends RecyclerView.ViewHolder {
    private final BestGuessCard mBestGuessCard;

    public BestGuessCardViewHolder(BestGuessCard itemView) {
        super(itemView);
        this.mBestGuessCard = itemView;
    }

    public void bind(ThrillerCardViewModel viewModel) {
        this.mBestGuessCard.bind(viewModel);
    }

    public void setCardClickHandler(final InnerjamDocumentClickHandler handler) {
        this.mBestGuessCard.setCardClickHandler(handler);
    }
}
