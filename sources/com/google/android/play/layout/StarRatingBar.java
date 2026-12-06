package com.google.android.play.layout;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.support.v4.view.ViewCompat;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.play.R$color;
import com.google.android.play.R$dimen;
import com.google.android.play.R$string;
import com.google.android.play.R$styleable;

/* loaded from: classes.dex */
public class StarRatingBar extends View implements StarRatingBarDelegate {
    private String mFormattedRating;
    private final float mGap;
    private final float mHalfStarWidth;
    private boolean mIsInCompactMode;
    private final Path mLeftHalfStarPath;
    private final double mRadius;
    private float mRange;
    private float mRating;
    private final Path mRightHalfStarPath;
    private boolean mShowEmptyStars;
    private final Paint mStarBackgroundPaint;
    private final double mStarHeight;
    private final Paint mStarPaint;
    private final Path mStarPath;
    private int mTextBaseline;
    private final int mTextColor;
    private int mTextHeight;
    private final TextPaint mTextPaint;
    private int mTextSize;
    private float mTextWidth;
    private int starColor;

    public StarRatingBar(Context context) {
        this(context, null);
    }

    public StarRatingBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Resources resources = context.getResources();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.StarRatingBar);
        this.mGap = obtainStyledAttributes.getDimensionPixelSize(R$styleable.StarRatingBar_gap, 0);
        this.mRating = obtainStyledAttributes.getFloat(R$styleable.StarRatingBar_rating, 0.0f);
        double dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.StarRatingBar_star_height, resources.getDimensionPixelSize(R$dimen.play_star_height_default));
        this.mStarHeight = dimensionPixelSize;
        this.mRange = obtainStyledAttributes.getInt(R$styleable.StarRatingBar_range, 5);
        this.mShowEmptyStars = obtainStyledAttributes.getBoolean(R$styleable.StarRatingBar_show_empty_stars, true);
        this.mIsInCompactMode = obtainStyledAttributes.getBoolean(R$styleable.StarRatingBar_compact_mode, false);
        this.mTextSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.StarRatingBar_text_size, resources.getDimensionPixelSize(R$dimen.play_medium_size));
        this.starColor = obtainStyledAttributes.getColor(R$styleable.StarRatingBar_star_color, resources.getColor(R$color.play_white));
        int color = obtainStyledAttributes.getColor(R$styleable.StarRatingBar_star_bg_color, resources.getColor(R$color.play_transparent));
        int color2 = obtainStyledAttributes.getColor(R$styleable.StarRatingBar_text_color, resources.getColor(R$color.play_secondary_text));
        this.mTextColor = color2;
        obtainStyledAttributes.recycle();
        Paint paint = new Paint(1);
        this.mStarPaint = paint;
        paint.setColor(this.starColor);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint(1);
        this.mStarBackgroundPaint = paint2;
        paint2.setColor(color);
        paint2.setStyle(Paint.Style.FILL);
        double radiusForStarHeight = StarRatingBarUtils.getRadiusForStarHeight(dimensionPixelSize);
        this.mRadius = radiusForStarHeight;
        this.mHalfStarWidth = (float) StarRatingBarUtils.getHalfStarWidthForRadius(radiusForStarHeight);
        TextPaint textPaint = new TextPaint(1);
        this.mTextPaint = textPaint;
        textPaint.density = resources.getDisplayMetrics().density;
        textPaint.setTextSize(this.mTextSize);
        textPaint.setFakeBoldText(false);
        textPaint.setColor(color2);
        updateTextHeightAndBaseline();
        updateRatingDescription();
        PointF[] initializeStarVertices = StarRatingBarUtils.initializeStarVertices(radiusForStarHeight);
        this.mStarPath = StarRatingBarUtils.initializeStarPath(initializeStarVertices);
        this.mLeftHalfStarPath = initializeLeftHalfStarPath(initializeStarVertices);
        this.mRightHalfStarPath = initializeRightHalfStarPath(initializeStarVertices);
        setWillNotDraw(false);
    }

    private int getNumOfHalfStars() {
        return Float.compare(this.mRating % 1.0f, 0.0f) > 0 ? 1 : 0;
    }

    private static Path initializeLeftHalfStarPath(PointF[] pointFArr) {
        Path path = new Path();
        path.setFillType(Path.FillType.EVEN_ODD);
        path.moveTo(pointFArr[0].x, pointFArr[0].y);
        for (int length = pointFArr.length >> 1; length < pointFArr.length; length++) {
            path.lineTo(pointFArr[length].x, pointFArr[length].y);
        }
        path.close();
        return path;
    }

    private static Path initializeRightHalfStarPath(PointF[] pointFArr) {
        Path path = new Path();
        path.setFillType(Path.FillType.EVEN_ODD);
        path.moveTo(pointFArr[0].x, pointFArr[0].y);
        for (int i = 1; i <= (pointFArr.length >> 1); i++) {
            path.lineTo(pointFArr[i].x, pointFArr[i].y);
        }
        path.close();
        return path;
    }

    private void updateRatingDescription() {
        this.mFormattedRating = StarRatingBarUtils.getFormattedRating(this.mRating);
    }

    private void updateTextHeightAndBaseline() {
        Paint.FontMetrics fontMetrics = this.mTextPaint.getFontMetrics();
        this.mTextHeight = (int) (Math.abs(fontMetrics.top) + Math.abs(fontMetrics.bottom));
        this.mTextBaseline = (int) Math.abs(fontMetrics.top);
    }

    @Override // android.view.View
    public int getBaseline() {
        return this.mIsInCompactMode ? getPaddingTop() + this.mTextBaseline : getMeasuredHeight();
    }

    public float getRating() {
        return this.mRating;
    }

    protected int getStarColor() {
        return this.starColor;
    }

    protected int getTextColor() {
        return this.mTextColor;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int save = canvas.save();
        this.mStarPaint.setColor(getStarColor());
        this.mTextPaint.setColor(getTextColor());
        if (ViewCompat.getLayoutDirection(this) == 1 && !this.mIsInCompactMode) {
            canvas.translate(getWidth(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        int paddingTop = getPaddingTop();
        int paddingStart = ViewCompat.getPaddingStart(this);
        if (this.mIsInCompactMode) {
            float f = paddingStart;
            float f2 = paddingTop;
            canvas.save();
            canvas.translate(f, f2);
            canvas.drawText(this.mFormattedRating, f, f2 + this.mTextBaseline, this.mTextPaint);
            canvas.restore();
            canvas.save();
            float f3 = this.mHalfStarWidth;
            float f4 = this.mTextWidth;
            float f5 = this.mGap;
            float f6 = f + f3 + f4 + f5 + f5;
            double d = this.mRadius;
            double d2 = this.mHalfStarWidth;
            Double.isNaN(d2);
            canvas.translate(f6, (((paddingTop - getPaddingBottom()) + getMeasuredHeight()) - (this.mTextHeight / 2)) + ((float) (d - d2)));
            canvas.drawPath(this.mStarPath, this.mStarPaint);
            canvas.restore();
        } else {
            int i = (int) this.mRating;
            int numOfHalfStars = getNumOfHalfStars();
            float f7 = paddingStart + this.mHalfStarWidth;
            float f8 = paddingTop + ((float) this.mRadius);
            int i2 = 0;
            while (i2 < i) {
                canvas.save();
                float f9 = this.mHalfStarWidth;
                canvas.translate((i2 * (f9 + f9 + this.mGap)) + f7, f8);
                canvas.drawPath(this.mStarPath, this.mStarPaint);
                canvas.restore();
                i2++;
            }
            if (numOfHalfStars == 1) {
                canvas.save();
                float f10 = this.mHalfStarWidth;
                canvas.translate((i2 * (f10 + f10 + this.mGap)) + f7, f8);
                canvas.drawPath(this.mLeftHalfStarPath, this.mStarPaint);
                canvas.drawPath(this.mRightHalfStarPath, this.mStarBackgroundPaint);
                canvas.restore();
                i2++;
            }
            if (this.mShowEmptyStars) {
                while (true) {
                    float f11 = i2;
                    if (f11 >= this.mRange) {
                        break;
                    }
                    canvas.save();
                    float f12 = this.mHalfStarWidth;
                    canvas.translate((f11 * (f12 + f12 + this.mGap)) + f7, f8);
                    canvas.drawPath(this.mStarPath, this.mStarBackgroundPaint);
                    canvas.restore();
                    i2++;
                }
            }
        }
        canvas.restoreToCount(save);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int paddingLeft;
        double paddingTop;
        double d;
        if (View.MeasureSpec.getMode(i) == 1073741824 && View.MeasureSpec.getMode(i2) == 1073741824) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            return;
        }
        if (this.mIsInCompactMode) {
            this.mTextWidth = this.mTextPaint.measureText(this.mFormattedRating);
            int paddingLeft2 = getPaddingLeft();
            int paddingRight = getPaddingRight();
            float f = this.mTextWidth;
            float f2 = this.mGap;
            float f3 = this.mHalfStarWidth;
            paddingLeft = (int) (paddingLeft2 + paddingRight + f + f2 + f2 + f3 + f3);
            paddingTop = getPaddingTop() + getPaddingBottom();
            d = Math.max(this.mTextHeight, this.mStarHeight);
        } else {
            float ceil = this.mShowEmptyStars ? this.mRange : (float) Math.ceil(this.mRating);
            paddingLeft = (int) (getPaddingLeft() + getPaddingRight() + ((ceil + ceil) * this.mHalfStarWidth) + ((ceil - 1.0f) * this.mGap));
            paddingTop = getPaddingTop() + getPaddingBottom();
            d = this.mStarHeight;
        }
        Double.isNaN(paddingTop);
        setMeasuredDimension(paddingLeft, (int) (paddingTop + d));
    }

    public void setCompactMode(boolean z) {
        if (this.mIsInCompactMode == z) {
            return;
        }
        this.mIsInCompactMode = z;
        requestLayout();
        invalidate();
    }

    public void setRating(float f) {
        if (this.mRating == f) {
            return;
        }
        this.mRating = f;
        updateRatingDescription();
        setContentDescription(getResources().getString(R$string.play_star_rating_content_description, this.mFormattedRating));
        if (this.mIsInCompactMode || !this.mShowEmptyStars) {
            requestLayout();
        }
        invalidate();
    }

    public void setShowEmptyStars(boolean z) {
        if (this.mShowEmptyStars == z) {
            return;
        }
        this.mShowEmptyStars = z;
        requestLayout();
        invalidate();
    }

    public void setStarColor(int i) {
        this.starColor = i;
    }

    public void setTextSize(int i) {
        if (this.mTextSize == i) {
            return;
        }
        this.mTextSize = i;
        this.mTextPaint.setTextSize(i);
        updateTextHeightAndBaseline();
        requestLayout();
        invalidate();
    }
}
