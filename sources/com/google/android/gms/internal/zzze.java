package com.google.android.gms.internal;

import android.os.Bundle;
import android.os.DeadObjectException;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.zzyr;
import com.google.android.gms.internal.zzzj;

/* loaded from: classes.dex */
public class zzze implements zzzi {
    private final zzzj zzaMN;
    private boolean zzaMO = false;

    public zzze(zzzj zzzjVar) {
        this.zzaMN = zzzjVar;
    }

    private <A extends Api.zzb> void zze(zzyr.zza<? extends Result, A> zzaVar) throws DeadObjectException {
        this.zzaMN.zzaMa.zzaNz.zzb(zzaVar);
        Api.zze zzc = this.zzaMN.zzaMa.zzc((Api.zzc<?>) zzaVar.zzwS());
        if (!zzc.isConnected() && this.zzaMN.zzaNI.containsKey(zzaVar.zzwS())) {
            zzaVar.zzP(new Status(17));
            return;
        }
        boolean z = zzc instanceof com.google.android.gms.common.internal.zzal;
        Api.zzg zzgVar = zzc;
        if (z) {
            zzgVar = ((com.google.android.gms.common.internal.zzal) zzc).zzAh();
        }
        zzaVar.zzb((zzyr.zza<? extends Result, A>) zzgVar);
    }

    @Override // com.google.android.gms.internal.zzzi
    public void begin() {
    }

    @Override // com.google.android.gms.internal.zzzi
    public void connect() {
        if (this.zzaMO) {
            this.zzaMO = false;
            this.zzaMN.zza(new zzzj.zza(this) { // from class: com.google.android.gms.internal.zzze.2
                @Override // com.google.android.gms.internal.zzzj.zza
                public void zzxQ() {
                    zzze.this.zzaMN.zzaNM.zzu(null);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.zzzi
    public boolean disconnect() {
        if (this.zzaMO) {
            return false;
        }
        if (!this.zzaMN.zzaMa.zzyc()) {
            this.zzaMN.zzh(null);
            return true;
        }
        this.zzaMO = true;
        for (zzaaq zzaaqVar : this.zzaMN.zzaMa.zzaNy) {
            zzaaqVar.zzyQ();
        }
        return false;
    }

    @Override // com.google.android.gms.internal.zzzi
    public void onConnected(Bundle bundle) {
    }

    @Override // com.google.android.gms.internal.zzzi
    public void onConnectionSuspended(int i) {
        this.zzaMN.zzh(null);
        this.zzaMN.zzaNM.zzf(i, this.zzaMO);
    }

    @Override // com.google.android.gms.internal.zzzi
    public <A extends Api.zzb, R extends Result, T extends zzyr.zza<R, A>> T zza(T t) {
        return (T) zzb(t);
    }

    @Override // com.google.android.gms.internal.zzzi
    public void zza(ConnectionResult connectionResult, Api<?> api, boolean z) {
    }

    @Override // com.google.android.gms.internal.zzzi
    public <A extends Api.zzb, T extends zzyr.zza<? extends Result, A>> T zzb(T t) {
        try {
            zze(t);
        } catch (DeadObjectException e) {
            this.zzaMN.zza(new zzzj.zza(this) { // from class: com.google.android.gms.internal.zzze.1
                @Override // com.google.android.gms.internal.zzzj.zza
                public void zzxQ() {
                    zzze.this.onConnectionSuspended(1);
                }
            });
        }
        return t;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void zzxP() {
        if (this.zzaMO) {
            this.zzaMO = false;
            this.zzaMN.zzaMa.zzaNz.release();
            disconnect();
        }
    }
}
