package com.google.android.play.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.viewpager.widget.PagerAdapter;
import com.google.android.libraries.bind.bidi.BidiAwareViewPager;

/* loaded from: classes2.dex */
public class UserAwareViewPager extends BidiAwareViewPager {
    protected boolean mFirstLayout;
    private boolean mIsSettingCurrentItem;

    public UserAwareViewPager(Context context) {
        super(context);
        this.mFirstLayout = true;
    }

    public UserAwareViewPager(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mFirstLayout = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mFirstLayout = true;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setAdapter(PagerAdapter adapter) {
        this.mFirstLayout = true;
        super.setAdapter(adapter);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l, int t, int r, int b) {
        super.onLayout(changed, l, t, r, b);
        this.mFirstLayout = false;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int item) {
        this.mIsSettingCurrentItem = true;
        super.setCurrentItem(item);
        this.mIsSettingCurrentItem = false;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int item, boolean smoothScroll) {
        this.mIsSettingCurrentItem = true;
        super.setCurrentItem(item, smoothScroll);
        this.mIsSettingCurrentItem = false;
    }
}
