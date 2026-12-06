package com.google.android.music.ui;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.Fragment;

/* loaded from: classes2.dex */
public final class FragmentInfo {
    private final Bundle mArgs;
    private final Class<?> mFragmentClass;

    public FragmentInfo(Class<?> fragmentClass, Bundle fragmentArgs) {
        this.mFragmentClass = fragmentClass;
        this.mArgs = fragmentArgs;
    }

    public Fragment instantiate(Context context) {
        return Fragment.instantiate(context, this.mFragmentClass.getName(), this.mArgs);
    }
}
