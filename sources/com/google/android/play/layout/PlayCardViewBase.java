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
import com.google.android.music.R;
import com.google.android.play.cardview.CardViewGroupDelegate;
import com.google.android.play.cardview.CardViewGroupDelegates;
import com.google.android.play.utils.PlayTouchDelegate;

/* loaded from: classes2.dex */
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

    public abstract int getCardType();

    static {
        DISABLE_NESTED_FOCUS_TRAVERSAL = Build.VERSION.SDK_INT <= 13;
    }

    public PlayCardViewBase(Context context) {
        this(context, null, 0);
    }

    public PlayCardViewBase(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public PlayCardViewBase(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.mOverflowTouchExtend = context.getResources().getDimensionPixelSize(R.dimen.play_card_overflow_touch_extend);
        this.mOverflowArea = new Rect();
        this.mOldOverflowArea = new Rect();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.PlayCardBaseView);
        this.mShowInlineCreatorBadge = obtainStyledAttributes.getBoolean(R.styleable.PlayCardBaseView_card_show_inline_creator_badge, false);
        this.mSupportsSubtitleAndRating = obtainStyledAttributes.getBoolean(R.styleable.PlayCardBaseView_card_supports_subtitle_and_rating, false);
        this.mTextOnlySnippetMarginLeft = obtainStyledAttributes.getDimensionPixelSize(R.styleable.PlayCardBaseView_card_text_only_snippet_margin_left, context.getResources().getDimensionPixelSize(R.dimen.play_card_snippet_text_extra_margin_left));
        this.mAvatarSnippetMarginLeft = obtainStyledAttributes.getDimensionPixelSize(R.styleable.PlayCardBaseView_card_avatar_snippet_margin_left, 0);
        this.mOwnershipRenderingType = obtainStyledAttributes.getInt(R.styleable.PlayCardBaseView_card_owned_status_rendering_type, 1);
        obtainStyledAttributes.recycle();
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.play_card_default_inset);
        this.mCardInset = dimensionPixelSize;
        setForegroundPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        getCardViewGroupDelegate().initialize(this, context, attrs, defStyle);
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

    public CardViewGroupDelegate getCardViewGroupDelegate() {
        return CardViewGroupDelegates.IMPL;
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
        getCardViewGroupDelegate().setBackgroundColor(this, color);
    }

    @Override // android.view.View
    public void setBackgroundResource(int resId) {
        getCardViewGroupDelegate().setBackgroundResource(this, resId);
    }

    public Object getData() {
        return this.mData;
    }

    public void setLoggingData(Object loggingData) {
        this.mLoggingData = loggingData;
    }

    public Object getLoggingData() {
        return this.mLoggingData;
    }

    public PlayCardThumbnail getThumbnail() {
        return this.mThumbnail;
    }

    public TextView getTitle() {
        return this.mTitle;
    }

    public void setTitleContentDescription(String contentDescription) {
        this.mTitle.setContentDescription(contentDescription);
    }

    public void setTitleVisibility(int visibility) {
        this.mTitle.setVisibility(visibility);
    }

    public void setTitleText(CharSequence text) {
        this.mTitle.setText(text);
    }

    public TextView getAdLabel() {
        return this.mAdLabel;
    }

    public void setAdLabelVisibility(int visibility) {
        this.mAdLabel.setVisibility(visibility);
    }

    public void setAdLabelText(CharSequence text) {
        this.mAdLabel.setText(text);
    }

    public void setAdLabelBackgroundTint(int color) {
        DrawableCompat.setTint(this.mAdLabel.getBackground(), color);
    }

    public TextView getAdCreative() {
        return this.mAdCreative;
    }

    public void setAdCreativeText(CharSequence text) {
        this.mAdCreative.setText(text);
    }

    public void setAdCreativeVisibility(int visibility) {
        this.mAdCreative.setVisibility(visibility);
    }

    public PlayTextView getSubtitle() {
        return this.mSubtitle;
    }

    public DecoratedTextDelegate getSubtitleDelegate() {
        return (DecoratedTextDelegate) this.mSubtitle;
    }

    public PlayTextView getSubtitle2() {
        return this.mSubtitle2;
    }

    public void setSubtitle2Text(CharSequence text) {
        this.mSubtitle2.setText(text);
    }

    public void setSubtitle2Visibility(int visibility) {
        this.mSubtitle2.setVisibility(visibility);
    }

    public StarRatingBar getRatingBar() {
        return this.mRatingBar;
    }

    public StarRatingBarDelegate getRatingBarDelegate() {
        return this.mRatingBar;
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

    public PlayTextView getDescription() {
        return this.mDescription;
    }

    public ImageView getOverflow() {
        return this.mOverflow;
    }

    public PlayCardSnippet getSnippet1() {
        return this.mSnippet1;
    }

    public PlayCardSnippet getSnippet2() {
        return this.mSnippet2;
    }

    public View getLoadingIndicator() {
        return this.mLoadingIndicator;
    }

    public int getOwnershipRenderingType() {
        return this.mOwnershipRenderingType;
    }

    public int getTextOnlySnippetMarginLeft() {
        return this.mTextOnlySnippetMarginLeft;
    }

    public int getAvatarSnippetMarginLeft() {
        return this.mAvatarSnippetMarginLeft;
    }

    public TextView getRanking() {
        return null;
    }

    public void setRankingText(CharSequence ranking) {
        throw new UnsupportedOperationException("Setting ranking text on base card is not supported. Override this method in the card where needed.");
    }

    public void setRankingVisibility(int visibility) {
        throw new UnsupportedOperationException("Setting ranking text on base card is not supported. Override this method in the card where needed.");
    }

    public void setDisplayAsDisabled(boolean displayAsDisabled) {
        int i;
        if (this.mToDisplayAsDisabled == displayAsDisabled) {
            return;
        }
        this.mToDisplayAsDisabled = displayAsDisabled;
        if (displayAsDisabled) {
            i = 393216;
        } else {
            i = 131072;
        }
        setDescendantFocusability(i);
        invalidate();
    }

    public void setItemOwned(boolean isItemOwned) {
        this.mIsItemOwned = isItemOwned;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.mThumbnail = (PlayCardThumbnail) findViewById(R.id.li_thumbnail_frame);
        this.mTitle = (TextView) findViewById(R.id.li_title);
        this.mSubtitle = (PlayTextView) findViewById(R.id.li_subtitle);
        this.mSubtitle2 = (PlayTextView) findViewById(R.id.li_subtitle_2);
        this.mRatingBar = (StarRatingBar) findViewById(R.id.li_rating);
        this.mItemBadge = (PlayTextView) findViewById(R.id.li_badge);
        this.mDescription = (PlayTextView) findViewById(R.id.li_description);
        this.mOverflow = (ImageView) findViewById(R.id.li_overflow);
        this.mLabel = (PlayCardLabelView) findViewById(R.id.li_label);
        this.mSnippet1 = (PlayCardSnippet) findViewById(R.id.li_snippet_1);
        this.mSnippet2 = (PlayCardSnippet) findViewById(R.id.li_snippet_2);
        this.mLoadingIndicator = findViewById(R.id.loading_progress_bar);
        this.mAdLabel = (TextView) findViewById(R.id.li_ad_label);
        this.mAdCreative = (TextView) findViewById(R.id.li_ad_creative);
        if (DISABLE_NESTED_FOCUS_TRAVERSAL) {
            setNextFocusRightId(-1);
            ImageView imageView = this.mOverflow;
            if (imageView != null) {
                imageView.setFocusable(false);
                this.mOverflow.setNextFocusLeftId(-1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void measureThumbnailSpanningWidth(int widthMeasureSpec) {
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mThumbnail.getLayoutParams();
        if (this.mThumbnail.getVisibility() != 8) {
            marginLayoutParams.height = (int) (this.mThumbnailAspectRatio * ((((size - paddingLeft) - paddingRight) - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin));
            if (this.mShouldRemoveExtraSpaceOnCard) {
                marginLayoutParams.height -= this.mThumbnail.getAppThumbnailPadding();
                return;
            }
            return;
        }
        marginLayoutParams.height = 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void measureThumbnailSpanningHeight(int heightMeasureSpec) {
        int size = View.MeasureSpec.getSize(heightMeasureSpec);
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mThumbnail.getLayoutParams();
        if (this.mThumbnail.getVisibility() != 8) {
            marginLayoutParams.width = (int) (((((size - paddingTop) - paddingBottom) - marginLayoutParams.topMargin) - marginLayoutParams.bottomMargin) / this.mThumbnailAspectRatio);
        } else {
            marginLayoutParams.width = 0;
        }
    }

    public void setThumbnailAspectRatio(float aspectRatio) {
        if (this.mThumbnailAspectRatio != aspectRatio) {
            this.mThumbnailAspectRatio = aspectRatio;
            requestLayout();
        }
    }

    public void setShouldRemoveExtraSpaceOnCard(boolean shouldRemoveExtraSpaceOnCard) {
        if (this.mShouldRemoveExtraSpaceOnCard != shouldRemoveExtraSpaceOnCard) {
            this.mShouldRemoveExtraSpaceOnCard = shouldRemoveExtraSpaceOnCard;
            requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        PlayTextView playTextView = this.mDescription;
        if (playTextView != null && playTextView.getVisibility() == 0 && !TextUtils.isEmpty(this.mDescription.getText())) {
            int measuredHeight = this.mDescription.getMeasuredHeight();
            Layout layout = this.mDescription.getLayout();
            if (layout == null) {
                return;
            }
            int i = 0;
            while (i < layout.getLineCount()) {
                if (layout.getLineBottom(i) <= measuredHeight) {
                    i++;
                } else {
                    this.mDescription.setVisibility(i < 2 ? 4 : 0);
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.play.layout.ForegroundRelativeLayout, android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l, int t, int r, int b) {
        super.onLayout(changed, l, t, r, b);
        recomputeOverflowAreaIfNeeded();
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

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        if (this.mToDisplayAsDisabled) {
            return true;
        }
        return super.onInterceptTouchEvent(ev);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (this.mToDisplayAsDisabled) {
            return true;
        }
        return super.onTouchEvent(event);
    }

    @Override // com.google.android.play.layout.ForegroundRelativeLayout, android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.mToDisplayAsDisabled) {
            if (this.mDisabledDrawable == null) {
                this.mDisabledDrawable = new PaintDrawable(getResources().getColor(R.color.play_dismissed_overlay));
            }
            this.mDisabledDrawable.setBounds(0, 0, width, height);
            this.mDisabledDrawable.draw(canvas);
        }
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent event) {
        boolean dispatchPopulateAccessibilityEvent = super.dispatchPopulateAccessibilityEvent(event);
        if (this.mToDisplayAsDisabled && event.getEventType() == 8) {
            event.setEnabled(false);
            return true;
        }
        return dispatchPopulateAccessibilityEvent;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info) {
        super.onInitializeAccessibilityNodeInfo(info);
        info.setEnabled(!this.mToDisplayAsDisabled);
    }

    public void setIsCardWishlistButtonVisible(boolean isCardWishlistButtonVisible) {
        this.mIsCardWishlistButtonVisible = isCardWishlistButtonVisible;
    }
}
