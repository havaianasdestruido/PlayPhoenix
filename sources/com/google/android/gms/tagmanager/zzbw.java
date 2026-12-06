package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import java.util.Map;

/* loaded from: classes.dex */
class zzbw extends FunctionCallImplementation {
    private static final String ID = com.google.android.gms.internal.zzah.PLATFORM.toString();
    private static final zzak.zza zzcvn = zzcw.zzab("Android");

    public zzbw() {
        super(ID, new String[0]);
    }

    @Override // com.google.android.gms.tagmanager.FunctionCallImplementation
    public zzak.zza evaluate(Map<String, zzak.zza> map) {
        return zzcvn;
    }

    @Override // com.google.android.gms.tagmanager.FunctionCallImplementation
    public boolean isCacheable() {
        return true;
    }
}
