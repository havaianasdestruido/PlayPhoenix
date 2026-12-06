package com.google.android.play.cardview;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import com.google.android.play.R;

/* loaded from: classes2.dex */
public class RoundRectDrawableWithShadow extends CardViewBackgroundDrawable {
    private static RectF sCornerRect;
    private final RectF mCardBounds;
    private Paint mCornerShadowPaint;
    private Path mCornerShadowPath;
    private boolean mDirty;
    private Paint mEdgeShadowPaint;
    private float mRawShadowSize;
    private final int mShadowEndColor;
    private float mShadowSize;
    private final int mShadowStartColor;

    public RoundRectDrawableWithShadow(Resources resources, ColorStateList colorStateList, float radius, float shadowSize, float inset) {
        super(colorStateList, radius, inset);
        this.mDirty = true;
        this.mShadowStartColor = resources.getColor(R.color.play_card_shadow_start_color);
        this.mShadowEndColor = resources.getColor(R.color.play_card_shadow_end_color);
        setShadowSize(shadowSize);
        Paint paint = new Paint(5);
        this.mCornerShadowPaint = paint;
        paint.setStyle(Paint.Style.FILL);
        this.mCornerShadowPaint.setDither(true);
        this.mCardBounds = new RectF();
        this.mEdgeShadowPaint = new Paint(this.mCornerShadowPaint);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        this.mPaint.setAlpha(alpha);
        this.mCornerShadowPaint.setAlpha(alpha);
        this.mEdgeShadowPaint.setAlpha(alpha);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect bounds) {
        super.onBoundsChange(bounds);
        this.mDirty = true;
    }

    void setShadowSize(float shadowSize) {
        if (shadowSize < 0.0f) {
            throw new IllegalArgumentException("invalid shadow size");
        }
        if (this.mRawShadowSize == shadowSize) {
            return;
        }
        this.mRawShadowSize = shadowSize;
        this.mShadowSize = shadowSize * 1.5f;
        this.mDirty = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter cf) {
        this.mPaint.setColorFilter(cf);
        this.mCornerShadowPaint.setColorFilter(cf);
        this.mEdgeShadowPaint.setColorFilter(cf);
    }

