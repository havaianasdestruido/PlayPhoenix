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
public class PlayCardViewMini extends PlayCardViewBase {
    protected View mAdLabelContainer;
    private boolean mAlwaysShowSubtitle;
    private int mCurrTitleMaxLines;
    private boolean mIsTallTextContent;
    private int mTextContentHeight;
    private int mVerticalOverlap;

    public PlayCardViewMini(Context context) {
        this(context, null);
    }

    public PlayCardViewMini(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mTextContentHeight = -1;
        this.mAlwaysShowSubtitle = false;
        this.mTextContentHeight = context.getResources().getDimensionPixelSize(R.dimen.play_mini_card_content_height);
        this.mCurrTitleMaxLines = 2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.play.layout.PlayCardViewBase, android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.mAdLabelContainer = findViewById(R.id.li_ad_label_container);
    }

    public void setTitleMaxLines(int titleMaxLines) {
        if (this.mCurrTitleMaxLines == titleMaxLines) {
            return;
        }
        this.mCurrTitleMaxLines = titleMaxLines;
        this.mTitle.setMaxLines(titleMaxLines);
    }

    public void setAlwaysShowSubtitle(boolean shouldAlwaysShowSubtitle) {
        this.mAlwaysShowSubtitle = shouldAlwaysShowSubtitle;
    }

    public void setTallTextContent(boolean tallTextContent) {
        this.mIsTallTextContent = tallTextContent;
        this.mTextContentHeight = -1;
    }

    private int getTextContentHeight() {
        int i;
        if (this.mTextContentHeight == -1) {
            Resources resources = getResources();
            if (this.mIsTallTextContent) {
                i = R.dimen.play_mini_card_content_height_tall;
            } else {
                i = R.dimen.play_mini_card_content_height;
            }
            this.mTextContentHeight = resources.getDimensionPixelSize(i);
        }
        return this.mTextContentHeight;
    }

