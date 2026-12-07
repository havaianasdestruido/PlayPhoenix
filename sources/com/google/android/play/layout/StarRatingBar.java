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
import com.google.android.music.R;
/* loaded from: classes2.dex */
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

    private static Path initializeLeftHalfStarPath(PointF[] vertices) {
        Path path = new Path();
        path.setFillType(Path.FillType.EVEN_ODD);
        path.moveTo(vertices[0].x, vertices[0].y);
        for (int length = vertices.length / 2; length < vertices.length; length++) {
            path.lineTo(vertices[length].x, vertices[length].y);
        }
        path.close();
        return path;
    }

    private static Path initializeRightHalfStarPath(PointF[] vertices) {
        Path path = new Path();
        path.setFillType(Path.FillType.EVEN_ODD);
        path.moveTo(vertices[0].x, vertices[0].y);
        for (int i = 1; i <= vertices.length / 2; i++) {
            path.lineTo(vertices[i].x, vertices[i].y);
        }
        path.close();
        return path;
    }

    public StarRatingBar(Context context) {
        this(context, null);
    }

    public StarRatingBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        Resources resources = context.getResources();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.StarRatingBar);
        this.mGap = obtainStyledAttributes.getDimensionPixelSize(R.styleable.StarRatingBar_gap, 0);
        this.mRating = obtainStyledAttributes.getFloat(R.styleable.StarRatingBar_rating, 0.0f);
        this.mStarHeight = obtainStyledAttributes.getDimensionPixelSize(R.styleable.StarRatingBar_star_height, resources.getDimensionPixelSize(R.dimen.play_star_height_default));
        this.mRange = obtainStyledAttributes.getInt(R.styleable.StarRatingBar_range, 5);
        this.mShowEmptyStars = obtainStyledAttributes.getBoolean(R.styleable.StarRatingBar_show_empty_stars, true);
        this.mIsInCompactMode = obtainStyledAttributes.getBoolean(R.styleable.StarRatingBar_compact_mode, false);
        this.mTextSize = obtainStyledAttributes.getDimensionPixelSize(R.styleable.StarRatingBar_text_size, resources.getDimensionPixelSize(R.dimen.play_medium_size));
        this.starColor = obtainStyledAttributes.getColor(R.styleable.StarRatingBar_star_color, resources.getColor(R.color.play_white));
        int color = obtainStyledAttributes.getColor(R.styleable.StarRatingBar_star_bg_color, resources.getColor(R.color.play_transparent));
        this.mTextColor = obtainStyledAttributes.getColor(R.styleable.StarRatingBar_text_color, resources.getColor(R.color.play_secondary_text));
        obtainStyledAttributes.recycle();
        Paint paint = new Paint(1);
        this.mStarPaint = paint;
        paint.setColor(this.starColor);
        this.mStarPaint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint(1);
        this.mStarBackgroundPaint = paint2;
        paint2.setColor(color);
        this.mStarBackgroundPaint.setStyle(Paint.Style.FILL);
        double radiusForStarHeight = StarRatingBarUtils.getRadiusForStarHeight(this.mStarHeight);
        this.mRadius = radiusForStarHeight;
        this.mHalfStarWidth = (float) StarRatingBarUtils.getHalfStarWidthForRadius(radiusForStarHeight);
        TextPaint textPaint = new TextPaint(1);
        this.mTextPaint = textPaint;
        textPaint.density = resources.getDisplayMetrics().density;
        this.mTextPaint.setTextSize(this.mTextSize);
        this.mTextPaint.setFakeBoldText(false);
        this.mTextPaint.setColor(this.mTextColor);
        updateTextHeightAndBaseline();
        updateRatingDescription();
        PointF[] initializeStarVertices = StarRatingBarUtils.initializeStarVertices(this.mRadius);
        this.mStarPath = StarRatingBarUtils.initializeStarPath(initializeStarVertices);
        this.mLeftHalfStarPath = initializeLeftHalfStarPath(initializeStarVertices);
        this.mRightHalfStarPath = initializeRightHalfStarPath(initializeStarVertices);
        setWillNotDraw(false);
    }

    public float getRating() {
        return this.mRating;
    }

    public void setRating(float rating) {
        if (this.mRating == rating) {
            return;
        }
        this.mRating = rating;
        updateRatingDescription();
        setContentDescription(getResources().getString(R.string.play_star_rating_content_description, this.mFormattedRating));
        if (this.mIsInCompactMode || !this.mShowEmptyStars) {
            requestLayout();
        }
        invalidate();
    }

    public void setCompactMode(boolean compactMode) {
        if (this.mIsInCompactMode == compactMode) {
            return;
        }
        this.mIsInCompactMode = compactMode;
        requestLayout();
        invalidate();
    }

    public void setShowEmptyStars(boolean showEmptyStars) {
        if (this.mShowEmptyStars == showEmptyStars) {
            return;
        }
        this.mShowEmptyStars = showEmptyStars;
        requestLayout();
        invalidate();
    }

    public void setTextSize(int textSize) {
        if (this.mTextSize == textSize) {
            return;
        }
        this.mTextSize = textSize;
        this.mTextPaint.setTextSize(textSize);
        updateTextHeightAndBaseline();
        requestLayout();
        invalidate();
    }

    public void setStarColor(int starColor) {
        this.starColor = starColor;
    }

    protected int getStarColor() {
        return this.starColor;
    }

    protected int getTextColor() {
        return this.mTextColor;
    }

    @Override // android.view.View
    public int getBaseline() {
        return this.mIsInCompactMode ? getPaddingTop() + this.mTextBaseline : getMeasuredHeight();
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
            float f3 = f + this.mHalfStarWidth + this.mTextWidth + (this.mGap * 2.0f);
            double d = this.mRadius;
            double d2 = this.mHalfStarWidth;
            Double.isNaN(d2);
            canvas.translate(f3, (((paddingTop - getPaddingBottom()) + getMeasuredHeight()) - (this.mTextHeight / 2)) + ((float) (d - d2)));
            canvas.drawPath(this.mStarPath, this.mStarPaint);
            canvas.restore();
        } else {
            int i = (int) this.mRating;
            int numOfHalfStars = getNumOfHalfStars();
            int i2 = 0;
            float f4 = paddingStart + this.mHalfStarWidth;
            float f5 = paddingTop + ((float) this.mRadius);
            while (i2 < i) {
                canvas.save();
                canvas.translate((i2 * ((this.mHalfStarWidth * 2.0f) + this.mGap)) + f4, f5);
                canvas.drawPath(this.mStarPath, this.mStarPaint);
                canvas.restore();
                i2++;
            }
            if (numOfHalfStars == 1) {
                canvas.save();
                canvas.translate((i2 * ((this.mHalfStarWidth * 2.0f) + this.mGap)) + f4, f5);
                canvas.drawPath(this.mLeftHalfStarPath, this.mStarPaint);
                canvas.drawPath(this.mRightHalfStarPath, this.mStarBackgroundPaint);
                canvas.restore();
                i2++;
            }
            if (this.mShowEmptyStars) {
                while (true) {
                    float f6 = i2;
                    if (f6 >= this.mRange) {
                        break;
                    }
                    canvas.save();
                    canvas.translate((f6 * ((this.mHalfStarWidth * 2.0f) + this.mGap)) + f4, f5);
                    canvas.drawPath(this.mStarPath, this.mStarBackgroundPaint);
                    canvas.restore();
                    i2++;
                }
            }
        }
        canvas.restoreToCount(save);
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int paddingLeft;
        int i;
        if (View.MeasureSpec.getMode(widthMeasureSpec) == 1073741824 && View.MeasureSpec.getMode(heightMeasureSpec) == 1073741824) {
            setMeasuredDimension(View.MeasureSpec.getSize(widthMeasureSpec), View.MeasureSpec.getSize(heightMeasureSpec));
            return;
        }
        if (this.mIsInCompactMode) {
            this.mTextWidth = this.mTextPaint.measureText(this.mFormattedRating);
            paddingLeft = (int) (getPaddingLeft() + getPaddingRight() + this.mTextWidth + (this.mGap * 2.0f) + (this.mHalfStarWidth * 2.0f));
            double paddingTop = getPaddingTop() + getPaddingBottom();
            double max = Math.max(this.mTextHeight, this.mStarHeight);
            Double.isNaN(paddingTop);
            i = (int) (paddingTop + max);
        } else {
            float ceil = this.mShowEmptyStars ? this.mRange : (float) Math.ceil(this.mRating);
            paddingLeft = (int) (getPaddingLeft() + getPaddingRight() + (2.0f * ceil * this.mHalfStarWidth) + ((ceil - 1.0f) * this.mGap));
            double paddingTop2 = getPaddingTop() + getPaddingBottom();
            double d = this.mStarHeight;
            Double.isNaN(paddingTop2);
            i = (int) (paddingTop2 + d);
        }
        setMeasuredDimension(paddingLeft, i);
    }

    private int getNumOfHalfStars() {
        return Float.compare(this.mRating % 1.0f, 0.0f) > 0 ? 1 : 0;
    }

    private void updateTextHeightAndBaseline() {
        Paint.FontMetrics fontMetrics = this.mTextPaint.getFontMetrics();
        this.mTextHeight = (int) (Math.abs(fontMetrics.top) + Math.abs(fontMetrics.bottom));
        this.mTextBaseline = (int) Math.abs(fontMetrics.top);
    }

    private void updateRatingDescription() {
        this.mFormattedRating = StarRatingBarUtils.getFormattedRating(this.mRating);
    }
}
