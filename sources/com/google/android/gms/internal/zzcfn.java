package com.google.android.gms.internal;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzcfn extends zzcfz<zzcfn> {
    public int DQ = 0;
    public long Fp = 0;
    public long Fq = 0;

    public zzcfn() {
        this.Gq = -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        int i = this.DQ;
        if (i != 0) {
            computeSerializedSize += zzcfy.zzac(1, i);
        }
        long j = this.Fp;
        if (j != 0) {
            computeSerializedSize += zzcfy.zzj(3, j);
        }
        long j2 = this.Fq;
        return j2 != 0 ? computeSerializedSize + zzcfy.zzj(4, j2) : computeSerializedSize;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcfn) {
            zzcfn zzcfnVar = (zzcfn) obj;
            if (this.DQ == zzcfnVar.DQ && this.Fp == zzcfnVar.Fp && this.Fq == zzcfnVar.Fq) {
                return (this.Gh == null || this.Gh.isEmpty()) ? zzcfnVar.Gh == null || zzcfnVar.Gh.isEmpty() : this.Gh.equals(zzcfnVar.Gh);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        long j = this.Fp;
        long j2 = this.Fq;
        return ((((((((getClass().getName().hashCode() + 527) * 31) + this.DQ) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((this.Gh == null || this.Gh.isEmpty()) ? 0 : this.Gh.hashCode());
    }

    @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
    public void writeTo(zzcfy zzcfyVar) throws IOException {
        int i = this.DQ;
        if (i != 0) {
            zzcfyVar.zzaa(1, i);
        }
        long j = this.Fp;
        if (j != 0) {
            zzcfyVar.zzf(3, j);
        }
        long j2 = this.Fq;
        if (j2 != 0) {
            zzcfyVar.zzf(4, j2);
        }
        super.writeTo(zzcfyVar);
    }

    @Override // com.google.android.gms.internal.zzcgg
    /* renamed from: zzaO */
    public zzcfn mergeFrom(zzcfx zzcfxVar) throws IOException {
        while (true) {
            int zzamJ = zzcfxVar.zzamJ();
            if (zzamJ == 0) {
                return this;
            }
            if (zzamJ == 8) {
                int zzamN = zzcfxVar.zzamN();
                if (zzamN == 0 || zzamN == 1 || zzamN == 2) {
                    this.DQ = zzamN;
                }
            } else if (zzamJ == 24) {
                this.Fp = zzcfxVar.zzamM();
            } else if (zzamJ == 32) {
                this.Fq = zzcfxVar.zzamM();
            } else if (!super.zza(zzcfxVar, zzamJ)) {
                return this;
            }
        }
    }
}
