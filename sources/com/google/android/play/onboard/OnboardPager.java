package com.google.android.play.onboard;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.google.android.play.widget.UserAwareViewPager;

/* loaded from: classes2.dex */
public class OnboardPager extends UserAwareViewPager {
    protected boolean mAllowSwipeToNext;
    protected boolean mAllowSwipeToPrevious;
    protected float mLastX;

    public OnboardPager(Context context) {
        super(context);
        this.mAllowSwipeToNext = true;
        this.mAllowSwipeToPrevious = true;
    }

    public OnboardPager(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mAllowSwipeToNext = true;
        this.mAllowSwipeToPrevious = true;
    }

    public void setAllowSwipeToNext(boolean allow) {
        this.mAllowSwipeToNext = allow;
    }

    public void setAllowSwipeToPrevious(boolean allow) {
        this.mAllowSwipeToPrevious = allow;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.viewpager.widget.ViewPagerShim, androidx.viewpager.widget.ViewPager
    public boolean pageLeft() {
        return allowScrolling(-1) && super.pageLeft();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.viewpager.widget.ViewPagerShim, androidx.viewpager.widget.ViewPager
    public boolean pageRight() {
        return allowScrolling(1) && super.pageRight();
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        if (event.getPointerCount() <= 1 && shouldAllowTouchEvent(event)) {
            try {
                return super.onInterceptTouchEvent(event);
            } catch (IllegalArgumentException e) {
                event.setAction(3);
                return super.onInterceptTouchEvent(event);
            }
        }
        return false;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (shouldAllowTouchEvent(event)) {
            try {
                return super.onTouchEvent(event);
            } catch (IllegalArgumentException e) {
                event.setAction(3);
                return super.onTouchEvent(event);
            }
        }
        return true;
    }

    protected boolean shouldAllowTouchEvent(MotionEvent event) {
        boolean z = event.getPointerCount() > 1;
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            this.mLastX = event.getX(0);
        } else if (actionMasked != 2) {
            if (actionMasked == 5 || actionMasked == 6) {
                return false;
            }
        } else if (z) {
            return false;
        } else {
            float x = event.getX(0);
            this.mLastX = x;
            if (!allowScrolling((int) Math.signum(-(x - this.mLastX)))) {
                return false;
            }
        }
        return true;
    }

    protected boolean allowScrolling(int direction) {
        int currentVisualItem = getCurrentVisualItem();
        int count = getAdapter() == null ? 0 : getAdapter().getCount();
        if (direction < 0 && currentVisualItem > 0) {
            return isRtl() ? this.mAllowSwipeToNext : this.mAllowSwipeToPrevious;
        } else if (direction <= 0 || currentVisualItem >= count - 1) {
            return true;
        } else {
            return isRtl() ? this.mAllowSwipeToPrevious : this.mAllowSwipeToNext;
        }
    }
}
