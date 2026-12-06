package com.google.android.gms.ads.internal.purchase;

import android.content.Intent;
import com.google.android.gms.ads.internal.zzw;
import com.google.android.gms.internal.zzlz;
import com.google.android.gms.internal.zzpf;

@zzlz
/* loaded from: classes.dex */
public class zzk {
    private final String zzAL;

    public zzk(String str) {
        this.zzAL = str;
    }

    public boolean zza(String str, int i, Intent intent) {
        String str2;
        if (str != null && intent != null) {
            String zze = zzw.zzdl().zze(intent);
            String zzf = zzw.zzdl().zzf(intent);
            if (zze != null && zzf != null) {
                if (str.equals(zzw.zzdl().zzaD(zze))) {
                    String str3 = this.zzAL;
                    if (str3 == null || zzl.zzb(str3, zze, zzf)) {
                        return true;
                    }
                    str2 = "Fail to verify signature.";
                } else {
                    str2 = "Developer payload not match.";
                }
                zzpf.w(str2);
                return false;
            }
        }
        return false;
    }

    public String zziS() {
        return zzw.zzcX().zzkR();
    }
}
