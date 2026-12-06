package com.google.android.play.cardview;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;

/* loaded from: classes2.dex */
public class RoundRectDrawable extends CardViewBackgroundDrawable {
    private final RectF mBoundsF;
    private final Rect mBoundsI;

    public RoundRectDrawable(ColorStateList colorStateList, float radius, float inset) {
        super(colorStateList, radius, inset);
        this.mBoundsF = new RectF();
        this.mBoundsI = new Rect();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.drawRoundRect(this.mBoundsF, this.mCornerRadius, this.mCornerRadius, this.mPaint);
    }

    private void updateBounds(Rect bounds) {
        this.mBoundsI.set(bounds);
        int ceil = (int) Math.ceil(this.mInset);
        if (this.mInsetOverrides != null) {
            this.mBoundsI.left += this.mInsetOverrides.left == -1 ? ceil : this.mInsetOverrides.left;
            this.mBoundsI.top += this.mInsetOverrides.top == -1 ? ceil : this.mInsetOverrides.top;
            this.mBoundsI.right -= this.mInsetOverrides.right == -1 ? ceil : this.mInsetOverrides.right;
            Rect rect = this.mBoundsI;
            int i = rect.bottom;
            if (this.mInsetOverrides.bottom != -1) {
                ceil = this.mInsetOverrides.bottom;
            }
            rect.bottom = i - ceil;
        } else {
            this.mBoundsI.inset(ceil, ceil);
        }
        this.mBoundsF.set(this.mBoundsI);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect bounds) {
        super.onBoundsChange(bounds);
        updateBounds(bounds);
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.mBoundsI, this.mCornerRadius);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter cf) {
    }
}
