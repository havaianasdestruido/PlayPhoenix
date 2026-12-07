package com.google.android.play.widget;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.music.R;
import com.google.android.play.utils.Assertions;

/* loaded from: classes2.dex */
public class PageIndicator extends LinearLayout {
    private int mSelectedColorResId;
    private int mSelectedPage;
    private int mUnselectedColorResId;

    public PageIndicator(Context context) {
        this(context, null, 0);
    }

    public PageIndicator(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mSelectedPage = -1;
        this.mSelectedColorResId = R.color.play_onboard__page_indicator_dot_active;
        this.mUnselectedColorResId = R.color.play_onboard__page_indicator_dot_inactive;
        init();
    }

    public PageIndicator(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.mSelectedPage = -1;
        this.mSelectedColorResId = R.color.play_onboard__page_indicator_dot_active;
        this.mUnselectedColorResId = R.color.play_onboard__page_indicator_dot_inactive;
        init();
    }

    protected void init() {
        setGravity(16);
    }

    public int getPageCount() {
        return getChildCount();
    }

    public void setPageCount(int newCount) {
        Assertions.checkArgument(newCount >= 0, "numPages must be >=0");
        int childCount = getChildCount();
        if (newCount < childCount) {
            removeViews(newCount, childCount - newCount);
        } else if (newCount > childCount) {
            while (childCount < newCount) {
                setDotState(addDot(), childCount == this.mSelectedPage, false, childCount);
                childCount++;
            }
        }
        updateContentDescription();
    }

    public int getSelectedPage() {
        return this.mSelectedPage;
    }

    public void setSelectedPage(int page) {
        if (this.mSelectedPage != page) {
            int childCount = getChildCount();
            int i = 0;
            while (i < childCount) {
                setDotState((ImageView) getChildAt(i), i == page, true, i);
                i++;
            }
            this.mSelectedPage = page;
            updateContentDescription();
        }
    }

    public void setSelectedColorResId(int selectedColorResId) {
        this.mSelectedColorResId = selectedColorResId;
        invalidate();
    }

    public void setUnselectedColorResId(int unselectedColorResId) {
        this.mUnselectedColorResId = unselectedColorResId;
        invalidate();
    }

    private ImageView addDot() {
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.play_onboard_page_indicator_dot);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int dotHorizontalMargin = getDotHorizontalMargin();
        int dotVerticalMargin = getDotVerticalMargin();
        layoutParams.gravity = 16;
        layoutParams.setMargins(dotHorizontalMargin, dotVerticalMargin, dotHorizontalMargin, dotVerticalMargin);
        addView(imageView, layoutParams);
        return imageView;
    }

    protected int getDotHorizontalMargin() {
        return getResources().getDimensionPixelSize(R.dimen.play_onboard__page_indicator_dot_diameter) / 2;
    }

    protected int getDotVerticalMargin() {
        return 0;
    }

    protected void setDotState(ImageView imageView, boolean selected, boolean animate, int page) {
        ((GradientDrawable) imageView.getDrawable()).setColor(getResources().getColor(selected ? this.mSelectedColorResId : this.mUnselectedColorResId));
    }

    private void updateContentDescription() {
        setContentDescription(getResources().getString(R.string.play_content_description_page_indicator, Integer.valueOf(getSelectedPage() + 1), Integer.valueOf(getPageCount())));
    }
}
