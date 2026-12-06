package com.google.android.gms.internal;

import android.util.Log;
import com.google.android.gms.ads.internal.config.Flags;

@zzlz
/* loaded from: classes.dex */
public final class zzpf extends zzqa {
    public static void v(String str) {
        if (zzkN()) {
            Log.v("Ads", str);
        }
    }

    public static boolean zzkM() {
        return Flags.zzDC.get().booleanValue();
    }

    public static boolean zzkN() {
        return zzao(2) && zzkM();
    }
}
