package com.google.android.gms.internal;

import java.util.Map;

@zzlz
/* loaded from: classes.dex */
public class zzio implements zzhy {
    @Override // com.google.android.gms.internal.zzhy
    public void zza(zzqr zzqrVar, Map<String, String> map) {
        int i;
        zzim zzdu = com.google.android.gms.ads.internal.zzw.zzdu();
        if (map.containsKey("abort")) {
            if (zzdu.zze(zzqrVar)) {
                return;
            }
            zzpf.w("Precache abort but no preload task running.");
            return;
        }
        String str = map.get("src");
        if (str == null) {
            zzpf.w("Precache video action is missing the src parameter.");
            return;
        }
        try {
            i = Integer.parseInt(map.get("player"));
        } catch (NumberFormatException e) {
            i = 0;
        }
        String str2 = map.containsKey("mimetype") ? map.get("mimetype") : "";
        if (zzdu.zzf(zzqrVar)) {
            zzpf.w("Precache task already running.");
            return;
        }
        com.google.android.gms.common.internal.zzc.zzz(zzqrVar.zzbJ());
        new zzil(zzqrVar, zzqrVar.zzbJ().zztf.zza(zzqrVar, i, str2), str).zziV();
    }
}
