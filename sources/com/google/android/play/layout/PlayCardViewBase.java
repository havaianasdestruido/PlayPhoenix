package com.google.android.play.layout;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.PaintDrawable;
import android.os.Build;
import android.support.v4.graphics.drawable.DrawableCompat;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.play.R$color;
import com.google.android.play.R$dimen;
import com.google.android.play.R$id;
import com.google.android.play.R$styleable;
import com.google.android.play.cardview.CardViewGroupDelegate;
import com.google.android.play.cardview.CardViewGroupDelegates;
import com.google.android.play.utils.PlayTouchDelegate;

/* loaded from: classes.dex */
public abstract class PlayCardViewBase extends ForegroundRelativeLayout {
    protected static final boolean DISABLE_NESTED_FOCUS_TRAVERSAL;
    protected TextView mAdCreative;
    protected TextView mAdLabel;
    protected final int mAvatarSnippetMarginLeft;
    private final int mCardInset;
    protected Object mData;
    protected PlayTextView mDescription;
    private Drawable mDisabledDrawable;
    private boolean mIsCardWishlistButtonVisible;
    protected boolean mIsItemOwned;
    protected PlayTextView mItemBadge;
    protected PlayCardLabelView mLabel;
    protected View mLoadingIndicator;
    protected Object mLoggingData;
    private final Rect mOldOverflowArea;
    protected ImageView mOverflow;
    private final Rect mOverflowArea;
    private final int mOverflowTouchExtend;
    private final int mOwnershipRenderingType;
    protected StarRatingBar mRatingBar;
    protected boolean mShouldRemoveExtraSpaceOnCard;
    private final boolean mShowInlineCreatorBadge;
    protected PlayCardSnippet mSnippet1;
    protected PlayCardSnippet mSnippet2;
    protected PlayTextView mSubtitle;
    protected PlayTextView mSubtitle2;
    protected boolean mSupportsSubtitleAndRating;
    protected final int mTextOnlySnippetMarginLeft;
    protected PlayCardThumbnail mThumbnail;
    protected float mThumbnailAspectRatio;
    protected TextView mTitle;
    private boolean mToDisplayAsDisabled;

    static {
        DISABLE_NESTED_FOCUS_TRAVERSAL = Build.VERSION.SDK_INT <= 13;
    }

    public PlayCardViewBase(Context context) {
        this(context, null, 0);
    }

