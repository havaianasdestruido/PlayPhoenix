package com.google.android.play.headerlist;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes.dex */
public class PlayHeaderStatusBarUnderlay extends View implements Animator.AnimatorListener {
    private ObjectAnimator mAlphaAnimator;
    private int mDrawHeight;
    private int mFadeDirection;
    private int mOverlayColor;
    private final Paint mPaint;
    private int mStatusBarHeight;
    private int mUnderlayColor;

    public PlayHeaderStatusBarUnderlay(Context context) {
        this(context, null);
    }

    public PlayHeaderStatusBarUnderlay(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (!PlayHeaderListLayout.SUPPORT_DRAW_STATUS_BAR) {
            this.mPaint = null;
            return;
        }
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(false);
        setAlpha(0.0f);
    }

    private void setDrawHeight(int i) {
        if (this.mDrawHeight == i) {
            return;
        }
        this.mDrawHeight = i;
        invalidate();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        if (animator == this.mAlphaAnimator) {
            this.mFadeDirection = 0;
            this.mAlphaAnimator = null;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (animator == this.mAlphaAnimator) {
            boolean z = this.mFadeDirection == 2;
            this.mFadeDirection = 0;
            this.mAlphaAnimator = null;
            if (z) {
                setMinimumHeight(0);
            }
            setLayerType(0, null);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        setLayerType(2, null);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (PlayHeaderListLayout.SUPPORT_DRAW_STATUS_BAR) {
            int width = getWidth();
            this.mPaint.setColor(this.mUnderlayColor);
            float f = width;
            canvas.drawRect(0.0f, 0.0f, f, this.mDrawHeight, this.mPaint);
            if (this.mDrawHeight > this.mStatusBarHeight) {
                this.mPaint.setColor(this.mOverlayColor);
                canvas.drawRect(0.0f, this.mStatusBarHeight, f, this.mDrawHeight, this.mPaint);
            }
        }
    }

    public void setStatusBarHeight(int i) {
        if (PlayHeaderListLayout.SUPPORT_DRAW_STATUS_BAR && this.mStatusBarHeight != i) {
            this.mStatusBarHeight = i;
            invalidate();
        }
    }
}
