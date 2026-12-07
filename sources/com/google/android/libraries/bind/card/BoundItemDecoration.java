package com.google.android.libraries.bind.card;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.google.android.libraries.bind.R;
import com.google.android.libraries.bind.data.ContextDependentProperty;
import com.google.android.libraries.bind.data.Data;
import com.google.android.libraries.bind.data.DataView;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public final class BoundItemDecoration extends RecyclerView.ItemDecoration {
    public static final Data.Key<List<ContextDependentDecoration>> DK_BOUND_CHILD_DECORATIONS = Data.key(R.id.BoundItemDecoration_childDecoration);
    private final Rect bounds = new Rect();
    private final Rect insets = new Rect();
    private final Map<String, BoundChildDecoration> decorationCache = new HashMap();

    /* loaded from: classes.dex */
    public interface BoundChildDecoration {
        void applyItemOffsets(Rect outRect, Context context);

        void onDrawOver(Canvas canvas, View child, Rect bounds, Rect insets);

        void onDrawUnder(Canvas canvas, View child, Rect bounds, Rect insets);
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void onDrawOver(Canvas c, RecyclerView parent, RecyclerView.State state) {
        super.onDrawOver(c, parent, state);
        drawDecorations(c, parent, state, true);
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        super.onDraw(canvas, recyclerView, state);
        drawDecorations(canvas, recyclerView, state, false);
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Data data;
        super.getItemOffsets(outRect, view, parent, state);
        if (!(view instanceof DataView) || (data = ((DataView) view).getData()) == null || !data.containsKey(DK_BOUND_CHILD_DECORATIONS)) {
            return;
        }
        for (ContextDependentDecoration contextDependentDecoration : (java.lang.Iterable<ContextDependentDecoration>) ((List) data.get(DK_BOUND_CHILD_DECORATIONS, parent.getContext()))) {
            if (contextDependentDecoration.inflatedDecoration != null) {
                contextDependentDecoration.inflatedDecoration.applyItemOffsets(outRect, view.getContext());
            } else {
                getOrInflate(contextDependentDecoration, parent.getContext(), data).applyItemOffsets(outRect, view.getContext());
            }
        }
    }

    private void drawDecorations(Canvas c, RecyclerView parent, RecyclerView.State state, boolean isOnDrawOver) {
        Data data;
        int childCount = parent.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = parent.getChildAt(i);
            if ((childAt instanceof DataView) && (data = ((DataView) childAt).getData()) != null && data.containsKey(DK_BOUND_CHILD_DECORATIONS)) {
                List<ContextDependentDecoration> list = (List) data.get(DK_BOUND_CHILD_DECORATIONS, parent.getContext());
                if (!list.isEmpty()) {
                    parent.getDecoratedBoundsWithMargins(childAt, this.bounds);
                    getItemOffsets(this.insets, childAt, parent, state);
                    for (ContextDependentDecoration contextDependentDecoration : list) {
                        BoundChildDecoration boundChildDecoration = contextDependentDecoration.inflatedDecoration;
                        if (contextDependentDecoration.inflatedDecoration == null) {
                            boundChildDecoration = getOrInflate(contextDependentDecoration, parent.getContext(), data);
                        }
                        if (isOnDrawOver) {
                            boundChildDecoration.onDrawOver(c, childAt, this.bounds, this.insets);
                        } else {
                            boundChildDecoration.onDrawUnder(c, childAt, this.bounds, this.insets);
                        }
                    }
                }
            }
        }
    }

    private BoundChildDecoration getOrInflate(ContextDependentDecoration contextDependentDecoration, Context context, Data data) {
        BoundChildDecoration boundChildDecoration = this.decorationCache.get(contextDependentDecoration.id);
        if (boundChildDecoration == null) {
            BoundChildDecoration apply = contextDependentDecoration.rawDecoration.apply(context, data);
            this.decorationCache.put(contextDependentDecoration.id, apply);
            return apply;
        }
        return boundChildDecoration;
    }

    /* loaded from: classes.dex */
    public static class ContextDependentDecoration {
        final String id;
        final BoundChildDecoration inflatedDecoration;
        final ContextDependentProperty<BoundChildDecoration> rawDecoration;

        public boolean equals(Object obj) {
            if (obj instanceof ContextDependentDecoration) {
                ContextDependentDecoration contextDependentDecoration = (ContextDependentDecoration) obj;
                if (Objects.equals(this.id, contextDependentDecoration.id) && Objects.equals(this.inflatedDecoration, contextDependentDecoration.inflatedDecoration)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(this.id, this.inflatedDecoration);
        }
    }
}
