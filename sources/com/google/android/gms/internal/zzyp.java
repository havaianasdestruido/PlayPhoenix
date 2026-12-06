package com.google.android.gms.internal;

import android.support.v4.util.ArrayMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Set;

/* loaded from: classes.dex */
public final class zzyp {
    private int zzaLx;
    private final TaskCompletionSource<Void> zzaLw = new TaskCompletionSource<>();
    private boolean zzaLy = false;
    private final ArrayMap<zzyn<?>, ConnectionResult> zzaKq = new ArrayMap<>();

    public zzyp(Iterable<? extends com.google.android.gms.common.api.zzd<?>> iterable) {
        for (com.google.android.gms.common.api.zzd<?> zzdVar : iterable) {
            this.zzaKq.put(zzdVar.getApiKey(), null);
        }
        this.zzaLx = this.zzaKq.keySet().size();
    }

    public Task<Void> getTask() {
        return this.zzaLw.getTask();
    }

    public void zza(zzyn<?> zzynVar, ConnectionResult connectionResult) {
        this.zzaKq.put(zzynVar, connectionResult);
        this.zzaLx--;
        if (!connectionResult.isSuccess()) {
            this.zzaLy = true;
        }
        if (this.zzaLx == 0) {
            if (!this.zzaLy) {
                this.zzaLw.setResult(null);
                return;
            }
            this.zzaLw.setException(new com.google.android.gms.common.api.zzb(this.zzaKq));
        }
    }

    public Set<zzyn<?>> zzxl() {
        return this.zzaKq.keySet();
    }

    public void zzxm() {
        this.zzaLw.setResult(null);
    }
}
