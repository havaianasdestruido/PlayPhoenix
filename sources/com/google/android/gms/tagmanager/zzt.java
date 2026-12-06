package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import java.util.Map;

/* loaded from: classes.dex */
class zzt extends FunctionCallImplementation {
    private static final String ID = com.google.android.gms.internal.zzah.CUSTOM_VAR.toString();
    private static final String NAME = com.google.android.gms.internal.zzai.NAME.toString();
    private static final String zzctU = com.google.android.gms.internal.zzai.DEFAULT_VALUE.toString();
    private final DataLayer zzctb;

    public zzt(DataLayer dataLayer) {
        super(ID, NAME);
        this.zzctb = dataLayer;
    }

    @Override // com.google.android.gms.tagmanager.FunctionCallImplementation
    public zzak.zza evaluate(Map<String, zzak.zza> map) {
        Object obj = this.zzctb.get(zzcw.zze(map.get(NAME)));
        if (obj == null) {
            zzak.zza zzaVar = map.get(zzctU);
            return zzaVar != null ? zzaVar : zzcw.zzYM();
        }
        return zzcw.zzab(obj);
    }

    @Override // com.google.android.gms.tagmanager.FunctionCallImplementation
    public boolean isCacheable() {
        return false;
    }
}
