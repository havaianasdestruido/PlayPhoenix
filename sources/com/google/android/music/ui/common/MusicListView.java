package com.google.android.music.ui.common;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ListView;
import com.google.android.gsf.Gservices;
import com.google.android.music.utils.MusicUtils;
import com.google.common.collect.Lists;
import java.util.List;

/* loaded from: classes2.dex */
public class MusicListView extends ListView {
    boolean mDrawingFix;
    private List<View> mHeaderViews;

    public MusicListView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mDrawingFix = true;
        this.mHeaderViews = Lists.newLinkedList();
        this.mDrawingFix = Gservices.getBoolean(context.getContentResolver(), "music_overdraw_listview", true);
    }

    @Override // android.widget.ListView
    public void addHeaderView(View v, Object data, boolean isSelectable) {
        super.addHeaderView(v, data, isSelectable);
        this.mHeaderViews.add(v);
    }

    @Override // android.widget.ListView
    public void addHeaderView(View v) {
        super.addHeaderView(v);
        this.mHeaderViews.add(v);
    }

    @Override // android.widget.AbsListView, android.view.View
    public void draw(Canvas c) {
        if (this.mDrawingFix) {
            Drawable background = getBackground();
            if (background != null) {
                background.draw(c);
            }
            View childAt = getChildAt(getChildCount() - 1);
            if (childAt != null) {
                Rect rect = new Rect();
                getDrawingRect(rect);
                int bottom = childAt.getBottom();
                rect.bottom = bottom;
                Rect clipBounds = c.getClipBounds();
                if (clipBounds.intersect(rect) && !clipBounds.isEmpty()) {
                    Drawable divider = getDivider();
                    if (divider != null) {
                        Rect bounds = divider.getBounds();
                        bounds.offsetTo(bounds.left, bottom);
                        divider.setBounds(bounds);
                        divider.draw(c);
                    }
                    c.clipRect(clipBounds);
                }
                super.draw(c);
                return;
            }
            return;
        }
        super.draw(c);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    protected void onFocusChanged(boolean gainFocus, int direction, Rect previouslyFocusedRect) {
        if (gainFocus) {
            int firstVisiblePosition = getFirstVisiblePosition();
            int childCount = getChildCount();
            int[] iArr = new int[childCount];
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                iArr[i] = childAt == null ? 0 : childAt.getTop();
            }
            super.onFocusChanged(gainFocus, direction, previouslyFocusedRect);
            int selectedItemPosition = getSelectedItemPosition();
            int i2 = selectedItemPosition - firstVisiblePosition;
            if (i2 >= 0 && i2 < childCount) {
                setSelectionFromTop(selectedItemPosition, iArr[i2]);
                return;
            }
            return;
        }
        super.onFocusChanged(gainFocus, direction, previouslyFocusedRect);
    }

    @Override // android.widget.AbsListView
    public void invalidateViews() {
        MusicUtils.assertUiThread();
        super.invalidateViews();
    }
}
