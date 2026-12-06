package com.google.android.gms.internal;

import java.util.Map;

@zzlz
/* loaded from: classes.dex */
public class zzie implements zzhy {
    @Override // com.google.android.gms.internal.zzhy
    public void zza(zzqr zzqrVar, Map<String, String> map) {
        if (com.google.android.gms.ads.internal.zzw.zzdw().zzjW()) {
            int i = -1;
            try {
                i = Integer.parseInt(map.get("eventType"));
            } catch (Exception e) {
                zzpf.e("Parse Scion log event type error", e);
            }
            String str = map.get("eventId");
            if (i == 0) {
                com.google.android.gms.ads.internal.zzw.zzdw().zzf(zzqrVar.getContext(), str);
            } else if (i == 1) {
                com.google.android.gms.ads.internal.zzw.zzdw().zzg(zzqrVar.getContext(), str);
            } else if (i != 2) {
            } else {
                com.google.android.gms.ads.internal.zzw.zzdw().zzi(zzqrVar.getContext(), str);
            }
        }
    }
}
