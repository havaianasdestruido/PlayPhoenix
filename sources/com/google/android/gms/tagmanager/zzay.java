package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import java.io.UnsupportedEncodingException;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
class zzay extends FunctionCallImplementation {
    private static final String ID = com.google.android.gms.internal.zzah.JOINER.toString();
    private static final String zzcuq = com.google.android.gms.internal.zzai.ARG0.toString();
    private static final String zzcuJ = com.google.android.gms.internal.zzai.ITEM_SEPARATOR.toString();
    private static final String zzcuK = com.google.android.gms.internal.zzai.KEY_VALUE_SEPARATOR.toString();
    private static final String zzcuL = com.google.android.gms.internal.zzai.ESCAPE.toString();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.gms.tagmanager.zzay$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] zzcuM;

        static {
            int[] iArr = new int[zza.values().length];
            zzcuM = iArr;
            try {
                iArr[zza.URL.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                zzcuM[zza.BACKSLASH.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                zzcuM[zza.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public enum zza {
        NONE,
        URL,
        BACKSLASH
    }

    public zzay() {
        super(ID, zzcuq);
    }

    private String zza(String str, zza zzaVar, Set<Character> set) {
        int i = AnonymousClass1.zzcuM[zzaVar.ordinal()];
        if (i == 1) {
            try {
                return zzcz.zzkh(str);
            } catch (UnsupportedEncodingException e) {
                Log.e("Joiner: unsupported encoding", e);
                return str;
            }
        } else if (i != 2) {
            return str;
        } else {
            String replace = str.replace("\\", "\\\\");
            for (Character ch : set) {
                String ch2 = ch.toString();
                String valueOf = String.valueOf(ch2);
                replace = replace.replace(ch2, valueOf.length() != 0 ? "\\".concat(valueOf) : new String("\\"));
            }
            return replace;
        }
    }

    private void zza(StringBuilder sb, String str, zza zzaVar, Set<Character> set) {
        sb.append(zza(str, zzaVar, set));
    }

    private void zza(Set<Character> set, String str) {
        for (int i = 0; i < str.length(); i++) {
            set.add(Character.valueOf(str.charAt(i)));
        }
    }

    @Override // com.google.android.gms.tagmanager.FunctionCallImplementation
    public zzak.zza evaluate(Map<String, zzak.zza> map) {
        zzak.zza zzaVar = map.get(zzcuq);
        if (zzaVar == null) {
            return zzcw.zzYM();
        }
        zzak.zza zzaVar2 = map.get(zzcuJ);
        String zze = zzaVar2 != null ? zzcw.zze(zzaVar2) : "";
        zzak.zza zzaVar3 = map.get(zzcuK);
        String zze2 = zzaVar3 != null ? zzcw.zze(zzaVar3) : "=";
        zza zzaVar4 = zza.NONE;
        zzak.zza zzaVar5 = map.get(zzcuL);
        HashSet hashSet = null;
        if (zzaVar5 != null) {
            String zze3 = zzcw.zze(zzaVar5);
            if ("url".equals(zze3)) {
                zzaVar4 = zza.URL;
            } else if (!"backslash".equals(zze3)) {
                String valueOf = String.valueOf(zze3);
                Log.e(valueOf.length() != 0 ? "Joiner: unsupported escape type: ".concat(valueOf) : new String("Joiner: unsupported escape type: "));
                return zzcw.zzYM();
            } else {
                zzaVar4 = zza.BACKSLASH;
                hashSet = new HashSet();
                zza(hashSet, zze);
                zza(hashSet, zze2);
                hashSet.remove('\\');
            }
        }
        StringBuilder sb = new StringBuilder();
        int i = zzaVar.type;
        if (i == 2) {
            zzak.zza[] zzaVarArr = zzaVar.zzlt;
            int length = zzaVarArr.length;
            int i2 = 0;
            boolean z = true;
            while (i2 < length) {
                zzak.zza zzaVar6 = zzaVarArr[i2];
                if (!z) {
                    sb.append(zze);
                }
                zza(sb, zzcw.zze(zzaVar6), zzaVar4, hashSet);
                i2++;
                z = false;
            }
        } else if (i != 3) {
            zza(sb, zzcw.zze(zzaVar), zzaVar4, hashSet);
        } else {
            for (int i3 = 0; i3 < zzaVar.zzlu.length; i3++) {
                if (i3 > 0) {
                    sb.append(zze);
                }
                String zze4 = zzcw.zze(zzaVar.zzlu[i3]);
                String zze5 = zzcw.zze(zzaVar.zzlv[i3]);
                zza(sb, zze4, zzaVar4, hashSet);
                sb.append(zze2);
                zza(sb, zze5, zzaVar4, hashSet);
            }
        }
        return zzcw.zzab(sb.toString());
    }

    @Override // com.google.android.gms.tagmanager.FunctionCallImplementation
    public boolean isCacheable() {
        return true;
    }
}
