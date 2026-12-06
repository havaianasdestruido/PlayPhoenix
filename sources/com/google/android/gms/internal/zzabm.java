package com.google.android.gms.internal;

import android.util.Log;

/* loaded from: classes.dex */
public class zzabm {
    private final String mTag;
    private final com.google.android.gms.common.internal.zzq zzaSP;
    private final String zzaSu;
    private final int zzaeL;

    private zzabm(String str, String str2) {
        this.zzaSu = str2;
        this.mTag = str;
        this.zzaSP = new com.google.android.gms.common.internal.zzq(str);
        this.zzaeL = getLogLevel();
    }

    public zzabm(String str, String... strArr) {
        this(str, zzd(strArr));
    }

    private int getLogLevel() {
        int i = 2;
        while (7 >= i && !Log.isLoggable(this.mTag, i)) {
            i++;
        }
        return i;
    }

    private static String zzd(String... strArr) {
        if (strArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        for (String str : strArr) {
            if (sb.length() > 1) {
                sb.append(",");
            }
            sb.append(str);
        }
        sb.append(']');
        sb.append(' ');
        return sb.toString();
    }

    protected String format(String str, Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            str = String.format(str, objArr);
        }
        return this.zzaSu.concat(str);
    }

    public boolean zzao(int i) {
        return this.zzaeL <= i;
    }

    public void zzb(String str, Object... objArr) {
        if (zzao(3)) {
            Log.d(this.mTag, format(str, objArr));
        }
    }

    public void zze(String str, Object... objArr) {
        Log.i(this.mTag, format(str, objArr));
    }

    public void zzf(String str, Object... objArr) {
        Log.w(this.mTag, format(str, objArr));
    }
}
