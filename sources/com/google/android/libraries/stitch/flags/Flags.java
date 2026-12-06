package com.google.android.libraries.stitch.flags;

import com.google.android.libraries.stitch.util.SystemProperties;

/* loaded from: classes.dex */
public final class Flags {
    public static boolean get(DefaultFalseFlag f) {
        return "true".equals(SystemProperties.getString(f.getName(), f.getDefaultValue() ? "true" : "false"));
    }
}
