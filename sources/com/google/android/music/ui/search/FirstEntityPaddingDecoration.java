package com.google.android.music.ui.search;

import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.google.android.music.R;

/* loaded from: classes2.dex */
public class FirstEntityPaddingDecoration extends RecyclerView.ItemDecoration {
    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        super.getItemOffsets(outRect, view, parent, state);
        if (parent.getChildAdapterPosition(view) == 0 && parent.getChildViewHolder(view).getItemViewType() == 1) {
            outRect.top = view.getContext().getResources().getDimensionPixelSize(R.dimen.search_suggest_entity_list_padding);
        }
    }
}
