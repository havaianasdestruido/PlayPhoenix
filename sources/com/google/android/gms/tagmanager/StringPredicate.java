package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import java.util.Map;

/* loaded from: classes.dex */
abstract class StringPredicate extends Predicate {
    public StringPredicate(String str) {
        super(str);
    }

    @Override // com.google.android.gms.tagmanager.Predicate
    protected boolean evaluateNoDefaultValues(zzak.zza zzaVar, zzak.zza zzaVar2, Map<String, zzak.zza> map) {
        String zze = zzcw.zze(zzaVar);
        String zze2 = zzcw.zze(zzaVar2);
        if (zze == zzcw.zzYL() || zze2 == zzcw.zzYL()) {
            return false;
        }
        return evaluateString(zze, zze2, map);
    }

    protected abstract boolean evaluateString(String str, String str2, Map<String, zzak.zza> map);
}
