package com.google.android.music.ui;

import android.content.Context;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentStatePagerAdapter;
import com.google.android.music.preferences.MusicPreferences;
import java.util.List;

/* loaded from: classes2.dex */
public class TabbedFragmentPagerAdapter extends FragmentStatePagerAdapter {
    private Context mContext;
    private List<FragmentTabInfo> mTabs;

    public TabbedFragmentPagerAdapter(Context context, FragmentManager fm, List<FragmentTabInfo> tabs) {
        super(fm);
        this.mContext = context;
        this.mTabs = tabs;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.mTabs.size();
    }

    @Override // android.support.v4.app.FragmentStatePagerAdapter
    public Fragment getItem(int position) {
        FragmentTabInfo fragmentTabInfo = this.mTabs.get(position);
        Object obj = new Object();
        try {
            if (MusicPreferences.getMusicPreferences(this.mContext, obj).isDownloadedOnlyMode() && fragmentTabInfo.mOnlineOnly) {
                return Fragment.instantiate(this.mContext, OfflineModeEmptyFragment.class.getName());
            }
            return fragmentTabInfo.mFragmentInfo.instantiate(this.mContext);
        } finally {
            MusicPreferences.releaseMusicPreferences(obj);
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public CharSequence getPageTitle(int position) {
        return this.mTabs.get(position).mTitle.toUpperCase();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public float getPageWidth(int position) {
        return this.mTabs.get(position).mPageWidth;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(Object o) {
        return -2;
    }
}
