package com.google.android.gms.tagmanager;

import java.util.Map;

/* loaded from: classes.dex */
class zzak extends FunctionCallImplementation {
    private static final String ID = com.google.android.gms.internal.zzah.GTM_VERSION.toString();

    public zzak() {
        super(ID, new String[0]);
    }

    @Override // com.google.android.gms.tagmanager.FunctionCallImplementation
    public com.google.android.gms.internal.zzak.zza evaluate(Map<String, com.google.android.gms.internal.zzak.zza> map) {
        return zzcw.zzab("4.00");
    }

    @Override // com.google.android.gms.tagmanager.FunctionCallImplementation
    public boolean isCacheable() {
        return true;
    }
}
