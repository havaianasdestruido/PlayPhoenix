package com.google.android.gms.analytics;

import com.google.android.gms.analytics.zzg;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.common.util.Clock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class zzg<T extends zzg> {
    private final zzh zzabP;
    protected final zze zzabQ;
    private final List<Object> zzabR;

    /* JADX INFO: Access modifiers changed from: protected */
    public zzg(zzh zzhVar, Clock clock) {
        zzac.zzC(zzhVar);
        this.zzabP = zzhVar;
        this.zzabR = new ArrayList();
        zze zzeVar = new zze(this, clock);
        zzeVar.zzmR();
        this.zzabQ = zzeVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void zza(zze zzeVar) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void zzd(zze zzeVar) {
        Iterator<Object> it = this.zzabR.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public zzh zzmP() {
        return this.zzabP;
    }

    public zze zzmS() {
        return this.zzabQ;
    }

    public List<zzi> zzmT() {
        return this.zzabQ.zzmJ();
    }

    public zze zzmu() {
        zze zzmH = this.zzabQ.zzmH();
        zzd(zzmH);
        return zzmH;
    }
}
