package com.google.android.play.headerlist;

import android.content.Context;
import android.content.res.ColorStateList;
import android.database.DataSetObserver;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.google.android.libraries.bind.bidi.BidiPagingHelper;
import com.google.android.play.R$color;
import com.google.android.play.R$id;
import com.google.android.play.R$layout;
import com.google.android.play.headerlist.PlayHeaderListLayout;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class PlayHeaderListTabStrip extends FrameLayout {
    private boolean mAnimateContainerPadding;
    private boolean mAnimateOnTabClick;
    private boolean mEnablePagerScrollSync;
    private ViewPager.OnPageChangeListener mExternalPageChangeListener;
    private int mLastScrollto;
    private int mMaxTabWidthPx;
    private PlayHeaderListLayout.OnTabSelectedListener mOnTabSelectedListener;
    private final PageListener mPageListener;
    private ViewPager mPager;
    private HorizontalScrollView mScrollView;
    private float mSmoothScrollThresholdPx;
    private int mTabBackgroundResId;
    private PlayHeaderListTabContainer mTabContainer;
    private boolean mUseHighContrast;
    private WeakReference<PagerAdapter> mWatchingAdapter;
    protected ColorStateList tabColorStateList;
    private boolean useVisualPositionForPageTitle;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class PageListener extends DataSetObserver implements ViewPager.OnPageChangeListener {
        private int mScrollState;

        private PageListener() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            PlayHeaderListTabStrip.this.updateTabs();
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
            this.mScrollState = i;
            if (PlayHeaderListTabStrip.this.mExternalPageChangeListener != null) {
                PlayHeaderListTabStrip.this.mExternalPageChangeListener.onPageScrollStateChanged(i);
            }
            if (this.mScrollState == 0) {
                PlayHeaderListTabStrip.this.mEnablePagerScrollSync = true;
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
            int childCount;
            if (PlayHeaderListTabStrip.this.mExternalPageChangeListener != null) {
                PlayHeaderListTabStrip.this.mExternalPageChangeListener.onPageScrolled(i, f, i2);
            }
            if (PlayHeaderListTabStrip.this.mEnablePagerScrollSync && (childCount = PlayHeaderListTabStrip.this.mTabContainer.getChildCount()) != 0 && i >= 0 && i < childCount) {
                PlayHeaderListTabStrip.this.mTabContainer.onPageScrolled(i, f);
                View childAt = PlayHeaderListTabStrip.this.mTabContainer.getChildAt(i);
                int width = childAt == null ? 0 : childAt.getWidth();
                View childAt2 = PlayHeaderListTabStrip.this.mTabContainer.getChildAt(i + 1);
                PlayHeaderListTabStrip.this.scrollToVisualPosition(i, (int) (f * (width + (childAt2 == null ? 0 : childAt2.getWidth())) * 0.5f), false);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            if (PlayHeaderListTabStrip.this.mExternalPageChangeListener != null) {
                PlayHeaderListTabStrip.this.mExternalPageChangeListener.onPageSelected(i);
            }
            PlayHeaderListTabStrip.this.mTabContainer.onPageSelected(i);
            PlayHeaderListTabStrip.this.updateSelectedTab(false);
        }
    }

    public PlayHeaderListTabStrip(Context context) {
        this(context, null, 0);
    }

    public PlayHeaderListTabStrip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PlayHeaderListTabStrip(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mPageListener = new PageListener();
        this.mEnablePagerScrollSync = true;
        this.mSmoothScrollThresholdPx = getResources().getDisplayMetrics().density * 5.0f;
        this.tabColorStateList = getDefaultTabColorStateList();
    }

    private int getSelectedTabPosition() {
        ViewPager viewPager = this.mPager;
        if (viewPager == null) {
            return 0;
        }
        View childAt = this.mTabContainer.getChildAt(viewPager.getCurrentItem());
        if (childAt == null) {
            return 0;
        }
        return childAt.getLeft() - this.mScrollView.getScrollX();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scrollToVisualPosition(int i, int i2, boolean z) {
        int childCount;
        View childAt;
        int left;
        if (this.mScrollView == null || (childCount = this.mTabContainer.getChildCount()) == 0 || i < 0 || i >= childCount || (childAt = this.mTabContainer.getChildAt(i)) == null || childAt.getMeasuredWidth() == 0 || (left = ((childAt.getLeft() + i2) - (getWidth() / 2)) + (childAt.getWidth() / 2)) == this.mLastScrollto) {
            return;
        }
        if ((((float) Math.abs(left - this.mScrollView.getScrollX())) > this.mSmoothScrollThresholdPx) && z) {
            this.mScrollView.smoothScrollTo(left, 0);
        } else {
            this.mScrollView.smoothScrollBy(0, 0);
            this.mScrollView.smoothScrollBy(0, 0);
            this.mScrollView.scrollTo(left, 0);
        }
        this.mLastScrollto = left;
    }

    private void setTabContainerDefaultIndicatorColor() {
        this.mTabContainer.setSelectedIndicatorColor(getResources().getColor(R$color.play_header_list_tab_underline_color));
    }

    private void updateAdapter(PagerAdapter pagerAdapter, PagerAdapter pagerAdapter2) {
        if (pagerAdapter == pagerAdapter2) {
            return;
        }
        if (pagerAdapter != null) {
            pagerAdapter.unregisterDataSetObserver(this.mPageListener);
            this.mWatchingAdapter = null;
        }
        if (pagerAdapter2 != null) {
            pagerAdapter2.registerDataSetObserver(this.mPageListener);
            this.mWatchingAdapter = new WeakReference<>(pagerAdapter2);
        }
        updateTabs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTabs() {
        this.mTabContainer.removeAllViews();
        ViewPager viewPager = this.mPager;
        PagerAdapter adapter = viewPager == null ? null : viewPager.getAdapter();
        if (adapter == null) {
            return;
        }
        LayoutInflater from = LayoutInflater.from(getContext());
        int count = adapter.getCount();
        for (int i = 0; i < count; i++) {
            int logicalPosition = BidiPagingHelper.getLogicalPosition(adapter, i);
            View makeTabView = makeTabView(from, this.mTabContainer, logicalPosition);
            bindTabViewData(makeTabView, adapter, logicalPosition);
            this.mTabContainer.addView(makeTabView);
        }
        if (shouldTabContainerListenToOnLayout()) {
            this.mTabContainer.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.google.android.play.headerlist.PlayHeaderListTabStrip.1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                    PlayHeaderListTabStrip playHeaderListTabStrip = PlayHeaderListTabStrip.this;
                    playHeaderListTabStrip.scrollToVisualPosition(playHeaderListTabStrip.mPager.getCurrentItem(), 0, false);
                    PlayHeaderListTabStrip.this.mTabContainer.removeOnLayoutChangeListener(this);
                }
            });
        } else {
            this.mTabContainer.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.google.android.play.headerlist.PlayHeaderListTabStrip.2
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    PlayHeaderListTabStrip playHeaderListTabStrip = PlayHeaderListTabStrip.this;
                    playHeaderListTabStrip.scrollToVisualPosition(playHeaderListTabStrip.mPager.getCurrentItem(), 0, false);
                    PlayHeaderListTabStrip.this.mTabContainer.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                }
            });
        }
        updateSelectedTab(false);
        this.mTabContainer.invalidateTabPadding();
    }

    protected void applyTabContrastMode(TextView textView, boolean z) {
        if (z) {
            textView.setTextColor(-1);
        } else {
            textView.setTextColor(this.tabColorStateList);
        }
    }

    protected void bindTabViewData(View view, PagerAdapter pagerAdapter, int i) {
        TextView textView = (TextView) view;
        int visualPosition = BidiPagingHelper.getVisualPosition(pagerAdapter, i);
        textView.setText(this.useVisualPositionForPageTitle ? pagerAdapter.getPageTitle(visualPosition) : pagerAdapter.getPageTitle(i));
        textView.setOnClickListener(makeOnTabClickListener(visualPosition));
    }

    public String getCurrentTabTitle() {
        ViewPager viewPager = this.mPager;
        if (viewPager == null || viewPager.getAdapter() == null) {
            return null;
        }
        return (String) this.mPager.getAdapter().getPageTitle(this.mPager.getCurrentItem());
    }

    public ColorStateList getDefaultTabColorStateList() {
        return getResources().getColorStateList(R$color.play_header_list_tab_text_color);
    }

    protected int getMaxTabWidth() {
        if (this.mMaxTabWidthPx == 0) {
            this.mMaxTabWidthPx = getResources().getDisplayMetrics().widthPixels;
        }
        return this.mMaxTabWidthPx;
    }

    protected ViewPager getPager() {
        return this.mPager;
    }

    void getSubViewReferences() {
        this.mScrollView = (HorizontalScrollView) findViewById(R$id.play_header_list_tab_scroll);
        this.mTabContainer = (PlayHeaderListTabContainer) findViewById(R$id.play_header_list_tab_container);
        if (hasChildViewsWhenInflated()) {
            setTabContainerDefaultIndicatorColor();
        }
    }

    protected boolean hasChildViewsWhenInflated() {
        return true;
    }

    protected View.OnClickListener makeOnTabClickListener(final int i) {
        return new View.OnClickListener() { // from class: com.google.android.play.headerlist.PlayHeaderListTabStrip.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (PlayHeaderListTabStrip.this.mOnTabSelectedListener != null) {
                    PlayHeaderListTabStrip.this.mOnTabSelectedListener.onBeforeTabSelected(i);
                }
                PlayHeaderListTabStrip playHeaderListTabStrip = PlayHeaderListTabStrip.this;
                playHeaderListTabStrip.mEnablePagerScrollSync = playHeaderListTabStrip.mAnimateOnTabClick;
                PlayHeaderListTabStrip.this.updateSelectedTab(i, true);
                PlayHeaderListTabStrip.this.mPager.setCurrentItem(i);
                if (PlayHeaderListTabStrip.this.mOnTabSelectedListener != null) {
                    PlayHeaderListTabStrip.this.mOnTabSelectedListener.onTabSelected(i);
                }
            }
        };
    }

    protected View makeTabView(LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        TextView textView = (TextView) layoutInflater.inflate(R$layout.play_header_list_tab_text, viewGroup, false);
        textView.setMaxWidth(getMaxTabWidth());
        applyTabContrastMode(textView, this.mUseHighContrast);
        updateTabBackground(textView, this.mTabBackgroundResId);
        return textView;
    }

    public void notifyPagerAdapterChanged() {
        ViewPager viewPager = this.mPager;
        PagerAdapter adapter = viewPager == null ? null : viewPager.getAdapter();
        WeakReference<PagerAdapter> weakReference = this.mWatchingAdapter;
        updateAdapter(weakReference != null ? weakReference.get() : null, adapter);
    }

    protected void onConfigured() {
        getSubViewReferences();
        setTabContainerDefaultIndicatorColor();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (hasChildViewsWhenInflated()) {
            onConfigured();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int selectedTabPosition;
        int selectedTabPosition2 = this.mAnimateContainerPadding ? getSelectedTabPosition() : 0;
        super.onLayout(z, i, i2, i3, i4);
        int scrollX = this.mScrollView.getScrollX();
        int i5 = this.mLastScrollto;
        if (scrollX != i5) {
            this.mScrollView.scrollTo(i5, 0);
        }
        if (this.mAnimateContainerPadding) {
            updateSelectedTab(false);
            if (Build.VERSION.SDK_INT < 12 || (selectedTabPosition = getSelectedTabPosition()) == selectedTabPosition2) {
                return;
            }
            this.mTabContainer.setTranslationX(-(selectedTabPosition - selectedTabPosition2));
            this.mTabContainer.animate().translationX(0.0f).setDuration(200L);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (size > 0) {
            this.mTabContainer.setStripWidth(size);
        }
        super.onMeasure(i, i2);
    }

    public void setAnimateOnTabClick(boolean z) {
        this.mAnimateOnTabClick = z;
    }

    void setExternalOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.mExternalPageChangeListener = onPageChangeListener;
    }

    void setOnTabSelectedListener(PlayHeaderListLayout.OnTabSelectedListener onTabSelectedListener) {
        this.mOnTabSelectedListener = onTabSelectedListener;
    }

    public void setSelectedTabIndicator(int i) {
        this.mTabContainer.setSelectedIndicator(i);
    }

    public void setSelectedTabIndicatorColor(int i) {
        this.mTabContainer.setSelectedIndicatorColor(i);
    }

    public void setSelectedTriangleBase(int i) {
        this.mTabContainer.setSelectedTriangleBaseWidth(i);
    }

    public void setSelectedTriangleHeight(int i) {
        this.mTabContainer.setSelectedTriangleHeight(i);
    }

    public void setSelectedUnderlineThickness(int i) {
        this.mTabContainer.setSelectedUnderlineThickness(i);
    }

    public void setTabColorStateList(ColorStateList colorStateList) {
        if (colorStateList == this.tabColorStateList) {
            return;
        }
        this.tabColorStateList = colorStateList;
        setSelectedTabIndicatorColor(colorStateList.getColorForState(new int[]{16842913}, colorStateList.getDefaultColor()));
        for (int i = 0; i < this.mTabContainer.getChildCount(); i++) {
            ((TextView) this.mTabContainer.getChildAt(i)).setTextColor(this.tabColorStateList);
        }
    }

    void setTabsBackgroundResource(int i) {
        if (this.mTabBackgroundResId != i) {
            this.mTabBackgroundResId = i;
            int childCount = this.mTabContainer.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                updateTabBackground(this.mTabContainer.getChildAt(i2), i);
            }
        }
    }

    public void setUseVisualPositionForPageTitle(boolean z) {
        this.useVisualPositionForPageTitle = z;
    }

    public void setViewPager(ViewPager viewPager) {
        ViewPager viewPager2 = this.mPager;
        if (viewPager2 != null) {
            viewPager2.setOnPageChangeListener(null);
        }
        this.mPager = viewPager;
        if (viewPager != null) {
            viewPager.setOnPageChangeListener(this.mPageListener);
        }
        notifyPagerAdapterChanged();
    }

    protected boolean shouldFocusSelectedTabForA11y() {
        return false;
    }

    protected boolean shouldTabContainerListenToOnLayout() {
        return false;
    }

    protected void updateSelectedTab(int i, boolean z) {
        scrollToVisualPosition(i, 0, z);
        int i2 = 0;
        while (i2 < this.mTabContainer.getChildCount()) {
            boolean z2 = i2 == i;
            View childAt = this.mTabContainer.getChildAt(i2);
            childAt.setSelected(z2);
            if (z2 && shouldFocusSelectedTabForA11y()) {
                childAt.sendAccessibilityEvent(8);
            }
            i2++;
        }
    }

    protected void updateSelectedTab(boolean z) {
        ViewPager viewPager = this.mPager;
        if (viewPager == null) {
            return;
        }
        updateSelectedTab(viewPager.getCurrentItem(), z);
    }

    protected void updateTabBackground(View view, int i) {
        view.setBackgroundResource(i);
    }
}
