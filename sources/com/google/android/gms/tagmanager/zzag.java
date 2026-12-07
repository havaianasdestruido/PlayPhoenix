package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.zzaj;
import com.google.android.gms.internal.zzak;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class zzag {
    private static void zza(DataLayer dataLayer, zzaj.zzd zzdVar) {
        for (zzak.zza zzaVar : zzdVar.zzkz) {
            dataLayer.zzjH(zzcw.zze(zzaVar));
        }
    }

    public static void zza(DataLayer dataLayer, zzaj.zzi zziVar) {
        if (zziVar.zzlo == null) {
            Log.w("supplemental missing experimentSupplemental");
            return;
        }
        zza(dataLayer, zziVar.zzlo);
        zzb(dataLayer, zziVar.zzlo);
        zzc(dataLayer, zziVar.zzlo);
    }

    private static void zzb(DataLayer dataLayer, zzaj.zzd zzdVar) {
        for (zzak.zza zzaVar : zzdVar.zzky) {
            Map<String, Object> zzc = zzc(zzaVar);
            if (zzc != null) {
                dataLayer.push(zzc);
            }
        }
    }

    private static Map<String, Object> zzc(zzak.zza zzaVar) {
        Object zzj = zzcw.zzj(zzaVar);
        if (zzj instanceof Map) {
            return (Map) zzj;
        }
        String valueOf = String.valueOf(zzj);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 36);
        sb.append("value: ");
        sb.append(valueOf);
        sb.append(" is not a map value, ignored.");
        Log.w(sb.toString());
        return null;
    }

    private static void zzc(DataLayer dataLayer, zzaj.zzd zzdVar) {
        zzaj.zzc[] zzcVarArr;
        String str = null;
        for (zzaj.zzc zzcVar : zzdVar.zzkA) {
            if (zzcVar.zzaA == null) {
                str = "GaExperimentRandom: No key";
            } else {
                Object obj = dataLayer.get(zzcVar.zzaA);
                Long valueOf = !(obj instanceof Number) ? null : Long.valueOf(((Number) obj).longValue());
                long j = zzcVar.zzku;
                long j2 = zzcVar.zzkv;
                if (!zzcVar.zzkw || valueOf == null || valueOf.longValue() < j || valueOf.longValue() > j2) {
                    if (j <= j2) {
                        double random = Math.random();
                        double d = j2 - j;
                        Double.isNaN(d);
                        double d2 = j;
                        Double.isNaN(d2);
                        obj = Long.valueOf(Math.round((random * d) + d2));
                    } else {
                        str = "GaExperimentRandom: random range invalid";
                    }
                }
                dataLayer.zzjH(zzcVar.zzaA);
                Map<String, Object> zzr = dataLayer.zzr(zzcVar.zzaA, obj);
                if (zzcVar.zzkx > 0) {
                    if (zzr.containsKey("gtm")) {
                        Object obj2 = zzr.get("gtm");
                        if (obj2 instanceof Map) {
                            ((Map) obj2).put("lifetime", Long.valueOf(zzcVar.zzkx));
                        } else {
                            Log.w("GaExperimentRandom: gtm not a map");
                        }
                    } else {
                        zzr.put("gtm", DataLayer.mapOf("lifetime", Long.valueOf(zzcVar.zzkx)));
                    }
                }
                dataLayer.push(zzr);
            }
            Log.w(str);
        }
    }
}
