package com.google.android.gms.internal;

import com.google.android.gms.common.ConnectionResult;

/* loaded from: classes.dex */
public class zzza extends zzys {
    private zzzl zzaKC;
        public zzza(zzzt zzztVar) {
            super(zzztVar);
        this.zzaMK = null;
        }
    private final com.google.android.gms.common.util.zza<zzyn<?>> zzaMK;

    @Override // com.google.android.gms.internal.zzys, com.google.android.gms.internal.zzzs
    public void onStart() {
        super.onStart();
        if (this.zzaMK.isEmpty()) {
            return;
        }
        this.zzaKC.zza(this);
    }

    @Override // com.google.android.gms.internal.zzys, com.google.android.gms.internal.zzzs
    public void onStop() {
        super.onStop();
        this.zzaKC.zzb(this);
    }

    @Override // com.google.android.gms.internal.zzys
    protected void zza(ConnectionResult connectionResult, int i) {
        this.zzaKC.zza(connectionResult, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.android.gms.common.util.zza<zzyn<?>> zzxN() {
        return this.zzaMK;
    }

    @Override // com.google.android.gms.internal.zzys
    protected void zzxj() {
        this.zzaKC.zzxj();
    }
}
