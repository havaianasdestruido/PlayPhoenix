package com.google.android.play.headerlist;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager.widget.ViewPager;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class PlayHeaderListLayout extends FrameLayout implements SwipeRefreshLayout.OnRefreshListener {
    static final boolean SUPPORT_DRAW_STATUS_BAR;
    private static final boolean USE_ANIMATIONS;
    private static Map<View, Integer> sActionbarAttachedCount;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.play.headerlist.PlayHeaderListLayout$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass1 implements ViewPager.OnPageChangeListener {
        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
            throw null;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
            throw null;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            throw null;
        }
    }

    /* loaded from: classes.dex */
    public interface LayoutListener {
    }

    /* loaded from: classes.dex */
    public interface OnTabSelectedListener {
        void onBeforeTabSelected(int i);

        void onTabSelected(int i);
    }

    /* loaded from: classes.dex */
    public abstract class PullToRefreshProvider {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.google.android.play.headerlist.PlayHeaderListLayout.SavedState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        final int mAbsoluteY;
        final boolean mLastSnapControlsWasDown;

        private SavedState(Parcel parcel) {
            super(parcel);
            this.mAbsoluteY = parcel.readInt();
            this.mLastSnapControlsWasDown = parcel.readByte() == 1;
        }

        /* synthetic */ SavedState(Parcel parcel, AnonymousClass1 anonymousClass1) {
            this(parcel);
        }

        public String toString() {
            return String.format(Locale.US, "absoluteY: %d, lastSnapControlsWasDown: %s", Integer.valueOf(this.mAbsoluteY), Boolean.valueOf(this.mLastSnapControlsWasDown));
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.mAbsoluteY);
            parcel.writeInt(this.mLastSnapControlsWasDown ? 1 : 0);
        }
    }

    static {
        USE_ANIMATIONS = Build.VERSION.SDK_INT > 10;
        SUPPORT_DRAW_STATUS_BAR = Build.VERSION.SDK_INT >= 21;
        sActionbarAttachedCount = new WeakHashMap();
    }

    private float getContentPosition() {
        throw null;
    }

    private float getContentPositionMinusHeaderBottomMargin() {
        throw null;
    }

    private int getControlsEffectiveHeight() {
        throw null;
    }

    private int getDesiredContentTop() {
        throw null;
    }

    private View getToolbarAttachedCountKey() {
        throw null;
    }

    private float getVisibleTabBarHeight() {
        throw null;
    }

    private void setControlsContainerHeight(int i) {
        throw null;
    }

    private void setControlsContainerTranslation(float f) {
        throw null;
    }

    private void setHeaderShadowTopMargin(int i) {
        throw null;
    }

    private void setHeaderShadowVisible(boolean z) {
        throw null;
    }

    private void setPullToRefreshEnabled(boolean z) {
        throw null;
    }

    private void setSupportActionBar(Toolbar toolbar) {
        throw null;
    }

    public int getActionBarHeight() {
        throw null;
    }

    protected final float getActionBarTitleAlpha() {
        throw null;
    }

    public float getActionBarTranslationY() {
        throw null;
    }

    public int getBannerBottom() {
        throw null;
    }

    protected final float getBannerFraction() {
        throw null;
    }

    public int getBannerHeight() {
        throw null;
    }

    public int getBannerHeightToAddToControlsContainer() {
        throw null;
    }

    public CharSequence getBannerText() {
        throw null;
    }

    public TextView getBannerTextView() {
        throw null;
    }

    public float getControlsContainerTranslationY() {
        throw null;
    }

    public ViewGroup getCurrentListView() {
        throw null;
    }

    protected final float getFloatingFraction() {
        throw null;
    }

    protected float getFloatingHeaderElevation() {
        throw null;
    }

    public float getFullFloatingHeaderHeight() {
        throw null;
    }

    public int getHeaderHeight() {
        throw null;
    }

    public int getHeaderLockMode() {
        throw null;
    }

    public boolean getHeroElementVisible() {
        throw null;
    }

    public boolean getLastSnapControlsWasDown() {
        throw null;
    }

    protected float getMaxContentPositionToNotSnapDownWhenIdle() {
        throw null;
    }

    protected float getMinVisibleHeaderHeightToIdleSnapDownAfterScrollDown() {
        throw null;
    }

    public float getNonScrollingFloatingHeaderHeight() {
        throw null;
    }

    public float getScrollingFloatingHeaderHeight() {
        throw null;
    }

    public int getStatusBarHeight() {
        throw null;
    }

    public SwipeRefreshLayout getSwipeRefreshLayout() {
        throw null;
    }

    public int getTabBarHeight() {
        throw null;
    }

    public int getTabMode() {
        throw null;
    }

    protected final PlayHeaderListTabStrip getTabStrip() {
        throw null;
    }

    public Toolbar getToolbar() {
        throw null;
    }

    public ViewGroup getToolbarContainer() {
        throw null;
    }

    public float getVisibleHeaderHeight() {
        throw null;
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        throw null;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        throw null;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        throw null;
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
    public final void onRefresh() {
        throw null;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        throw null;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        throw null;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        throw null;
    }

    protected final void setActionBarTitleAlpha(float f) {
        throw null;
    }

    public void setAlwaysUseFloatingBackground(boolean z) {
        throw null;
    }

    public void setBackgroundParallaxRatio(float f) {
        throw null;
    }

    protected void setBannerFraction(float f) {
        throw null;
    }

    public void setBannerOnClickListener(View.OnClickListener onClickListener) {
        throw null;
    }

    public void setBannerText(int i) {
        throw null;
    }

    public void setBannerText(CharSequence charSequence) {
        throw null;
    }

    public void setContentProtectionMode(int i) {
        throw null;
    }

    public void setFloatingControlsBackground(Drawable drawable) {
        throw null;
    }

    protected void setFloatingFraction(float f) {
        throw null;
    }

    public void setForceShowToolbar(boolean z) {
        throw null;
    }

    public void setHeaderMode(int i) {
        throw null;
    }

    public void setHeaderShadowMode(int i) {
        throw null;
    }

    public void setOnLayoutChangedListener(LayoutListener layoutListener) {
        throw null;
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        throw null;
    }

    public void setOnScrollListener(RecyclerView.OnScrollListener onScrollListener) {
        throw null;
    }

    public void setOnScrollListener(AbsListView.OnScrollListener onScrollListener) {
        throw null;
    }

    public void setOnScrollListener(PlayScrollableContentView$OnScrollListener playScrollableContentView$OnScrollListener) {
        throw null;
    }

    public void setOnTabSelectedListener(OnTabSelectedListener onTabSelectedListener) {
        throw null;
    }

    public void setPullToRefreshProvider(PullToRefreshProvider pullToRefreshProvider) {
        throw null;
    }

    public void setSelectedTabColorStateList(ColorStateList colorStateList) {
        throw null;
    }

    public void setViewPager(ViewPager viewPager) {
        throw null;
    }
}
