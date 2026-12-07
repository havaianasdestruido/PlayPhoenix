package com.google.android.play.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;

/* loaded from: classes2.dex */
public class PulsatingDotDrawable extends Drawable implements Animatable {
    protected boolean mIsAnimating;
    protected final float mMinRadius;
    protected final long mOffsetMs;
    protected final Paint mPaint;
    protected final long mPeriodMs;
    protected final float mRadiusSpan;
    protected long mStartMs;

    public PulsatingDotDrawable(int color, long periodMs, long offsetMs, float minRadius, float maxRadius) {
        this.mPeriodMs = periodMs;
        this.mOffsetMs = offsetMs;
        this.mMinRadius = Math.max(0.0f, minRadius);
        this.mRadiusSpan = Math.min(maxRadius, 1.0f) - minRadius;
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        this.mPaint.setColor(color);
        this.mPaint.setStyle(Paint.Style.FILL_AND_STROKE);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int height = 0;
        int width = canvas.getWidth();
        float f = width;
        float height2 = canvas.getHeight();
        canvas.saveLayerAlpha(0.0f, 0.0f, f, height2, 255, 31);
        canvas.drawCircle(f / 2.0f, height2 / 2.0f, (calculateRadiusFraction() * Math.min(width, height)) / 2.0f, this.mPaint);
        canvas.restore();
        if (isRunning()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        this.mPaint.setAlpha(alpha);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter cf) {
        this.mPaint.setColorFilter(cf);
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.mIsAnimating;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (!isRunning()) {
            this.mStartMs = System.currentTimeMillis();
            this.mIsAnimating = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.mIsAnimating = false;
    }

    protected float calculateRadiusFraction() {
        long currentTimeMillis = System.currentTimeMillis() + this.mOffsetMs;
        long j = this.mPeriodMs;
        double d = ((float) (currentTimeMillis % j)) / ((float) j);
        Double.isNaN(d);
        return this.mMinRadius + (((((float) Math.sin(d * 6.283185307179586d)) * 0.5f) + 0.5f) * this.mRadiusSpan);
    }
}
