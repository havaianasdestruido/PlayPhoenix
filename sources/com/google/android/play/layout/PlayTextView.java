package com.google.android.play.layout;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.support.v4.widget.TextViewCompat;
import android.support.v7.widget.AppCompatTextView;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.music.R;
import com.google.android.play.utils.PlayUtils;
import java.util.Locale;

/* loaded from: classes2.dex */
public class PlayTextView extends AppCompatTextView {
    private static final boolean RESPECT_ORIGINAL_LINE_SPACING;
    private boolean mAlwaysDrawHint;
    private Paint mBorderPaint;
    private float mBorderThickness;
    private final float mCompactFactor;
    private int mDecorationPosition;
    private boolean mDrawBorder;
    private GradientDrawable mLastLineFadeOutDrawable;
    private int mLastLineFadeOutHintMargin;
    private int mLastLineFadeOutSize;
    private final String mLastLineOverdrawHint;
    private Paint mLastLineOverdrawHintPaint;
    private Paint mLastLineOverdrawPaint;
    private boolean mToDrawOverLastLineIfNecessary;

    static {
        RESPECT_ORIGINAL_LINE_SPACING = Build.VERSION.SDK_INT >= 16;
    }

    public PlayTextView(Context context) {
        this(context, null);
    }

    public PlayTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Resources resources = context.getResources();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.PlayTextView);
        this.mToDrawOverLastLineIfNecessary = obtainStyledAttributes.hasValue(R.styleable.PlayTextView_lastLineOverdrawColor);
        this.mAlwaysDrawHint = obtainStyledAttributes.getBoolean(R.styleable.PlayTextView_lastLineOverdrawHintAlways, false);
        if (this.mToDrawOverLastLineIfNecessary) {
            int color = obtainStyledAttributes.getColor(R.styleable.PlayTextView_lastLineOverdrawColor, resources.getColor(R.color.play_white));
            Paint paint = new Paint();
            this.mLastLineOverdrawPaint = paint;
            paint.setColor(color);
            this.mLastLineOverdrawPaint.setStyle(Paint.Style.FILL_AND_STROKE);
            this.mLastLineFadeOutSize = resources.getDimensionPixelSize(R.dimen.play_text_view_fadeout);
            this.mLastLineFadeOutDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{16777215 & color, color});
            this.mLastLineFadeOutHintMargin = resources.getDimensionPixelSize(R.dimen.play_text_view_fadeout_hint_margin);
        }
        String string = obtainStyledAttributes.getString(R.styleable.PlayTextView_lastLineOverdrawHint);
        string = obtainStyledAttributes.getBoolean(R.styleable.PlayTextView_lastLineOverdrawAllCaps, false) ? string.toUpperCase(Locale.getDefault()) : string;
        this.mLastLineOverdrawHint = string;
        if (!TextUtils.isEmpty(string)) {
            Paint paint2 = new Paint();
            this.mLastLineOverdrawHintPaint = paint2;
            paint2.setColor(obtainStyledAttributes.getColor(R.styleable.PlayTextView_lastLineOverdrawHintColor, getCurrentTextColor()));
            this.mLastLineOverdrawHintPaint.setTextSize(getTextSize());
            this.mLastLineOverdrawHintPaint.setTypeface(getTypeface());
            this.mLastLineOverdrawHintPaint.setAntiAlias(true);
        }
        int i = obtainStyledAttributes.getInt(R.styleable.PlayTextView_decoration_position, 3);
        boolean useLtr = PlayUtils.useLtr(context);
        if (i == 0) {
            this.mDecorationPosition = useLtr ? 2 : 3;
        } else if (i == 1) {
            this.mDecorationPosition = useLtr ? 3 : 2;
        } else {
            this.mDecorationPosition = i;
        }
        float textSize = getTextSize();
        boolean z = resources.getBoolean(R.bool.play_text_compact_mode_enable);
        boolean z2 = obtainStyledAttributes.getBoolean(R.styleable.PlayTextView_allowsCompactLineSpacing, false);
        if (z && z2) {
            Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
            this.mCompactFactor = Math.max(0.0f, 1.0f - ((1.172f * textSize) / (Math.abs(fontMetrics.ascent) + Math.abs(fontMetrics.descent))));
        } else {
            this.mCompactFactor = 0.0f;
        }
        float f = this.mCompactFactor;
        if (f > 0.0f) {
            float f2 = (-f) * textSize;
            setLineSpacing(RESPECT_ORIGINAL_LINE_SPACING ? f2 + (getLineHeight() * (getLineSpacingMultiplier() - 1.0f)) : f2, 1.0f);
        }
        obtainStyledAttributes.recycle();
        this.mBorderThickness = context.getResources().getDimension(R.dimen.play_text_view_outline);
        Paint paint3 = new Paint();
        this.mBorderPaint = paint3;
        paint3.setStrokeWidth(this.mBorderThickness);
        this.mBorderPaint.setStyle(Paint.Style.STROKE);
        setWillNotDraw(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (this.mCompactFactor == 0.0f || View.MeasureSpec.getMode(heightMeasureSpec) == 1073741824) {
            return;
        }
        setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight() + ((int) (this.mCompactFactor * getLineHeight())));
    }

    public void setDecorationBitmap(Bitmap decorationBitmap) {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getResources(), decorationBitmap);
        int i = this.mDecorationPosition;
        if (i == 2) {
            TextViewCompat.setCompoundDrawablesRelativeWithIntrinsicBounds(this, bitmapDrawable, null, null, null);
        } else if (i == 3) {
            TextViewCompat.setCompoundDrawablesRelativeWithIntrinsicBounds(this, null, null, bitmapDrawable, null);
        }
    }

    public void setLastLineOverdrawColor(int lastLineOverdrawColor) {
        if (!this.mToDrawOverLastLineIfNecessary) {
            Paint paint = new Paint();
            this.mLastLineOverdrawPaint = paint;
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
            Resources resources = getResources();
            this.mLastLineFadeOutSize = resources.getDimensionPixelSize(R.dimen.play_text_view_fadeout);
            this.mLastLineFadeOutHintMargin = resources.getDimensionPixelSize(R.dimen.play_text_view_fadeout_hint_margin);
        }
        this.mLastLineOverdrawPaint.setColor(lastLineOverdrawColor);
        this.mLastLineFadeOutDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{16777215 & lastLineOverdrawColor, lastLineOverdrawColor});
        this.mToDrawOverLastLineIfNecessary = true;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.mDrawBorder) {
            int ceil = (int) Math.ceil(this.mBorderThickness / 2.0f);
            canvas.save();
            canvas.translate(getScrollX(), 0.0f);
            float f = ceil;
            canvas.drawRect(f, f, getWidth() - ceil, getHeight() - ceil, this.mBorderPaint);
            canvas.restore();
        }
        if (!this.mToDrawOverLastLineIfNecessary) {
            return;
        }
        int height = getHeight() - getPaddingBottom();
        int width = getWidth();
        Layout layout = getLayout();
        if (layout == null) {
            return;
        }
        setContentDescription(layout.getText());
        int paddingTop = getPaddingTop();
        int lineCount = layout.getLineCount();
        for (int i = 0; i < lineCount; i++) {
            int lineTop = layout.getLineTop(i);
            int lineBottom = layout.getLineBottom(i);
            if (RESPECT_ORIGINAL_LINE_SPACING) {
                lineBottom -= (int) getLineSpacingExtra();
            }
            if (lineBottom > height) {
                if (lineTop <= height) {
                    canvas.drawRect(0.0f, paddingTop + lineTop, width, height, this.mLastLineOverdrawPaint);
                }
                if (i > 0) {
                    drawHint(canvas, width, i - 1, true);
                    return;
                }
                return;
            }
            if (i == lineCount - 1 && this.mAlwaysDrawHint) {
                drawHint(canvas, width, i, false);
            }
        }
    }

    private int getLineNonWhiteSpaceCharacterEnd(int line) {
        Layout layout = getLayout();
        CharSequence text = layout.getText();
        int lineStart = layout.getLineStart(line);
        for (int lineEnd = layout.getLineEnd(line); lineEnd > lineStart; lineEnd--) {
            if (!Character.isWhitespace(text.charAt(lineEnd - 1))) {
                return lineEnd;
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0109  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void drawHint(android.graphics.Canvas r21, int r22, int r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 397
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.play.layout.PlayTextView.drawHint(android.graphics.Canvas, int, int, boolean):void");
    }

    private int getNextWhitespaceCharOffset(int currentOffset) {
        CharSequence text = getLayout().getText();
        while (currentOffset < text.length() && !Character.isWhitespace(text.charAt(currentOffset))) {
            currentOffset++;
        }
        return currentOffset;
    }
}
