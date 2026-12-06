package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzak;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* loaded from: classes.dex */
class zzcz {
    private static zzbt<zzak.zza> zza(zzbt<zzak.zza> zzbtVar) {
        try {
            return new zzbt<>(zzcw.zzab(zzkh(zzcw.zze(zzbtVar.getObject()))), zzbtVar.zzXU());
        } catch (UnsupportedEncodingException e) {
            Log.e("Escape URI: unsupported encoding", e);
            return zzbtVar;
        }
    }

    private static zzbt<zzak.zza> zza(zzbt<zzak.zza> zzbtVar, int i) {
        String sb;
        if (!zzl(zzbtVar.getObject())) {
            sb = "Escaping can only be applied to strings.";
        } else if (i == 12) {
            return zza(zzbtVar);
        } else {
            StringBuilder sb2 = new StringBuilder(39);
            sb2.append("Unsupported Value Escaping: ");
            sb2.append(i);
            sb = sb2.toString();
        }
        Log.e(sb);
        return zzbtVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzbt<zzak.zza> zza(zzbt<zzak.zza> zzbtVar, int... iArr) {
        for (int i : iArr) {
            zzbtVar = zza(zzbtVar, i);
        }
        return zzbtVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String zzkh(String str) throws UnsupportedEncodingException {
        return URLEncoder.encode(str, "UTF-8").replaceAll("\\+", "%20");
    }

    private static boolean zzl(zzak.zza zzaVar) {
        return zzcw.zzj(zzaVar) instanceof String;
    }
}
