package com.google.android.play.cardview;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* loaded from: classes2.dex */
public abstract class CardViewBackgroundDrawable extends Drawable {
    protected ColorStateList mColorStateList;
    protected float mCornerRadius;
    private int mDefaultColor;
    protected float mInset;
    protected Rect mInsetOverrides;
    protected Paint mPaint;

    public CardViewBackgroundDrawable(ColorStateList colorStateList, float radius, float inset) {
        this.mCornerRadius = radius;
        this.mColorStateList = colorStateList;
        this.mDefaultColor = colorStateList.getDefaultColor();
        Paint paint = new Paint(5);
        this.mPaint = paint;
        paint.setColor(this.mDefaultColor);
        this.mInset = inset;
    }

    public void setInsetOverrides(Rect insets) {
        this.mInsetOverrides = insets;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] states) {
        ColorStateList colorStateList = this.mColorStateList;
        if (colorStateList != null && colorStateList.isStateful()) {
            this.mPaint.setColor(this.mColorStateList.getColorForState(states, this.mDefaultColor));
            invalidateSelf();
            return true;
        }
        return super.onStateChange(states);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.mColorStateList;
        return colorStateList != null && colorStateList.isStateful();
    }

    public void setBackgroundColor(int color) {
        this.mColorStateList = null;
        this.mPaint.setColor(color);
        invalidateSelf();
    }

    public void setBackgroundColorStateList(ColorStateList colorStateList) {
        this.mColorStateList = colorStateList;
        this.mPaint.setColor(colorStateList.getColorForState(getState(), this.mColorStateList.getDefaultColor()));
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }
}
