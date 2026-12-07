package com.google.android.play.headerlist;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.view.ViewCompat;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.Toolbar;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.AbsListView;
import android.widget.Adapter;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.ViewPagerHelper;
import com.google.android.play.R;
import com.google.android.play.animation.AnimationCompat;
import com.google.android.play.headerlist.PlayScrollableContentView;
import com.google.android.play.widget.ScrollProxyView;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes2.dex */
public class PlayHeaderListLayout extends FrameLayout implements SwipeRefreshLayout.OnRefreshListener {
    static final boolean SUPPORT_DRAW_STATUS_BAR;
    private static final boolean USE_ANIMATIONS;
    private static Map<View, Integer> sActionbarAttachedCount;
    private int mAbsoluteY;
    private ActionBarProvider mActionBarProvider;
    private float mActionBarTitleAlpha;
    private int mActionbarTitleTextColor;
    private boolean mAddBannerHeightToControlsContainerHeight;
    private boolean mAllowImmersiveBackground;
    private View mAltPlayBackground;
    private AnimationCompat mAltPlayBackgroundCompat;
    private boolean mAlwaysUseFloatingBackground;
    private Map<String, ObjectAnimator> mAnimatorMap;
    PlayScrollableContentView.OnScrollListener mAppContentViewOnScrollListener;
    AbsListView.OnScrollListener mAppListViewOnScrollListener;
    RecyclerView.OnScrollListener mAppRecyclerViewOnScrollListener;
    private boolean mAutoHideToolbarTitle;
    private FrameLayout mBackgroundContainer;
    private AnimationCompat mBackgroundContainerCompat;
    private final float mBackgroundFadeInOffsetThresholdPx;
    private float mBackgroundParallaxRatio;
    private float mBannerFraction;
    private CharSequence mBannerText;
    private TextView mBannerTextView;
    private AnimationCompat mBannerTextViewCompat;
    private boolean mBannerVisible;
    private boolean mConfiguredAndAttached;
    private int mConfiguredControlsContainerHeight;
    private View mContentContainer;
    private AnimationCompat mContentContainerCompat;
    private Drawable mContentProtectionBackground;
    private boolean mContentProtectionEnabled;
    private boolean mControlsAreFloating;
    private ViewGroup mControlsContainer;
    private AnimationCompat mControlsContainerCompat;
    private ViewPager.OnPageChangeListener mExternalPageChangeListener;
    private Drawable mFloatingControlsBackground;
    private float mFloatingFraction;
    private boolean mForceShowToolbarByDecreasingThreshold;
    private final Handler mHandler;
    private boolean mHasPullToRefresh;
    private boolean mHasSnappedUpForHeaderLockedHidden;
    private boolean mHasViewPager;
    private int mHeaderBottomMargin;
    private int mHeaderHeight;
    private int mHeaderLockMode;
    private int mHeaderMode;
    private View mHeaderShadow;
    private AnimationCompat mHeaderShadowCompat;
    private int mHeaderShadowMode;
    private boolean mHeaderShadowVisible;
    private int mHeroAnimationMode;
    private FrameLayout mHeroContainer;
    private AnimationCompat mHeroContainerCompat;
    private boolean mHeroVisible;
    private boolean mLastScrollWasDown;
    private boolean mLastSnapControlsWasDown;
    LayoutListener mLayoutListener;
    private int mListViewId;
    private final ViewPager.OnPageChangeListener mOnPageChangeListener;
    private int mPendingListSync;
    private SavedState mPendingSavedState;
    private int mPullToRefreshAdapterPage;
    PullToRefreshProvider mPullToRefreshProvider;
    private ScrollProxyView mScrollProxyView;
    private FloatingFractionAnimation mSnapAnimation;
    private ObjectAnimator mSnapAnimator;
    private final Runnable mSnapControlsDownIfNeededRunnable;
    private final Runnable mSnapControlsUpIfNeededRunnable;
    private int mSpacerId;
    private int mStatusBarHeight;
    private PlayHeaderStatusBarUnderlay mStatusBarUnderlay;
    private int mSubNavContainerHeight;
    private boolean mSuppressIdleOnScroll;
    private SwipeRefreshLayout mSwipeRefreshLayout;
    private AnimationCompat mSwipeRefreshLayoutCompat;
    private int mTabA11yMode;
    private View mTabBar;
    private TextView mTabBarTitleView;
    private int mTabBgMode;
    private int mTabMode;
    private int mTabPaddingMode;
    private PlayHeaderListTabStrip mTabStrip;
    private Runnable mTemporaryBannerGoneRunnable;
    private final Runnable mTemporaryBannerTimeoutRunnable;
    private Toolbar mToolbar;
    private ViewGroup mToolbarContainer;
    private AnimationCompat mToolbarContainerCompat;
    private int mToolbarHeight;
    private final PlayHeaderScrollableContentListener mTrackedListContentViewScrollListener;
    private final PlayHeaderListRecyclerViewListener mTrackedListRecyclerViewScrollListener;
    private final PlayHeaderListOnScrollListener mTrackedListScrollListener;
    private ViewGroup mTrackedListView;
    private boolean mUpdateContentPositionOnLayout;
    private boolean mUseBuiltInToolbar;
    private boolean mUseElevation;
    private boolean mUseOverridableActionBarTranslation;
    private ViewPager mViewPager;
    private int mViewPagerId;
    private int pendingListViewCounterScroll;
    private boolean skipWorkInOnAttachedDetachedFromWindow;
    private FrameLayout subNavContainer;

    /* loaded from: classes2.dex */
    public interface LayoutListener {
        void onPlayHeaderListLayoutChanged();
    }

    /* loaded from: classes2.dex */
    public interface OnTabSelectedListener {
        void onBeforeTabSelected(int pagerIndex);

        void onTabSelected(int pagerIndex);
    }

    static {
        USE_ANIMATIONS = Build.VERSION.SDK_INT > 10;
        SUPPORT_DRAW_STATUS_BAR = Build.VERSION.SDK_INT >= 21;
        sActionbarAttachedCount = new WeakHashMap();
    }

    /* loaded from: classes2.dex */
    public static abstract class Configurator {
        protected final Context mContext;

        protected abstract void addContentView(LayoutInflater inflater, ViewGroup root);

        protected abstract int getHeaderHeight();

        protected abstract int getTabMode();

        protected abstract boolean hasViewPager();

        public Configurator(Context context) {
            this.mContext = context;
        }

        protected void addBackgroundView(LayoutInflater inflater, ViewGroup root) {
        }

        protected float getBackgroundViewParallaxRatio() {
            return 0.7f;
        }

        protected boolean alwaysUseFloatingBackground() {
            return !PlayHeaderListLayout.USE_ANIMATIONS;
        }

        protected int getTabPaddingMode() {
            if (alwaysUseFloatingBackground()) {
                return 1;
            }
            return 0;
        }

        protected void addHeroView(LayoutInflater inflater, ViewGroup root) {
        }

        protected void addSubNav(LayoutInflater inflater, ViewGroup root) {
        }