    @Override // com.google.android.play.cardview.CardViewBackgroundDrawable, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.mDirty) {
            buildComponents(getBounds());
            this.mDirty = false;
        }
        canvas.translate(0.0f, this.mRawShadowSize / 2.0f);
        drawShadow(canvas);
        canvas.translate(0.0f, (-this.mRawShadowSize) / 2.0f);
        if (Build.VERSION.SDK_INT >= 17) {
            canvas.drawRoundRect(this.mCardBounds, this.mCornerRadius, this.mCornerRadius, this.mPaint);
            return;
        }
        if (sCornerRect == null) {
            sCornerRect = new RectF();
        }
        float f = this.mCornerRadius * 2.0f;
        float width = this.mCardBounds.width() - f;
        float height = this.mCardBounds.height() - f;
        sCornerRect.set(this.mCardBounds.left, this.mCardBounds.top, this.mCardBounds.left + (this.mCornerRadius * 2.0f), this.mCardBounds.top + (this.mCornerRadius * 2.0f));
        canvas.drawArc(sCornerRect, 180.0f, 90.0f, true, this.mPaint);
        sCornerRect.offset(width, 0.0f);
        canvas.drawArc(sCornerRect, 270.0f, 90.0f, true, this.mPaint);
        sCornerRect.offset(0.0f, height);
        canvas.drawArc(sCornerRect, 0.0f, 90.0f, true, this.mPaint);
        sCornerRect.offset(-width, 0.0f);
        canvas.drawArc(sCornerRect, 90.0f, 90.0f, true, this.mPaint);
        canvas.drawRect(this.mCornerRadius + this.mCardBounds.left, this.mCardBounds.top, this.mCardBounds.right - this.mCornerRadius, this.mCornerRadius + this.mCardBounds.top, this.mPaint);
        canvas.drawRect(this.mCornerRadius + this.mCardBounds.left, this.mCardBounds.bottom - this.mCornerRadius, this.mCardBounds.right - this.mCornerRadius, this.mCardBounds.bottom, this.mPaint);
        canvas.drawRect(this.mCardBounds.left, this.mCornerRadius + this.mCardBounds.top, this.mCardBounds.right, this.mCardBounds.bottom - this.mCornerRadius, this.mPaint);
    }

    private void drawShadow(Canvas canvas) {
        float f = (-this.mCornerRadius) - this.mShadowSize;
        float f2 = this.mCornerRadius + (this.mRawShadowSize / 2.0f);
        float f3 = f2 * 2.0f;
        boolean z = this.mCardBounds.width() - f3 > 0.0f;
        boolean z2 = this.mCardBounds.height() - f3 > 0.0f;
        int save = canvas.save();
        canvas.translate(this.mCardBounds.left + f2, this.mCardBounds.top + f2);
        canvas.drawPath(this.mCornerShadowPath, this.mCornerShadowPaint);
        if (z) {
            canvas.drawRect(0.0f, f, this.mCardBounds.width() - f3, -this.mCornerRadius, this.mEdgeShadowPaint);
        }
        canvas.restoreToCount(save);
        int save2 = canvas.save();
        canvas.translate(this.mCardBounds.right - f2, this.mCardBounds.bottom - f2);
        canvas.rotate(180.0f);
        canvas.drawPath(this.mCornerShadowPath, this.mCornerShadowPaint);
        if (z) {
            canvas.drawRect(0.0f, f, this.mCardBounds.width() - f3, (-this.mCornerRadius) + this.mShadowSize, this.mEdgeShadowPaint);
        }
        canvas.restoreToCount(save2);
        int save3 = canvas.save();
        canvas.translate(this.mCardBounds.left + f2, this.mCardBounds.bottom - f2);
        canvas.rotate(270.0f);
        canvas.drawPath(this.mCornerShadowPath, this.mCornerShadowPaint);
        if (z2) {
            canvas.drawRect(0.0f, f, this.mCardBounds.height() - f3, -this.mCornerRadius, this.mEdgeShadowPaint);
        }
        canvas.restoreToCount(save3);
        int save4 = canvas.save();
        canvas.translate(this.mCardBounds.right - f2, this.mCardBounds.top + f2);
        canvas.rotate(90.0f);
        canvas.drawPath(this.mCornerShadowPath, this.mCornerShadowPaint);
        if (z2) {
            canvas.drawRect(0.0f, f, this.mCardBounds.height() - f3, -this.mCornerRadius, this.mEdgeShadowPaint);
        }
        canvas.restoreToCount(save4);
    }

    private void buildShadowCorners() {
        RectF rectF = new RectF(-this.mCornerRadius, -this.mCornerRadius, this.mCornerRadius, this.mCornerRadius);
        RectF rectF2 = new RectF(rectF);
        float f = this.mShadowSize;
        rectF2.inset(-f, -f);
        Path path = this.mCornerShadowPath;
        if (path == null) {
            this.mCornerShadowPath = new Path();
        } else {
            path.reset();
        }
        this.mCornerShadowPath.setFillType(Path.FillType.EVEN_ODD);
        this.mCornerShadowPath.moveTo(-this.mCornerRadius, 0.0f);
        this.mCornerShadowPath.rLineTo(-this.mShadowSize, 0.0f);
        this.mCornerShadowPath.arcTo(rectF2, 180.0f, 90.0f, false);
        this.mCornerShadowPath.arcTo(rectF, 270.0f, -90.0f, false);
        this.mCornerShadowPath.close();
        float f2 = this.mCornerRadius / (this.mCornerRadius + this.mShadowSize);
        if (this.mCornerRadius + this.mShadowSize > 0.0f) {
            Paint paint = this.mCornerShadowPaint;
            float f3 = this.mShadowSize + this.mCornerRadius;
            int i = this.mShadowStartColor;
            paint.setShader(new RadialGradient(0.0f, 0.0f, f3, new int[]{i, i, this.mShadowEndColor}, new float[]{0.0f, f2, 1.0f}, Shader.TileMode.CLAMP));
        }
        Paint paint2 = this.mEdgeShadowPaint;
        float f4 = (-this.mCornerRadius) + this.mShadowSize;
        float f5 = (-this.mCornerRadius) - this.mShadowSize;
        int i2 = this.mShadowStartColor;
        paint2.setShader(new LinearGradient(0.0f, f4, 0.0f, f5, new int[]{i2, i2, this.mShadowEndColor}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
    }

    private void buildComponents(Rect bounds) {
        this.mCardBounds.set(bounds);
        if (this.mInsetOverrides != null) {
            this.mCardBounds.left += this.mInsetOverrides.left == -1 ? this.mInset : this.mInsetOverrides.left;
            this.mCardBounds.top += this.mInsetOverrides.top == -1 ? this.mInset : this.mInsetOverrides.top;
            this.mCardBounds.right -= this.mInsetOverrides.right == -1 ? this.mInset : this.mInsetOverrides.right;
            this.mCardBounds.bottom -= this.mInsetOverrides.bottom == -1 ? this.mInset : this.mInsetOverrides.bottom;
        } else {
            this.mCardBounds.inset(this.mInset, this.mInset);
        }
        buildShadowCorners();
    }
}
