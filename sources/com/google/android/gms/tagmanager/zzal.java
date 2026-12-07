package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

/* loaded from: classes.dex */
class zzal extends FunctionCallImplementation {
    private static final String ID = com.google.android.gms.internal.zzah.HASH.toString();
    private static final String zzcuq = com.google.android.gms.internal.zzai.ARG0.toString();
    private static final String zzcux = com.google.android.gms.internal.zzai.ALGORITHM.toString();
    private static final String zzcus = com.google.android.gms.internal.zzai.INPUT_FORMAT.toString();

    public zzal() {
        super(ID, zzcuq);
    }

    private byte[] zzg(String str, byte[] bArr) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        messageDigest.update(bArr);
        return messageDigest.digest();
    }

    @Override // com.google.android.gms.tagmanager.FunctionCallImplementation
    public zzak.zza evaluate(Map<String, zzak.zza> map) {
        String concat;
        byte[] decode;
        zzak.zza zzaVar = map.get(zzcuq);
        if (zzaVar == null || zzaVar == zzcw.zzYM()) {
            return zzcw.zzYM();
        }
        String zze = zzcw.zze(zzaVar);
        zzak.zza zzaVar2 = map.get(zzcux);
        String zze2 = zzaVar2 == null ? "MD5" : zzcw.zze(zzaVar2);
        zzak.zza zzaVar3 = map.get(zzcus);
        String zze3 = zzaVar3 == null ? "text" : zzcw.zze(zzaVar3);
        if ("text".equals(zze3)) {
            decode = zze.getBytes();
        } else if (!"base16".equals(zze3)) {
            String valueOf = String.valueOf(zze3);
            concat = valueOf.length() != 0 ? "Hash: unknown input format: ".concat(valueOf) : new String("Hash: unknown input format: ");
            Log.e(concat);
            return zzcw.zzYM();
        } else {
            decode = Base16.decode(zze);
        }
        try {
            return zzcw.zzab(Base16.encode(zzg(zze2, decode)));
        } catch (NoSuchAlgorithmException e) {
            String valueOf2 = String.valueOf(zze2);
            concat = valueOf2.length() != 0 ? "Hash: unknown algorithm: ".concat(valueOf2) : new String("Hash: unknown algorithm: ");
        }
        throw new AssertionError("Unreachable");
    }

    @Override // com.google.android.gms.tagmanager.FunctionCallImplementation
    public boolean isCacheable() {
        return true;
    }
}
