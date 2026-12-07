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
import com.google.android.music.R;
import com.google.android.play.headerlist.PlayHeaderListLayout;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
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

    public PlayHeaderListTabStrip(Context context) {
        this(context, null, 0);
    }

    public PlayHeaderListTabStrip(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public PlayHeaderListTabStrip(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.mPageListener = new PageListener();
        this.mEnablePagerScrollSync = true;
        this.mSmoothScrollThresholdPx = getResources().getDisplayMetrics().density * 5.0f;
        this.tabColorStateList = getDefaultTabColorStateList();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setExternalOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.mExternalPageChangeListener = onPageChangeListener;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setUseHighContrast(boolean useHighContrast, boolean updateBackground) {
        if (this.mUseHighContrast != useHighContrast) {
            this.mUseHighContrast = useHighContrast;
            int childCount = this.mTabContainer.getChildCount();
            for (int i = 0; i < childCount; i++) {
                TextView textView = (TextView) this.mTabContainer.getChildAt(i);
                applyTabContrastMode(textView, this.mUseHighContrast);
                if (updateBackground) {
                    textView.setBackgroundResource(this.mUseHighContrast ? this.mTabBackgroundResId : 0);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setTabsBackgroundResource(int resId) {
        if (this.mTabBackgroundResId != resId) {
            this.mTabBackgroundResId = resId;
            int childCount = this.mTabContainer.getChildCount();
            for (int i = 0; i < childCount; i++) {
                updateTabBackground(this.mTabContainer.getChildAt(i), resId);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setUseFloatingTabPadding(boolean useFloatingTabPadding, boolean animate) {
        this.mTabContainer.setUseFloatingTabPadding(useFloatingTabPadding);
        this.mAnimateContainerPadding = animate;
        updateSelectedTab(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setOnTabSelectedListener(PlayHeaderListLayout.OnTabSelectedListener listener) {
        this.mOnTabSelectedListener = listener;
    }

    protected boolean hasChildViewsWhenInflated() {
        return true;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (hasChildViewsWhenInflated()) {
            getSubViewReferences();
            setTabContainerDefaultIndicatorColor();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void getSubViewReferences() {
        this.mScrollView = (HorizontalScrollView) findViewById(R.id.play_header_list_tab_scroll);
        this.mTabContainer = (PlayHeaderListTabContainer) findViewById(R.id.play_header_list_tab_container);
        if (hasChildViewsWhenInflated()) {
            setTabContainerDefaultIndicatorColor();
        }
    }

    private void setTabContainerDefaultIndicatorColor() {
        this.mTabContainer.setSelectedIndicatorColor(getResources().getColor(R.color.play_header_list_tab_underline_color));
    }

    public void setSelectedUnderlineThickness(int thickness) {
        this.mTabContainer.setSelectedUnderlineThickness(thickness);
    }

    public void setSelectedTriangleBase(int width) {
        this.mTabContainer.setSelectedTriangleBaseWidth(width);
    }

    public void setSelectedTriangleHeight(int height) {
        this.mTabContainer.setSelectedTriangleHeight(height);
    }

    public void setSelectedTabIndicator(int selectedTabIndicator) {
        this.mTabContainer.setSelectedIndicator(selectedTabIndicator);
    }

    public void setAnimateOnTabClick(boolean enabled) {
        this.mAnimateOnTabClick = enabled;
    }

    public void setSelectedTabIndicatorColor(int color) {
        this.mTabContainer.setSelectedIndicatorColor(color);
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

    private void updateAdapter(PagerAdapter oldAdapter, PagerAdapter newAdapter) {
        if (oldAdapter == newAdapter) {
            return;
        }
        if (oldAdapter != null) {
            oldAdapter.unregisterDataSetObserver(this.mPageListener);
            this.mWatchingAdapter = null;
        }
        if (newAdapter != null) {
            newAdapter.registerDataSetObserver(this.mPageListener);
            this.mWatchingAdapter = new WeakReference<>(newAdapter);
        }
        updateTabs();
    }

    public void notifyPagerAdapterChanged() {
        ViewPager viewPager = this.mPager;
        PagerAdapter adapter = viewPager == null ? null : viewPager.getAdapter();
        WeakReference<PagerAdapter> weakReference = this.mWatchingAdapter;
        updateAdapter(weakReference != null ? weakReference.get() : null, adapter);
    }

    public void setTabColorStateList(ColorStateList newTabColorStateList) {
        if (newTabColorStateList == this.tabColorStateList) {
            return;
        }
        this.tabColorStateList = newTabColorStateList;
        setSelectedTabIndicatorColor(newTabColorStateList.getColorForState(new int[]{16842913}, newTabColorStateList.getDefaultColor()));
        for (int i = 0; i < this.mTabContainer.getChildCount(); i++) {
            ((TextView) this.mTabContainer.getChildAt(i)).setTextColor(this.tabColorStateList);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        if (size > 0) {
            this.mTabContainer.setStripWidth(size);
        }
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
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
        this.mTabContainer.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.google.android.play.headerlist.PlayHeaderListTabStrip.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                PlayHeaderListTabStrip.this.scrollToVisualPosition(PlayHeaderListTabStrip.this.mPager.getCurrentItem(), 0, false);
                PlayHeaderListTabStrip.this.mTabContainer.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            }
        });
        updateSelectedTab(false);
        this.mTabContainer.invalidateTabPadding();
    }

    protected View makeTabView(LayoutInflater inflater, ViewGroup parent, int logicalPosition) {
        TextView textView = (TextView) inflater.inflate(R.layout.play_header_list_tab_text, parent, false);
        textView.setMaxWidth(getMaxTabWidth());
        applyTabContrastMode(textView, this.mUseHighContrast);
        updateTabBackground(textView, this.mTabBackgroundResId);
        return textView;
    }

    protected void bindTabViewData(View tabView, PagerAdapter adapter, int logicalPosition) {
        TextView textView = (TextView) tabView;
        int visualPosition = BidiPagingHelper.getVisualPosition(adapter, logicalPosition);
        if (this.useVisualPositionForPageTitle) {
            textView.setText(adapter.getPageTitle(visualPosition));
        } else {
            textView.setText(adapter.getPageTitle(logicalPosition));
        }
        textView.setOnClickListener(makeOnTabClickListener(visualPosition));
    }

    protected void applyTabContrastMode(TextView tabViewTitle, boolean useHighContrast) {
        if (useHighContrast) {
            tabViewTitle.setTextColor(-1);
        } else {
            tabViewTitle.setTextColor(this.tabColorStateList);
        }
    }

    protected void updateTabBackground(View tabView, int backgroundResource) {
        tabView.setBackgroundResource(backgroundResource);
    }

    protected int getMaxTabWidth() {
        if (this.mMaxTabWidthPx == 0) {
            this.mMaxTabWidthPx = getResources().getDisplayMetrics().widthPixels;
        }
        return this.mMaxTabWidthPx;
    }

    protected View.OnClickListener makeOnTabClickListener(final int pagerPosition) {
        return new View.OnClickListener() { // from class: com.google.android.play.headerlist.PlayHeaderListTabStrip.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (PlayHeaderListTabStrip.this.mOnTabSelectedListener != null) {
                    PlayHeaderListTabStrip.this.mOnTabSelectedListener.onBeforeTabSelected(pagerPosition);
                }
                PlayHeaderListTabStrip playHeaderListTabStrip = PlayHeaderListTabStrip.this;
                playHeaderListTabStrip.mEnablePagerScrollSync = playHeaderListTabStrip.mAnimateOnTabClick;
                PlayHeaderListTabStrip.this.updateSelectedTab(pagerPosition, true);
                PlayHeaderListTabStrip.this.mPager.setCurrentItem(pagerPosition);
                if (PlayHeaderListTabStrip.this.mOnTabSelectedListener != null) {
                    PlayHeaderListTabStrip.this.mOnTabSelectedListener.onTabSelected(pagerPosition);
                }
            }
        };
    }

    public String getCurrentTabTitle() {
        ViewPager viewPager = this.mPager;
        if (viewPager == null || viewPager.getAdapter() == null) {
            return null;
        }
        return (String) this.mPager.getAdapter().getPageTitle(this.mPager.getCurrentItem());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scrollToVisualPosition(int visualPosition, int extraOffset, boolean animate) {
        int childCount;
        View childAt;
        int left;
        if (this.mScrollView == null || (childCount = this.mTabContainer.getChildCount()) == 0 || visualPosition < 0 || visualPosition >= childCount || (childAt = this.mTabContainer.getChildAt(visualPosition)) == null || childAt.getMeasuredWidth() == 0 || (left = ((childAt.getLeft() + extraOffset) - (getWidth() / 2)) + (childAt.getWidth() / 2)) == this.mLastScrollto) {
            return;
        }
        if ((((float) Math.abs(left - this.mScrollView.getScrollX())) > this.mSmoothScrollThresholdPx) && animate) {
            this.mScrollView.smoothScrollTo(left, 0);
        } else {
            this.mScrollView.smoothScrollBy(0, 0);
            this.mScrollView.smoothScrollBy(0, 0);
            this.mScrollView.scrollTo(left, 0);
        }
        this.mLastScrollto = left;
    }

    protected void updateSelectedTab(boolean animate) {
        ViewPager viewPager = this.mPager;
        if (viewPager == null) {
            return;
        }
        updateSelectedTab(viewPager.getCurrentItem(), animate);
    }

    protected void updateSelectedTab(int visualPosition, boolean animate) {
        scrollToVisualPosition(visualPosition, 0, animate);
        int i = 0;
        while (i < this.mTabContainer.getChildCount()) {
            boolean z = i == visualPosition;
            View childAt = this.mTabContainer.getChildAt(i);
            childAt.setSelected(z);
            if (z && shouldFocusSelectedTabForA11y()) {
                childAt.sendAccessibilityEvent(8);
            }
            i++;
        }
    }

    protected boolean shouldFocusSelectedTabForA11y() {
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        int selectedTabPosition;
        int selectedTabPosition2 = this.mAnimateContainerPadding ? getSelectedTabPosition() : 0;
        super.onLayout(changed, left, top, right, bottom);
        int scrollX = this.mScrollView.getScrollX();
        int i = this.mLastScrollto;
        if (scrollX != i) {
            this.mScrollView.scrollTo(i, 0);
        }
        if (this.mAnimateContainerPadding) {
            updateSelectedTab(false);
            if (Build.VERSION.SDK_INT >= 12 && (selectedTabPosition = getSelectedTabPosition()) != selectedTabPosition2) {
                this.mTabContainer.setTranslationX(-(selectedTabPosition - selectedTabPosition2));
                this.mTabContainer.animate().translationX(0.0f).setDuration(200L);
            }
        }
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
    /* loaded from: classes2.dex */
    public class PageListener extends DataSetObserver implements ViewPager.OnPageChangeListener {
        private int mScrollState;

        private PageListener() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int visualPosition, float visualPositionOffset, int visualPositionOffsetPixels) {
            int childCount;
            if (PlayHeaderListTabStrip.this.mExternalPageChangeListener != null) {
                PlayHeaderListTabStrip.this.mExternalPageChangeListener.onPageScrolled(visualPosition, visualPositionOffset, visualPositionOffsetPixels);
            }
            if (PlayHeaderListTabStrip.this.mEnablePagerScrollSync && (childCount = PlayHeaderListTabStrip.this.mTabContainer.getChildCount()) != 0 && visualPosition >= 0 && visualPosition < childCount) {
                PlayHeaderListTabStrip.this.mTabContainer.onPageScrolled(visualPosition, visualPositionOffset);
                View childAt = PlayHeaderListTabStrip.this.mTabContainer.getChildAt(visualPosition);
                int width = childAt == null ? 0 : childAt.getWidth();
                View childAt2 = PlayHeaderListTabStrip.this.mTabContainer.getChildAt(visualPosition + 1);
                PlayHeaderListTabStrip.this.scrollToVisualPosition(visualPosition, (int) (visualPositionOffset * (width + (childAt2 == null ? 0 : childAt2.getWidth())) * 0.5f), false);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int visualPosition) {
            if (PlayHeaderListTabStrip.this.mExternalPageChangeListener != null) {
                PlayHeaderListTabStrip.this.mExternalPageChangeListener.onPageSelected(visualPosition);
            }
            PlayHeaderListTabStrip.this.mTabContainer.onPageSelected(visualPosition);
            PlayHeaderListTabStrip.this.updateSelectedTab(false);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int state) {
            this.mScrollState = state;
            if (PlayHeaderListTabStrip.this.mExternalPageChangeListener != null) {
                PlayHeaderListTabStrip.this.mExternalPageChangeListener.onPageScrollStateChanged(state);
            }
            if (this.mScrollState == 0) {
                PlayHeaderListTabStrip.this.mEnablePagerScrollSync = true;
            }
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            PlayHeaderListTabStrip.this.updateTabs();
        }
    }

    protected ViewPager getPager() {
        return this.mPager;
    }

    public ColorStateList getDefaultTabColorStateList() {
        return getResources().getColorStateList(R.color.play_header_list_tab_text_color);
    }

    public void setUseVisualPositionForPageTitle(boolean useVisualPositionForPageTitle) {
        this.useVisualPositionForPageTitle = useVisualPositionForPageTitle;
    }
}
