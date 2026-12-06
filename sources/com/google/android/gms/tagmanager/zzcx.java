package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import java.util.Map;

/* loaded from: classes.dex */
class zzcx extends FunctionCallImplementation {
    private static final String ID = com.google.android.gms.internal.zzah.UPPERCASE_STRING.toString();
    private static final String zzcuq = com.google.android.gms.internal.zzai.ARG0.toString();

    public zzcx() {
        super(ID, zzcuq);
    }

    @Override // com.google.android.gms.tagmanager.FunctionCallImplementation
    public zzak.zza evaluate(Map<String, zzak.zza> map) {
        return zzcw.zzab(zzcw.zze(map.get(zzcuq)).toUpperCase());
    }

    @Override // com.google.android.gms.tagmanager.FunctionCallImplementation
    public boolean isCacheable() {
        return true;
    }
}
