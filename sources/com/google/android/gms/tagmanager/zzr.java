package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
class zzr extends FunctionCallImplementation {
    private final zza zzctJ;
    private static final String ID = com.google.android.gms.internal.zzah.FUNCTION_CALL.toString();
    private static final String zzctI = com.google.android.gms.internal.zzai.FUNCTION_CALL_NAME.toString();
    private static final String zzcsW = com.google.android.gms.internal.zzai.ADDITIONAL_PARAMS.toString();

    /* loaded from: classes.dex */
    public interface zza {
        Object zze(String str, Map<String, Object> map);
    }

    public zzr(zza zzaVar) {
        super(ID, zzctI);
        this.zzctJ = zzaVar;
    }

    @Override // com.google.android.gms.tagmanager.FunctionCallImplementation
    public zzak.zza evaluate(Map<String, zzak.zza> map) {
        String sb;
        String zze = zzcw.zze(map.get(zzctI));
        HashMap hashMap = new HashMap();
        zzak.zza zzaVar = map.get(zzcsW);
        if (zzaVar != null) {
            Object zzj = zzcw.zzj(zzaVar);
            if (!(zzj instanceof Map)) {
                sb = "FunctionCallMacro: expected ADDITIONAL_PARAMS to be a map.";
                Log.w(sb);
                return zzcw.zzYM();
            }
            for (Map.Entry entry : (Iterable<Map.Entry>) (Iterable) (((Map) zzj).entrySet())) {
                hashMap.put(entry.getKey().toString(), entry.getValue());
            }
        }
        try {
            return zzcw.zzab(this.zzctJ.zze(zze, hashMap));
        } catch (Exception e) {
            String valueOf = String.valueOf(e.getMessage());
            StringBuilder sb2 = new StringBuilder(String.valueOf(zze).length() + 34 + String.valueOf(valueOf).length());
            sb2.append("Custom macro/tag ");
            sb2.append(zze);
            sb2.append(" threw exception ");
            sb2.append(valueOf);
            sb = sb2.toString();
        }
        throw new AssertionError("Unreachable");
    }

    @Override // com.google.android.gms.tagmanager.FunctionCallImplementation
    public boolean isCacheable() {
        return false;
    }
}
