package com.google.android.gms.ads.internal.config;

import android.text.TextUtils;
import com.google.android.gms.internal.zzlz;

@zzlz
/* loaded from: classes.dex */
public final class zza {
    private String zzBn;

    public zza() {
        this(Flags.zzBz.getDefault());
    }

    public zza(String str) {
        this.zzBn = TextUtils.isEmpty(str) ? Flags.zzBz.getDefault() : str;
    }

    public String zzfA() {
        return this.zzBn;
    }
}
