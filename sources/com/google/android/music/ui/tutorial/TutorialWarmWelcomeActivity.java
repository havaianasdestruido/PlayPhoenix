package com.google.android.music.ui.tutorial;

import android.os.Bundle;
import android.os.Handler;
import android.support.v4.app.FragmentPagerAdapter;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.viewpager.widget.ViewPager;
import com.google.android.music.R;
import com.google.android.music.ui.common.PageIndicator;
import com.google.android.music.utils.AccessibilityUtils;

/* loaded from: classes2.dex */
public abstract class TutorialWarmWelcomeActivity extends TutorialActivity implements ViewPager.OnPageChangeListener {
    private AccessibilityManager mAccessibilityManager;
    protected PageIndicator mPageIndicator;
    protected FragmentPagerAdapter mPagerAdapter;
    protected ViewPager mViewPager;
    private Handler mHandler = new Handler();
    protected boolean mIsAutoScroll = false;
    private int mCurrentPosition = 0;
    private Runnable mAutoScrollRunnable = new Runnable() { // from class: com.google.android.music.ui.tutorial.TutorialWarmWelcomeActivity.1
        @Override // java.lang.Runnable
        public void run() {
            if (TutorialWarmWelcomeActivity.this.mCurrentPosition >= TutorialWarmWelcomeActivity.this.mPagerAdapter.getCount()) {
                TutorialWarmWelcomeActivity.this.mCurrentPosition = 0;
            } else {
                TutorialWarmWelcomeActivity.access$008(TutorialWarmWelcomeActivity.this);
            }
            TutorialWarmWelcomeActivity.this.mViewPager.setCurrentItem(TutorialWarmWelcomeActivity.this.mCurrentPosition, true);
            TutorialWarmWelcomeActivity.this.mHandler.postDelayed(TutorialWarmWelcomeActivity.this.mAutoScrollRunnable, 10000L);
        }
    };

    protected abstract String getAccessibilityText(int position);

    protected abstract int getContentViewId();

    protected abstract FragmentPagerAdapter getPagerAdapter();

    static /* synthetic */ int access$008(TutorialWarmWelcomeActivity tutorialWarmWelcomeActivity) {
        int i = tutorialWarmWelcomeActivity.mCurrentPosition;
        tutorialWarmWelcomeActivity.mCurrentPosition = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.music.ui.tutorial.TutorialActivity, com.google.android.music.lifecycle.LifecycleLoggedFragmentActivity, android.support.v4.app.FragmentActivity, androidx.activity.ComponentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle savedState) {
        super.onCreate(savedState);
        setContentView(getContentViewId());
        ViewPager viewPager = (ViewPager) findViewById(R.id.viewpager);
        this.mViewPager = viewPager;
        viewPager.setOffscreenPageLimit(2);
        this.mPagerAdapter = getPagerAdapter();
        this.mViewPager.setOnPageChangeListener(this);
        this.mViewPager.setAdapter(this.mPagerAdapter);
        this.mViewPager.setCurrentItem(0);
        this.mViewPager.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.music.ui.tutorial.TutorialWarmWelcomeActivity.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                if (event.getAction() == 0 && TutorialWarmWelcomeActivity.this.mIsAutoScroll) {
                    TutorialWarmWelcomeActivity.this.stopAutoScroll();
                    return false;
                }
                return false;
            }
        });
        PageIndicator pageIndicator = (PageIndicator) findViewById(R.id.indicator);
        this.mPageIndicator = pageIndicator;
        pageIndicator.setPageIndicatorIcons(this.mPagerAdapter.getCount());
        this.mPageIndicator.updateSelectedDrawable(0);
        this.mAccessibilityManager = (AccessibilityManager) getSystemService("accessibility");
        announceForAccessibility(0);
    }

    @Override // com.google.android.music.lifecycle.LifecycleLoggedFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        startAutoScroll();
    }

    @Override // com.google.android.music.lifecycle.LifecycleLoggedFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        stopAutoScroll();
    }

    private void startAutoScroll() {
        this.mHandler.postDelayed(this.mAutoScrollRunnable, 10000L);
        this.mIsAutoScroll = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void stopAutoScroll() {
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mAutoScrollRunnable);
            this.mIsAutoScroll = false;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int position) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int position) {
        this.mPageIndicator.updateSelectedDrawable(position);
        announceForAccessibility(position);
    }

    private void announceForAccessibility(int position) {
        if (this.mAccessibilityManager.isEnabled()) {
            AccessibilityUtils.announceTextForAccessibility(this.mAccessibilityManager, this.mViewPager.getRootView(), getAccessibilityText(position), TutorialWarmWelcomeActivity.class.getName(), getPackageName());
        }
    }
}
