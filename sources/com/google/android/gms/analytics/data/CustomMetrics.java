package com.google.android.gms.analytics.data;

import com.google.android.gms.analytics.zzf;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class CustomMetrics extends zzf<CustomMetrics> {
    private Map<Integer, Double> zzacM = new HashMap(4);

    public Map<Integer, Double> getMetricsSet() {
        return Collections.unmodifiableMap(this.zzacM);
    }

    @Override // com.google.android.gms.analytics.zzf
    /* renamed from: mergeTo */
    public void zzb(CustomMetrics customMetrics) {
        customMetrics.zzacM.putAll(this.zzacM);
    }

    public String toString() {
        HashMap hashMap = new HashMap();
        for (Map.Entry<Integer, Double> entry : this.zzacM.entrySet()) {
            String valueOf = String.valueOf(entry.getKey());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 6);
            sb.append("metric");
            sb.append(valueOf);
            hashMap.put(sb.toString(), entry.getValue());
        }
        return zzk(hashMap);
    }
}
