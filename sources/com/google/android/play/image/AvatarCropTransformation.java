package com.google.android.play.image;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.support.v4.util.LruCache;
import com.google.android.play.R;

/* loaded from: classes2.dex */
public class AvatarCropTransformation implements BitmapTransformation {
    private static int mActiveCacheConfig;
    private static AvatarCropTransformation sInstanceForNoRingNoForceFill;
    private static AvatarCropTransformation sInstanceForRingNoForceFill;
    private final Paint mCropPaint;
    private final int mDecorationThresholdMax;
    private final int mDecorationThresholdMin;
    private final Paint mDefaultOutlinePaint;
    private final Paint mDefaultRingPaint;
    private final Rect mDestinationRectangle;
    private final boolean mDisableShadow;
    private final boolean mDrawRingAboveThreshold;
    private final float mDropShadowSizeMax;
    private final float mDropShadowSizeMin;
    private final Paint mFillToSizePaint;
    private final int mFocusedOutlineColor;
    private boolean mForceFill;
    private final Paint mHighlightOutlinePaint;
    private final Paint mPressedFillPaint;
    private final int mPressedOutlineColor;
    private final RectF mRectangle;
    private final Paint mResizePaint;
    private final int mRingSizeMax;
    private final int mRingSizeMin;
    private final Rect mSourceRectangle;
    private static LruCache<Integer, AvatarCropTransformation> sInstancesForRingWithFill = new LruCache<>(10);
    private static LruCache<Integer, AvatarCropTransformation> sInstancesForNoRingWithFill = new LruCache<>(10);
    private static LruCache<Integer, AvatarCropTransformation> sInstancesForNoRingNoShadowWithFill = new LruCache<>(10);
    private static LruCache<Integer, AvatarCropTransformation> sInstancesForGreyRingNoShadowWithFill = new LruCache<>(10);

    public static synchronized AvatarCropTransformation getFullAvatarCrop(Resources res) {
        AvatarCropTransformation avatarCropTransformation;
        synchronized (AvatarCropTransformation.class) {
            checkConfigurationChanges(res.getConfiguration());
            if (sInstanceForRingNoForceFill == null) {
                sInstanceForRingNoForceFill = new AvatarCropTransformation(res, true, res.getColor(R.color.play_white), false, false, false);
            }
            avatarCropTransformation = sInstanceForRingNoForceFill;
        }
        return avatarCropTransformation;
    }

    public static synchronized AvatarCropTransformation getNoRingAvatarCrop(Resources res) {
        AvatarCropTransformation avatarCropTransformation;
        synchronized (AvatarCropTransformation.class) {
            checkConfigurationChanges(res.getConfiguration());
            if (sInstanceForNoRingNoForceFill == null) {
                sInstanceForNoRingNoForceFill = new AvatarCropTransformation(res, false, res.getColor(R.color.play_white), false, false, false);
            }
            avatarCropTransformation = sInstanceForNoRingNoForceFill;
        }
        return avatarCropTransformation;
    }

    private static synchronized void checkConfigurationChanges(Configuration config) {
        synchronized (AvatarCropTransformation.class) {
            int hashCode = config.hashCode();
            if (mActiveCacheConfig != hashCode) {
                clearInstances();
                mActiveCacheConfig = hashCode;
            }
        }
    }

    private static synchronized void clearInstances() {
        synchronized (AvatarCropTransformation.class) {
            sInstanceForRingNoForceFill = null;
            sInstanceForNoRingNoForceFill = null;
            sInstancesForRingWithFill.evictAll();
            sInstancesForNoRingWithFill.evictAll();
            sInstancesForNoRingNoShadowWithFill.evictAll();
        }
    }

