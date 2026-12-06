package com.google.android.music.ui.cardlib.layout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public class PlayCardViewRow extends PlayCardView {
    public PlayCardViewRow(Context context) {
        this(context, null);
    }

    public PlayCardViewRow(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.cardlib.layout.PlayCardView, android.widget.RelativeLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (this.mCardNumberView != null && this.mCardNumberView.getVisibility() != 8) {
            this.mCardNumberView.measure(0, 0);
            int i = this.mCardNumberView.getLayoutParams().width;
            if (i >= 0) {
                this.mCardNumberView.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i, 1073741824));
            }
        }
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.cardlib.layout.PlayCardView, com.google.android.play.layout.ForegroundRelativeLayout, android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l, int t, int r, int b) {
        super.onLayout(changed, l, t, r, b);
        int width = getWidth();
        if (this.mCardNumberView != null && this.mCardNumberView.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mCardNumberView.getLayoutParams();
            int measuredWidth = this.mCardNumberView.getMeasuredWidth();
            int paddingTop = getPaddingTop() + marginLayoutParams.topMargin;
            if (isLayoutRtl()) {
                int paddingRight = (width - getPaddingRight()) - marginLayoutParams.rightMargin;
                this.mCardNumberView.layout(paddingRight - measuredWidth, paddingTop, paddingRight, this.mCardNumberView.getMeasuredHeight() + paddingTop);
                return;
            }
            int paddingLeft = getPaddingLeft() + marginLayoutParams.leftMargin;
            this.mCardNumberView.layout(paddingLeft, paddingTop, measuredWidth + paddingLeft, this.mCardNumberView.getMeasuredHeight() + paddingTop);
        }
    }
}
