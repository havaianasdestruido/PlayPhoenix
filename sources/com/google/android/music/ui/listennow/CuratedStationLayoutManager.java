package com.google.android.music.ui.listennow;

import android.content.Context;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.music.ui.cardlib.layout.PlayCardView;

/* loaded from: classes2.dex */
public class CuratedStationLayoutManager extends LinearLayoutManager {
    public CuratedStationLayoutManager(Context context, int orientation, boolean reverseLayout) {
        super(context, orientation, reverseLayout);
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void onMeasure(RecyclerView.Recycler recycler, RecyclerView.State state, int widthSpec, int heightSpec) {
        View view;
        int size = View.MeasureSpec.getSize(widthSpec);
        int childCount = getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                view = null;
                break;
            }
            view = getChildAt(i);
            if (view instanceof PlayCardView) {
                break;
            }
            i++;
        }
        if (view != null) {
            setMeasuredDimension(size, view.getMeasuredHeight());
            return;
        }
        if (state.getItemCount() > 0) {
            int itemCount = state.getItemCount();
            for (int i2 = 0; i2 < itemCount; i2++) {
                View viewForPosition = recycler.getViewForPosition(i2);
                addView(viewForPosition, 0);
                if (viewForPosition instanceof PlayCardView) {
                    RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) viewForPosition.getLayoutParams();
                    viewForPosition.measure(ViewGroup.getChildMeasureSpec(widthSpec, getPaddingLeft() + getPaddingRight(), layoutParams.width), ViewGroup.getChildMeasureSpec(heightSpec, getPaddingTop() + getPaddingBottom(), layoutParams.height));
                    setMeasuredDimension(size, viewForPosition.getMeasuredHeight());
                    removeAndRecycleView(viewForPosition, recycler);
                    return;
                }
                removeAndRecycleView(viewForPosition, recycler);
            }
        }
        super.onMeasure(recycler, state, widthSpec, heightSpec);
    }
}
