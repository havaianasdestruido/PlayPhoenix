package com.google.android.gms.common.util;

import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class zzw {
    private static final Pattern zzaVd = Pattern.compile("\\$\\{(.*?)\\}");

    public static boolean zzdj(String str) {
        return str == null || str.trim().isEmpty();
    }
}
