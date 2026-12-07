package com.google.android.gms.tagmanager;

import android.util.Base64;
import com.google.android.gms.internal.zzak;
import java.util.Map;

/* loaded from: classes.dex */
class zzab extends FunctionCallImplementation {
    private static final String ID = com.google.android.gms.internal.zzah.ENCODE.toString();
    private static final String zzcuq = com.google.android.gms.internal.zzai.ARG0.toString();
    private static final String zzcur = com.google.android.gms.internal.zzai.NO_PADDING.toString();
    private static final String zzcus = com.google.android.gms.internal.zzai.INPUT_FORMAT.toString();
    private static final String zzcut = com.google.android.gms.internal.zzai.OUTPUT_FORMAT.toString();

    public zzab() {
        super(ID, zzcuq);
    }

    @Override // com.google.android.gms.tagmanager.FunctionCallImplementation
    public zzak.zza evaluate(Map<String, zzak.zza> map) {
        String str;
        byte[] decode = null;
        String encodeToString;
        zzak.zza zzaVar = map.get(zzcuq);
        if (zzaVar == null || zzaVar == zzcw.zzYM()) {
            return zzcw.zzYM();
        }
        String zze = zzcw.zze(zzaVar);
        zzak.zza zzaVar2 = map.get(zzcus);
        String zze2 = zzaVar2 == null ? "text" : zzcw.zze(zzaVar2);
        zzak.zza zzaVar3 = map.get(zzcut);
        String zze3 = zzaVar3 == null ? "base16" : zzcw.zze(zzaVar3);
        int i = 2;
        zzak.zza zzaVar4 = map.get(zzcur);
        if (zzaVar4 != null && zzcw.zzi(zzaVar4).booleanValue()) {
            i = 3;
        }
        try {
            if ("text".equals(zze2)) {
                decode = zze.getBytes();
            } else if ("base16".equals(zze2)) {
                decode = Base16.decode(zze);
            } else if ("base64".equals(zze2)) {
                decode = Base64.decode(zze, i);
            } else if (!"base64url".equals(zze2)) {
                String valueOf = String.valueOf(zze2);
                Log.e(valueOf.length() != 0 ? "Encode: unknown input format: ".concat(valueOf) : new String("Encode: unknown input format: "));
                return zzcw.zzYM();
            } else {
                decode = Base64.decode(zze, i | 8);
            }
        } catch (IllegalArgumentException e) {
            str = "Encode: invalid input:";
        }
        if ("base16".equals(zze3)) {
            encodeToString = Base16.encode(decode);
        } else if ("base64".equals(zze3)) {
            encodeToString = Base64.encodeToString(decode, i);
        } else if (!"base64url".equals(zze3)) {
            String valueOf2 = String.valueOf(zze3);
            str = valueOf2.length() != 0 ? "Encode: unknown output format: ".concat(valueOf2) : new String("Encode: unknown output format: ");
            Log.e(str);
            return zzcw.zzYM();
        } else {
            encodeToString = Base64.encodeToString(decode, i | 8);
        }
        return zzcw.zzab(encodeToString);
    }

    @Override // com.google.android.gms.tagmanager.FunctionCallImplementation
    public boolean isCacheable() {
        return true;
    }
}
