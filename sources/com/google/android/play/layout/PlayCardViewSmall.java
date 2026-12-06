package com.google.android.play.layout;

import android.content.Context;
import android.content.res.Resources;
import android.support.v4.view.MarginLayoutParamsCompat;
import android.support.v4.view.ViewCompat;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.play.R$dimen;
import com.google.android.play.R$id;
import com.google.android.play.utils.PlayUtils;

/* loaded from: classes.dex */
public class PlayCardViewSmall extends PlayCardViewBase {
    protected View mAdLabelContainer;
    protected View mRatingBadgeContainer;
    private int mTextContentFlags;
    private int mTextContentHeight;
    private int mVerticalBump;
    private final int mVerticalBumpLimit;

    public PlayCardViewSmall(Context context) {
        this(context, null);
    }

    public PlayCardViewSmall(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mTextContentFlags = 1;
        this.mTextContentHeight = -1;
        Resources resources = context.getResources();
        this.mTextContentHeight = resources.getDimensionPixelSize(R$dimen.play_small_card_content_min_height);
        this.mVerticalBumpLimit = resources.getDimensionPixelSize(R$dimen.play_card_extra_vspace);
    }

    private int getTextContentHeight() {
        if (this.mTextContentHeight == -1) {
            this.mTextContentHeight = getResources().getDimensionPixelSize(hasTextContentFlag(8) ? R$dimen.play_small_card_content_min_height_tall : R$dimen.play_small_card_content_min_height);
        }
        return this.mTextContentHeight;
    }

    private boolean hasTextContentFlag(int i) {
        return (i & this.mTextContentFlags) != 0;
    }

