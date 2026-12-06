package com.google.android.gms.internal;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzcfr extends zzcfz<zzcfr> {
    public int DQ = 0;
    public long DR = 0;
    public float Fv = 0.0f;
    public int EW = 0;

    public zzcfr() {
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
        if (Float.floatToIntBits(this.Fv) != Float.floatToIntBits(0.0f)) {
            computeSerializedSize += zzcfy.zzd(3, this.Fv);
        }
        int i2 = this.EW;
        return i2 != 0 ? computeSerializedSize + zzcfy.zzac(4, i2) : computeSerializedSize;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcfr) {
            zzcfr zzcfrVar = (zzcfr) obj;
            if (this.DQ == zzcfrVar.DQ && this.DR == zzcfrVar.DR && Float.floatToIntBits(this.Fv) == Float.floatToIntBits(zzcfrVar.Fv) && this.EW == zzcfrVar.EW) {
                return (this.Gh == null || this.Gh.isEmpty()) ? zzcfrVar.Gh == null || zzcfrVar.Gh.isEmpty() : this.Gh.equals(zzcfrVar.Gh);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        long j = this.DR;
        return ((((((((((getClass().getName().hashCode() + 527) * 31) + this.DQ) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + Float.floatToIntBits(this.Fv)) * 31) + this.EW) * 31) + ((this.Gh == null || this.Gh.isEmpty()) ? 0 : this.Gh.hashCode());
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
        if (Float.floatToIntBits(this.Fv) != Float.floatToIntBits(0.0f)) {
            zzcfyVar.zzc(3, this.Fv);
        }
        int i2 = this.EW;
        if (i2 != 0) {
            zzcfyVar.zzaa(4, i2);
        }
        super.writeTo(zzcfyVar);
    }

    @Override // com.google.android.gms.internal.zzcgg
    /* renamed from: zzaS */
    public zzcfr mergeFrom(zzcfx zzcfxVar) throws IOException {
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
            } else if (zzamJ == 29) {
                this.Fv = zzcfxVar.readFloat();
            } else if (zzamJ == 32) {
                this.EW = zzcfxVar.zzamN();
            } else if (!super.zza(zzcfxVar, zzamJ)) {
                return this;
            }
        }
    }
}
