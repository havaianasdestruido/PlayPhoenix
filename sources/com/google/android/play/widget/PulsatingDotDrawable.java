package com.google.android.play.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public class PulsatingDotDrawable extends Drawable implements Animatable {
    protected boolean mIsAnimating;
    protected final float mMinRadius;
    protected final long mOffsetMs;
    protected final Paint mPaint;
    protected final long mPeriodMs;
    protected final float mRadiusSpan;
    protected long mStartMs;

    public PulsatingDotDrawable(int i, long j, long j2, float f, float f2) {
        this.mPeriodMs = j;
        this.mOffsetMs = j2;
        this.mMinRadius = Math.max(0.0f, f);
        this.mRadiusSpan = Math.min(f2, 1.0f) - f;
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        paint.setColor(i);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
    }

    protected float calculateRadiusFraction() {
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.mOffsetMs;
        long j2 = this.mPeriodMs;
        double d = ((float) ((currentTimeMillis + j) % j2)) / ((float) j2);
        Double.isNaN(d);
        return this.mMinRadius + (((((float) Math.sin(d * 6.283185307179586d)) * 0.5f) + 0.5f) * this.mRadiusSpan);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int height;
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

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.mIsAnimating;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.mPaint.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.mPaint.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (isRunning()) {
            return;
        }
        this.mStartMs = System.currentTimeMillis();
        this.mIsAnimating = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.mIsAnimating = false;
    }
}
