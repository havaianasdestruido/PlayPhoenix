package com.google.android.gms.ads.internal.config;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.internal.zzlz;

@zzlz
/* loaded from: classes.dex */
public class zze {
    public SharedPreferences zzn(Context context) {
        return context.getSharedPreferences("google_ads_flags", 1);
    }
}
