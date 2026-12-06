package com.google.android.music.ui.common;

import android.content.Context;
import android.support.v4.content.ContextCompat;
import android.support.v7.content.res.AppCompatResources;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.music.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class PageIndicator extends LinearLayout {
    private LinearLayout mContainer;
    private int mDefaultActivePaginationColor;
    private int mDefaultInactivePaginationColor;
    private int mDrawableRes;
    private List<ImageView> mIndicators;

    public PageIndicator(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mContainer = (LinearLayout) findViewById(R.id.container);
        this.mDrawableRes = R.drawable.pageindicator_dot;
        this.mDefaultActivePaginationColor = ContextCompat.getColor(getContext(), R.color.page_indicator_default_active_color);
        this.mDefaultInactivePaginationColor = ContextCompat.getColor(getContext(), R.color.page_indicator_default_inactive_color);
    }

    public void updateSelectedDrawable(int selected) {
        int i = 0;
        while (i < this.mIndicators.size()) {
            setSelectedState(this.mIndicators.get(i), i == selected);
            i++;
        }
    }

    private void setSelectedState(ImageView view, boolean selected) {
        if (selected) {
            view.setAlpha(1.0f);
        } else {
            view.setAlpha(0.5f);
        }
    }

    public void setPageIndicatorIcons(int pageCount) {
        this.mContainer.removeAllViews();
        this.mIndicators = new ArrayList(pageCount);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.sign_up_pageindicator_padding);
        for (int i = 0; i < pageCount; i++) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageDrawable(AppCompatResources.getDrawable(getContext(), this.mDrawableRes));
            imageView.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
            this.mIndicators.add(imageView);
            this.mContainer.addView(imageView);
        }
    }

    public int getPageCount() {
        return this.mIndicators.size();
    }

    List<ImageView> getDrawables() {
        return this.mIndicators;
    }
}
