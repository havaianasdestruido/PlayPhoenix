package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import java.util.Map;

/* loaded from: classes.dex */
class zzn extends FunctionCallImplementation {
    private static final String ID = com.google.android.gms.internal.zzah.CONSTANT.toString();
    private static final String VALUE = com.google.android.gms.internal.zzai.VALUE.toString();

    public zzn() {
        super(ID, VALUE);
    }

    public static String getFunctionId() {
        return ID;
    }

    public static String zzXi() {
        return VALUE;
    }

    @Override // com.google.android.gms.tagmanager.FunctionCallImplementation
    public zzak.zza evaluate(Map<String, zzak.zza> map) {
        return map.get(VALUE);
    }

    @Override // com.google.android.gms.tagmanager.FunctionCallImplementation
    public boolean isCacheable() {
        return true;
    }
}
