package com.google.android.gms.internal;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzcfl extends zzcfz<zzcfl> {
    public int DQ = 0;
    public long DR = 0;
    public int Fo = 0;

    public zzcfl() {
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
        long j = this.DR;
        if (j != 0) {
            computeSerializedSize += zzcfy.zzj(2, j);
        }
        int i2 = this.Fo;
        return i2 != 0 ? computeSerializedSize + zzcfy.zzac(3, i2) : computeSerializedSize;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcfl) {
            zzcfl zzcflVar = (zzcfl) obj;
            if (this.DQ == zzcflVar.DQ && this.DR == zzcflVar.DR && this.Fo == zzcflVar.Fo) {
                return (this.Gh == null || this.Gh.isEmpty()) ? zzcflVar.Gh == null || zzcflVar.Gh.isEmpty() : this.Gh.equals(zzcflVar.Gh);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        long j = this.DR;
        return ((((((((getClass().getName().hashCode() + 527) * 31) + this.DQ) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.Fo) * 31) + ((this.Gh == null || this.Gh.isEmpty()) ? 0 : this.Gh.hashCode());
    }

    @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
    public void writeTo(zzcfy zzcfyVar) throws IOException {
        int i = this.DQ;
        if (i != 0) {
            zzcfyVar.zzaa(1, i);
        }
        long j = this.DR;
        if (j != 0) {
            zzcfyVar.zzf(2, j);
        }
        int i2 = this.Fo;
        if (i2 != 0) {
            zzcfyVar.zzaa(3, i2);
        }
        super.writeTo(zzcfyVar);
    }

    @Override // com.google.android.gms.internal.zzcgg
    /* renamed from: zzaM */
    public zzcfl mergeFrom(zzcfx zzcfxVar) throws IOException {
        while (true) {
            int zzamJ = zzcfxVar.zzamJ();
            if (zzamJ == 0) {
                return this;
            }
            if (zzamJ == 8) {
                int zzamN = zzcfxVar.zzamN();
                if (zzamN == 0 || zzamN == 1 || zzamN == 2 || zzamN == 3) {
                    this.DQ = zzamN;
                }
            } else if (zzamJ == 16) {
                this.DR = zzcfxVar.zzamM();
            } else if (zzamJ == 24) {
                int zzamN2 = zzcfxVar.zzamN();
                if (zzamN2 == 0 || zzamN2 == 1 || zzamN2 == 2) {
                    this.Fo = zzamN2;
                }
            } else if (!super.zza(zzcfxVar, zzamJ)) {
                return this;
            }
        }
    }
}
