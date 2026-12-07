package com.google.android.play.headerlist;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;

/* loaded from: classes2.dex */
public class PlayHeaderStatusBarUnderlay extends View implements Animator.AnimatorListener {
    private static Interpolator sLinearInterpolator;
    private ObjectAnimator mAlphaAnimator;
    private int mDrawHeight;
    private int mFadeDirection;
    private int mOverlayColor;
    private final Paint mPaint;
    private boolean mProtectingControls;
    private int mStatusBarHeight;
    private int mUnderlayColor;

    public PlayHeaderStatusBarUnderlay(Context context) {
        this(context, null);
    }

    public PlayHeaderStatusBarUnderlay(Context context, AttributeSet attrs) {
        super(context, attrs);
        if (PlayHeaderListLayout.SUPPORT_DRAW_STATUS_BAR) {
            Paint paint = new Paint();
            this.mPaint = paint;
            paint.setAntiAlias(false);
            setAlpha(0.0f);
            return;
        }
        this.mPaint = null;
    }

    public void initColors(int overlayColor, int underlayColor) {
        this.mOverlayColor = overlayColor;
        this.mUnderlayColor = underlayColor;
    }

    public void setStatusBarHeight(int statusBarHeight) {
        if (PlayHeaderListLayout.SUPPORT_DRAW_STATUS_BAR && this.mStatusBarHeight != statusBarHeight) {
            this.mStatusBarHeight = statusBarHeight;
            invalidate();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (!PlayHeaderListLayout.SUPPORT_DRAW_STATUS_BAR) {
            return;
        }
        int width = getWidth();
        this.mPaint.setColor(this.mUnderlayColor);
        float f = width;
        canvas.drawRect(0.0f, 0.0f, f, this.mDrawHeight, this.mPaint);
        if (this.mDrawHeight > this.mStatusBarHeight) {
            this.mPaint.setColor(this.mOverlayColor);
            canvas.drawRect(0.0f, this.mStatusBarHeight, f, this.mDrawHeight, this.mPaint);
        }
    }

    public void update(float bannerBottom, boolean controlsFloating, boolean controlsSqueezed) {
        int i;
        if (!PlayHeaderListLayout.SUPPORT_DRAW_STATUS_BAR) {
            return;
        }
        boolean z = this.mProtectingControls;
        this.mProtectingControls = controlsFloating || controlsSqueezed;
        int round = Math.round(bannerBottom);
        if (this.mProtectingControls && (i = this.mStatusBarHeight) > round) {
            round = i;
        }
        if (bannerBottom >= 1.0f || controlsFloating) {
            setDrawHeight(round);
            fade(1, false);
            return;
        }
        int i2 = this.mProtectingControls ? 1 : 2;
        if (this.mFadeDirection == i2) {
            return;
        }
        if (!this.mProtectingControls && z) {
            round = this.mStatusBarHeight;
        }
        setDrawHeight(round);
        if (round == 0) {
            fade(2, false);
        } else {
            fade(i2, true);
        }
    }

    private void setDrawHeight(int height) {
        if (this.mDrawHeight == height) {
            return;
        }
        this.mDrawHeight = height;
        invalidate();
    }

    private void fade(int direction, boolean animate) {
        float alpha = getAlpha();
        ObjectAnimator objectAnimator = this.mAlphaAnimator;
        if (objectAnimator != null && objectAnimator.isStarted()) {
            alpha = ((Float) this.mAlphaAnimator.getAnimatedValue()).floatValue();
            this.mAlphaAnimator.cancel();
        }
        float f = direction == 1 ? 1.0f : 0.0f;
        if (animate && alpha != f) {
            if (sLinearInterpolator == null) {
                sLinearInterpolator = new LinearInterpolator();
            }
            this.mFadeDirection = direction;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, ALPHA, alpha, f);
            this.mAlphaAnimator = ofFloat;
            ofFloat.setDuration((long) (Math.abs(f - alpha) * 300.0f));
            this.mAlphaAnimator.setInterpolator(sLinearInterpolator);
            this.mAlphaAnimator.addListener(this);
            this.mAlphaAnimator.start();
            return;
        }
        setAlpha(f);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        setLayerType(2, null);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        if (animation == this.mAlphaAnimator) {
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
    public void onAnimationCancel(Animator animation) {
        if (animation == this.mAlphaAnimator) {
            this.mFadeDirection = 0;
            this.mAlphaAnimator = null;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
    }
}