    @Override // com.google.android.play.layout.PlayCardViewBase
    public int getCardType() {
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.play.layout.PlayCardViewBase, android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.mRatingBadgeContainer = findViewById(R$id.rating_badge_container);
        this.mAdLabelContainer = findViewById(R$id.li_ad_label_container);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.play.layout.PlayCardViewBase, com.google.android.play.layout.ForegroundRelativeLayout, android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int bottom;
        boolean z2 = ViewCompat.getLayoutDirection(this) == 0;
        int paddingStart = ViewCompat.getPaddingStart(this);
        int paddingEnd = ViewCompat.getPaddingEnd(this);
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int width = getWidth();
        int height = getHeight();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.mThumbnail.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.mTitle.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) this.mSubtitle.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) this.mRatingBadgeContainer.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams6 = (ViewGroup.MarginLayoutParams) this.mLabel.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams7 = this.mOverflow != null ? (ViewGroup.MarginLayoutParams) this.mOverflow.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams8 = (ViewGroup.MarginLayoutParams) this.mSnippet2.getLayoutParams();
        int measuredWidth = this.mThumbnail.getMeasuredWidth();
        int marginStart = MarginLayoutParamsCompat.getMarginStart(marginLayoutParams2);
        int measuredHeight = this.mThumbnail.getMeasuredHeight();
        int viewLeftFromParentStart = PlayUtils.getViewLeftFromParentStart(width, measuredWidth, z2, paddingStart + marginStart);
        this.mThumbnail.layout(viewLeftFromParentStart, marginLayoutParams2.topMargin + paddingTop, measuredWidth + viewLeftFromParentStart, marginLayoutParams2.topMargin + paddingTop + measuredHeight);
        View view = this.mAdLabelContainer;
        if (view != null && view.getVisibility() != 8) {
            int measuredWidth2 = this.mAdLabelContainer.getMeasuredWidth();
            int paddingStart2 = ViewCompat.getPaddingStart(this.mThumbnail);
            int paddingTop2 = ((paddingTop + measuredHeight) - (this.mShouldRemoveExtraSpaceOnCard ? 0 : this.mThumbnail.getPaddingTop())) - this.mAdLabelContainer.getMeasuredHeight();
            int viewLeftFromParentStart2 = PlayUtils.getViewLeftFromParentStart(width, measuredWidth2, z2, paddingStart2 + paddingStart + marginStart);
            View view2 = this.mAdLabelContainer;
            view2.layout(viewLeftFromParentStart2, paddingTop2, measuredWidth2 + viewLeftFromParentStart2, paddingTop2 + view2.getMeasuredHeight());
        }
        int measuredWidth3 = this.mTitle.getMeasuredWidth();
        int marginStart2 = MarginLayoutParamsCompat.getMarginStart(marginLayoutParams3);
        int i6 = measuredHeight + paddingTop + marginLayoutParams3.topMargin + this.mVerticalBump;
        int viewLeftFromParentStart3 = PlayUtils.getViewLeftFromParentStart(width, measuredWidth3, z2, marginStart2 + paddingStart);
        int measuredHeight2 = this.mTitle.getMeasuredHeight() + i6;
        this.mTitle.layout(viewLeftFromParentStart3, i6, measuredWidth3 + viewLeftFromParentStart3, measuredHeight2);
        if (this.mOverflow != null && this.mOverflow.getVisibility() != 8) {
            int measuredWidth4 = this.mOverflow.getMeasuredWidth();
            int marginEnd = MarginLayoutParamsCompat.getMarginEnd(marginLayoutParams7);
            int i7 = i6 + marginLayoutParams7.topMargin;
            int viewLeftFromParentEnd = PlayUtils.getViewLeftFromParentEnd(width, measuredWidth4, z2, marginEnd + paddingEnd);
            this.mOverflow.layout(viewLeftFromParentEnd, i7, measuredWidth4 + viewLeftFromParentEnd, this.mOverflow.getMeasuredHeight() + i7);
        }
        int max = Math.max(this.mVerticalBump, 0);
        boolean z3 = !hasTextContentFlag(2);
        int measuredWidth5 = this.mLabel.getMeasuredWidth();
        int measuredHeight3 = this.mLabel.getMeasuredHeight();
        if (z3) {
            i5 = paddingTop;
            marginLayoutParams = marginLayoutParams6;
            bottom = (((height - paddingBottom) - marginLayoutParams.bottomMargin) - measuredHeight3) - this.mVerticalBump;
        } else {
            i5 = paddingTop;
            marginLayoutParams = marginLayoutParams6;
            bottom = this.mTitle.getBottom() + marginLayoutParams.topMargin + max;
        }
        int viewLeftFromParentEnd2 = PlayUtils.getViewLeftFromParentEnd(width, measuredWidth5, z2, MarginLayoutParamsCompat.getMarginEnd(marginLayoutParams) + paddingEnd);
        this.mLabel.layout(viewLeftFromParentEnd2, bottom, measuredWidth5 + viewLeftFromParentEnd2, measuredHeight3 + bottom);
        if (this.mSubtitle.getVisibility() != 8) {
            int measuredWidth6 = this.mSubtitle.getMeasuredWidth();
            int marginStart3 = MarginLayoutParamsCompat.getMarginStart(marginLayoutParams4);
            int baseline = z3 ? measuredHeight2 + marginLayoutParams3.bottomMargin + marginLayoutParams4.topMargin + max : (this.mLabel.getBaseline() + bottom) - this.mSubtitle.getBaseline();
            int viewLeftFromParentStart4 = PlayUtils.getViewLeftFromParentStart(width, measuredWidth6, z2, marginStart3 + paddingStart);
            this.mSubtitle.layout(viewLeftFromParentStart4, baseline, measuredWidth6 + viewLeftFromParentStart4, this.mSubtitle.getMeasuredHeight() + baseline);
        }
        if (this.mRatingBadgeContainer.getVisibility() != 8) {
            int measuredWidth7 = this.mRatingBadgeContainer.getMeasuredWidth();
            int marginStart4 = MarginLayoutParamsCompat.getMarginStart(marginLayoutParams5);
            int baseline2 = (bottom + this.mLabel.getBaseline()) - this.mRatingBadgeContainer.getBaseline();
            int viewLeftFromParentStart5 = PlayUtils.getViewLeftFromParentStart(width, measuredWidth7, z2, marginStart4 + paddingStart);
            View view3 = this.mRatingBadgeContainer;
            view3.layout(viewLeftFromParentStart5, baseline2, view3.getMeasuredWidth() + viewLeftFromParentStart5, this.mRatingBadgeContainer.getMeasuredHeight() + baseline2);
        }
        if (this.mSnippet2.getVisibility() != 8) {
            int measuredWidth8 = this.mSnippet2.getMeasuredWidth();
            int marginStart5 = MarginLayoutParamsCompat.getMarginStart(marginLayoutParams8);
            int i8 = ((height - paddingBottom) - marginLayoutParams8.bottomMargin) - this.mVerticalBump;
            int viewLeftFromParentStart6 = PlayUtils.getViewLeftFromParentStart(width, measuredWidth8, z2, marginStart5 + paddingStart);
            this.mSnippet2.layout(viewLeftFromParentStart6, i8 - this.mSnippet2.getMeasuredHeight(), measuredWidth8 + viewLeftFromParentStart6, i8);
        }
        int measuredWidth9 = paddingStart + ((((width - paddingStart) - paddingEnd) - this.mLoadingIndicator.getMeasuredWidth()) / 2);
        int measuredHeight4 = i5 + ((((height - i5) - paddingBottom) - this.mLoadingIndicator.getMeasuredHeight()) / 2);
        this.mLoadingIndicator.layout(measuredWidth9, measuredHeight4, this.mLoadingIndicator.getMeasuredWidth() + measuredWidth9, this.mLoadingIndicator.getMeasuredHeight() + measuredHeight4);
        recomputeOverflowAreaIfNeeded();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01f5  */
    @Override // com.google.android.play.layout.PlayCardViewBase, android.widget.RelativeLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r18, int r19) {
        /*
            Method dump skipped, instructions count: 527
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.play.layout.PlayCardViewSmall.onMeasure(int, int):void");
    }

    public void setTextContentFlags(int i) {
        if (i == this.mTextContentFlags) {
            return;
        }
        this.mTextContentFlags = i;
        int i2 = 2;
        boolean hasTextContentFlag = hasTextContentFlag(2);
        this.mSupportsSubtitleAndRating = !hasTextContentFlag;
        if (hasTextContentFlag) {
            i2 = 1;
        } else if (hasTextContentFlag(4)) {
            i2 = 3;
        }
        if (hasTextContentFlag(8)) {
            i2++;
        }
        this.mTitle.setSingleLine(i2 == 1);
        this.mTitle.setMaxLines(i2);
        this.mTextContentHeight = -1;
    }
}
