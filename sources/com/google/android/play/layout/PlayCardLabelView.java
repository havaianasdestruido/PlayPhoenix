package com.google.android.play.layout;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.support.v4.content.res.ResourcesCompat;
import android.support.v4.view.ViewCompat;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewDebug;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.music.R;
import com.google.android.play.utils.PlayUtils;
import com.google.common.base.Joiner;

/* loaded from: classes2.dex */
public class PlayCardLabelView extends View implements PlayCardLabelDelegate {
    private String iconContentDescription;
    private boolean mCanShowStrikeText;
    private final int mDefaultStrikeTextColor;
    private Drawable mIcon;
    private final int mIconGap;
    private String mStrikeText;
    private final TextPaint mStrikeTextPaint;
    private int mStrikeTextWidth;
    private String mText;
    private int mTextBaseline;
    private int mTextHeight;
    private final TextPaint mTextPaint;
    private float mTextSize;
    private int mTextWidth;
    private final int mTextsGap;
    private String textContentDescription;

    public PlayCardLabelView(Context context) {
        this(context, null);
    }

    public PlayCardLabelView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Resources resources = context.getResources();
        this.mIconGap = resources.getDimensionPixelSize(R.dimen.play_card_label_icon_gap);
        this.mTextsGap = resources.getDimensionPixelSize(R.dimen.play_card_label_texts_gap);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.PlayCardLabelView);
        this.mTextSize = obtainStyledAttributes.getDimension(R.styleable.PlayCardLabelView_play_label_text_size, resources.getDimension(R.dimen.play_medium_size));
        String string = obtainStyledAttributes.getString(R.styleable.PlayCardLabelView_play_label_font_family);
        obtainStyledAttributes.recycle();
        TextPaint textPaint = new TextPaint(1);
        this.mTextPaint = textPaint;
        textPaint.density = resources.getDisplayMetrics().density;
        this.mTextPaint.setTextSize(this.mTextSize);
        this.mTextPaint.setFakeBoldText(false);
        TextPaint textPaint2 = new TextPaint(1);
        this.mStrikeTextPaint = textPaint2;
        textPaint2.density = resources.getDisplayMetrics().density;
        this.mStrikeTextPaint.setTextSize(this.mTextSize);
        int color = resources.getColor(R.color.play_fg_secondary);
        this.mDefaultStrikeTextColor = color;
        this.mStrikeTextPaint.setColor(color);
        this.mStrikeTextPaint.setStrikeThruText(true);
        this.mStrikeTextPaint.setFakeBoldText(false);
        if (string != null) {
            Typeface create = Typeface.create(string, 0);
            this.mTextPaint.setTypeface(create);
            this.mStrikeTextPaint.setTypeface(create);
        }
        updateTextHeightAndBaseline();
        setWillNotDraw(false);
    }

    public void setTextSize(float textSize) {
        if (this.mTextSize == textSize) {
            return;
        }
        this.mTextSize = textSize;
        this.mTextPaint.setTextSize(textSize);
        this.mStrikeTextPaint.setTextSize(this.mTextSize);
        updateTextHeightAndBaseline();
        requestLayout();
        invalidate();
    }

    public String getText() {
        return this.mText;
    }

    public String getStrikeText() {
        return this.mStrikeText;
    }

    public void setIcon(int iconResourceId) {
        setIconDrawable(ResourcesCompat.getDrawable(getResources(), iconResourceId, getContext().getTheme()));
    }

    public void setIconDrawable(Drawable drawable) {
        setIconDrawable(drawable, null);
    }

    public void setIconDrawable(Drawable drawable, String contentDescription) {
        this.mIcon = drawable;
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), this.mIcon.getIntrinsicHeight());
        setIconContentDescription(contentDescription);
        invalidate();
        requestLayout();
    }

    @Override // android.view.View
    @ViewDebug.ExportedProperty(category = "layout")
    public int getBaseline() {
        return getPaddingTop() + this.mTextBaseline;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent event) {
        boolean dispatchPopulateAccessibilityEvent = super.dispatchPopulateAccessibilityEvent(event);
        if (event.getEventType() == 8) {
            event.getText().add(getContentDescription());
            return true;
        }
        return dispatchPopulateAccessibilityEvent;
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int i;
        int i2;
        int i3 = 0;
        boolean z = View.MeasureSpec.getMode(widthMeasureSpec) == 1073741824 && View.MeasureSpec.getSize(widthMeasureSpec) == 0;
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        this.mStrikeTextWidth = 0;
        this.mCanShowStrikeText = false;
        boolean z2 = !TextUtils.isEmpty(this.mText);
        boolean z3 = !TextUtils.isEmpty(this.mStrikeText);
        if (!z) {
            Drawable drawable = this.mIcon;
            if (drawable == null) {
                i = 0;
            } else {
                i = drawable.getIntrinsicWidth();
                if (z2 || z3) {
                    i += this.mIconGap;
                }
            }
            if (z2) {
                int measureText = (int) this.mTextPaint.measureText(this.mText);
                this.mTextWidth = measureText;
                i += measureText;
            }
            if (z3) {
                int measureText2 = (int) this.mStrikeTextPaint.measureText(this.mStrikeText);
                this.mStrikeTextWidth = measureText2;
                int i4 = measureText2 + (z2 ? this.mTextsGap : 0);
                if (size > 0 && (i2 = i + i4) <= size) {
                    this.mCanShowStrikeText = true;
                    i = i2;
                } else {
                    this.mCanShowStrikeText = false;
                }
            }
            i3 = i + ViewCompat.getPaddingStart(this) + ViewCompat.getPaddingEnd(this);
        }
        Drawable drawable2 = this.mIcon;
        setMeasuredDimension(i3, (drawable2 == null ? this.mTextHeight : Math.max(this.mTextHeight, drawable2.getIntrinsicHeight())) + getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        canvas.save();
        int paddingStart = ViewCompat.getPaddingStart(this);
        int paddingTop = getPaddingTop();
        boolean z = ViewCompat.getLayoutDirection(this) == 0;
        int width = getWidth();
        boolean isEmpty = true ^ TextUtils.isEmpty(this.mText);
        if (this.mIcon != null) {
            int height = ((((getHeight() - getPaddingTop()) - getPaddingBottom()) - this.mIcon.getIntrinsicHeight()) / 2) + paddingTop;
            int viewLeftFromParentStart = PlayUtils.getViewLeftFromParentStart(width, this.mIcon.getIntrinsicWidth(), z, paddingStart);
            canvas.translate(viewLeftFromParentStart, height);
            this.mIcon.draw(canvas);
            canvas.translate(-viewLeftFromParentStart, -height);
            paddingStart += this.mIcon.getIntrinsicWidth() + this.mIconGap;
        }
        if (this.mCanShowStrikeText && !TextUtils.isEmpty(this.mStrikeText)) {
            canvas.drawText(this.mStrikeText, PlayUtils.getViewLeftFromParentStart(width, this.mStrikeTextWidth, z, paddingStart), this.mTextBaseline + paddingTop, this.mStrikeTextPaint);
            paddingStart += this.mStrikeTextWidth + this.mTextsGap;
        }
        if (isEmpty) {
            canvas.drawText(this.mText, PlayUtils.getViewLeftFromParentStart(width, this.mTextWidth, z, paddingStart), paddingTop + this.mTextBaseline, this.mTextPaint);
        }
        canvas.restore();
    }

    private void setIconContentDescription(String iconContentDescription) {
        this.iconContentDescription = iconContentDescription;
        updateContentDescription();
    }

    private void setTextContentDescription(String textContentDescription) {
        this.textContentDescription = textContentDescription;
        updateContentDescription();
    }

    private void updateContentDescription() {
        setContentDescription(Joiner.on(' ').skipNulls().join(this.iconContentDescription, this.textContentDescription, new Object[0]));
    }

    private void updateTextHeightAndBaseline() {
        Paint.FontMetrics fontMetrics = this.mTextPaint.getFontMetrics();
        this.mTextHeight = (int) (Math.abs(fontMetrics.top) + Math.abs(fontMetrics.bottom));
        this.mTextBaseline = (int) Math.abs(fontMetrics.top);
    }
}
