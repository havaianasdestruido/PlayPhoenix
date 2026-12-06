package com.google.android.music.ui.adaptivehome;

import android.support.v7.widget.RecyclerView;

/* loaded from: classes2.dex */
public class ThrillerHomeCardViewHolder extends RecyclerView.ViewHolder {
    private final ThrillerHomeCard mThrillerHomeCard;

    public ThrillerHomeCardViewHolder(ThrillerHomeCard itemView) {
        super(itemView);
        this.mThrillerHomeCard = itemView;
    }

    public void bind(ThrillerCardViewModel viewModel) {
        this.mThrillerHomeCard.bind(viewModel);
    }

    public void setModuleHeaderClickHandler(final InnerjamModuleHeaderClickHandler handler) {
        this.mThrillerHomeCard.setModuleHeaderClickHandler(handler);
    }
}
