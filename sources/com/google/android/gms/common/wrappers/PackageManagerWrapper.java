package com.google.android.gms.common.wrappers;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;

/* loaded from: classes.dex */
public class PackageManagerWrapper {
    protected final Context context;

    public PackageManagerWrapper(Context context) {
        this.context = context;
    }

    public ApplicationInfo getApplicationInfo(String str, int i) {
        return this.context.getPackageManager().getApplicationInfo(str, i);
    }

    public CharSequence getApplicationLabel(String str) {
        return this.context.getPackageManager().getApplicationLabel(this.context.getPackageManager().getApplicationInfo(str, 0));
    }

    public PackageInfo getPackageInfo(String str, int i) {
        return this.context.getPackageManager().getPackageInfo(str, i);
    }
}