    private AvatarCropTransformation(Resources res, boolean drawRingAboveThreshold, final int fillColor, boolean forceFill, boolean disableShadow, boolean greyRingMode) {
        int color;
        this.mDecorationThresholdMin = res.getDimensionPixelSize(R.dimen.play_avatar_decoration_threshold_min);
        this.mDecorationThresholdMax = res.getDimensionPixelSize(R.dimen.play_avatar_decoration_threshold_max);
        this.mRingSizeMin = res.getDimensionPixelSize(R.dimen.play_avatar_ring_size_min);
        if (greyRingMode) {
            this.mRingSizeMax = res.getDimensionPixelSize(R.dimen.play_avatar_ring_size_min);
            color = res.getColor(R.color.play_avatar_grey_ring_color);
        } else {
            this.mRingSizeMax = res.getDimensionPixelSize(R.dimen.play_avatar_ring_size_max);
            color = res.getColor(R.color.play_avatar_ring_color);
        }
        this.mDropShadowSizeMin = res.getDimensionPixelSize(R.dimen.play_avatar_drop_shadow_min) * 0.5f;
        this.mDropShadowSizeMax = res.getDimensionPixelSize(R.dimen.play_avatar_drop_shadow_max) * 0.5f;
        int color2 = res.getColor(R.color.play_avatar_outline);
        float dimensionPixelSize = res.getDimensionPixelSize(R.dimen.play_avatar_noring_outline) * 0.5f;
        Paint paint = new Paint();
        this.mDefaultOutlinePaint = paint;
        paint.setColor(color2);
        this.mDefaultOutlinePaint.setStrokeWidth(dimensionPixelSize);
        this.mDefaultOutlinePaint.setStyle(Paint.Style.STROKE);
        this.mDefaultOutlinePaint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.mDefaultRingPaint = paint2;
        paint2.setColor(color);
        this.mDefaultRingPaint.setStyle(Paint.Style.STROKE);
        this.mDefaultRingPaint.setAntiAlias(true);
        Paint paint3 = new Paint(2);
        this.mCropPaint = paint3;
        paint3.setAntiAlias(true);
        this.mResizePaint = new Paint(2);
        this.mRectangle = new RectF();
        Paint paint4 = new Paint();
        this.mPressedFillPaint = paint4;
        paint4.setColor(res.getColor(R.color.play_avatar_pressed_fill));
        this.mPressedFillPaint.setAntiAlias(true);
        this.mPressedFillPaint.setStyle(Paint.Style.FILL);
        this.mPressedOutlineColor = res.getColor(R.color.play_avatar_pressed_outline);
        this.mFocusedOutlineColor = res.getColor(R.color.play_avatar_focused_outline);
        Paint paint5 = new Paint();
        this.mHighlightOutlinePaint = paint5;
        paint5.setAntiAlias(true);
        this.mHighlightOutlinePaint.setStrokeWidth(dimensionPixelSize);
        this.mHighlightOutlinePaint.setStyle(Paint.Style.STROKE);
        Paint paint6 = new Paint();
        this.mFillToSizePaint = paint6;
        paint6.setColor(fillColor);
        this.mFillToSizePaint.setStyle(Paint.Style.FILL);
        this.mForceFill = forceFill;
        this.mSourceRectangle = new Rect();
        this.mDestinationRectangle = new Rect();
        this.mDrawRingAboveThreshold = drawRingAboveThreshold;
        this.mDisableShadow = disableShadow;
    }

    private float getDropShadowSize(int avatarWidth, int avatarHeight) {
        int max = Math.max(avatarWidth, avatarHeight);
        int i = this.mDecorationThresholdMin;
        if (max < i) {
            return 0.0f;
        }
        return interpolate(i, this.mDecorationThresholdMax, this.mDropShadowSizeMin, this.mDropShadowSizeMax, max);
    }

    private float getRingOutlineSize(int avatarWidth, int avatarHeight) {
        return interpolate(this.mDecorationThresholdMin, this.mDecorationThresholdMax, this.mRingSizeMin, this.mRingSizeMax, Math.max(avatarWidth, avatarHeight));
    }

    @Override // com.google.android.play.image.BitmapTransformation
    public int getTransformationInset(int outputWidth, int outputHeight) {
        if (Math.max(outputWidth, outputHeight) < this.mDecorationThresholdMin) {
            return 0;
        }
        return (int) ((getRingOutlineSize(outputWidth, outputHeight) * 2.0f) + getDropShadowSize(outputWidth, outputHeight));
    }

