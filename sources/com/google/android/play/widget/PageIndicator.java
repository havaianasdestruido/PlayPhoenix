package com.google.android.play.widget;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.play.R$color;
import com.google.android.play.R$dimen;
import com.google.android.play.R$drawable;
import com.google.android.play.R$string;
import com.google.android.play.utils.Assertions;

/* loaded from: classes.dex */
public class PageIndicator extends LinearLayout {
    private int mSelectedColorResId;
    private int mSelectedPage;
    private int mUnselectedColorResId;

    public PageIndicator(Context context) {
        this(context, null, 0);
    }

    public PageIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mSelectedPage = -1;
        this.mSelectedColorResId = R$color.play_onboard__page_indicator_dot_active;
        this.mUnselectedColorResId = R$color.play_onboard__page_indicator_dot_inactive;
        init();
    }

    public PageIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mSelectedPage = -1;
        this.mSelectedColorResId = R$color.play_onboard__page_indicator_dot_active;
        this.mUnselectedColorResId = R$color.play_onboard__page_indicator_dot_inactive;
        init();
    }

    private ImageView addDot() {
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R$drawable.play_onboard_page_indicator_dot);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int dotHorizontalMargin = getDotHorizontalMargin();
        int dotVerticalMargin = getDotVerticalMargin();
        layoutParams.gravity = 16;
        layoutParams.setMargins(dotHorizontalMargin, dotVerticalMargin, dotHorizontalMargin, dotVerticalMargin);
        addView(imageView, layoutParams);
        return imageView;
    }

    private void updateContentDescription() {
        setContentDescription(getResources().getString(R$string.play_content_description_page_indicator, Integer.valueOf(getSelectedPage() + 1), Integer.valueOf(getPageCount())));
    }

    protected int getDotHorizontalMargin() {
        return getResources().getDimensionPixelSize(R$dimen.play_onboard__page_indicator_dot_diameter) / 2;
    }

    protected int getDotVerticalMargin() {
        return 0;
    }

    public int getPageCount() {
        return getChildCount();
    }

    public int getSelectedPage() {
        return this.mSelectedPage;
    }

    protected void init() {
        setGravity(16);
    }

    protected void setDotState(ImageView imageView, boolean z, boolean z2, int i) {
        ((GradientDrawable) imageView.getDrawable()).setColor(getResources().getColor(z ? this.mSelectedColorResId : this.mUnselectedColorResId));
    }

    public void setPageCount(int i) {
        Assertions.checkArgument(i >= 0, "numPages must be >=0");
        int childCount = getChildCount();
        if (i < childCount) {
            removeViews(i, childCount - i);
        } else if (i > childCount) {
            while (childCount < i) {
                setDotState(addDot(), childCount == this.mSelectedPage, false, childCount);
                childCount++;
            }
        }
        updateContentDescription();
    }

    public void setSelectedColorResId(int i) {
        this.mSelectedColorResId = i;
        invalidate();
    }

    public void setSelectedPage(int i) {
        if (this.mSelectedPage != i) {
            int childCount = getChildCount();
            int i2 = 0;
            while (i2 < childCount) {
                setDotState((ImageView) getChildAt(i2), i2 == i, true, i2);
                i2++;
            }
            this.mSelectedPage = i;
            updateContentDescription();
        }
    }

    public void setUnselectedColorResId(int i) {
        this.mUnselectedColorResId = i;
        invalidate();
    }
}