        protected int getSubNavHeight() {
            return 0;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public int getToolBarHeight(Context context) {
            return PlayHeaderListLayout.getDefaultToolbarHeight(context);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public int getHeaderBottomMargin() {
            return 0;
        }

        protected boolean useBuiltInActionBar() {
            return false;
        }

        protected Toolbar getToolbar(LayoutInflater inflater, ViewGroup root) {
            return (Toolbar) inflater.inflate(R.layout.play_header_list_toolbar, root, false);
        }

        protected int getViewPagerId() {
            return R.id.play_header_viewpager;
        }

        protected int getListViewId() {
            return R.id.play_header_listview;
        }

        protected int getHeaderSpacerId() {
            return R.id.play_header_spacer;
        }

        protected int getHeroAnimationMode() {
            return 0;
        }

        protected int getContentProtectionMode() {
            return 0;
        }

        protected Drawable getContentProtectionBackground() {
            return new ColorDrawable(this.mContext.getResources().getColor(R.color.play_main_background));
        }

        protected int getToolbarTitleMode() {
            return 0;
        }

        protected int getHeaderMode() {
            return 0;
        }

        protected int getHeaderShadowMode() {
            return 0;
        }

        protected int getHeaderShadowLayoutResId() {
            return R.layout.phll_gradient_shadow;
        }

        protected PlayHeaderListTabStrip getCustomTabStrip(Context context, LayoutInflater inflater) {
            return null;
        }

        protected int getTabAccessibilityMode() {
            return 0;
        }

        protected int getTabBackgroundMode() {
            return 0;
        }

        protected int getTabBackgroundResource() {
            return R.drawable.play_header_list_tab_high_contrast_bg;
        }

        protected boolean allowImmersiveBackground() {
            return false;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public int getStatusBarOverlayColor() {
            TypedArray obtainStyledAttributes = this.mContext.obtainStyledAttributes(new int[]{16843857});
            int color = obtainStyledAttributes.getColor(0, 0);
            obtainStyledAttributes.recycle();
            return color;
        }

        protected int getStatusBarUnderlayColor() {
            TypedArray obtainStyledAttributes = this.mContext.obtainStyledAttributes(new int[]{R.attr.colorPrimary});
            int color = obtainStyledAttributes.getColor(0, 0);
            obtainStyledAttributes.recycle();
            return color;
        }

        protected void customizeHeroContainer(FrameLayout heroContainer) {
        }

        protected boolean useElevation() {
            return Build.VERSION.SDK_INT >= 21;
        }

        protected ActionBarProvider getActionBarProvider() {
            return new ActionBarProvider() { // from class: com.google.android.play.headerlist.PlayHeaderListLayout.Configurator.1
                @Override // com.google.android.play.headerlist.PlayHeaderListLayout.ActionBarProvider
                protected AppCompatActivity getActivity() {
                    Context context = Configurator.this.mContext;
                    while ((context instanceof ContextWrapper) && !(context instanceof AppCompatActivity)) {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                    return (AppCompatActivity) context;
                }
            };
        }

        protected int getBackdropViewResId() {
            return 0;
        }

        protected boolean useVisualPositionForPageTitle() {
            return false;
        }

        public boolean useOverridableActionBarTranslation() {
            return false;
        }

        public boolean enableAddBannerHeightToControlsContainerHeight() {
            return false;
        }

        protected int getActionbarTitleTextColor() {
            return -1;
        }

        protected boolean getSkipWorkInOnAttachedDetachedFromWindow() {
            return false;
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class PullToRefreshProvider {
        public abstract void onPulledToRefresh();

        public void onPullToRefreshDisplayedPageChanged(SwipeRefreshLayout swipeRefreshLayout, int pagerAdapterIndex) {
        }

        public boolean supportsPullToRefresh(int pagerAdapterIndex) {
            return true;
        }

        public boolean isPageRefreshing(int pagerAdapterIndex) {
            return false;
        }

        public int getOffsetMode() {
            return 0;
        }

        public int getPositionMode() {
            return 0;
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class ActionBarProvider {
        protected abstract AppCompatActivity getActivity();

        public Toolbar findToolbar() {
            return (Toolbar) PlayHeaderListLayout.findActivityViewById(getActivity(), R.id.action_bar);
        }

        public ViewGroup getToolbarContainer() {
            return (ViewGroup) PlayHeaderListLayout.findActivityViewById(getActivity(), R.id.action_bar_container);
        }

        public void setSupportActionBar(Toolbar toolbar) {
            getActivity().setSupportActionBar(toolbar);
        }
    }

    protected static <V extends View> V findActivityViewById(Activity activity, int viewId) {
        return (V) activity.getWindow().findViewById(viewId);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.google.android.play.headerlist.PlayHeaderListLayout.SavedState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel in) {
                return new SavedState(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int size) {
                return new SavedState[size];
            }
        };
        final int mAbsoluteY;
        final boolean mLastSnapControlsWasDown;

        SavedState(Parcelable superState, PlayHeaderListLayout layout) {
            super(superState);
            this.mAbsoluteY = layout.mAbsoluteY;
            this.mLastSnapControlsWasDown = layout.mLastSnapControlsWasDown;
        }

        private SavedState(Parcel in) {
            super(in);
            this.mAbsoluteY = in.readInt();
            this.mLastSnapControlsWasDown = in.readByte() == 1;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel out, int flags) {
            super.writeToParcel(out, flags);
            out.writeInt(this.mAbsoluteY);
            out.writeInt(this.mLastSnapControlsWasDown ? 1 : 0);
        }

        public String toString() {
            return String.format(Locale.US, "absoluteY: %d, lastSnapControlsWasDown: %s", Integer.valueOf(this.mAbsoluteY), Boolean.valueOf(this.mLastSnapControlsWasDown));
        }
    }

    public static int getMinimumHeaderHeight(Context context, int tabMode, int headerBottomMargin) {
        return getMinimumHeaderHeight(context, tabMode, headerBottomMargin, getDefaultToolbarHeight(context));
    }

    public static int getMinimumHeaderHeight(Context context, int tabMode, int headerBottomMargin, int toolbarHeight) {
        return getTabBarHeight(context, tabMode) + headerBottomMargin + toolbarHeight;
    }

    public PlayHeaderListLayout(Context context) {
        this(context, null);
    }

    public PlayHeaderListLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public PlayHeaderListLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mHandler = new Handler();
        this.mOnPageChangeListener = new ViewPager.OnPageChangeListener() { // from class: com.google.android.play.headerlist.PlayHeaderListLayout.1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int state) {
                if (PlayHeaderListLayout.this.mExternalPageChangeListener != null) {
                    PlayHeaderListLayout.this.mExternalPageChangeListener.onPageScrollStateChanged(state);
                }
                if (state != 0) {
                    if (PlayHeaderListLayout.this.mHeaderMode == 0 || PlayHeaderListLayout.this.mHeaderMode == 2 || PlayHeaderListLayout.this.mHeaderMode == 4) {
                        PlayHeaderListLayout.this.snapControlsIfNeeded(true, true);
                    }
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                updatePullToRefreshPosition(position, positionOffset, positionOffsetPixels);
                if (PlayHeaderListLayout.this.mExternalPageChangeListener != null) {
                    PlayHeaderListLayout.this.mExternalPageChangeListener.onPageScrolled(position, positionOffset, positionOffsetPixels);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int position) {
                PlayHeaderListLayout.this.updateActiveListView();
                if (PlayHeaderListLayout.this.mExternalPageChangeListener != null) {
                    PlayHeaderListLayout.this.mExternalPageChangeListener.onPageSelected(position);
                }
            }

            private void updatePullToRefreshPosition(int pagePosition, float pagePositionOffset, int pagePositionOffsetPixels) {
                int i;
                if (PlayHeaderListLayout.this.mPullToRefreshProvider != null) {
                    int i2 = pagePosition + (pagePositionOffset > 0.5f ? 1 : 0);
                    boolean isRefreshing = PlayHeaderListLayout.this.mSwipeRefreshLayout.isRefreshing();
                    if (i2 != PlayHeaderListLayout.this.mPullToRefreshAdapterPage) {
                        PlayHeaderListLayout.this.mPullToRefreshAdapterPage = i2;
                        isRefreshing = PlayHeaderListLayout.this.mPullToRefreshProvider.isPageRefreshing(PlayHeaderListLayout.this.mPullToRefreshAdapterPage);
                        PlayHeaderListLayout.this.mSwipeRefreshLayout.setRefreshing(isRefreshing);
                        PlayHeaderListLayout.this.mPullToRefreshProvider.onPullToRefreshDisplayedPageChanged(PlayHeaderListLayout.this.mSwipeRefreshLayout, i2);
                    }
                    if (PlayHeaderListLayout.this.mPullToRefreshProvider.getPositionMode() == 1 && PlayHeaderListLayout.USE_ANIMATIONS) {
                        if (isRefreshing) {
                            PlayHeaderListLayout.this.mSwipeRefreshLayoutCompat.setAlpha(Math.max(0.0f, Math.abs((0.5f - pagePositionOffset) * 2.0f)));
                            if (pagePositionOffset > 0.5f) {
                                i = PlayHeaderListLayout.this.mViewPager.getWidth() - pagePositionOffsetPixels;
                            } else {
                                i = pagePositionOffsetPixels * (-1);
                            }
                            PlayHeaderListLayout.this.mSwipeRefreshLayoutCompat.setTranslationX(i);
                            return;
                        }
                        PlayHeaderListLayout.this.mSwipeRefreshLayoutCompat.setAlpha(0.0f);
                        PlayHeaderListLayout.this.mSwipeRefreshLayoutCompat.setTranslationX(0.0f);
                    }
                }
            }
        };
        this.mHeroAnimationMode = 0;
        this.mPullToRefreshAdapterPage = -1;
        this.mHeroVisible = true;
        this.mActionBarTitleAlpha = 0.5f;
        this.mLastScrollWasDown = true;
        this.mForceShowToolbarByDecreasingThreshold = false;
        this.skipWorkInOnAttachedDetachedFromWindow = false;
        this.mTrackedListScrollListener = new PlayHeaderListOnScrollListener(this);
        this.mTrackedListRecyclerViewScrollListener = new PlayHeaderListRecyclerViewListener(this);
        this.mTrackedListContentViewScrollListener = new PlayHeaderScrollableContentListener(this);
        this.mAnimatorMap = new HashMap();
        this.mSnapControlsUpIfNeededRunnable = new Runnable() { // from class: com.google.android.play.headerlist.PlayHeaderListLayout.2
            @Override // java.lang.Runnable
            public void run() {
                PlayHeaderListLayout.this.snapControlsIfNeeded(false, true);
            }
        };
        this.mSnapControlsDownIfNeededRunnable = new Runnable() { // from class: com.google.android.play.headerlist.PlayHeaderListLayout.3
            @Override // java.lang.Runnable
            public void run() {
                PlayHeaderListLayout.this.snapControlsIfNeeded(true, true);
            }
        };
        this.mTemporaryBannerTimeoutRunnable = new Runnable() { // from class: com.google.android.play.headerlist.PlayHeaderListLayout.4
            @Override // java.lang.Runnable
            public void run() {
                if (PlayHeaderListLayout.this.mTemporaryBannerGoneRunnable != null) {
                    PlayHeaderListLayout.this.mTemporaryBannerGoneRunnable.run();
                    PlayHeaderListLayout.this.mTemporaryBannerGoneRunnable = null;
                }
                PlayHeaderListLayout.this.setBannerText((CharSequence) null);
            }
        };
        this.mBackgroundFadeInOffsetThresholdPx = context.getResources().getDisplayMetrics().density * 20.0f;
    }

    public void configure(Configurator configurator) {
        this.mActionBarProvider = configurator.getActionBarProvider();
        this.mBackgroundParallaxRatio = configurator.getBackgroundViewParallaxRatio();
        this.mListViewId = configurator.getListViewId();
        this.mViewPagerId = configurator.getViewPagerId();
        int headerSpacerId = configurator.getHeaderSpacerId();
        this.mSpacerId = headerSpacerId;
        if (headerSpacerId == 0) {
            headerSpacerId = R.id.play_header_spacer;
        }
        this.mSpacerId = headerSpacerId;
        this.mUseBuiltInToolbar = configurator.useBuiltInActionBar();
        this.mHasViewPager = configurator.hasViewPager();
        this.mTabMode = configurator.getTabMode();
        this.mContentProtectionEnabled = configurator.getContentProtectionMode() == 1;
        this.mHeroAnimationMode = configurator.getHeroAnimationMode();
        this.mAutoHideToolbarTitle = configurator.getToolbarTitleMode() == 0;
        this.mHeaderMode = configurator.getHeaderMode();
        this.mHeaderShadowMode = configurator.getHeaderShadowMode();
        this.mAlwaysUseFloatingBackground = configurator.alwaysUseFloatingBackground();
        this.mAllowImmersiveBackground = SUPPORT_DRAW_STATUS_BAR && configurator.allowImmersiveBackground();
        this.mTabPaddingMode = USE_ANIMATIONS ? configurator.getTabPaddingMode() : 1;
        this.mTabA11yMode = configurator.getTabAccessibilityMode();
        this.mTabBgMode = configurator.getTabBackgroundMode();
        this.mUseElevation = configurator.useElevation();
        this.mUseOverridableActionBarTranslation = configurator.useOverridableActionBarTranslation();
        this.mAddBannerHeightToControlsContainerHeight = configurator.enableAddBannerHeightToControlsContainerHeight();
        LayoutInflater from = LayoutInflater.from(getContext());
        PlayHeaderListTabStrip customTabStrip = configurator.getCustomTabStrip(getContext(), from);
        this.mActionbarTitleTextColor = configurator.getActionbarTitleTextColor();
        from.inflate(R.layout.play_header_list_layout, this);
        this.mBackgroundContainer = (FrameLayout) findViewById(R.id.background_container);
        this.mBackgroundContainerCompat = new AnimationCompat(this.mBackgroundContainer);
        this.mAltPlayBackground = findViewById(R.id.alt_play_background);
        this.mAltPlayBackgroundCompat = new AnimationCompat(this.mAltPlayBackground);
        this.mContentContainer = findViewById(R.id.content_container);
        this.mContentContainerCompat = new AnimationCompat(this.mContentContainer);
        this.mContentProtectionBackground = configurator.getContentProtectionBackground();
        this.mControlsContainer = (ViewGroup) findViewById(R.id.controls_container);
        this.mControlsContainerCompat = new AnimationCompat(this.mControlsContainer);
        View inflate = from.inflate(configurator.getHeaderShadowLayoutResId(), (ViewGroup) this, false);
        this.mHeaderShadow = inflate;
        inflate.setId(R.id.header_shadow);
        this.mHeaderShadow.setVisibility(8);
        addView(this.mHeaderShadow, indexOfChild(getToolbarContainer()));
        this.mHeaderShadowCompat = new AnimationCompat(this.mHeaderShadow);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.hero_container);
        this.mHeroContainer = frameLayout;
        configurator.customizeHeroContainer(frameLayout);
        this.mHeroContainerCompat = new AnimationCompat(this.mHeroContainer);
        int subNavHeight = configurator.getSubNavHeight();
        this.mSubNavContainerHeight = subNavHeight;
        if (subNavHeight > 0) {
            from.inflate(R.layout.phll_controls_tabs_and_subnav, this.mControlsContainer);
            FrameLayout frameLayout2 = (FrameLayout) findViewById(R.id.subnav_container);
            this.subNavContainer = frameLayout2;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout2.getLayoutParams();
            layoutParams.height = this.mSubNavContainerHeight;
            this.subNavContainer.setLayoutParams(layoutParams);
            configurator.addSubNav(from, this.subNavContainer);
        } else {
            from.inflate(R.layout.phll_controls_just_tabs, this.mControlsContainer);
        }
        this.mTabBar = findViewById(R.id.tab_bar);
        PlayHeaderListTabStrip playHeaderListTabStrip = (PlayHeaderListTabStrip) findViewById(R.id.pager_tab_strip);
        this.mTabStrip = playHeaderListTabStrip;
        if (customTabStrip != null) {
            replaceTabStrip(playHeaderListTabStrip, customTabStrip);
            this.mTabStrip = customTabStrip;
        }
        this.mTabStrip.setExternalOnPageChangeListener(this.mOnPageChangeListener);
        this.mTabStrip.setTabsBackgroundResource(configurator.getTabBackgroundResource());
        this.mTabStrip.setUseVisualPositionForPageTitle(configurator.useVisualPositionForPageTitle());
        this.mTabBarTitleView = (TextView) findViewById(R.id.tab_bar_title);
        this.mHeaderHeight = configurator.getHeaderHeight();
        int headerBottomMargin = configurator.getHeaderBottomMargin();
        this.mHeaderBottomMargin = headerBottomMargin;
        setControlsContainerHeight(this.mHeaderHeight - headerBottomMargin);
        setControlsContainerTranslation(0.0f);
        updateHeaderShadowTopMarginIfNeeded();
        if (this.mUseBuiltInToolbar) {
            this.mToolbar = configurator.getToolbar(from, getToolbarContainer());
            getToolbarContainer().addView(this.mToolbar);
            setSupportActionBar(this.mToolbar);
        } else {
            this.mToolbar = findToolbar();
        }
        this.mToolbarHeight = configurator.getToolBarHeight(getContext());
        this.mToolbarContainer = getToolbarContainer();
        this.mToolbarContainerCompat = new AnimationCompat(this.mToolbarContainer);
        this.mBannerTextView = (TextView) findViewById(R.id.play_header_banner);
        this.mBannerTextViewCompat = new AnimationCompat(this.mBannerTextView);
        if (this.mAllowImmersiveBackground) {
            PlayHeaderStatusBarUnderlay playHeaderStatusBarUnderlay = (PlayHeaderStatusBarUnderlay) findViewById(R.id.play_header_status_bar_underlay);
            this.mStatusBarUnderlay = playHeaderStatusBarUnderlay;
            playHeaderStatusBarUnderlay.setVisibility(0);
            this.mStatusBarUnderlay.setOutlineProvider(null);
            this.mStatusBarUnderlay.initColors(configurator.getStatusBarOverlayColor(), configurator.getStatusBarUnderlayColor());
            this.mBannerTextView.setBackground(null);
        }
        this.mSwipeRefreshLayout = (SwipeRefreshLayout) findViewById(R.id.swipe_refresh_layout);
        this.mSwipeRefreshLayoutCompat = new AnimationCompat(this.mSwipeRefreshLayout);
        this.mSwipeRefreshLayout.setOnRefreshListener(this);
        this.mScrollProxyView = (ScrollProxyView) findViewById(R.id.scroll_proxy);
        setPullToRefreshEnabled(false);
        if (USE_ANIMATIONS) {
            configurator.addHeroView(from, this.mHeroContainer);
            configurator.addBackgroundView(from, this.mBackgroundContainer);
        } else if (!this.mAlwaysUseFloatingBackground) {
            configurator.addBackgroundView(from, this.mBackgroundContainer);
        }
        ViewGroup viewGroup = (ViewGroup) this.mContentContainer;
        configurator.addContentView(from, viewGroup);
        if (viewGroup.getChildCount() == 1) {
            View childAt = viewGroup.getChildAt(0);
            int indexOfChild = indexOfChild(this.mContentContainer);
            removeViewAt(indexOfChild);
            viewGroup.removeViewAt(0);
            addView(childAt, indexOfChild);
            this.mContentContainer = childAt;
            this.mContentContainerCompat = new AnimationCompat(this.mContentContainer);
        }
        if (USE_ANIMATIONS) {
            setChildTopMargin(this.mToolbarContainer, -3);
            if (this.mUseOverridableActionBarTranslation) {
                setActionBarTranslationY(0.0f, 3.0f);
            } else {
                this.mToolbarContainerCompat.setTranslationY(3.0f);
            }
            setChildTopMargin(this.mBannerTextView, -2);
            this.mBannerTextViewCompat.setTranslationY((-getBannerHeight()) + 2);
        } else {
            this.mBannerTextViewCompat.setTranslationY(-getBannerHeight());
        }
        this.skipWorkInOnAttachedDetachedFromWindow = configurator.getSkipWorkInOnAttachedDetachedFromWindow();
        int backdropViewResId = configurator.getBackdropViewResId();
        if (backdropViewResId != 0) {
            addView(from.inflate(backdropViewResId, (ViewGroup) this, false), 0);
        }
        updateTabBarVisibility();
        setupBackground();
        setupControlsContainer();
        if (this.mAlwaysUseFloatingBackground) {
            setControlsBackground(this.mFloatingControlsBackground, false);
        }
        if (this.mAllowImmersiveBackground) {
            updateLayoutForStatusBarHeight(false);
        }
        setBannerFraction(this.mBannerFraction);
        updateTabPadding(false);
        updateTabContrast();
        setupViewPagerIfNeeded();
        maybeHandleConfiguredAndWindowAttached();
    }

    public void setAlwaysUseFloatingBackground(boolean alwaysUseFloatingBackground) {
        this.mAlwaysUseFloatingBackground = alwaysUseFloatingBackground;
        if (alwaysUseFloatingBackground) {
            setControlsBackground(this.mFloatingControlsBackground, false);
        } else {
            setControlsBackground(null, true);
        }
    }

    private static void replaceTabStrip(PlayHeaderListTabStrip stripToReplace, PlayHeaderListTabStrip strip) {
        ViewGroup.LayoutParams layoutParams = stripToReplace.getLayoutParams();
        ViewGroup viewGroup = (ViewGroup) stripToReplace.getParent();
        int indexOfChild = viewGroup.indexOfChild(stripToReplace);
        viewGroup.removeViewAt(indexOfChild);
        viewGroup.addView(strip, indexOfChild, layoutParams);
        View childAt = stripToReplace.getChildAt(0);
        stripToReplace.removeViewAt(0);
        strip.addView(childAt);
        strip.getSubViewReferences();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        return new SavedState(super.onSaveInstanceState(), this);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable state) {
        if (state instanceof SavedState) {
            SavedState savedState = (SavedState) state;
            super.onRestoreInstanceState(savedState.getSuperState());
            this.mPendingSavedState = savedState;
            return;
        }
        super.onRestoreInstanceState(state);
    }

    private void restorePendingSavedStateIfNeeded() {
        if (this.mPendingSavedState != null && this.mTrackedListView != null) {
            if (!updateContentPosition(false)) {
                this.mAbsoluteY = this.mPendingSavedState.mAbsoluteY;
            }
            boolean z = this.mPendingSavedState.mLastSnapControlsWasDown;
            this.mLastSnapControlsWasDown = z;
            snapControlsIfNeeded(z, false);
            layout();
            syncListViews(false);
            this.mPendingSavedState = null;
            this.mSuppressIdleOnScroll = false;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        setupViewPagerIfNeeded();
        updateActiveListView();
        boolean z = this.mPendingSavedState != null;
        restorePendingSavedStateIfNeeded();
        if (!z) {
            if (changed) {
                syncCurrentListViewOnNextScroll();
            }
            if (this.mUpdateContentPositionOnLayout) {
                updateContentPosition(true);
                this.mUpdateContentPositionOnLayout = false;
            }
        }
        int i = this.mPendingListSync;
        if (i == 1) {
            syncListViews(false);
        } else if (i == 2) {
            syncListViews(true);
        }
        if (changed) {
            updateHeaderShadow();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        if (this.mHasPullToRefresh) {
            MotionEvent obtain = MotionEvent.obtain(ev);
            boolean onInterceptTouchEvent = this.mSwipeRefreshLayout.onInterceptTouchEvent(obtain);
            obtain.recycle();
            if (onInterceptTouchEvent && this.mSwipeRefreshLayoutCompat.getAlpha() < 1.0f) {
                this.mSwipeRefreshLayoutCompat.setAlpha(1.0f);
            }
            return onInterceptTouchEvent;
        }
        return super.onInterceptTouchEvent(ev);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent ev) {
        if (this.mHasPullToRefresh) {
            MotionEvent obtain = MotionEvent.obtain(ev);
            boolean onTouchEvent = this.mSwipeRefreshLayout.onTouchEvent(obtain);
            obtain.recycle();
            return onTouchEvent;
        }
        return super.onTouchEvent(ev);
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets insets) {
        int systemWindowInsetTop = insets.getSystemWindowInsetTop();
        int i = this.mStatusBarHeight;
        int max = Math.max(systemWindowInsetTop, i);
        this.mStatusBarHeight = max;
        if (this.mAllowImmersiveBackground) {
            if (max != i) {
                updateLayoutForStatusBarHeight(true);
            }
            return insets.replaceSystemWindowInsets(insets.getSystemWindowInsetLeft(), 0, insets.getSystemWindowInsetRight(), insets.getSystemWindowInsetBottom());
        }
        return super.onApplyWindowInsets(insets);
    }

    private static void setTopPadding(View view, int topPadding) {
        view.setPadding(view.getPaddingLeft(), topPadding, view.getPaddingRight(), view.getPaddingBottom());
    }

    private void updateLayoutForStatusBarHeight(boolean layout) {
        if (this.mAllowImmersiveBackground) {
            ((FrameLayout.LayoutParams) this.mStatusBarUnderlay.getLayoutParams()).height = this.mStatusBarHeight + this.mBannerTextView.getLayoutParams().height;
            this.mStatusBarUnderlay.setStatusBarHeight(this.mStatusBarHeight);
            this.mStatusBarUnderlay.requestLayout();
            setChildTopMargin(this.mAltPlayBackground, this.mStatusBarHeight);
            setChildTopMargin(this.mContentContainer, this.mStatusBarHeight);
            setChildTopMargin(this.mControlsContainer, -1);
            this.mControlsContainer.setClipToPadding(false);
            setTopPadding(this.mControlsContainer, this.mStatusBarHeight);
            setControlsContainerHeight(this.mConfiguredControlsContainerHeight);
            updateHeaderShadowTopMarginIfNeeded();
            setChildTopMargin(this.mToolbarContainer, -3);
            if (this.mUseBuiltInToolbar) {
                setTopPadding(this.mToolbarContainer, this.mStatusBarHeight);
            }
            if (layout) {
                layout();
            }
        }
    }

    private void setChildTopMargin(View child, int topMargin) {
        ((ViewGroup.MarginLayoutParams) child.getLayoutParams()).topMargin = topMargin;
        child.requestLayout();
    }

    private boolean isPullToRefreshEnabled() {
        return this.mScrollProxyView.getScrollY() == 0;
    }

    private void setPullToRefreshEnabled(boolean enabled) {
        if (enabled != isPullToRefreshEnabled()) {
            this.mScrollProxyView.scrollTo(0, !enabled ? 1 : 0);
        }
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
    public final void onRefresh() {
        PullToRefreshProvider pullToRefreshProvider = this.mPullToRefreshProvider;
        if (pullToRefreshProvider != null) {
            pullToRefreshProvider.onPulledToRefresh();
        }
    }

    public void setPullToRefreshProvider(PullToRefreshProvider pullToRefreshProvider) {
        int i;
        SwipeRefreshLayout swipeRefreshLayout = this.mSwipeRefreshLayout;
        if (swipeRefreshLayout == null) {
            throw new IllegalStateException("Cannot initialize pull to refresh before HeaderListLayout has been configured");
        }
        swipeRefreshLayout.setRefreshing(false);
        this.mSwipeRefreshLayoutCompat.setAlpha(1.0f);
        this.mSwipeRefreshLayoutCompat.setTranslationY(0.0f);
        this.mPullToRefreshProvider = pullToRefreshProvider;
        updateActiveListView();
        View findViewById = findViewById(R.id.swipe_refresh_layout_parent);
        findViewById.setVisibility(this.mPullToRefreshProvider != null ? 0 : 8);
        PullToRefreshProvider pullToRefreshProvider2 = this.mPullToRefreshProvider;
        if (pullToRefreshProvider2 != null) {
            int offsetMode = pullToRefreshProvider2.getOffsetMode();
            if (offsetMode == 0) {
                i = 0;
            } else if (offsetMode == 1) {
                i = getActionBarHeight();
            } else if (offsetMode == 2) {
                i = (this.mHeaderHeight - this.mHeaderBottomMargin) - 1;
            } else {
                throw new IllegalArgumentException("Illegal offset mode specified in PullToRefreshProvider.getOffsetMode()");
            }
            setTopPadding(findViewById, i);
            setPullToRefreshEnabled(this.mAbsoluteY == 0);
            return;
        }
        setPullToRefreshEnabled(false);
    }

    public SwipeRefreshLayout getSwipeRefreshLayout() {
        return this.mSwipeRefreshLayout;
    }

    public void setFloatingControlsBackground(Drawable background) {
        setFloatingControlsBackground(background, false);
    }

    public void setFloatingControlsBackground(Drawable background, boolean animate) {
        this.mFloatingControlsBackground = background;
        if ((this.mControlsContainer != null && this.mControlsAreFloating) || this.mAlwaysUseFloatingBackground) {
            setControlsBackground(this.mFloatingControlsBackground, animate);
        }
    }

    public void setSelectedTabColorStateList(ColorStateList colorStateList) {
        this.mTabStrip.setTabColorStateList(colorStateList);
    }

    public void setSingleTabTitle(CharSequence title) {
        this.mTabBarTitleView.setText(title);
    }

    public void setSingleTabTitle(int titleResId) {
        this.mTabBarTitleView.setText(titleResId);
    }

    public void setSingleTabContentDescription(CharSequence contentDescription) {
        this.mTabBarTitleView.setContentDescription(contentDescription);
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.mExternalPageChangeListener = onPageChangeListener;
    }

    public void setOnScrollListener(AbsListView.OnScrollListener onScrollListener) {
        this.mAppListViewOnScrollListener = onScrollListener;
    }

    public void setOnScrollListener(RecyclerView.OnScrollListener onScrollListener) {
        this.mAppRecyclerViewOnScrollListener = onScrollListener;
    }

    public void setOnScrollListener(PlayScrollableContentView.OnScrollListener onScrollListener) {
        this.mAppContentViewOnScrollListener = onScrollListener;
    }

    public void setOnLayoutChangedListener(LayoutListener layoutListener) {
        this.mLayoutListener = layoutListener;
    }

    public void setOnTabSelectedListener(OnTabSelectedListener listener) {
        this.mTabStrip.setOnTabSelectedListener(listener);
    }

    public void setBannerText(CharSequence bannerText, boolean animate) {
        this.mHandler.removeCallbacks(this.mTemporaryBannerTimeoutRunnable);
        this.mTemporaryBannerGoneRunnable = null;
        this.mBannerText = bannerText;
        if (bannerText == null) {
            setBannerVisible(false, animate);
            return;
        }
        this.mBannerTextView.setText(bannerText);
        setBannerVisible(true, animate);
    }

    public void setBannerText(CharSequence bannerText) {
        setBannerText(bannerText, true);
    }

    public void setBannerText(int textResId, boolean animate) {
        if (textResId == 0) {
            setBannerText((CharSequence) null);
        } else {
            setBannerText(getResources().getText(textResId), animate);
        }
    }

    public void setBannerText(int textResId) {
        setBannerText(textResId, true);
    }

    public void setTemporaryBannerText(CharSequence bannerText, Runnable bannerGoneCallback) {
        setBannerText(bannerText);
        this.mTemporaryBannerGoneRunnable = bannerGoneCallback;
        this.mHandler.postDelayed(this.mTemporaryBannerTimeoutRunnable, 3000L);
    }

    public void setTemporaryBannerText(int textResId, Runnable bannerGoneCallback) {
        setBannerText(textResId);
        this.mTemporaryBannerGoneRunnable = bannerGoneCallback;
        this.mHandler.postDelayed(this.mTemporaryBannerTimeoutRunnable, 3000L);
    }

    public void setBannerOnClickListener(View.OnClickListener onClickListener) {
        this.mBannerTextView.setOnClickListener(onClickListener);
    }

    public CharSequence getBannerText() {
        return this.mBannerText;
    }

    public TextView getBannerTextView() {
        return this.mBannerTextView;
    }

    public int getStatusBarHeight() {
        if (this.mAllowImmersiveBackground) {
            return this.mStatusBarHeight;
        }
        return 0;
    }

    public int getHeaderLockMode() {
        return this.mHeaderLockMode;
    }

    public void setHeaderShadowMode(int headerShadowMode) {
        if (this.mHeaderShadowMode != headerShadowMode) {
            this.mHeaderShadowMode = headerShadowMode;
            layout();
        }
    }

    public void setHeaderMode(int headerMode) {
        if (this.mHeaderMode != headerMode) {
            this.mHeaderMode = headerMode;
            layout();
        }
    }

    public void setBackgroundParallaxRatio(float parallaxRatio) {
        if (this.mBackgroundParallaxRatio != parallaxRatio) {
            this.mBackgroundParallaxRatio = parallaxRatio;
            layout();
        }
    }

    public void setContentProtectionMode(int contentProtectionMode) {
        boolean z = contentProtectionMode == 1;
        if (this.mContentProtectionEnabled != z) {
            this.mContentProtectionEnabled = z;
            setupBackground();
            layout();
        }
    }

    public void setTabMode(int tabMode, int headerHeight) {
        setTabMode(tabMode, headerHeight, false);
    }

    public void setTabMode(int tabMode, int headerHeight, boolean counterScrollListView) {
        boolean z;
        int i;
        if (this.mTabMode == tabMode) {
            z = false;
        } else {
            this.mTabMode = tabMode;
            updateTabBarVisibility();
            z = true;
        }
        if (!this.mControlsAreFloating && counterScrollListView) {
            i = Math.max(0, headerHeight - this.mHeaderHeight);
        } else {
            i = 0;
        }
        this.pendingListViewCounterScroll = i;
        if (headerHeight != this.mHeaderHeight) {
            this.mHeaderHeight = headerHeight;
            setControlsContainerHeight(headerHeight - this.mHeaderBottomMargin);
            updateHeaderShadowTopMarginIfNeeded();
            z = true;
        }
        if (z) {
            syncListViews(true);
        }
        updateTabPadding(false);
        layout();
    }

    public int getTabMode() {
        return this.mTabMode;
    }

    public int getHeaderHeight() {
        return this.mHeaderHeight;
    }

    public float getVisibleHeaderHeight() {
        if (this.mControlsAreFloating) {
            return getNonScrollingFloatingHeaderHeight() + (getScrollingFloatingHeaderHeight() * this.mFloatingFraction);
        }
        return getContentPositionMinusHeaderBottomMargin();
    }

    public boolean isHeaderFloating() {
        return this.mControlsAreFloating || this.mAlwaysUseFloatingBackground;
    }

    private void setSupportActionBar(Toolbar toolbar) {
        this.mActionBarProvider.setSupportActionBar(toolbar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void setActionBarTitleAlpha(float alpha) {
        if (this.mActionBarTitleAlpha != alpha) {
            this.mActionBarTitleAlpha = alpha;
            applyActionBarTitleAlpha(this.mToolbar, alpha);
        }
    }

    protected void applyActionBarTitleAlpha(Toolbar toolbar, float alpha) {
        int max = (Math.max(0, Math.min(255, Math.round(alpha * 255.0f))) << 24) | (this.mActionbarTitleTextColor & 16777215);
        toolbar.setTitleTextColor(max);
        toolbar.setSubtitleTextColor(max);
    }

    protected final float getActionBarTitleAlpha() {
        return this.mActionBarTitleAlpha;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.skipWorkInOnAttachedDetachedFromWindow) {
            maybeHandleConfiguredAndWindowAttached();
        }
    }

    private void maybeHandleConfiguredAndWindowAttached() {
        Toolbar toolbar;
        if (!ViewCompat.isAttachedToWindow(this) || (toolbar = this.mToolbar) == null || this.mConfiguredAndAttached) {
            return;
        }
        this.mConfiguredAndAttached = true;
        Integer num = sActionbarAttachedCount.get(toolbar);
        sActionbarAttachedCount.put(this.mToolbar, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
        setupViewPagerIfNeeded();
        updateHeaderShadow();
        if (this.mAutoHideToolbarTitle) {
            setActionBarTitleAlpha(0.0f);
        } else {
            setActionBarTitleAlpha(1.0f);
        }
        updateActiveListView();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        if (!this.skipWorkInOnAttachedDetachedFromWindow) {
            detachIfNeeded();
        }
        super.onDetachedFromWindow();
    }

    private void detachIfNeeded() {
        if (!this.mConfiguredAndAttached) {
            return;
        }
        this.mConfiguredAndAttached = false;
        Integer num = sActionbarAttachedCount.get(this.mToolbar);
        Integer valueOf = Integer.valueOf(num == null ? 0 : num.intValue() - 1);
        if (valueOf.intValue() == 0) {
            sActionbarAttachedCount.remove(this.mToolbar);
        } else {
            sActionbarAttachedCount.put(this.mToolbar, valueOf);
        }
        if (this.mUseOverridableActionBarTranslation) {
            setActionBarTranslationY(0.0f, 0.0f);
        }
        setActiveListView(null);
        this.mHandler.removeCallbacksAndMessages(null);
        if (!this.mUseBuiltInToolbar && valueOf.intValue() == 0) {
            this.mToolbarContainerCompat.setTranslationY(0.0f);
            setChildTopMargin(this.mToolbarContainer, 0);
        }
        this.mTemporaryBannerGoneRunnable = null;
    }

    private boolean setActiveListView(ViewGroup listView) {
        ViewGroup viewGroup = this.mTrackedListView;
        if (viewGroup == listView) {
            return viewGroup != null;
        }
        boolean z = viewGroup != null;
        ViewGroup viewGroup2 = this.mTrackedListView;
        if (viewGroup2 != null) {
            if (viewGroup2 instanceof ListView) {
                ((ListView) viewGroup2).setOnScrollListener(null);
                this.mTrackedListScrollListener.reset();
            } else if (viewGroup2 instanceof RecyclerView) {
                ((RecyclerView) viewGroup2).setOnScrollListener(null);
                this.mTrackedListRecyclerViewScrollListener.reset();
            } else if (viewGroup2 instanceof PlayScrollableContentView) {
                ((PlayScrollableContentView) viewGroup2).setOnScrollListener(null);
                this.mTrackedListContentViewScrollListener.reset();
            }
            this.mSuppressIdleOnScroll = true;
        }
        this.mTrackedListView = listView;
        if (listView == null) {
            if (z) {
                this.mPendingListSync = 2;
            }
            return false;
        }
        boolean z2 = this.mSuppressIdleOnScroll;
        if (!z2) {
            this.mSuppressIdleOnScroll = listView.isLayoutRequested();
        }
        ViewGroup viewGroup3 = this.mTrackedListView;
        if (viewGroup3 instanceof ListView) {
            ((ListView) viewGroup3).setOnScrollListener(this.mTrackedListScrollListener);
        } else if (viewGroup3 instanceof RecyclerView) {
            ((RecyclerView) viewGroup3).setOnScrollListener(this.mTrackedListRecyclerViewScrollListener);
        } else if (viewGroup3 instanceof PlayScrollableContentView) {
            ((PlayScrollableContentView) viewGroup3).setOnScrollListener(this.mTrackedListContentViewScrollListener);
        }
        this.mSuppressIdleOnScroll = z2;
        if (z) {
            syncListViews(true);
        }
        PullToRefreshProvider pullToRefreshProvider = this.mPullToRefreshProvider;
        if (pullToRefreshProvider != null) {
            this.mHasPullToRefresh = pullToRefreshProvider.supportsPullToRefresh(this.mHasViewPager ? this.mViewPager.getCurrentItem() : 0);
        } else {
            this.mHasPullToRefresh = false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateActiveListView() {
        setActiveListView(getListView(1));
    }

    private int relativeToAbsolute(int relativePosition) {
        int currentItem = this.mViewPager.getCurrentItem();
        if (relativePosition == 0) {
            currentItem--;
        }
        if (relativePosition == 2) {
            return currentItem + 1;
        }
        return currentItem;
    }

    private View getViewPagerView(int relativePosition) {
        int relativeToAbsolute = relativeToAbsolute(relativePosition);
        ViewPager viewPager = this.mViewPager;
        if (viewPager == null || viewPager.getAdapter() == null || relativeToAbsolute < 0 || relativeToAbsolute >= this.mViewPager.getAdapter().getCount()) {
            return null;
        }
        for (int i = 0; i < this.mViewPager.getChildCount(); i++) {
            View childAt = this.mViewPager.getChildAt(i);
            Integer childViewPosition = ViewPagerHelper.getChildViewPosition(this.mViewPager, childAt);
            if (childViewPosition != null && childViewPosition.intValue() == relativeToAbsolute) {
                return childAt;
            }
        }
        return null;
    }

    public ViewGroup getCurrentListView() {
        return getListView(1);
    }

    private ViewGroup getListView(int relativePosition) {
        if (this.mViewPager == null && relativePosition == 1) {
            return validateListView(this.mContentContainer.findViewById(this.mListViewId));
        }
        View viewPagerView = getViewPagerView(relativePosition);
        if (viewPagerView != null) {
            return validateListView(viewPagerView.findViewById(this.mListViewId));
        }
        return null;
    }

    private static ViewGroup validateListView(View view) {
        if (view == null || (view instanceof ListView) || (view instanceof RecyclerView) || (view instanceof PlayScrollableContentView)) {
            return (ViewGroup) view;
        }
        throw new IllegalStateException("Found a view that isn't a ListView or a RecyclerView or a PlayScrollableContentView implementation");
    }

    private float getContentPosition() {
        int i = this.mAbsoluteY;
        if (i == -1) {
            return this.mHeaderBottomMargin;
        }
        return Math.max(this.mHeaderBottomMargin, this.mHeaderHeight - i);
    }

    private float getContentPositionMinusHeaderBottomMargin() {
        return getContentPosition() - this.mHeaderBottomMargin;
    }

    public float getFullFloatingHeaderHeight() {
        return getActionBarHeight() + getTabsAndSubNavHeight();
    }

    private float getTabsAndSubNavHeight() {
        return getVisibleTabBarHeight() + getSubNavHeight();
    }

    public float getNonScrollingFloatingHeaderHeight() {
        int i = this.mHeaderMode;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return 0.0f;
                    }
                    return 0.0f + getSubNavHeight();
                }
                return 0.0f + getTabsAndSubNavHeight() + getActionBarHeight();
            }
            return 0.0f + getActionBarHeight();
        }
        return 0.0f + getTabsAndSubNavHeight();
    }

    public float getScrollingFloatingHeaderHeight() {
        int i = this.mHeaderMode;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            return getVisibleTabBarHeight() + getActionBarHeight();
                        }
                        throw new IllegalStateException();
                    }
                    return 0.0f;
                }
                return getVisibleTabBarHeight() + getSubNavHeight();
            }
            return getActionBarHeight();
        }
        return getTabsAndSubNavHeight() + getActionBarHeight();
    }

    private float getVisibleTabBarHeight() {
        return getTabBarHeight(getContext(), this.mTabMode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getDefaultToolbarHeight(Context context) {
        return context.getResources().getDimensionPixelSize(R.dimen.abc_action_bar_default_height_material);
    }

    public int getActionBarHeight() {
        return this.mToolbarHeight;
    }

    public int getSubNavHeight() {
        FrameLayout frameLayout = this.subNavContainer;
        if (frameLayout != null && frameLayout.getVisibility() == 0) {
            return this.mSubNavContainerHeight;
        }
        return 0;
    }

    public float getActionBarTranslationY() {
        return this.mToolbarContainerCompat.getTranslationY();
    }

    protected void setActionBarTranslationY(float topTranslation, float scrollTranslation) {
        this.mToolbarContainerCompat.setTranslationY(topTranslation + scrollTranslation);
    }

    public float getControlsContainerTranslationY() {
        return this.mControlsContainerCompat.getTranslationY();
    }

    protected float getFloatingHeaderElevation() {
        return getResources().getDimensionPixelSize(R.dimen.play_header_list_floating_elevation);
    }

    private static int getTabBarHeight(Context context, int tabMode) {
        if (tabMode == 0 || tabMode == 1) {
            return context.getResources().getDimensionPixelSize(R.dimen.play_header_list_tab_strip_height);
        }
        if (tabMode == 2) {
            return 0;
        }
        throw new IllegalStateException();
    }

    public int getTabBarHeight() {
        return getTabBarHeight(getContext(), this.mTabMode);
    }

    public int getBannerHeight() {
        return getResources().getDimensionPixelSize(R.dimen.play_header_list_banner_height);
    }

    public int getBannerBottom() {
        return this.mBannerTextView.getBottom() + ((int) this.mBannerTextViewCompat.getTranslationY());
    }

    private void updateTabBarVisibility() {
        int i = this.mTabMode;
        if (i == 0) {
            this.mTabBar.setVisibility(0);
            this.mTabBarTitleView.setVisibility(4);
            this.mTabStrip.setVisibility(0);
        } else if (i == 1) {
            this.mTabBar.setVisibility(0);
            this.mTabBarTitleView.setVisibility(0);
            this.mTabStrip.setVisibility(4);
        } else if (i == 2) {
            this.mTabBar.setVisibility(4);
            this.mTabBarTitleView.setVisibility(0);
            this.mTabStrip.setVisibility(0);
        } else {
            int i2 = this.mTabMode;
            StringBuilder sb = new StringBuilder(32);
            sb.append("Unexpected tab mode: ");
            sb.append(i2);
            throw new IllegalStateException(sb.toString());
        }
    }

    private void setupBackground() {
        if (this.mContentProtectionEnabled) {
            this.mAltPlayBackground.setBackgroundDrawable(this.mContentProtectionBackground);
            this.mAltPlayBackground.setVisibility(0);
            return;
        }
        this.mAltPlayBackground.setVisibility(8);
    }

    private void setupControlsContainer() {
        if (Build.VERSION.SDK_INT >= 14) {
            this.mControlsContainer.setOnHoverListener(new View.OnHoverListener() { // from class: com.google.android.play.headerlist.PlayHeaderListLayout.5
                @Override // android.view.View.OnHoverListener
                public boolean onHover(View v, MotionEvent event) {
                    return PlayHeaderListLayout.this.isHeaderFloating();
                }
            });
        }
    }

    private void setupViewPagerIfNeeded() {
        ViewPager viewPager;
        if (this.mHasViewPager && this.mViewPager == null && (viewPager = (ViewPager) this.mContentContainer.findViewById(this.mViewPagerId)) != null) {
            setViewPager(viewPager);
        }
    }

    public void setViewPager(ViewPager viewPager) {
        this.mViewPager = viewPager;
        this.mTabStrip.setViewPager(viewPager);
    }

    public void notifyPagerAdapterChanged() {
        this.mTabStrip.notifyPagerAdapterChanged();
    }

    protected View tryFindHeaderSpacerView(ViewGroup listView) {
        for (int i = 0; i < listView.getChildCount(); i++) {
            View childAt = listView.getChildAt(i);
            if (childAt.getId() == this.mSpacerId) {
                return childAt;
            }
        }
        return null;
    }

    public int tryGetCollectionViewAbsoluteY(ViewGroup listOrRecyclerView) {
        View tryFindHeaderSpacerView;
        if (listOrRecyclerView instanceof ListView) {
            ListView listView = (ListView) listOrRecyclerView;
            int firstVisiblePosition = listView.getFirstVisiblePosition();
            int childCount = listView.getChildCount();
            if (firstVisiblePosition != 0 || childCount <= 0) {
                return -1;
            }
            return -listView.getChildAt(0).getTop();
        } else if (((listOrRecyclerView instanceof RecyclerView) || (listOrRecyclerView instanceof PlayScrollableContentView)) && (tryFindHeaderSpacerView = tryFindHeaderSpacerView(listOrRecyclerView)) != null) {
            return -tryFindHeaderSpacerView.getTop();
        } else {
            return -1;
        }
    }

    public int tryGetContentTop(ViewGroup listOrRecyclerView) {
        View tryFindHeaderSpacerView = tryFindHeaderSpacerView(listOrRecyclerView);
        if (tryFindHeaderSpacerView == null) {
            return -1;
        }
        return tryFindHeaderSpacerView.getBottom();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void syncCurrentListViewOnNextScroll() {
        this.mPendingListSync = 2;
    }

    protected void layout() {
        float f;
        float min;
        float f2;
        boolean z;
        int tryGetContentTop;
        int bannerHeight = getBannerHeight();
        int statusBarHeight = getStatusBarHeight();
        float f3 = this.mBannerFraction * (bannerHeight + statusBarHeight);
        boolean z2 = false;
        this.mBannerTextViewCompat.setTranslationY((f3 - bannerHeight) + (USE_ANIMATIONS ? 2 : 0));
        float max = Math.max(0.0f, f3 - statusBarHeight);
        this.mContentContainerCompat.setTranslationY(max);
        float contentPosition = getContentPosition();
        float scrollingFloatingHeaderHeight = getScrollingFloatingHeaderHeight();
        if (this.mControlsAreFloating) {
            f = (-this.mHeaderHeight) + getNonScrollingFloatingHeaderHeight() + (this.mFloatingFraction * scrollingFloatingHeaderHeight) + this.mHeaderBottomMargin;
        } else {
            f = contentPosition - this.mHeaderHeight;
        }
        float f4 = max + f;
        setControlsContainerTranslation(f4);
        this.mHeaderShadowCompat.setTranslationY(f4);
        if (this.mAllowImmersiveBackground) {
            this.mStatusBarUnderlay.update(f3, this.mControlsAreFloating, contentPosition - ((float) this.mHeaderBottomMargin) < scrollingFloatingHeaderHeight);
        }
        int i = this.mHeaderMode;
        if (i != 0 && i != 1 && i != 4) {
            min = max;
        } else if (this.mControlsAreFloating) {
            min = max - ((1.0f - this.mFloatingFraction) * scrollingFloatingHeaderHeight);
        } else {
            min = Math.min(max, ((((contentPosition - this.mHeaderBottomMargin) + max) - getVisibleTabBarHeight()) - getActionBarHeight()) - getSubNavHeight());
        }
        if (this.mUseOverridableActionBarTranslation) {
            setActionBarTranslationY(max, (min - max) + (USE_ANIMATIONS ? 3 : 0));
        } else {
            this.mToolbarContainerCompat.setTranslationY((USE_ANIMATIONS ? 3 : 0) + min);
        }
        if (USE_ANIMATIONS) {
            int i2 = this.mHeaderHeight;
            float measuredHeight = ((i2 - this.mHeroContainer.getMeasuredHeight()) - this.mHeaderBottomMargin) * 0.5f;
            int i3 = this.mHeroAnimationMode;
            if (i3 == 0 || i3 == 1) {
                setHeroElementVisible(f4 + measuredHeight >= min + ((float) getActionBarHeight()), true);
            } else if (i3 == 2) {
                float fullFloatingHeaderHeight = i2 - getFullFloatingHeaderHeight();
                float max2 = Math.max(0.0f, (f + fullFloatingHeaderHeight) / Math.max(fullFloatingHeaderHeight, 1.0f));
                this.mHeroVisible = max2 > 0.0f;
                setHeroAnimationValue(max2, false);
            }
        }
        if (this.mContentProtectionEnabled) {
            ViewGroup viewGroup = this.mTrackedListView;
            if (viewGroup != null && (tryGetContentTop = tryGetContentTop(viewGroup)) != -1) {
                f2 = Math.min(tryGetContentTop, getControlsEffectiveHeight()) + max;
                z = true;
            } else {
                f2 = max;
                z = false;
            }
            if (!z && !this.mControlsAreFloating) {
                f2 += getControlsEffectiveHeight();
            }
            this.mAltPlayBackgroundCompat.setTranslationY(f2);
        }
        if (this.mAbsoluteY == -1) {
            this.mBackgroundContainer.setVisibility(4);
        } else {
            if (this.mBackgroundContainer.getVisibility() == 4) {
                this.mBackgroundContainer.setVisibility(0);
                z2 = true;
            }
            float f5 = this.mBackgroundParallaxRatio;
            float max3 = Math.max((-this.mBackgroundContainer.getMeasuredHeight()) / f5, ((-this.mAbsoluteY) * f5) + max);
            this.mBackgroundContainerCompat.setTranslationY(max3);
            float measuredHeight2 = (this.mBackgroundContainer.getMeasuredHeight() + max3) - max;
            if (z2 && measuredHeight2 > this.mBackgroundFadeInOffsetThresholdPx) {
                this.mBackgroundContainerCompat.setAlpha(0.0f);
                this.mBackgroundContainerCompat.animateAlpha(1.0f, 200);
            }
        }
        updateHeaderShadow();
        LayoutListener layoutListener = this.mLayoutListener;
        if (layoutListener != null) {
            layoutListener.onPlayHeaderListLayoutChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onScroll(int scrollState, int deltaY, int absoluteY) {
        if (this.mPullToRefreshProvider != null) {
            setPullToRefreshEnabled(absoluteY == 0);
        }
        if (this.mSuppressIdleOnScroll && scrollState == 0) {
            return;
        }
        this.mAbsoluteY = absoluteY;
        if (scrollState == 0) {
            this.mLastScrollWasDown = true;
        } else if (scrollState == 1) {
            this.mLastScrollWasDown = ((float) deltaY) <= 0.0f;
        }
        if (!updateFloatingState() && this.mControlsAreFloating) {
            float scrollingFloatingHeaderHeight = getScrollingFloatingHeaderHeight();
            if (scrollingFloatingHeaderHeight == 0.0f && this.mHeaderLockMode != 3) {
                this.mFloatingFraction = 1.0f;
            } else {
                int i = this.mHeaderLockMode;
                if (i == 0) {
                    this.mFloatingFraction -= deltaY / scrollingFloatingHeaderHeight;
                } else if (i == 2) {
                    float contentPositionMinusHeaderBottomMargin = getContentPositionMinusHeaderBottomMargin();
                    float nonScrollingFloatingHeaderHeight = getNonScrollingFloatingHeaderHeight();
                    if (contentPositionMinusHeaderBottomMargin <= nonScrollingFloatingHeaderHeight) {
                        snapControlsIfNeeded(false, true);
                    } else {
                        this.mHasSnappedUpForHeaderLockedHidden = false;
                        cancelSnapAnimation();
                        if (deltaY >= 0 || this.mFloatingFraction > 0.0f) {
                            this.mFloatingFraction -= deltaY / scrollingFloatingHeaderHeight;
                        } else {
                            this.mFloatingFraction = (contentPositionMinusHeaderBottomMargin - nonScrollingFloatingHeaderHeight) / scrollingFloatingHeaderHeight;
                        }
                    }
                }
            }
            this.mFloatingFraction = Math.min(1.0f, Math.max(0.0f, this.mFloatingFraction));
        }
        layout();
        if (deltaY == 0) {
            this.mPendingListSync = 1;
        }
    }

    public void setForceShowToolbar(boolean forceShowToolbarByDecreasingThreshold) {
        this.mForceShowToolbarByDecreasingThreshold = forceShowToolbarByDecreasingThreshold;
    }

    private boolean shouldFloat() {
        int i;
        float nonScrollingFloatingHeaderHeight;
        float f;
        int i2 = this.mAbsoluteY;
        if (i2 == -1 || (i = this.mHeaderLockMode) == 3) {
            return true;
        }
        float f2 = this.mHeaderHeight - this.mHeaderBottomMargin;
        if (this.mForceShowToolbarByDecreasingThreshold) {
            return ((float) i2) >= f2 - ((float) getToolbar().getHeight());
        }
        if (this.mControlsAreFloating) {
            f = f2 - getFullFloatingHeaderHeight();
        } else {
            if (i == 1) {
                nonScrollingFloatingHeaderHeight = getFullFloatingHeaderHeight();
            } else {
                nonScrollingFloatingHeaderHeight = getNonScrollingFloatingHeaderHeight();
            }
            f = f2 - nonScrollingFloatingHeaderHeight;
        }
        return this.mAbsoluteY > Math.round(f);
    }

    private boolean updateFloatingState() {
        boolean shouldFloat = shouldFloat();
        if (shouldFloat != this.mControlsAreFloating) {
            setControlsFloating(shouldFloat, true);
            return true;
        }
        return false;
    }

    private boolean isTrackedListViewReady() {
        return isListViewReady(this.mTrackedListView);
    }

    protected boolean isListViewReady(ViewGroup listView) {
        if (listView == null || getAdapterCount(listView) <= 1) {
            return false;
        }
        if (listView.getChildCount() > 1) {
            return true;
        }
        return listView.getChildCount() == 1 && listView.getChildAt(0).getId() != this.mSpacerId;
    }

    private boolean updateContentPosition(boolean doLayout) {
        if (isTrackedListViewReady()) {
            int tryGetCollectionViewAbsoluteY = tryGetCollectionViewAbsoluteY(this.mTrackedListView);
            this.mAbsoluteY = tryGetCollectionViewAbsoluteY;
            if (this.mPullToRefreshProvider != null) {
                setPullToRefreshEnabled(tryGetCollectionViewAbsoluteY == 0);
            }
            updateFloatingState();
            if (doLayout) {
                layout();
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onScrollStateChanged(int newState) {
        this.mHandler.removeCallbacks(this.mSnapControlsUpIfNeededRunnable);
        this.mHandler.removeCallbacks(this.mSnapControlsDownIfNeededRunnable);
        if (newState == 0) {
            float contentPositionMinusHeaderBottomMargin = getContentPositionMinusHeaderBottomMargin();
            boolean z = true;
            boolean z2 = contentPositionMinusHeaderBottomMargin > getMaxContentPositionToNotSnapDownWhenIdle();
            if (this.mLastScrollWasDown) {
                z2 = z2 || getVisibleHeaderHeight() >= getMinVisibleHeaderHeightToIdleSnapDownAfterScrollDown();
            }
            int i = this.mHeaderLockMode;
            if (i != 0) {
                if (i != 2) {
                    z = false;
                } else if (!z2 || contentPositionMinusHeaderBottomMargin <= getNonScrollingFloatingHeaderHeight()) {
                    z = false;
                }
            }
            if (z) {
                this.mLastSnapControlsWasDown = z2;
                this.mHandler.postDelayed(z2 ? this.mSnapControlsDownIfNeededRunnable : this.mSnapControlsUpIfNeededRunnable, 50L);
            }
            syncListViews(false);
        }
    }

    protected float getMaxContentPositionToNotSnapDownWhenIdle() {
        return 0.0f;
    }

    protected float getMinVisibleHeaderHeightToIdleSnapDownAfterScrollDown() {
        return getActionBarHeight() * 0.5f;
    }

    private void setHeroElementVisible(boolean visible, boolean animate) {
        if (this.mHeroVisible != visible) {
            this.mHeroVisible = visible;
            setHeroAnimationValue(visible ? 1.0f : 0.0f, animate);
        }
    }

    public boolean getHeroElementVisible() {
        return this.mHeroVisible;
    }

    public boolean getLastSnapControlsWasDown() {
        return this.mLastSnapControlsWasDown;
    }

    private void setHeroAnimationValue(float value, boolean animate) {
        if (animate) {
            int i = this.mHeroAnimationMode;
            if (i != 0) {
                if (i == 1 || i == 2) {
                    this.mHeroContainerCompat.animateAlpha(value, 200);
                    return;
                }
                return;
            }
            this.mHeroContainerCompat.animateScale(value, 100);
            return;
        }
        int i2 = this.mHeroAnimationMode;
        if (i2 != 0) {
            if (i2 == 1 || i2 == 2) {
                this.mHeroContainerCompat.setAlpha(value);
                return;
            }
            return;
        }
        this.mHeroContainerCompat.setScale(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void snapControlsIfNeeded(boolean snapDown, boolean animate) {
        if (this.mHeaderMode == 3) {
            return;
        }
        this.mHandler.removeCallbacks(this.mSnapControlsUpIfNeededRunnable);
        this.mHandler.removeCallbacks(this.mSnapControlsDownIfNeededRunnable);
        float visibleHeaderHeight = getVisibleHeaderHeight();
        float nonScrollingFloatingHeaderHeight = getNonScrollingFloatingHeaderHeight();
        float fullFloatingHeaderHeight = getFullFloatingHeaderHeight();
        if (snapDown) {
            nonScrollingFloatingHeaderHeight -= 1.0f;
        } else if (getContentPositionMinusHeaderBottomMargin() > nonScrollingFloatingHeaderHeight) {
            return;
        } else {
            if (this.mHeaderLockMode == 2) {
                if (this.mHasSnappedUpForHeaderLockedHidden) {
                    return;
                }
                this.mHasSnappedUpForHeaderLockedHidden = true;
            }
            fullFloatingHeaderHeight += 1.0f;
        }
        if (visibleHeaderHeight > nonScrollingFloatingHeaderHeight && visibleHeaderHeight < fullFloatingHeaderHeight) {
            float f = snapDown ? 1.0f : 0.0f;
            this.mLastSnapControlsWasDown = snapDown;
            if (!this.mControlsAreFloating) {
                setControlsFloating(true, animate);
            }
            if (animate) {
                cancelSnapAnimation();
                if (Build.VERSION.SDK_INT >= 11) {
                    ObjectAnimator duration = getFloatAnimator("floatingFraction", getFloatingFraction(), f).setDuration(200L);
                    this.mSnapAnimator = duration;
                    duration.start();
                    return;
                }
                FloatingFractionAnimation floatingFractionAnimation = new FloatingFractionAnimation(getFloatingFraction(), f);
                this.mSnapAnimation = floatingFractionAnimation;
                floatingFractionAnimation.setDuration(200L);
                startAnimation(this.mSnapAnimation);
                return;
            }
            setFloatingFraction(f, true);
        }
    }

    private void cancelSnapAnimation() {
        ObjectAnimator objectAnimator = this.mSnapAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.mSnapAnimator = null;
        }
        FloatingFractionAnimation floatingFractionAnimation = this.mSnapAnimation;
        if (floatingFractionAnimation != null) {
            floatingFractionAnimation.cancel();
            if (this.mSnapAnimation == getAnimation()) {
                clearAnimation();
            }
            this.mSnapAnimation = null;
        }
    }

    protected void setFloatingFraction(float fraction) {
        setFloatingFraction(fraction, true);
    }

    private void setFloatingFraction(float fraction, boolean layout) {
        if (this.mControlsAreFloating && this.mFloatingFraction != fraction) {
            this.mFloatingFraction = fraction;
            if (layout) {
                layout();
                syncListViews(false);
            }
        }
    }

    protected final float getFloatingFraction() {
        if (this.mControlsAreFloating) {
            return this.mFloatingFraction;
        }
        return 0.0f;
    }

    private Drawable makeNonFloatingBackground() {
        return new ColorDrawable(0);
    }

    private void setControlsFloating(boolean floating, boolean animate) {
        if (this.mControlsAreFloating == floating) {
            return;
        }
        this.mHasSnappedUpForHeaderLockedHidden = false;
        if (floating) {
            float visibleHeaderHeight = getVisibleHeaderHeight() - getNonScrollingFloatingHeaderHeight();
            float scrollingFloatingHeaderHeight = getScrollingFloatingHeaderHeight();
            if (scrollingFloatingHeaderHeight == 0.0f || this.mHeaderLockMode == 1) {
                this.mFloatingFraction = 1.0f;
            } else {
                this.mFloatingFraction = Math.max(0.0f, Math.min(1.0f, visibleHeaderHeight / scrollingFloatingHeaderHeight));
            }
        } else {
            this.mFloatingFraction = 0.0f;
        }
        this.mControlsAreFloating = floating;
        if (!this.mAlwaysUseFloatingBackground) {
            if (floating) {
                setControlsBackground(this.mFloatingControlsBackground, animate);
            } else {
                setControlsBackground(makeNonFloatingBackground(), animate);
            }
        }
        if (this.mAutoHideToolbarTitle) {
            setActionBarTitleVisibility(this.mControlsAreFloating, animate);
        }
        updateHeaderShadow();
        updateTabPadding(animate);
        updateTabContrast();
    }

    private void updateTabPadding(boolean animate) {
        if (this.mTabMode == 0) {
            int i = this.mTabPaddingMode;
            boolean z = true;
            if (i != 1) {
                if (i == 2) {
                    z = false;
                } else {
                    z = this.mControlsAreFloating;
                }
            }
            this.mTabStrip.setUseFloatingTabPadding(z, animate);
        }
    }

    private void updateTabContrast() {
        boolean z;
        int i = this.mTabA11yMode;
        if (i == 1) {
            z = this.mControlsAreFloating || this.mAlwaysUseFloatingBackground;
        } else if (i == 2) {
            z = (this.mControlsAreFloating || this.mAlwaysUseFloatingBackground) ? false : true;
        } else if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        this.mTabStrip.setUseHighContrast(z, this.mTabBgMode == 0);
    }

    private void setControlsBackground(Drawable toDrawable, boolean animate) {
        if (animate && USE_ANIMATIONS) {
            Drawable background = this.mControlsContainer.getBackground();
            if (background == null) {
                background = makeNonFloatingBackground();
            }
            if (toDrawable == null) {
                toDrawable = makeNonFloatingBackground();
            }
            if (background == toDrawable) {
                return;
            }
            TransitionDrawable transitionDrawable = new TransitionDrawable(this, new Drawable[]{background, toDrawable}) { // from class: com.google.android.play.headerlist.PlayHeaderListLayout.6
                @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
                public void getOutline(Outline outline) {
                    outline.setRect(getBounds());
                    outline.setAlpha(1.0f);
                }
            };
            transitionDrawable.setCrossFadeEnabled(true);
            transitionDrawable.startTransition(300);
            this.mControlsContainer.setBackgroundDrawable(transitionDrawable);
            return;
        }
        this.mControlsContainer.setBackgroundDrawable(toDrawable);
    }

    private boolean isBackgroundVisible() {
        if (this.mBackgroundContainer.getVisibility() != 0) {
            return false;
        }
        if (getMeasuredHeight() == 0) {
            return true;
        }
        return !(this.mControlsAreFloating || this.mAlwaysUseFloatingBackground) || Math.max(0.0f, Math.max(0.0f, ((float) this.mBackgroundContainer.getMeasuredHeight()) + this.mBackgroundContainerCompat.getTranslationY()) - getVisibleHeaderHeight()) > 0.0f;
    }

    private void updateHeaderShadow() {
        int i = this.mHeaderShadowMode;
        boolean z = false;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    if (getVisibleHeaderHeight() > 0.0f) {
                        z = true;
                    }
                } else if ((this.mControlsAreFloating || this.mAlwaysUseFloatingBackground) && getVisibleHeaderHeight() > 0.0f && !isBackgroundVisible()) {
                    z = true;
                }
            }
        } else if (this.mControlsAreFloating && getVisibleHeaderHeight() > 0.0f) {
            z = true;
        }
        setHeaderShadowVisible(z);
    }

    private void setHeaderShadowVisible(boolean visible) {
        if (this.mHeaderShadowVisible != visible) {
            this.mHeaderShadowVisible = visible;
            if (this.mUseElevation) {
                boolean z = visible && ((double) getFloatingFraction()) > 0.25d;
                float floatingHeaderElevation = visible ? getFloatingHeaderElevation() : 0.0f;
                int i = visible ? 150 : 0;
                int i2 = z ? 100 : 0;
                this.mControlsContainerCompat.animateZ(floatingHeaderElevation, i, i2);
                this.mToolbarContainerCompat.animateZ(floatingHeaderElevation, i, i2);
                long j = i2;
                long j2 = i;
                this.mBannerTextView.animate().z(floatingHeaderElevation).setStartDelay(j).setDuration(j2);
                if (this.mAllowImmersiveBackground) {
                    this.mStatusBarUnderlay.animate().z(floatingHeaderElevation).setStartDelay(j).setDuration(j2);
                    return;
                }
                return;
            }
            this.mHeaderShadow.setVisibility(visible ? 0 : 4);
        }
    }

    public ViewGroup getToolbarContainer() {
        ViewGroup viewGroup = this.mToolbarContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (this.mUseBuiltInToolbar) {
            ViewGroup viewGroup2 = (ViewGroup) findViewById(R.id.toolbar_container);
            viewGroup2.setVisibility(0);
            return viewGroup2;
        }
        ViewGroup toolbarContainer = this.mActionBarProvider.getToolbarContainer();
        if (!USE_ANIMATIONS) {
            findViewById(R.id.toolbar_container).setMinimumHeight(getActionBarHeight());
            return toolbarContainer;
        }
        return toolbarContainer;
    }

    public Toolbar getToolbar() {
        return this.mToolbar;
    }

    private Toolbar findToolbar() {
        return this.mActionBarProvider.findToolbar();
    }

    private void setActionBarTitleVisibility(boolean visible, boolean animate) {
        float f = visible ? 1.0f : 0.0f;
        if (animate) {
            if (f != getActionBarTitleAlpha()) {
                if (Build.VERSION.SDK_INT >= 11) {
                    getFloatAnimator("actionBarTitleAlpha", getActionBarTitleAlpha(), f).setDuration(200L).start();
                    return;
                }
                ActionBarTitleAlphaAnimation actionBarTitleAlphaAnimation = new ActionBarTitleAlphaAnimation(getActionBarTitleAlpha(), f);
                actionBarTitleAlphaAnimation.setDuration(200L);
                startAnimation(actionBarTitleAlphaAnimation);
                return;
            }
            return;
        }
        setActionBarTitleAlpha(f);
    }

    private void syncListViews(boolean includeCurrent) {
        boolean z;
        if (this.mViewPager == null) {
            return;
        }
        if (!includeCurrent) {
            z = false;
        } else {
            z = syncViewPagerListView(1);
            if (!z) {
                this.mSuppressIdleOnScroll = false;
            }
        }
        if (syncViewPagerListView(0) | z | syncViewPagerListView(2)) {
            this.mPendingListSync = z ? 2 : 1;
            return;
        }
        this.mPendingListSync = 0;
        this.pendingListViewCounterScroll = 0;
    }

    private boolean syncViewPagerListView(int relativePosition) {
        int relativeToAbsolute;
        ViewPager viewPager = this.mViewPager;
        if (viewPager == null || viewPager.getAdapter() == null || (relativeToAbsolute = relativeToAbsolute(relativePosition)) < 0 || relativeToAbsolute >= this.mViewPager.getAdapter().getCount()) {
            return false;
        }
        return syncListView(getListView(relativePosition), relativePosition == 1);
    }

    private boolean syncListView(ViewGroup listView, boolean isCurrent) {
        if (isListViewReady(listView)) {
            int tryGetContentTop = tryGetContentTop(listView);
            if (tryGetContentTop == -1) {
                if (this.mControlsAreFloating) {
                    return false;
                }
                this.mSuppressIdleOnScroll = true;
                scrollListViewToTop(listView);
                this.mSuppressIdleOnScroll = false;
                return true;
            }
            int desiredContentTop = (tryGetContentTop - getDesiredContentTop()) - this.pendingListViewCounterScroll;
            if (!this.mControlsAreFloating || desiredContentTop >= 0) {
                if (Math.abs(desiredContentTop) >= 1 && ViewCompat.canScrollVertically(listView, desiredContentTop)) {
                    this.mSuppressIdleOnScroll = true;
                    scrollListViewBy(listView, desiredContentTop);
                    this.mSuppressIdleOnScroll = false;
                    if (isCurrent) {
                        this.mUpdateContentPositionOnLayout = true;
                    }
                } else if (isCurrent) {
                    updateContentPosition(true);
                }
                return false;
            }
            return false;
        }
        return true;
    }

    private int getDesiredContentTop() {
        int i;
        return ((int) (this.mControlsAreFloating && ((i = this.mHeaderMode) == 0 || i == 2) ? getFullFloatingHeaderHeight() : getVisibleHeaderHeight())) + this.mHeaderBottomMargin;
    }

    private static void scrollListViewBy(ViewGroup view, int scrollBy) {
        if (view instanceof ListView) {
            ListView listView = (ListView) view;
            if (Build.VERSION.SDK_INT >= 19) {
                listView.scrollListBy(scrollBy);
            } else {
                listView.smoothScrollBy(scrollBy, 0);
            }
        } else if (view instanceof RecyclerView) {
            ((RecyclerView) view).scrollBy(0, scrollBy);
        } else if (view instanceof PlayScrollableContentView) {
            ((PlayScrollableContentView) view).scrollBy(0, scrollBy);
        }
    }

    private static void scrollListViewToTop(ViewGroup view) {
        if (view instanceof ListView) {
            ((ListView) view).setSelectionFromTop(0, 0);
        } else if (view instanceof RecyclerView) {
            ((RecyclerView) view).scrollToPosition(0);
        } else if (view instanceof PlayScrollableContentView) {
            ((PlayScrollableContentView) view).scrollTo(0, 0);
        }
    }

    private static int getAdapterCount(ViewGroup view) {
        if (view instanceof ListView) {
            ListAdapter adapter = ((ListView) view).getAdapter();
            if (adapter == null) {
                return 0;
            }
            return adapter.getCount();
        } else if (view instanceof RecyclerView) {
            RecyclerView.Adapter adapter2 = ((RecyclerView) view).getAdapter();
            if (adapter2 == null) {
                return 0;
            }
            return adapter2.getItemCount();
        } else if (view instanceof PlayScrollableContentView) {
            Adapter adapter3 = ((PlayScrollableContentView) view).getAdapter();
            if (adapter3 == null) {
                return 0;
            }
            return adapter3.getCount();
        } else {
            String valueOf = String.valueOf(view);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 26);
            sb.append("Unexpected listview type: ");
            sb.append(valueOf);
            throw new IllegalStateException(sb.toString());
        }
    }

    private void setBannerVisible(boolean visible, boolean animate) {
        int bannerHeight;
        if (visible == this.mBannerVisible) {
            return;
        }
        this.mBannerVisible = visible;
        int i = 0;
        if (USE_ANIMATIONS) {
            if (animate) {
                animateBannerVisible(visible);
            } else {
                setBannerFraction(visible ? 1.0f : 0.0f);
            }
            i = visible ? getBannerHeight() : 0;
            bannerHeight = 0;
        } else {
            this.mBannerTextView.setVisibility(visible ? 0 : 8);
            bannerHeight = visible ? getBannerHeight() : 0;
        }
        setContentContainerMargins(bannerHeight, i);
    }

    private void animateBannerVisible(boolean visible) {
        getFloatAnimator("bannerFraction", getBannerFraction(), visible ? 1.0f : 0.0f).setDuration(200L).start();
    }

    protected void setBannerFraction(float bannerFraction) {
        if (bannerFraction == this.mBannerFraction) {
            return;
        }
        this.mBannerFraction = bannerFraction;
        layout();
    }

    protected final float getBannerFraction() {
        return this.mBannerFraction;
    }

    public int getBannerHeightToAddToControlsContainer() {
        if (this.mAddBannerHeightToControlsContainerHeight) {
            return getBannerHeight();
        }
        return 0;
    }

    private void setControlsContainerTranslation(float dynamicTranslation) {
        this.mControlsContainerCompat.setTranslationY((dynamicTranslation + 1.0f) - getBannerHeightToAddToControlsContainer());
    }

    private void setControlsContainerHeight(int height) {
        this.mConfiguredControlsContainerHeight = height;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mControlsContainer.getLayoutParams();
        layoutParams.height = height + this.mStatusBarHeight + getBannerHeightToAddToControlsContainer();
        this.mControlsContainer.setLayoutParams(layoutParams);
    }

    private void updateHeaderShadowTopMarginIfNeeded() {
        if (this.mUseElevation) {
            return;
        }
        setHeaderShadowTopMargin(getControlsEffectiveHeight());
    }

    private int getControlsEffectiveHeight() {
        return (this.mHeaderHeight - this.mHeaderBottomMargin) + this.mStatusBarHeight;
    }

    private void setHeaderShadowTopMargin(int topMargin) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mHeaderShadow.getLayoutParams();
        layoutParams.topMargin = topMargin;
        this.mHeaderShadow.setLayoutParams(layoutParams);
    }

    private void setContentContainerMargins(int topMargin, int bottomMargin) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mContentContainer.getLayoutParams();
        layoutParams.setMargins(0, topMargin + getStatusBarHeight(), 0, bottomMargin);
        this.mContentContainer.setLayoutParams(layoutParams);
    }

    private ObjectAnimator getFloatAnimator(String propertyName, float startValue, float endValue) {
        ObjectAnimator objectAnimator = this.mAnimatorMap.get(propertyName);
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, propertyName, startValue, endValue);
        this.mAnimatorMap.put(propertyName, ofFloat);
        return ofFloat;
    }

    /* loaded from: classes2.dex */
    private abstract class FloatAnimation extends Animation {
        private final float mFrom;
        private final float mTo;

        protected abstract void setValue(float value);

        protected FloatAnimation(final PlayHeaderListLayout this$0, float from, float to) {
            this.mFrom = from;
            this.mTo = to;
        }

        @Override // android.view.animation.Animation
        protected void applyTransformation(float interpolatedTime, Transformation t) {
            super.applyTransformation(interpolatedTime, t);
            float f = this.mTo;
            float f2 = this.mFrom;
            setValue(((f - f2) * interpolatedTime) + f2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class FloatingFractionAnimation extends FloatAnimation {
        public FloatingFractionAnimation(float from, float to) {
            super(PlayHeaderListLayout.this, from, to);
        }

        @Override // com.google.android.play.headerlist.PlayHeaderListLayout.FloatAnimation
        protected void setValue(float value) {
            PlayHeaderListLayout.this.setFloatingFraction(value);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class ActionBarTitleAlphaAnimation extends FloatAnimation {
        public ActionBarTitleAlphaAnimation(float from, float to) {
            super(PlayHeaderListLayout.this, from, to);
        }

        @Override // com.google.android.play.headerlist.PlayHeaderListLayout.FloatAnimation
        protected void setValue(float value) {
            PlayHeaderListLayout.this.setActionBarTitleAlpha(value);
        }
    }
}
