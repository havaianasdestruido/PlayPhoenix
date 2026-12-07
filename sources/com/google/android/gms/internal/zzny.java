package com.google.android.gms.internal;

import android.content.Context;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@zzlz
/* loaded from: classes.dex */
public class zzny {
    public static void zza(Context context, Runnable runnable) {
        com.google.android.gms.common.internal.zzac.zzcU("Adapters must be initialized on the main thread.");
        Map<String, zzjm> zzkk = com.google.android.gms.ads.internal.zzw.zzdb().zzkB().zzkk();
        if (zzkk == null || zzkk.isEmpty()) {
            return;
        }
        if (runnable != null) {
            try {
                runnable.run();
            } catch (Throwable th) {
                zzpf.w("Could not initialize rewarded ads.", th);
                return;
            }
        }
        zznn zzjK = zznn.zzjK();
        if (zzjK != null) {
            zza(context, zzkk.values(), zzjK);
        }
    }

    static void zza(Context context, Collection<zzjm> collection, zznn zznnVar) {
        HashMap hashMap = new HashMap();
        IObjectWrapper zzJ = com.google.android.gms.dynamic.zzd.zzJ(context);
        for (zzjm zzjmVar : collection) {
            for (zzjl zzjlVar : zzjmVar.zzKs) {
                String str = zzjlVar.zzKk;
                for (String str2 : zzjlVar.zzKe) {
                    if (!hashMap.containsKey(str2)) {
                        hashMap.put(str2, new ArrayList());
                    }
                    if (str != null) {
                        ((Collection) hashMap.get(str2)).add(str);
                    }
                }
            }
        }
        for (Map.Entry entry : (java.util.Set<java.util.Map.Entry>) hashMap.entrySet()) {
            String str3 = (String) entry.getKey();
            try {
                zzog zzaM = zznnVar.zzaM(str3);
                if (zzaM != null) {
                    zzjw zzjT = zzaM.zzjT();
                    if (!zzjT.isInitialized() && zzjT.zzhp()) {
                        zzjT.zza(zzJ, zzaM.zzjU(), (List) entry.getValue());
                        String valueOf = String.valueOf(str3);
                        zzpf.d(valueOf.length() != 0 ? "Initialized rewarded video mediation adapter ".concat(valueOf) : new String("Initialized rewarded video mediation adapter "));
                    }
                }
            } catch (Throwable th) {
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 56);
                sb.append("Failed to initialize rewarded video mediation adapter \"");
                sb.append(str3);
                sb.append("\"");
                zzpf.w(sb.toString(), th);
            }
        }
    }
}
