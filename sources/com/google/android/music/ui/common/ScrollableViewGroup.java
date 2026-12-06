package com.google.android.music.ui.common;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.Scroller;

/* loaded from: classes2.dex */
public abstract class ScrollableViewGroup extends ViewGroup {
    private static final Interpolator INTERPOLATOR = new Interpolator() { // from class: com.google.android.music.ui.common.ScrollableViewGroup.1
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float t) {
            float f = t - 1.0f;
            return (f * f * f * f * f) + 1.0f;
        }
    };
    private float flingVelocity;
    private boolean flingable;
    protected boolean isBeingDragged;
    private float[] lastPosition;
    private final int[] limits;
    private int maximumVelocity;
    private int minimumVelocity;
    private boolean receivedDown;
    private boolean scrollEnabled;
    protected Scroller scroller;
    private int touchSlop;
    private VelocityTracker velocityTracker;
    private boolean vertical;

    public ScrollableViewGroup(Context context) {
        super(context);
        this.lastPosition = new float[]{0.0f, 0.0f};
        this.limits = new int[]{-2147483647, Integer.MAX_VALUE};
        this.flingVelocity = 0.0f;
        this.vertical = true;
        this.flingable = true;
        this.isBeingDragged = false;
        this.scrollEnabled = true;
        this.receivedDown = false;
        Context context2 = getContext();
        setFocusable(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context2);
        this.touchSlop = viewConfiguration.getScaledTouchSlop();
        this.minimumVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.maximumVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.scroller = new Scroller(context2, INTERPOLATOR);
    }

    public ScrollableViewGroup(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.lastPosition = new float[]{0.0f, 0.0f};
        this.limits = new int[]{-2147483647, Integer.MAX_VALUE};
        this.flingVelocity = 0.0f;
        this.vertical = true;
        this.flingable = true;
        this.isBeingDragged = false;
        this.scrollEnabled = true;
        this.receivedDown = false;
        Context context2 = getContext();
        setFocusable(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context2);
        this.touchSlop = viewConfiguration.getScaledTouchSlop();
        this.minimumVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.maximumVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.scroller = new Scroller(context2, INTERPOLATOR);
    }

    public ScrollableViewGroup(Context context, AttributeSet attrs, int defState) {
        super(context, attrs, defState);
        this.lastPosition = new float[]{0.0f, 0.0f};
        this.limits = new int[]{-2147483647, Integer.MAX_VALUE};
        this.flingVelocity = 0.0f;
        this.vertical = true;
        this.flingable = true;
        this.isBeingDragged = false;
        this.scrollEnabled = true;
        this.receivedDown = false;
        Context context2 = getContext();
        setFocusable(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context2);
        this.touchSlop = viewConfiguration.getScaledTouchSlop();
        this.minimumVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.maximumVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.scroller = new Scroller(context2, INTERPOLATOR);
    }

    public void setVertical(boolean value) {
        this.vertical = value;
    }

    public void setFlingable(boolean value) {
        this.flingable = value;
    }

    public void setScrollEnabled(boolean value) {
        this.scrollEnabled = value;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        return shouldStartDrag(event);
    }

    private boolean shouldStartDrag(MotionEvent event) {
        if (this.scrollEnabled) {
            if (this.isBeingDragged) {
                this.isBeingDragged = false;
                return false;
            }
            int action = event.getAction();
            if (action == 0) {
                updatePosition(event);
                if (!this.scroller.isFinished()) {
                    startDrag();
                    return true;
                }
                this.receivedDown = true;
            } else if (action == 2 && motionShouldStartDrag(event)) {
                updatePosition(event);
                startDrag();
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0038, code lost:
        if (r0 != 3) goto L24;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getAction()
            boolean r1 = r5.flingable
            if (r1 == 0) goto L17
            android.view.VelocityTracker r1 = r5.velocityTracker
            if (r1 != 0) goto L12
            android.view.VelocityTracker r1 = android.view.VelocityTracker.obtain()
            r5.velocityTracker = r1
        L12:
            android.view.VelocityTracker r1 = r5.velocityTracker
            r1.addMovement(r6)
        L17:
            boolean r1 = r5.isBeingDragged
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L32
            boolean r6 = r5.shouldStartDrag(r6)
            if (r6 == 0) goto L24
            return r3
        L24:
            if (r0 != r3) goto L31
            boolean r6 = r5.receivedDown
            if (r6 == 0) goto L31
            r5.receivedDown = r2
            boolean r6 = r5.performClick()
            return r6
        L31:
            return r3
        L32:
            r1 = 3
            if (r0 == r3) goto L4e
            r4 = 2
            if (r0 == r4) goto L3b
            if (r0 == r1) goto L4e
            goto L58
        L3b:
            float r6 = r5.updatePositionAndComputeDelta(r6)
            int r0 = r5.getScroll()
            int r6 = java.lang.Math.round(r6)
            int r0 = r0 + r6
            r5.scrollTo(r0)
            r5.receivedDown = r2
            goto L58
        L4e:
            if (r0 != r1) goto L52
            r6 = 1
            goto L53
        L52:
            r6 = 0
        L53:
            r5.stopDrag(r6)
            r5.receivedDown = r2
        L58:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.ui.common.ScrollableViewGroup.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean showContextMenuForChild(View originalView) {
        requestDisallowInterceptTouchEvent(true);
        return super.showContextMenuForChild(originalView);
    }

    protected void updatePosition(MotionEvent event) {
        this.lastPosition[0] = event.getX();
        this.lastPosition[1] = event.getY();
    }

    private void startDrag() {
        if (!this.isBeingDragged && this.scroller.isFinished()) {
            dragStarted();
        }
        this.isBeingDragged = true;
        this.flingVelocity = 0.0f;
        this.scroller.abortAnimation();
    }

    private void stopDrag(boolean cancelled) {
        VelocityTracker velocityTracker;
        this.isBeingDragged = false;
        if (!cancelled && this.flingable && getChildCount() > 0) {
            float currentVelocity = getCurrentVelocity();
            int i = this.minimumVelocity;
            if (currentVelocity > i || currentVelocity < (-i)) {
                fling(-currentVelocity);
            } else {
                onMoveFinished(0.0f);
            }
        } else {
            onMoveFinished(0.0f);
        }
        if (this.flingable && (velocityTracker = this.velocityTracker) != null) {
            velocityTracker.recycle();
            this.velocityTracker = null;
        }
    }

    private boolean motionShouldStartDrag(MotionEvent event) {
        float x = event.getX() - this.lastPosition[0];
        float y = event.getY() - this.lastPosition[1];
        int i = this.touchSlop;
        boolean z = x > ((float) i) || x < ((float) (-i));
        int i2 = this.touchSlop;
        boolean z2 = y > ((float) i2) || y < ((float) (-i2));
        return this.vertical ? z2 && !z : z && !z2;
    }

    private float updatePositionAndComputeDelta(MotionEvent event) {
        boolean z = this.vertical;
        float f = this.lastPosition[z ? 1 : 0];
        updatePosition(event);
        return f - this.lastPosition[z ? 1 : 0];
    }

    public int getScroll() {
        if (this.vertical) {
            return getScrollY();
        }
        return getScrollX();
    }

    protected void scrollTo(int position) {
        if (this.vertical) {
            scrollTo(0, clampToScrollLimits(position));
        } else {
            scrollTo(clampToScrollLimits(position), 0);
        }
    }

    protected void onMoveFinished(float velocity) {
    }

    public void setScrollLimits(int start, int end) {
        int[] iArr = this.limits;
        iArr[0] = start;
        iArr[1] = end;
    }

    @Override // android.view.View
    public void computeScroll() {
        int currX;
        if (this.scroller.computeScrollOffset()) {
            if (this.vertical) {
                currX = this.scroller.getCurrY();
                scrollTo(0, currX);
            } else {
                currX = this.scroller.getCurrX();
                scrollTo(currX, 0);
            }
            invalidate();
            float f = this.flingVelocity;
            if (f != 0.0f) {
                onMoveFinished(f);
                this.flingVelocity = 0.0f;
            }
            if (currX == (this.vertical ? this.scroller.getFinalY() : this.scroller.getFinalX())) {
                this.scroller.abortAnimation();
                if (!this.isBeingDragged) {
                    dragEnded();
                }
            }
        }
    }

    private float getCurrentVelocity() {
        this.velocityTracker.computeCurrentVelocity(1000, this.maximumVelocity);
        if (this.vertical) {
            return this.velocityTracker.getYVelocity();
        }
        return this.velocityTracker.getXVelocity();
    }

    private void fling(float velocity) {
        this.flingVelocity = velocity;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        if (this.vertical) {
            int[] iArr = this.limits;
            this.scroller.fling(scrollX, scrollY, 0, (int) velocity, 0, 0, iArr[0], iArr[1]);
        } else {
            int[] iArr2 = this.limits;
            this.scroller.fling(scrollX, scrollY, (int) velocity, 0, iArr2[0], iArr2[1], 0, 0);
        }
        invalidate();
    }

    private int clampToScrollLimits(int value) {
        int[] iArr = this.limits;
        if (value < iArr[0]) {
            return iArr[0];
        }
        if (value > iArr[1]) {
            return iArr[1];
        }
        return value;
    }

    public void smoothScrollTo(int position) {
        smoothScrollTo(position, true);
    }

    public void smoothScrollTo(int position, boolean clamp) {
        if (clamp) {
            position = clampToScrollLimits(position);
        }
        int scroll = position - getScroll();
        if (this.vertical) {
            this.scroller.startScroll(0, getScrollY(), 0, scroll, 500);
        } else {
            this.scroller.startScroll(getScrollX(), 0, scroll, 0, 500);
        }
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void dragStarted() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void dragEnded() {
    }
}
