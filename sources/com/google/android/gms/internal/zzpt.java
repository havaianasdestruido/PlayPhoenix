package com.google.android.gms.internal;

import android.content.Context;

@zzlz
/* loaded from: classes.dex */
public final class zzpt extends zzpe {
    private final String zzD;
    private final zzqb zzYl;

    public zzpt(Context context, String str, String str2) {
        this(str2, com.google.android.gms.ads.internal.zzw.zzcX().zzu(context, str));
    }

    public zzpt(String str, String str2) {
        this.zzYl = new zzqb(str2);
        this.zzD = str;
    }

    @Override // com.google.android.gms.internal.zzpe
    public void onStop() {
    }

    @Override // com.google.android.gms.internal.zzpe
    public void zzcz() {
        this.zzYl.zzt(this.zzD);
    }
}
