package com.google.android.music.ui.common;

import android.content.res.Resources;
import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.util.SparseBooleanArray;
import android.view.View;
import com.google.android.music.R;
import com.google.common.base.Predicate;

/* loaded from: classes2.dex */
public abstract class FullWidthItemDecoration extends RecyclerView.ItemDecoration {
    private final SparseBooleanArray mFullSpanViewTypes = new SparseBooleanArray();
    private final int mLeftRightPadding;

    public FullWidthItemDecoration(Resources res, Iterable<Integer> viewTypes, Predicate<Void> predicate) {
        if (predicate.apply(null)) {
            this.mLeftRightPadding = res.getDimensionPixelSize(R.dimen.content_padding_lr);
        } else {
            this.mLeftRightPadding = 0;
        }
        for (Integer num : viewTypes) {
            this.mFullSpanViewTypes.append(num.intValue(), true);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        super.getItemOffsets(outRect, view, parent, state);
        if (this.mFullSpanViewTypes.get(parent.getChildViewHolder(view).getItemViewType(), false)) {
            outRect.left -= this.mLeftRightPadding;
            outRect.right -= this.mLeftRightPadding;
        }
    }
}
