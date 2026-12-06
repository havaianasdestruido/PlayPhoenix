package com.google.android.libraries.bind.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public class TransparentFrameLayout extends FrameLayout {
    public TransparentFrameLayout(Context context) {
        this(context, null, 0);
    }

    public TransparentFrameLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public TransparentFrameLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override // android.view.View
    protected boolean onSetAlpha(int alpha) {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        for (int i = 0; i < getChildCount(); i++) {
            getChildAt(i).setAlpha(getAlpha());
        }
    }
}
