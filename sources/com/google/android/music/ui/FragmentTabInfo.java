package com.google.android.music.ui;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public final class FragmentTabInfo {
    public final FragmentInfo mFragmentInfo;
    public final boolean mOnlineOnly;
    public final float mPageWidth;
    public final String mTitle;

    public FragmentTabInfo(String title, Class<?> fragmentClass, boolean onlineOnly) {
        this(title, fragmentClass, null, onlineOnly);
    }

    public FragmentTabInfo(String title, Class<?> fragmentClass, Bundle fragmentArgs, boolean onlineOnly) {
        this(title, fragmentClass, fragmentArgs, 1.0f, onlineOnly);
    }

    public FragmentTabInfo(String title, Class<?> fragmentClass, Bundle fragmentArgs, float viewWidth, boolean onlineOnly) {
        Preconditions.checkArgument(!TextUtils.isEmpty(title), "invalid tag");
        this.mTitle = title;
        this.mFragmentInfo = new FragmentInfo(fragmentClass, fragmentArgs);
        this.mPageWidth = viewWidth;
        this.mOnlineOnly = onlineOnly;
    }
}
