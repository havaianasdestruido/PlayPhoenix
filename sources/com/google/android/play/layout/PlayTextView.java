package com.google.android.play.layout;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.support.v4.widget.TextViewCompat;
import android.support.v7.widget.AppCompatTextView;
import android.text.Layout;
import android.view.View;
import com.google.android.play.R$dimen;

/* loaded from: classes.dex */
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

    /* JADX WARN: Code restructure failed: missing block: B:14:0x00be, code lost:
        if (r5 != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00c1, code lost:
        if (r5 != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00c4, code lost:
        r4 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00c5, code lost:
        r9.mDecorationPosition = r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public PlayTextView(android.content.Context r10, android.util.AttributeSet r11) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.play.layout.PlayTextView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void drawHint(android.graphics.Canvas r21, int r22, int r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.play.layout.PlayTextView.drawHint(android.graphics.Canvas, int, int, boolean):void");
    }

    private int getLineNonWhiteSpaceCharacterEnd(int i) {
        Layout layout = getLayout();
        CharSequence text = layout.getText();
        int lineStart = layout.getLineStart(i);
        int lineEnd = layout.getLineEnd(i);
        while (lineEnd > lineStart) {
            int i2 = lineEnd - 1;
            if (!Character.isWhitespace(text.charAt(i2))) {
                return lineEnd;
            }
            lineEnd = i2;
        }
        return -1;
    }

    private int getNextWhitespaceCharOffset(int i) {
        CharSequence text = getLayout().getText();
        while (i < text.length() && !Character.isWhitespace(text.charAt(i))) {
            i++;
        }
        return i;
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
        if (this.mToDrawOverLastLineIfNecessary) {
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
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.mCompactFactor == 0.0f || View.MeasureSpec.getMode(i2) == 1073741824) {
            return;
        }
        setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight() + ((int) (this.mCompactFactor * getLineHeight())));
    }

    public void setDecorationBitmap(Bitmap bitmap) {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getResources(), bitmap);
        switch (this.mDecorationPosition) {
            case 2:
                TextViewCompat.setCompoundDrawablesRelativeWithIntrinsicBounds(this, bitmapDrawable, null, null, null);
                return;
            case 3:
                TextViewCompat.setCompoundDrawablesRelativeWithIntrinsicBounds(this, null, null, bitmapDrawable, null);
                return;
            default:
                return;
        }
    }

    public void setLastLineOverdrawColor(int i) {
        if (!this.mToDrawOverLastLineIfNecessary) {
            Paint paint = new Paint();
            this.mLastLineOverdrawPaint = paint;
            paint.setStyle(Paint.Style.FILL_AND_STROKE);
            Resources resources = getResources();
            this.mLastLineFadeOutSize = resources.getDimensionPixelSize(R$dimen.play_text_view_fadeout);
            this.mLastLineFadeOutHintMargin = resources.getDimensionPixelSize(R$dimen.play_text_view_fadeout_hint_margin);
        }
        this.mLastLineOverdrawPaint.setColor(i);
        this.mLastLineFadeOutDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{16777215 & i, i});
        this.mToDrawOverLastLineIfNecessary = true;
    }
}
