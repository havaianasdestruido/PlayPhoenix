package com.google.android.play.layout;

import android.content.Context;
import android.content.res.Resources;
import android.support.v4.view.MarginLayoutParamsCompat;
import android.support.v4.view.ViewCompat;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.music.R;
import com.google.android.play.utils.PlayUtils;

/* loaded from: classes2.dex */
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

    public PlayCardViewSmall(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mTextContentFlags = 1;
        this.mTextContentHeight = -1;
        Resources resources = context.getResources();
        this.mTextContentHeight = resources.getDimensionPixelSize(R.dimen.play_small_card_content_min_height);
        this.mVerticalBumpLimit = resources.getDimensionPixelSize(R.dimen.play_card_extra_vspace);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.play.layout.PlayCardViewBase, android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.mRatingBadgeContainer = findViewById(R.id.rating_badge_container);
        this.mAdLabelContainer = findViewById(R.id.li_ad_label_container);
    }

    private boolean hasTextContentFlag(int flag) {
        return (flag & this.mTextContentFlags) != 0;
    }

    public void setTextContentFlags(int newFlags) {
        if (newFlags == this.mTextContentFlags) {
            return;
        }
        this.mTextContentFlags = newFlags;
        int i = 2;
        boolean hasTextContentFlag = hasTextContentFlag(2);
        this.mSupportsSubtitleAndRating = !hasTextContentFlag;
        if (hasTextContentFlag) {
            i = 1;
        } else if (hasTextContentFlag(4)) {
            i = 3;
        }
        if (hasTextContentFlag(8)) {
            i++;
        }
        this.mTitle.setSingleLine(i == 1);
        this.mTitle.setMaxLines(i);
        this.mTextContentHeight = -1;
    }

    private int getTextContentHeight() {
        int i;
        if (this.mTextContentHeight == -1) {
            Resources resources = getResources();
            if (hasTextContentFlag(8)) {
                i = R.dimen.play_small_card_content_min_height_tall;
            } else {
                i = R.dimen.play_small_card_content_min_height;
            }
            this.mTextContentHeight = resources.getDimensionPixelSize(i);
        }
        return this.mTextContentHeight;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.play.layout.PlayCardViewBase, android.widget.RelativeLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int i;
        int i2;
        int min;
        int i3;
        measureThumbnailSpanningWidth(widthMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i4 = (size - paddingLeft) - paddingRight;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mThumbnail.getLayoutParams();
        int mode = View.MeasureSpec.getMode(heightMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        int max = marginLayoutParams.height + paddingTop + Math.max(getTextContentHeight(), i4 / 2) + paddingBottom;
        if (mode != 1073741824 || size2 <= 0) {
            size2 = max;
        }
        int i5 = (i4 - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin;
        this.mThumbnail.measure(View.MeasureSpec.makeMeasureSpec(i5, 1073741824), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.height, 1073741824));
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.mTitle.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.mSubtitle.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) this.mLabel.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) this.mRatingBadgeContainer.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams6 = (ViewGroup.MarginLayoutParams) this.mSnippet2.getLayoutParams();
        if (this.mAdLabelContainer != null) {
            if (this.mAdLabel != null && this.mAdLabel.getVisibility() != 8) {
                this.mAdLabelContainer.setVisibility(0);
                this.mAdLabelContainer.measure(View.MeasureSpec.makeMeasureSpec((i5 - this.mThumbnail.getPaddingLeft()) - this.mThumbnail.getPaddingRight(), RecyclerView.UNDEFINED_DURATION), 0);
            } else {
                this.mAdLabelContainer.setVisibility(8);
            }
        }
        this.mLabel.measure(View.MeasureSpec.makeMeasureSpec((i4 - marginLayoutParams4.leftMargin) - marginLayoutParams4.rightMargin, RecyclerView.UNDEFINED_DURATION), 0);
        int measuredWidth = this.mLabel.getMeasuredWidth() + marginLayoutParams4.leftMargin + marginLayoutParams4.rightMargin;
        int marginEnd = MarginLayoutParamsCompat.getMarginEnd(marginLayoutParams2);
        if (this.mOverflow == null) {
            i = size;
        } else {
            this.mOverflow.measure(0, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams7 = (ViewGroup.MarginLayoutParams) this.mOverflow.getLayoutParams();
            i = size;
            if (this.mOverflow.getVisibility() != 8) {
                marginEnd = Math.max(marginEnd, this.mOverflow.getMeasuredWidth() + marginLayoutParams7.leftMargin + marginLayoutParams7.rightMargin);
            }
        }
        this.mTitle.measure(View.MeasureSpec.makeMeasureSpec((i4 - MarginLayoutParamsCompat.getMarginStart(marginLayoutParams2)) - marginEnd, 1073741824), 0);
        if (this.mLoadingIndicator.getVisibility() != 0) {
            this.mRatingBadgeContainer.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, ((i4 - measuredWidth) - marginLayoutParams5.leftMargin) - marginLayoutParams5.rightMargin), RecyclerView.UNDEFINED_DURATION), 0);
            boolean z = !hasTextContentFlag(2);
            if (this.mSubtitle.getVisibility() != 8) {
                if (z) {
                    i3 = (i4 - marginLayoutParams3.leftMargin) - marginLayoutParams3.rightMargin;
                } else {
                    i3 = (i4 - marginLayoutParams3.leftMargin) - measuredWidth;
                }
                if (i3 < 0) {
                    i3 = 0;
                }
                if (hasTextContentFlag(16)) {
                    this.mSubtitle.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), 0);
                } else {
                    this.mSubtitle.measure(0, 0);
                    if (this.mSubtitle.getMeasuredWidth() > i3) {
                        this.mSubtitle.measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), 0);
                    }
                }
            }
            if (this.mSnippet2.getVisibility() != 8) {
                this.mSnippet2.measure(View.MeasureSpec.makeMeasureSpec((i4 - marginLayoutParams6.leftMargin) - marginLayoutParams6.rightMargin, 1073741824), 1073741824);
            }
            int measuredHeight = marginLayoutParams2.topMargin + this.mTitle.getMeasuredHeight() + marginLayoutParams2.bottomMargin + marginLayoutParams3.topMargin + this.mSubtitle.getMeasuredHeight() + marginLayoutParams3.bottomMargin;
            if (z) {
                measuredHeight += marginLayoutParams4.topMargin + this.mLabel.getMeasuredHeight() + marginLayoutParams4.bottomMargin;
            } else if (this.mSnippet2.getVisibility() != 8) {
                measuredHeight += marginLayoutParams6.topMargin + this.mSnippet2.getMeasuredHeight() + marginLayoutParams6.bottomMargin;
            }
            int i6 = (((size2 - paddingTop) - paddingBottom) - marginLayoutParams.height) - measuredHeight;
            if (i6 > 0) {
                min = Math.min(i6 / 4, this.mVerticalBumpLimit);
            } else {
                min = i6 / 2;
            }
            this.mVerticalBump = min;
            i2 = 0;
        } else {
            i2 = 0;
            this.mVerticalBump = 0;
        }
        this.mLoadingIndicator.measure(i2, i2);
        setMeasuredDimension(i, size2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.play.layout.PlayCardViewBase, com.google.android.play.layout.ForegroundRelativeLayout, android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l, int t, int r, int b) {
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int bottom;
        int baseline;
        boolean z = ViewCompat.getLayoutDirection(this) == 0;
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
        int viewLeftFromParentStart = PlayUtils.getViewLeftFromParentStart(width, measuredWidth, z, paddingStart + marginStart);
        this.mThumbnail.layout(viewLeftFromParentStart, marginLayoutParams2.topMargin + paddingTop, measuredWidth + viewLeftFromParentStart, marginLayoutParams2.topMargin + paddingTop + measuredHeight);
        View view = this.mAdLabelContainer;
        if (view != null && view.getVisibility() != 8) {
            int measuredWidth2 = this.mAdLabelContainer.getMeasuredWidth();
            int paddingStart2 = ViewCompat.getPaddingStart(this.mThumbnail);
            int paddingTop2 = ((paddingTop + measuredHeight) - (this.mShouldRemoveExtraSpaceOnCard ? 0 : this.mThumbnail.getPaddingTop())) - this.mAdLabelContainer.getMeasuredHeight();
            int viewLeftFromParentStart2 = PlayUtils.getViewLeftFromParentStart(width, measuredWidth2, z, paddingStart2 + paddingStart + marginStart);
            View view2 = this.mAdLabelContainer;
            view2.layout(viewLeftFromParentStart2, paddingTop2, measuredWidth2 + viewLeftFromParentStart2, paddingTop2 + view2.getMeasuredHeight());
        }
        int measuredWidth3 = this.mTitle.getMeasuredWidth();
        int marginStart2 = MarginLayoutParamsCompat.getMarginStart(marginLayoutParams3);
        int i2 = measuredHeight + paddingTop + marginLayoutParams3.topMargin + this.mVerticalBump;
        int viewLeftFromParentStart3 = PlayUtils.getViewLeftFromParentStart(width, measuredWidth3, z, marginStart2 + paddingStart);
        int measuredHeight2 = this.mTitle.getMeasuredHeight() + i2;
        this.mTitle.layout(viewLeftFromParentStart3, i2, measuredWidth3 + viewLeftFromParentStart3, measuredHeight2);
        if (this.mOverflow != null && this.mOverflow.getVisibility() != 8) {
            int measuredWidth4 = this.mOverflow.getMeasuredWidth();
            int marginEnd = MarginLayoutParamsCompat.getMarginEnd(marginLayoutParams7);
            int i3 = i2 + marginLayoutParams7.topMargin;
            int viewLeftFromParentEnd = PlayUtils.getViewLeftFromParentEnd(width, measuredWidth4, z, marginEnd + paddingEnd);
            this.mOverflow.layout(viewLeftFromParentEnd, i3, measuredWidth4 + viewLeftFromParentEnd, this.mOverflow.getMeasuredHeight() + i3);
        }
        int max = Math.max(this.mVerticalBump, 0);
        boolean z2 = !hasTextContentFlag(2);
        int measuredWidth5 = this.mLabel.getMeasuredWidth();
        int measuredHeight3 = this.mLabel.getMeasuredHeight();
        if (z2) {
            i = paddingTop;
            marginLayoutParams = marginLayoutParams6;
            bottom = (((height - paddingBottom) - marginLayoutParams.bottomMargin) - measuredHeight3) - this.mVerticalBump;
        } else {
            i = paddingTop;
            marginLayoutParams = marginLayoutParams6;
            bottom = this.mTitle.getBottom() + marginLayoutParams.topMargin + max;
        }
        int viewLeftFromParentEnd2 = PlayUtils.getViewLeftFromParentEnd(width, measuredWidth5, z, MarginLayoutParamsCompat.getMarginEnd(marginLayoutParams) + paddingEnd);
        this.mLabel.layout(viewLeftFromParentEnd2, bottom, measuredWidth5 + viewLeftFromParentEnd2, measuredHeight3 + bottom);
        if (this.mSubtitle.getVisibility() != 8) {
            int measuredWidth6 = this.mSubtitle.getMeasuredWidth();
            int marginStart3 = MarginLayoutParamsCompat.getMarginStart(marginLayoutParams4);
            if (!z2) {
                baseline = (this.mLabel.getBaseline() + bottom) - this.mSubtitle.getBaseline();
            } else {
                baseline = measuredHeight2 + marginLayoutParams3.bottomMargin + marginLayoutParams4.topMargin + max;
            }
            int viewLeftFromParentStart4 = PlayUtils.getViewLeftFromParentStart(width, measuredWidth6, z, marginStart3 + paddingStart);
            this.mSubtitle.layout(viewLeftFromParentStart4, baseline, measuredWidth6 + viewLeftFromParentStart4, this.mSubtitle.getMeasuredHeight() + baseline);
        }
        if (this.mRatingBadgeContainer.getVisibility() != 8) {
            int measuredWidth7 = this.mRatingBadgeContainer.getMeasuredWidth();
            int marginStart4 = MarginLayoutParamsCompat.getMarginStart(marginLayoutParams5);
            int baseline2 = (bottom + this.mLabel.getBaseline()) - this.mRatingBadgeContainer.getBaseline();
            int viewLeftFromParentStart5 = PlayUtils.getViewLeftFromParentStart(width, measuredWidth7, z, marginStart4 + paddingStart);
            View view3 = this.mRatingBadgeContainer;
            view3.layout(viewLeftFromParentStart5, baseline2, view3.getMeasuredWidth() + viewLeftFromParentStart5, this.mRatingBadgeContainer.getMeasuredHeight() + baseline2);
        }
        if (this.mSnippet2.getVisibility() != 8) {
            int measuredWidth8 = this.mSnippet2.getMeasuredWidth();
            int marginStart5 = MarginLayoutParamsCompat.getMarginStart(marginLayoutParams8);
            int i4 = ((height - paddingBottom) - marginLayoutParams8.bottomMargin) - this.mVerticalBump;
            int viewLeftFromParentStart6 = PlayUtils.getViewLeftFromParentStart(width, measuredWidth8, z, marginStart5 + paddingStart);
            this.mSnippet2.layout(viewLeftFromParentStart6, i4 - this.mSnippet2.getMeasuredHeight(), measuredWidth8 + viewLeftFromParentStart6, i4);
        }
        int measuredWidth9 = paddingStart + ((((width - paddingStart) - paddingEnd) - this.mLoadingIndicator.getMeasuredWidth()) / 2);
        int measuredHeight4 = i + ((((height - i) - paddingBottom) - this.mLoadingIndicator.getMeasuredHeight()) / 2);
        this.mLoadingIndicator.layout(measuredWidth9, measuredHeight4, this.mLoadingIndicator.getMeasuredWidth() + measuredWidth9, this.mLoadingIndicator.getMeasuredHeight() + measuredHeight4);
        recomputeOverflowAreaIfNeeded();
    }

    @Override // com.google.android.play.layout.PlayCardViewBase
    public int getCardType() {
        return 1;
    }
}
