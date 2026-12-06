package com.google.android.gms.common.api;

import android.support.v4.util.ArrayMap;
import android.text.TextUtils;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.internal.zzyn;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class zzb extends Exception {
    private final ArrayMap<zzyn<?>, ConnectionResult> zzaKq;

    public zzb(ArrayMap<zzyn<?>, ConnectionResult> arrayMap) {
        this.zzaKq = arrayMap;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        ArrayList arrayList = new ArrayList();
        boolean z = true;
        for (zzyn<?> zzynVar : this.zzaKq.keySet()) {
            ConnectionResult connectionResult = this.zzaKq.get(zzynVar);
            if (connectionResult.isSuccess()) {
                z = false;
            }
            String valueOf = String.valueOf(zzynVar.zzxi());
            String valueOf2 = String.valueOf(connectionResult);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 2 + String.valueOf(valueOf2).length());
            sb.append(valueOf);
            sb.append(": ");
            sb.append(valueOf2);
            arrayList.add(sb.toString());
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(z ? "None of the queried APIs are available. " : "Some of the queried APIs are unavailable. ");
        sb2.append(TextUtils.join("; ", arrayList));
        return sb2.toString();
    }

    public ConnectionResult zza(zzd<? extends Api.ApiOptions> zzdVar) {
        zzyn<? extends Api.ApiOptions> apiKey = zzdVar.getApiKey();
        zzac.zzb(this.zzaKq.get(apiKey) != null, "The given API was not part of the availability request.");
        return this.zzaKq.get(apiKey);
    }

    public ArrayMap<zzyn<?>, ConnectionResult> zzwV() {
        return this.zzaKq;
    }
}
