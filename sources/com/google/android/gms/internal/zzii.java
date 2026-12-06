package com.google.android.gms.internal;

import android.text.TextUtils;
import java.util.Map;

@zzlz
/* loaded from: classes.dex */
public class zzii implements zzhy {
    private final zza zzIj;

    /* loaded from: classes.dex */
    public interface zza {
        void zzb(zzoj zzojVar);

        void zzcy();
    }

    public zzii(zza zzaVar) {
        this.zzIj = zzaVar;
    }

    public static void zza(zzqr zzqrVar, zza zzaVar) {
        zzqrVar.zzlA().zza("/reward", new zzii(zzaVar));
    }

    private void zzf(Map<String, String> map) {
        zzoj zzojVar = null;
        try {
            int parseInt = Integer.parseInt(map.get("amount"));
            String str = map.get("type");
            if (!TextUtils.isEmpty(str)) {
                zzojVar = new zzoj(str, parseInt);
            }
        } catch (NumberFormatException e) {
            zzpf.w("Unable to parse reward amount.", e);
        }
        this.zzIj.zzb(zzojVar);
    }

    private void zzg(Map<String, String> map) {
        this.zzIj.zzcy();
    }

    @Override // com.google.android.gms.internal.zzhy
    public void zza(zzqr zzqrVar, Map<String, String> map) {
        String str = map.get("action");
        if ("grant".equals(str)) {
            zzf(map);
        } else if ("video_start".equals(str)) {
            zzg(map);
        }
    }
}
