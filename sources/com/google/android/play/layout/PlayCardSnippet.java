package com.google.android.play.layout;

import android.content.Context;
import android.content.res.Resources;
import android.support.v4.view.MarginLayoutParamsCompat;
import android.support.v4.view.ViewCompat;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.music.R;
import com.google.android.play.utils.PlayUtils;

/* loaded from: classes2.dex */
public class PlayCardSnippet extends PlaySeparatorLayout {
    private final int mAvatarLargeSize;
    private int mAvatarMarginLeft;
    private final int mAvatarRegularSize;
    private int mAvatarSize;
    private int mMode;
    private ImageView mSnippetAvatar;
    private TextView mSnippetText;
    private final int mTextLargeSize;
    private int mTextOnlyMarginLeft;
    private final int mTextRegularSize;

    public PlayCardSnippet(Context context) {
        this(context, null);
    }

    public PlayCardSnippet(Context context, AttributeSet attrs) {
        super(context, attrs);
        Resources resources = context.getResources();
        this.mAvatarRegularSize = resources.getDimensionPixelSize(R.dimen.play_card_snippet_avatar_size);
        this.mAvatarLargeSize = resources.getDimensionPixelSize(R.dimen.play_card_snippet_avatar_large_size);
        this.mTextRegularSize = resources.getDimensionPixelSize(R.dimen.play_snippet_regular_size);
        this.mTextLargeSize = resources.getDimensionPixelSize(R.dimen.play_snippet_large_size);
        this.mMode = 0;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mSnippetText = (TextView) findViewById(R.id.li_snippet_text);
        this.mSnippetAvatar = (ImageView) findViewById(R.id.li_snippet_avatar);
        syncWithCurrentSizeMode();
    }

    private void syncWithCurrentSizeMode() {
        this.mAvatarSize = this.mMode == 0 ? this.mAvatarRegularSize : this.mAvatarLargeSize;
        this.mSnippetText.setTextSize(0, this.mMode == 0 ? this.mTextRegularSize : this.mTextLargeSize);
    }

    public void setSizeMode(int mode) {
        if (mode != 0 && mode != 1) {
            StringBuilder sb = new StringBuilder(34);
            sb.append("Unsupported size mode: ");
            sb.append(mode);
            throw new IllegalArgumentException(sb.toString());
        } else if (this.mMode != mode) {
            this.mMode = mode;
            syncWithCurrentSizeMode();
            requestLayout();
            invalidate();
        }
    }

    public ImageView getImageView() {
        return this.mSnippetAvatar;
    }

    protected int getAvatarHeight(boolean isAvatarGone) {
        return this.mAvatarSize;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int i;
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        boolean z = this.mSnippetAvatar.getVisibility() == 8;
        if (!z) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.mAvatarSize, 1073741824);
            this.mSnippetAvatar.measure(makeMeasureSpec, makeMeasureSpec);
            i = paddingLeft - ((this.mAvatarSize + ((ViewGroup.MarginLayoutParams) this.mSnippetAvatar.getLayoutParams()).rightMargin) + this.mAvatarMarginLeft);
        } else {
            i = paddingLeft - this.mTextOnlyMarginLeft;
        }
        this.mSnippetText.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), 0);
        setMeasuredDimension(size, getPaddingTop() + Math.max(getAvatarHeight(z), this.mSnippetText.getMeasuredHeight()) + getPaddingBottom());
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
        boolean z = ViewCompat.getLayoutDirection(this) == 0;
        int width = getWidth();
        int paddingTop = getPaddingTop();
        int height = (getHeight() - paddingTop) - getPaddingBottom();
        int measuredHeight = this.mSnippetText.getMeasuredHeight();
        int measuredWidth = this.mSnippetText.getMeasuredWidth();
        if (this.mSnippetAvatar.getVisibility() == 8) {
            int i = paddingTop + ((height - measuredHeight) / 2);
            int viewLeftFromParentStart = PlayUtils.getViewLeftFromParentStart(width, measuredWidth, z, this.mTextOnlyMarginLeft);
            this.mSnippetText.layout(viewLeftFromParentStart, i, measuredWidth + viewLeftFromParentStart, measuredHeight + i);
            return;
        }
        int measuredHeight2 = this.mSnippetAvatar.getMeasuredHeight();
        int measuredWidth2 = this.mSnippetAvatar.getMeasuredWidth();
        int viewLeftFromParentStart2 = PlayUtils.getViewLeftFromParentStart(width, measuredWidth2, z, this.mAvatarMarginLeft);
        int marginEnd = this.mAvatarMarginLeft + measuredWidth2 + MarginLayoutParamsCompat.getMarginEnd((ViewGroup.MarginLayoutParams) this.mSnippetAvatar.getLayoutParams());
        if (measuredHeight2 > measuredHeight) {
            int i2 = ((height - measuredHeight2) / 2) + paddingTop;
            this.mSnippetAvatar.layout(viewLeftFromParentStart2, i2, measuredWidth2 + viewLeftFromParentStart2, measuredHeight2 + i2);
            int i3 = paddingTop + ((height - measuredHeight) / 2);
            int viewLeftFromParentStart3 = PlayUtils.getViewLeftFromParentStart(width, measuredWidth, z, marginEnd);
            this.mSnippetText.layout(viewLeftFromParentStart3, i3, measuredWidth + viewLeftFromParentStart3, measuredHeight + i3);
            return;
        }
        int i4 = paddingTop + ((height - measuredHeight) / 2);
        this.mSnippetAvatar.layout(viewLeftFromParentStart2, i4, measuredWidth2 + viewLeftFromParentStart2, measuredHeight2 + i4);
        int viewLeftFromParentStart4 = PlayUtils.getViewLeftFromParentStart(width, measuredWidth, z, marginEnd);
        this.mSnippetText.layout(viewLeftFromParentStart4, i4, measuredWidth + viewLeftFromParentStart4, measuredHeight + i4);
    }
}