    private boolean isSubtitleOnItsOwnLine(int titleLineCount) {
        return titleLineCount <= (this.mIsTallTextContent ? 4 : 3) + (-2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.play.layout.PlayCardViewBase, android.widget.RelativeLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        measureThumbnailSpanningWidth(widthMeasureSpec);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mThumbnail.getLayoutParams();
        int mode = View.MeasureSpec.getMode(heightMeasureSpec);
        int size = View.MeasureSpec.getSize(heightMeasureSpec);
        int textContentHeight = marginLayoutParams.height + getTextContentHeight() + getPaddingTop() + getPaddingBottom();
        if (mode != 1073741824 || size <= 0) {
            size = textContentHeight;
        }
        int size2 = View.MeasureSpec.getSize(widthMeasureSpec);
        this.mVerticalOverlap = Math.max(0, (textContentHeight - size) / 3);
        int paddingLeft = (size2 - getPaddingLeft()) - getPaddingRight();
        this.mThumbnail.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.height, 1073741824));
        int sideMargins = PlayUtils.getSideMargins(this.mTitle);
        int sideMargins2 = PlayUtils.getSideMargins(this.mSubtitle);
        int sideMargins3 = PlayUtils.getSideMargins(this.mLabel);
        if (this.mAdLabelContainer != null) {
            if (this.mAdLabel != null && this.mAdLabel.getVisibility() != 8) {
                this.mAdLabelContainer.setVisibility(0);
                this.mAdLabelContainer.measure(View.MeasureSpec.makeMeasureSpec((paddingLeft - this.mThumbnail.getPaddingLeft()) - this.mThumbnail.getPaddingRight(), RecyclerView.UNDEFINED_DURATION), 0);
            } else {
                this.mAdLabelContainer.setVisibility(8);
            }
        }
        if (this.mLabel.getVisibility() != 8) {
            this.mLabel.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft - sideMargins3, RecyclerView.UNDEFINED_DURATION), 0);
        } else {
            this.mLabel.measure(View.MeasureSpec.makeMeasureSpec(0, 1073741824), 0);
        }
        int measuredWidth = this.mLabel.getMeasuredWidth() + sideMargins3;
        this.mOverflow.measure(0, 0);
        int i = paddingLeft - sideMargins;
        if (this.mOverflow.getVisibility() != 8) {
            i = Math.min(i, ((paddingLeft - this.mOverflow.getMeasuredWidth()) - PlayUtils.getSideMargins(this.mOverflow)) - MarginLayoutParamsCompat.getMarginStart((ViewGroup.MarginLayoutParams) this.mTitle.getLayoutParams()));
        }
        this.mTitle.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), 0);
        this.mLoadingIndicator.measure(0, 0);
        setMeasuredDimension(size2, size);
        if (this.mLoadingIndicator.getVisibility() == 0) {
            return;
        }
        boolean z = this.mSubtitle.getVisibility() != 8;
        boolean z2 = this.mRatingBar.getVisibility() != 8;
        if (z && isSubtitleOnItsOwnLine(this.mTitle.getLineCount())) {
            this.mSubtitle.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft - sideMargins2, 1073741824), 0);
            z = false;
        }
        int i2 = paddingLeft - measuredWidth;
        if (z) {
            int max = Math.max(i2 - sideMargins2, 0);
            if (this.mAlwaysShowSubtitle || max >= (paddingLeft * 3) / 10) {
                this.mSubtitle.measure(View.MeasureSpec.makeMeasureSpec(max, 1073741824), 0);
                z = false;
            }
        } else if (z2) {
            this.mRatingBar.measure(0, 0);
            if (this.mRatingBar.getMeasuredWidth() + PlayUtils.getSideMargins(this.mRatingBar) <= i2) {
                z2 = false;
            }
        }
        if (z) {
            this.mSubtitle.setVisibility(4);
        }
        if (z2) {
            this.mRatingBar.setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.play.layout.PlayCardViewBase, com.google.android.play.layout.ForegroundRelativeLayout, android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l, int t, int r, int b) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i;
        boolean z = ViewCompat.getLayoutDirection(this) == 0;
        int paddingStart = ViewCompat.getPaddingStart(this);
        int paddingEnd = ViewCompat.getPaddingEnd(this);
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int width = getWidth();
        int height = getHeight();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.mTitle.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.mSubtitle.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) this.mRatingBar.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) this.mLabel.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams6 = (ViewGroup.MarginLayoutParams) this.mOverflow.getLayoutParams();
        View view = this.mAdLabelContainer;
        if (view != null) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        } else {
            marginLayoutParams = null;
        }
        int measuredWidth = this.mThumbnail.getMeasuredWidth();
        int measuredHeight = this.mThumbnail.getMeasuredHeight();
        int viewLeftFromParentStart = PlayUtils.getViewLeftFromParentStart(width, measuredWidth, z, paddingStart);
        int i2 = measuredHeight + paddingTop;
        this.mThumbnail.layout(viewLeftFromParentStart, paddingTop, measuredWidth + viewLeftFromParentStart, i2);
        View view2 = this.mAdLabelContainer;
        if (view2 == null || view2.getVisibility() == 8) {
            i = paddingTop;
        } else {
            int measuredWidth2 = this.mAdLabelContainer.getMeasuredWidth();
            int marginStart = MarginLayoutParamsCompat.getMarginStart(marginLayoutParams);
            int paddingTop2 = (i2 - (this.mShouldRemoveExtraSpaceOnCard ? 0 : this.mThumbnail.getPaddingTop())) - this.mAdLabelContainer.getMeasuredHeight();
            int viewLeftFromParentStart2 = PlayUtils.getViewLeftFromParentStart(width, measuredWidth2, z, ViewCompat.getPaddingStart(this.mThumbnail) + paddingStart + marginStart);
            View view3 = this.mAdLabelContainer;
            i = paddingTop;
            view3.layout(viewLeftFromParentStart2, paddingTop2, view3.getMeasuredWidth() + viewLeftFromParentStart2, this.mAdLabelContainer.getMeasuredHeight() + paddingTop2);
        }
        int marginStart2 = MarginLayoutParamsCompat.getMarginStart(marginLayoutParams2);
        int measuredWidth3 = this.mTitle.getMeasuredWidth();
        int i3 = (i2 + marginLayoutParams2.topMargin) - this.mVerticalOverlap;
        int viewLeftFromParentStart3 = PlayUtils.getViewLeftFromParentStart(width, measuredWidth3, z, marginStart2 + paddingStart);
        this.mTitle.layout(viewLeftFromParentStart3, i3, measuredWidth3 + viewLeftFromParentStart3, this.mTitle.getMeasuredHeight() + i3);
        int marginEnd = MarginLayoutParamsCompat.getMarginEnd(marginLayoutParams6);
        int measuredWidth4 = this.mOverflow.getMeasuredWidth();
        int i4 = marginLayoutParams6.topMargin + i3;
        int viewLeftFromParentEnd = PlayUtils.getViewLeftFromParentEnd(width, measuredWidth4, z, marginEnd + paddingEnd);
        this.mOverflow.layout(viewLeftFromParentEnd, i4, measuredWidth4 + viewLeftFromParentEnd, this.mOverflow.getMeasuredHeight() + i4);
        int marginEnd2 = MarginLayoutParamsCompat.getMarginEnd(marginLayoutParams5);
        int measuredWidth5 = this.mLabel.getMeasuredWidth();
        int i5 = ((height - paddingBottom) - marginLayoutParams5.bottomMargin) + this.mVerticalOverlap;
        int viewLeftFromParentEnd2 = PlayUtils.getViewLeftFromParentEnd(width, measuredWidth5, z, marginEnd2 + paddingEnd);
        this.mLabel.layout(viewLeftFromParentEnd2, i5 - this.mLabel.getMeasuredHeight(), measuredWidth5 + viewLeftFromParentEnd2, i5);
        if (this.mSubtitle.getVisibility() == 0) {
            int marginStart3 = MarginLayoutParamsCompat.getMarginStart(marginLayoutParams3);
            int measuredWidth6 = this.mSubtitle.getMeasuredWidth();
            int viewLeftFromParentStart4 = PlayUtils.getViewLeftFromParentStart(width, measuredWidth6, z, marginStart3 + paddingStart);
            if (isSubtitleOnItsOwnLine(this.mTitle.getLineCount())) {
                int measuredHeight2 = i3 + this.mTitle.getMeasuredHeight() + marginLayoutParams2.bottomMargin + marginLayoutParams3.topMargin;
                this.mSubtitle.layout(viewLeftFromParentStart4, measuredHeight2, measuredWidth6 + viewLeftFromParentStart4, this.mSubtitle.getMeasuredHeight() + measuredHeight2);
            } else {
                int measuredHeight3 = ((i5 - this.mLabel.getMeasuredHeight()) + this.mLabel.getBaseline()) - this.mSubtitle.getBaseline();
                this.mSubtitle.layout(viewLeftFromParentStart4, measuredHeight3, measuredWidth6 + viewLeftFromParentStart4, this.mSubtitle.getMeasuredHeight() + measuredHeight3);
            }
        }
        if (this.mRatingBar.getVisibility() == 0) {
            int marginStart4 = MarginLayoutParamsCompat.getMarginStart(marginLayoutParams4);
            int measuredWidth7 = this.mRatingBar.getMeasuredWidth();
            int top = (this.mLabel.getTop() + this.mLabel.getBaseline()) - this.mRatingBar.getBaseline();
            int viewLeftFromParentStart5 = PlayUtils.getViewLeftFromParentStart(width, measuredWidth7, z, marginStart4 + paddingStart);
            this.mRatingBar.layout(viewLeftFromParentStart5, top, measuredWidth7 + viewLeftFromParentStart5, this.mRatingBar.getMeasuredHeight() + top);
        }
        int measuredWidth8 = paddingStart + ((((width - paddingStart) - paddingEnd) - this.mLoadingIndicator.getMeasuredWidth()) / 2);
        int measuredHeight4 = i + ((((height - i) - paddingBottom) - this.mLoadingIndicator.getMeasuredHeight()) / 2);
        this.mLoadingIndicator.layout(measuredWidth8, measuredHeight4, this.mLoadingIndicator.getMeasuredWidth() + measuredWidth8, this.mLoadingIndicator.getMeasuredHeight() + measuredHeight4);
        recomputeOverflowAreaIfNeeded();
    }

    @Override // com.google.android.play.layout.PlayCardViewBase
    public int getCardType() {
        return 0;
    }
}
