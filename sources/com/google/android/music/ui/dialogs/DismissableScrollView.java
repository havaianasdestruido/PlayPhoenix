package com.google.android.music.ui.dialogs;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.ScrollView;

/* loaded from: classes2.dex */
public class DismissableScrollView extends ScrollView {
    private ScrollDismissListener listener;
    private boolean mInPotentialDismissGesture;
    private float mSlop;
    private float mTopYValue;

    /* loaded from: classes2.dex */
    public interface ScrollDismissListener {
        void onScrollDismiss();
    }

    public DismissableScrollView(Context context) {
        super(context);
        this.mSlop = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public DismissableScrollView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.mSlop = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public DismissableScrollView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mSlop = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public void setListener(ScrollDismissListener newListener) {
        this.listener = newListener;
    }

    private void checkForDismissGesture(MotionEvent event) {
        ScrollDismissListener scrollDismissListener;
        int action = event.getAction();
        if (action == 0) {
            if (computeVerticalScrollOffset() < this.mSlop) {
                this.mInPotentialDismissGesture = true;
                this.mTopYValue = event.getY();
                return;
            }
            return;
        }
        if (action != 1) {
            if (action == 2) {
                if (this.mInPotentialDismissGesture && event.getY() - this.mTopYValue > this.mSlop && (scrollDismissListener = this.listener) != null) {
                    scrollDismissListener.onScrollDismiss();
                    this.mInPotentialDismissGesture = false;
                    return;
                }
                return;
            } else if (action != 3) {
                return;
            }
        }
        this.mInPotentialDismissGesture = false;
    }

    @Override // android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        boolean onTouchEvent = super.onTouchEvent(event);
        checkForDismissGesture(event);
        return onTouchEvent;
    }
}
