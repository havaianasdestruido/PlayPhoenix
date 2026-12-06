package com.google.android.gms.internal;

import android.text.TextUtils;
import java.util.Map;

@zzlz
/* loaded from: classes.dex */
public final class zzhw implements zzhy {
    private void zzc(zzqr zzqrVar, Map<String, String> map) {
        String str = map.get("label");
        String str2 = map.get("start_label");
        String str3 = map.get("timestamp");
        if (TextUtils.isEmpty(str)) {
            zzpf.w("No label given for CSI tick.");
        } else if (TextUtils.isEmpty(str3)) {
            zzpf.w("No timestamp given for CSI tick.");
        } else {
            try {
                long zzi = zzi(Long.parseLong(str3));
                if (TextUtils.isEmpty(str2)) {
                    str2 = "native:view_load";
                }
                zzqrVar.zzlK().zza(str, str2, zzi);
            } catch (NumberFormatException e) {
                zzpf.w("Malformed timestamp for CSI tick.", e);
            }
        }
    }

    private void zzd(zzqr zzqrVar, Map<String, String> map) {
        String str = map.get("value");
        if (TextUtils.isEmpty(str)) {
            zzpf.w("No value given for CSI experiment.");
            return;
        }
        zzgg zzfJ = zzqrVar.zzlK().zzfJ();
        if (zzfJ == null) {
            zzpf.w("No ticker for WebView, dropping experiment ID.");
        } else {
            zzfJ.zzh("e", str);
        }
    }

    private void zze(zzqr zzqrVar, Map<String, String> map) {
        String str;
        String str2 = map.get("name");
        String str3 = map.get("value");
        if (TextUtils.isEmpty(str3)) {
            str = "No value given for CSI extra.";
        } else if (TextUtils.isEmpty(str2)) {
            str = "No name given for CSI extra.";
        } else {
            zzgg zzfJ = zzqrVar.zzlK().zzfJ();
            if (zzfJ != null) {
                zzfJ.zzh(str2, str3);
                return;
            }
            str = "No ticker for WebView, dropping extra parameter.";
        }
        zzpf.w(str);
    }

    private long zzi(long j) {
        return com.google.android.gms.ads.internal.zzw.zzdd().elapsedRealtime() + (j - com.google.android.gms.ads.internal.zzw.zzdd().currentTimeMillis());
    }

    @Override // com.google.android.gms.internal.zzhy
    public void zza(zzqr zzqrVar, Map<String, String> map) {
        String str = map.get("action");
        if ("tick".equals(str)) {
            zzc(zzqrVar, map);
        } else if ("experiment".equals(str)) {
            zzd(zzqrVar, map);
        } else if ("extra".equals(str)) {
            zze(zzqrVar, map);
        }
    }
}