    @Override // com.google.android.play.image.BitmapTransformation
    public Bitmap transform(Bitmap source, int outputWidth, int outputHeight) {
        Bitmap createBitmap;
        float f;
        if (this.mForceFill || source != null) {
            int max = Math.max(outputWidth, outputHeight);
            boolean z = max >= this.mDecorationThresholdMin;
            float ringOutlineSize = this.mDrawRingAboveThreshold ? getRingOutlineSize(outputWidth, outputHeight) : 0.0f;
            float dropShadowSize = getDropShadowSize(outputWidth, outputHeight);
            float f2 = this.mDecorationThresholdMin;
            float f3 = this.mDecorationThresholdMax;
            float f4 = max;
            float f5 = ringOutlineSize;
            int transformationInset = getTransformationInset(outputWidth, outputHeight);
            int interpolate = ((int) interpolate(f2, f3, 48.0f, 64.0f, f4)) << 24;
            int width = source == null ? outputWidth : source.getWidth();
            int height = source == null ? outputHeight : source.getHeight();
            int max2 = Math.max(width, height);
            int min = Math.min(width, height);
            if (Math.abs(width - height) > 1 || max2 < max - transformationInset || min > max || this.mForceFill) {
                createBitmap = Bitmap.createBitmap(max, max, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.drawRect(0.0f, 0.0f, f4, f4, this.mFillToSizePaint);
                if (source != null) {
                    this.mSourceRectangle.set(0, 0, width, height);
                    float max3 = f4 / Math.max(width, height);
                    int i = (int) (width * max3);
                    int i2 = (int) (max3 * height);
                    int i3 = (max - i) / 2;
                    int i4 = (max - i2) / 2;
                    this.mDestinationRectangle.set(i3, i4, i + i3, i2 + i4);
                    canvas.drawBitmap(source, this.mSourceRectangle, this.mDestinationRectangle, this.mResizePaint);
                }
                width = createBitmap == null ? outputWidth : createBitmap.getWidth();
            } else {
                createBitmap = source;
            }
            this.mCropPaint.setShader(new BitmapShader(createBitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP));
            Bitmap createBitmap2 = Bitmap.createBitmap(max, max, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap2);
            float f6 = f4 / 2.0f;
            if (!z) {
                f = 1.0f;
            } else {
                f = dropShadowSize + 1.0f;
                canvas2.translate(dropShadowSize / 2.0f, 0.0f);
            }
            float f7 = outputWidth - f;
            this.mRectangle.set(0.0f, 0.0f, f7, f7);
            if (z) {
                if (!this.mDisableShadow) {
                    drawOutline(canvas2, dropShadowSize, interpolate);
                }
                drawAvatar(canvas2, width, f6, f5, ((f4 - dropShadowSize) - Math.max(1.0f, f5 * 2.0f)) / width);
                if (this.mDrawRingAboveThreshold) {
                    drawRing(canvas2, f5);
                }
            } else {
                drawAvatar(canvas2, width, f6, 0.0f, 1.0f);
                drawOutline(canvas2, 0.0f, 0);
            }
            this.mCropPaint.setShader(null);
            return createBitmap2;
        }
        return null;
    }

    private float interpolate(float fromRangeMin, float fromRangeMax, float toRangeMin, float toRangeMax, float from) {
        if (from <= fromRangeMin) {
            return toRangeMin;
        }
        if (from >= fromRangeMax) {
            return toRangeMax;
        }
        if (fromRangeMin == fromRangeMax) {
            return toRangeMin;
        }
        return toRangeMin + (((from - fromRangeMin) * (toRangeMax - toRangeMin)) / (fromRangeMax - fromRangeMin));
    }

    private void drawAvatar(Canvas canvas, int sourceSize, float cornerRadius, float extraInset, float scale) {
        float f = this.mRectangle.left;
        float f2 = this.mRectangle.right;
        float f3 = this.mRectangle.top;
        float f4 = this.mRectangle.bottom;
        this.mRectangle.left = 0.0f;
        this.mRectangle.top = 0.0f;
        float f5 = sourceSize;
        this.mRectangle.right = f5;
        this.mRectangle.bottom = f5;
        canvas.save();
        canvas.scale(scale, scale);
        canvas.translate(extraInset, extraInset);
        canvas.drawRoundRect(this.mRectangle, cornerRadius, cornerRadius, this.mCropPaint);
        canvas.restore();
        this.mRectangle.left = f;
        this.mRectangle.right = f2;
        this.mRectangle.top = f3;
        this.mRectangle.bottom = f4;
    }

    private void drawOutline(Canvas canvas, float dropShadowRadius, int dropShadowColor) {
        float f = this.mRectangle.left;
        float f2 = this.mRectangle.right;
        float f3 = this.mRectangle.top;
        float f4 = this.mRectangle.bottom;
        this.mDefaultOutlinePaint.setStrokeWidth(dropShadowRadius * 2.0f);
        float strokeWidth = this.mDefaultOutlinePaint.getStrokeWidth() / 2.0f;
        float f5 = strokeWidth - (dropShadowRadius / 3.0f);
        this.mRectangle.left += f5;
        this.mRectangle.top += strokeWidth + dropShadowRadius;
        this.mRectangle.right -= f5;
        this.mRectangle.bottom -= strokeWidth - dropShadowRadius;
        this.mDefaultOutlinePaint.setColor(dropShadowColor);
        canvas.drawOval(this.mRectangle, this.mDefaultOutlinePaint);
        this.mRectangle.left = f;
        this.mRectangle.right = f2;
        this.mRectangle.top = f3;
        this.mRectangle.bottom = f4;
    }

    private void drawRing(Canvas canvas, float ringOutline) {
        float f = this.mRectangle.left;
        float f2 = this.mRectangle.right;
        float f3 = this.mRectangle.top;
        float f4 = this.mRectangle.bottom;
        this.mDefaultRingPaint.setStrokeWidth(ringOutline);
        float f5 = ringOutline / 2.0f;
        this.mRectangle.left += f5;
        this.mRectangle.top += f5;
        this.mRectangle.right -= f5;
        this.mRectangle.bottom -= f5;
        canvas.drawOval(this.mRectangle, this.mDefaultRingPaint);
        this.mRectangle.left = f;
        this.mRectangle.right = f2;
        this.mRectangle.top = f3;
        this.mRectangle.bottom = f4;
    }

    @Override // com.google.android.play.image.BitmapTransformation
    public void drawFocusedOverlay(Canvas canvas, int width, int height) {
        float dropShadowSize = getDropShadowSize(width, height);
        canvas.save();
        canvas.translate(dropShadowSize / 2.0f, 0.0f);
        float min = Math.min(((int) (width - dropShadowSize)) / 2.0f, ((int) (height - dropShadowSize)) / 2.0f);
        float strokeWidth = this.mHighlightOutlinePaint.getStrokeWidth();
        this.mHighlightOutlinePaint.setColor(this.mFocusedOutlineColor);
        canvas.drawCircle(min, min, min - (strokeWidth / 2.0f), this.mHighlightOutlinePaint);
        canvas.restore();
    }

    @Override // com.google.android.play.image.BitmapTransformation
    public void drawPressedOverlay(Canvas canvas, int width, int height) {
        float dropShadowSize = getDropShadowSize(width, height);
        canvas.save();
        canvas.translate(dropShadowSize / 2.0f, 0.0f);
        float min = Math.min(((int) (width - dropShadowSize)) / 2.0f, ((int) (height - dropShadowSize)) / 2.0f);
        canvas.drawCircle(min, min, min, this.mPressedFillPaint);
        float strokeWidth = this.mHighlightOutlinePaint.getStrokeWidth();
        this.mHighlightOutlinePaint.setColor(this.mPressedOutlineColor);
        canvas.drawCircle(min, min, min - (strokeWidth / 2.0f), this.mHighlightOutlinePaint);
        canvas.restore();
    }
}
