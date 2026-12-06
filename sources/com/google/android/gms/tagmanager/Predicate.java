package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class Predicate extends FunctionCallImplementation {
    private static final String zzcuq = com.google.android.gms.internal.zzai.ARG0.toString();
    private static final String zzcvo = com.google.android.gms.internal.zzai.ARG1.toString();

    public Predicate(String str) {
        super(str, zzcuq, zzcvo);
    }

    @Override // com.google.android.gms.tagmanager.FunctionCallImplementation
    public zzak.zza evaluate(Map<String, zzak.zza> map) {
        boolean z;
        Iterator<zzak.zza> it = map.values().iterator();
        while (true) {
            z = false;
            if (!it.hasNext()) {
                zzak.zza zzaVar = map.get(zzcuq);
                zzak.zza zzaVar2 = map.get(zzcvo);
                if (zzaVar != null && zzaVar2 != null) {
                    z = evaluateNoDefaultValues(zzaVar, zzaVar2, map);
                }
            } else if (it.next() == zzcw.zzYM()) {
                break;
            }
        }
        return zzcw.zzab(Boolean.valueOf(z));
    }

    protected abstract boolean evaluateNoDefaultValues(zzak.zza zzaVar, zzak.zza zzaVar2, Map<String, zzak.zza> map);

    @Override // com.google.android.gms.tagmanager.FunctionCallImplementation
    public /* bridge */ /* synthetic */ String getInstanceFunctionId() {
        return super.getInstanceFunctionId();
    }

    @Override // com.google.android.gms.tagmanager.FunctionCallImplementation
    public /* bridge */ /* synthetic */ Set getRequiredKeys() {
        return super.getRequiredKeys();
    }

    @Override // com.google.android.gms.tagmanager.FunctionCallImplementation
    public boolean isCacheable() {
        return true;
    }
}