    public PlayCardViewBase(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PlayCardViewBase(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mOverflowTouchExtend = context.getResources().getDimensionPixelSize(R$dimen.play_card_overflow_touch_extend);
        this.mOverflowArea = new Rect();
        this.mOldOverflowArea = new Rect();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.PlayCardBaseView);
        this.mShowInlineCreatorBadge = obtainStyledAttributes.getBoolean(R$styleable.PlayCardBaseView_card_show_inline_creator_badge, false);
        this.mSupportsSubtitleAndRating = obtainStyledAttributes.getBoolean(R$styleable.PlayCardBaseView_card_supports_subtitle_and_rating, false);
        this.mTextOnlySnippetMarginLeft = obtainStyledAttributes.getDimensionPixelSize(R$styleable.PlayCardBaseView_card_text_only_snippet_margin_left, context.getResources().getDimensionPixelSize(R$dimen.play_card_snippet_text_extra_margin_left));
        this.mAvatarSnippetMarginLeft = obtainStyledAttributes.getDimensionPixelSize(R$styleable.PlayCardBaseView_card_avatar_snippet_margin_left, 0);
        this.mOwnershipRenderingType = obtainStyledAttributes.getInt(R$styleable.PlayCardBaseView_card_owned_status_rendering_type, 1);
        obtainStyledAttributes.recycle();
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.play_card_default_inset);
        this.mCardInset = dimensionPixelSize;
        setForegroundPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        getCardViewGroupDelegate().initialize(this, context, attributeSet, i);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        boolean dispatchPopulateAccessibilityEvent = super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        if (this.mToDisplayAsDisabled && accessibilityEvent.getEventType() == 8) {
            accessibilityEvent.setEnabled(false);
            return true;
        }
        return dispatchPopulateAccessibilityEvent;
    }

    @Override // com.google.android.play.layout.ForegroundRelativeLayout, android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.mToDisplayAsDisabled) {
            if (this.mDisabledDrawable == null) {
                this.mDisabledDrawable = new PaintDrawable(getResources().getColor(R$color.play_dismissed_overlay));
            }
            this.mDisabledDrawable.setBounds(0, 0, width, height);
            this.mDisabledDrawable.draw(canvas);
        }
    }

    public TextView getAdCreative() {
        return this.mAdCreative;
    }

    public TextView getAdLabel() {
        return this.mAdLabel;
    }

    public int getAvatarSnippetMarginLeft() {
        return this.mAvatarSnippetMarginLeft;
    }

    public abstract int getCardType();

    public CardViewGroupDelegate getCardViewGroupDelegate() {
        return CardViewGroupDelegates.IMPL;
    }

    public Object getData() {
        return this.mData;
    }

    public PlayTextView getDescription() {
        return this.mDescription;
    }

    public PlayTextView getItemBadge() {
        return this.mItemBadge;
    }

    public DecoratedTextDelegate getItemBadgeDelegate() {
        return (DecoratedTextDelegate) this.mItemBadge;
    }

    public PlayCardLabelView getLabel() {
        return this.mLabel;
    }

    public PlayCardLabelDelegate getLabelDelegate() {
        return this.mLabel;
    }

    public View getLoadingIndicator() {
        return this.mLoadingIndicator;
    }

    public Object getLoggingData() {
        return this.mLoggingData;
    }

    public ImageView getOverflow() {
        return this.mOverflow;
    }

    public int getOwnershipRenderingType() {
        return this.mOwnershipRenderingType;
    }

    public TextView getRanking() {
        return null;
    }

    public StarRatingBar getRatingBar() {
        return this.mRatingBar;
    }

    public StarRatingBarDelegate getRatingBarDelegate() {
        return this.mRatingBar;
    }

    public PlayCardSnippet getSnippet1() {
        return this.mSnippet1;
    }

    public PlayCardSnippet getSnippet2() {
        return this.mSnippet2;
    }

    public PlayTextView getSubtitle() {
        return this.mSubtitle;
    }

    public PlayTextView getSubtitle2() {
        return this.mSubtitle2;
    }

    public DecoratedTextDelegate getSubtitleDelegate() {
        return (DecoratedTextDelegate) this.mSubtitle;
    }

    public int getTextOnlySnippetMarginLeft() {
        return this.mTextOnlySnippetMarginLeft;
    }

    public PlayCardThumbnail getThumbnail() {
        return this.mThumbnail;
    }

    public TextView getTitle() {
        return this.mTitle;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void measureThumbnailSpanningHeight(int i) {
        int size = View.MeasureSpec.getSize(i);
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mThumbnail.getLayoutParams();
        marginLayoutParams.width = this.mThumbnail.getVisibility() != 8 ? (int) (((((size - paddingTop) - paddingBottom) - marginLayoutParams.topMargin) - marginLayoutParams.bottomMargin) / this.mThumbnailAspectRatio) : 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void measureThumbnailSpanningWidth(int i) {
        int i2;
        int size = View.MeasureSpec.getSize(i);
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mThumbnail.getLayoutParams();
        if (this.mThumbnail.getVisibility() != 8) {
            int i3 = marginLayoutParams.leftMargin;
            marginLayoutParams.height = (int) (this.mThumbnailAspectRatio * ((((size - paddingLeft) - paddingRight) - i3) - marginLayoutParams.rightMargin));
            if (!this.mShouldRemoveExtraSpaceOnCard) {
                return;
            }
            i2 = marginLayoutParams.height - this.mThumbnail.getAppThumbnailPadding();
        } else {
            i2 = 0;
        }
        marginLayoutParams.height = i2;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        PlayCardWindowLifecycleTracker.getInstance().cardAttachedToWindow(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        PlayCardWindowLifecycleTracker.getInstance().cardDetachedFromWindow(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.mThumbnail = (PlayCardThumbnail) findViewById(R$id.li_thumbnail_frame);
        this.mTitle = (TextView) findViewById(R$id.li_title);
        this.mSubtitle = (PlayTextView) findViewById(R$id.li_subtitle);
        this.mSubtitle2 = (PlayTextView) findViewById(R$id.li_subtitle_2);
        this.mRatingBar = (StarRatingBar) findViewById(R$id.li_rating);
        this.mItemBadge = (PlayTextView) findViewById(R$id.li_badge);
        this.mDescription = (PlayTextView) findViewById(R$id.li_description);
        this.mOverflow = (ImageView) findViewById(R$id.li_overflow);
        this.mLabel = (PlayCardLabelView) findViewById(R$id.li_label);
        this.mSnippet1 = (PlayCardSnippet) findViewById(R$id.li_snippet_1);
        this.mSnippet2 = (PlayCardSnippet) findViewById(R$id.li_snippet_2);
        this.mLoadingIndicator = findViewById(R$id.loading_progress_bar);
        this.mAdLabel = (TextView) findViewById(R$id.li_ad_label);
        this.mAdCreative = (TextView) findViewById(R$id.li_ad_creative);
        if (DISABLE_NESTED_FOCUS_TRAVERSAL) {
            setNextFocusRightId(-1);
            ImageView imageView = this.mOverflow;
            if (imageView != null) {
                imageView.setFocusable(false);
                this.mOverflow.setNextFocusLeftId(-1);
            }
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(!this.mToDisplayAsDisabled);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.mToDisplayAsDisabled) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.play.layout.ForegroundRelativeLayout, android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        recomputeOverflowAreaIfNeeded();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        PlayTextView playTextView = this.mDescription;
        if (playTextView == null || playTextView.getVisibility() != 0 || TextUtils.isEmpty(this.mDescription.getText())) {
            return;
        }
        int measuredHeight = this.mDescription.getMeasuredHeight();
        Layout layout = this.mDescription.getLayout();
        if (layout == null) {
            return;
        }
        int i3 = 0;
        while (i3 < layout.getLineCount()) {
            if (layout.getLineBottom(i3) > measuredHeight) {
                this.mDescription.setVisibility(i3 < 2 ? 4 : 0);
                return;
            }
            i3++;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.mToDisplayAsDisabled) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void recomputeOverflowAreaIfNeeded() {
        ImageView imageView = this.mOverflow;
        if (imageView == null || imageView.getVisibility() == 8) {
            return;
        }
        this.mOverflow.getHitRect(this.mOverflowArea);
        this.mOverflowArea.top -= this.mOverflowTouchExtend;
        this.mOverflowArea.bottom += this.mOverflowTouchExtend;
        this.mOverflowArea.left -= this.mOverflowTouchExtend;
        this.mOverflowArea.right += this.mOverflowTouchExtend;
        if (this.mOverflowArea.top == this.mOldOverflowArea.top && this.mOverflowArea.bottom == this.mOldOverflowArea.bottom && this.mOverflowArea.left == this.mOldOverflowArea.left && this.mOverflowArea.right == this.mOldOverflowArea.right) {
            return;
        }
        setTouchDelegate(new PlayTouchDelegate(this.mOverflowArea, this.mOverflow));
        this.mOldOverflowArea.set(this.mOverflowArea);
    }

    public void setAdCreativeText(CharSequence charSequence) {
        this.mAdCreative.setText(charSequence);
    }

    public void setAdCreativeVisibility(int i) {
        this.mAdCreative.setVisibility(i);
    }

    public void setAdLabelBackgroundTint(int i) {
        DrawableCompat.setTint(this.mAdLabel.getBackground(), i);
    }

    public void setAdLabelText(CharSequence charSequence) {
        this.mAdLabel.setText(charSequence);
    }

    public void setAdLabelVisibility(int i) {
        this.mAdLabel.setVisibility(i);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        getCardViewGroupDelegate().setBackgroundColor(this, i);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        getCardViewGroupDelegate().setBackgroundResource(this, i);
    }

    public void setDisplayAsDisabled(boolean z) {
        if (this.mToDisplayAsDisabled == z) {
            return;
        }
        this.mToDisplayAsDisabled = z;
        setDescendantFocusability(z ? 393216 : 131072);
        invalidate();
    }

    public void setIsCardWishlistButtonVisible(boolean z) {
        this.mIsCardWishlistButtonVisible = z;
    }

    public void setItemOwned(boolean z) {
        this.mIsItemOwned = z;
    }

    public void setLoggingData(Object obj) {
        this.mLoggingData = obj;
    }

    public void setRankingText(CharSequence charSequence) {
        throw new UnsupportedOperationException("Setting ranking text on base card is not supported. Override this method in the card where needed.");
    }

    public void setRankingVisibility(int i) {
        throw new UnsupportedOperationException("Setting ranking text on base card is not supported. Override this method in the card where needed.");
    }

    public void setShouldRemoveExtraSpaceOnCard(boolean z) {
        if (this.mShouldRemoveExtraSpaceOnCard != z) {
            this.mShouldRemoveExtraSpaceOnCard = z;
            requestLayout();
        }
    }

    public void setSubtitle2Text(CharSequence charSequence) {
        this.mSubtitle2.setText(charSequence);
    }

    public void setSubtitle2Visibility(int i) {
        this.mSubtitle2.setVisibility(i);
    }

    public void setThumbnailAspectRatio(float f) {
        if (this.mThumbnailAspectRatio != f) {
            this.mThumbnailAspectRatio = f;
            requestLayout();
        }
    }

    public void setTitleContentDescription(String str) {
        this.mTitle.setContentDescription(str);
    }

    public void setTitleText(CharSequence charSequence) {
        this.mTitle.setText(charSequence);
    }

    public void setTitleVisibility(int i) {
        this.mTitle.setVisibility(i);
    }
}
