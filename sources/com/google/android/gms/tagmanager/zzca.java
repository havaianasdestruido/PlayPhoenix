package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* loaded from: classes.dex */
class zzca extends FunctionCallImplementation {
    private static final String ID = com.google.android.gms.internal.zzah.REGEX_GROUP.toString();
    private static final String zzcvz = com.google.android.gms.internal.zzai.ARG0.toString();
    private static final String zzcvA = com.google.android.gms.internal.zzai.ARG1.toString();
    private static final String zzcvB = com.google.android.gms.internal.zzai.IGNORE_CASE.toString();
    private static final String zzcvC = com.google.android.gms.internal.zzai.GROUP.toString();

    public zzca() {
        super(ID, zzcvz, zzcvA);
    }

    @Override // com.google.android.gms.tagmanager.FunctionCallImplementation
    public zzak.zza evaluate(Map<String, zzak.zza> map) {
        Long zzg;
        zzak.zza zzaVar = map.get(zzcvz);
        zzak.zza zzaVar2 = map.get(zzcvA);
        if (zzaVar == null || zzaVar == zzcw.zzYM() || zzaVar2 == null || zzaVar2 == zzcw.zzYM()) {
            return zzcw.zzYM();
        }
        int i = zzcw.zzi(map.get(zzcvB)).booleanValue() ? 66 : 64;
        int i2 = 1;
        zzak.zza zzaVar3 = map.get(zzcvC);
        if (zzaVar3 == null || ((zzg = zzcw.zzg(zzaVar3)) != zzcw.zzYH() && (i2 = zzg.intValue()) >= 0)) {
            try {
                String zze = zzcw.zze(zzaVar);
                String zze2 = zzcw.zze(zzaVar2);
                String str = null;
                Matcher matcher = Pattern.compile(zze2, i).matcher(zze);
                if (matcher.find() && matcher.groupCount() >= i2) {
                    str = matcher.group(i2);
                }
                return str == null ? zzcw.zzYM() : zzcw.zzab(str);
            } catch (PatternSyntaxException e) {
                return zzcw.zzYM();
            }
        }
        return zzcw.zzYM();
    }

    @Override // com.google.android.gms.tagmanager.FunctionCallImplementation
    public boolean isCacheable() {
        return true;
    }
}
