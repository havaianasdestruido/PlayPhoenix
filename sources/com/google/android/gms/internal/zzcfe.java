package com.google.android.gms.internal;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzcfe extends zzcfz<zzcfe> {
    public int DQ = 0;
    public int Fb = 0;
    public long DR = 0;
    public int Fc = 0;
    public int Fd = 0;
    public double Fe = 0.0d;
    public double Ff = 0.0d;
    public long Fg = 0;

    public zzcfe() {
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
        int i2 = this.Fb;
        if (i2 != 0) {
            computeSerializedSize += zzcfy.zzac(2, i2);
        }
        long j = this.DR;
        if (j != 0) {
            computeSerializedSize += zzcfy.zzj(3, j);
        }
        int i3 = this.Fc;
        if (i3 != 0) {
            computeSerializedSize += zzcfy.zzac(4, i3);
        }
        int i4 = this.Fd;
        if (i4 != 0) {
            computeSerializedSize += zzcfy.zzac(5, i4);
        }
        if (Double.doubleToLongBits(this.Fe) != Double.doubleToLongBits(0.0d)) {
            computeSerializedSize += zzcfy.zzb(6, this.Fe);
        }
        if (Double.doubleToLongBits(this.Ff) != Double.doubleToLongBits(0.0d)) {
            computeSerializedSize += zzcfy.zzb(7, this.Ff);
        }
        long j2 = this.Fg;
        return j2 != 0 ? computeSerializedSize + zzcfy.zzj(8, j2) : computeSerializedSize;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcfe) {
            zzcfe zzcfeVar = (zzcfe) obj;
            if (this.DQ == zzcfeVar.DQ && this.Fb == zzcfeVar.Fb && this.DR == zzcfeVar.DR && this.Fc == zzcfeVar.Fc && this.Fd == zzcfeVar.Fd && Double.doubleToLongBits(this.Fe) == Double.doubleToLongBits(zzcfeVar.Fe) && Double.doubleToLongBits(this.Ff) == Double.doubleToLongBits(zzcfeVar.Ff) && this.Fg == zzcfeVar.Fg) {
                return (this.Gh == null || this.Gh.isEmpty()) ? zzcfeVar.Gh == null || zzcfeVar.Gh.isEmpty() : this.Gh.equals(zzcfeVar.Gh);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        long j = this.DR;
        int hashCode = ((((((((((getClass().getName().hashCode() + 527) * 31) + this.DQ) * 31) + this.Fb) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.Fc) * 31) + this.Fd;
        long doubleToLongBits = Double.doubleToLongBits(this.Fe);
        long doubleToLongBits2 = Double.doubleToLongBits(this.Ff);
        long j2 = this.Fg;
        return (((((((hashCode * 31) + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)))) * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((this.Gh == null || this.Gh.isEmpty()) ? 0 : this.Gh.hashCode());
    }

    @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
    public void writeTo(zzcfy zzcfyVar) throws IOException {
        int i = this.DQ;
        if (i != 0) {
            zzcfyVar.zzaa(1, i);
        }
        int i2 = this.Fb;
        if (i2 != 0) {
            zzcfyVar.zzaa(2, i2);
        }
        long j = this.DR;
        if (j != 0) {
            zzcfyVar.zzf(3, j);
        }
        int i3 = this.Fc;
        if (i3 != 0) {
            zzcfyVar.zzaa(4, i3);
        }
        int i4 = this.Fd;
        if (i4 != 0) {
            zzcfyVar.zzaa(5, i4);
        }
        if (Double.doubleToLongBits(this.Fe) != Double.doubleToLongBits(0.0d)) {
            zzcfyVar.zza(6, this.Fe);
        }
        if (Double.doubleToLongBits(this.Ff) != Double.doubleToLongBits(0.0d)) {
            zzcfyVar.zza(7, this.Ff);
        }
        long j2 = this.Fg;
        if (j2 != 0) {
            zzcfyVar.zzf(8, j2);
        }
        super.writeTo(zzcfyVar);
    }

    @Override // com.google.android.gms.internal.zzcgg
    /* renamed from: zzaF */
    public zzcfe mergeFrom(zzcfx zzcfxVar) throws IOException {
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
                int zzamN2 = zzcfxVar.zzamN();
                if (zzamN2 == 0 || zzamN2 == 1) {
                    this.Fb = zzamN2;
                }
            } else if (zzamJ == 24) {
                this.DR = zzcfxVar.zzamM();
            } else if (zzamJ == 32) {
                this.Fc = zzcfxVar.zzamN();
            } else if (zzamJ == 40) {
                this.Fd = zzcfxVar.zzamN();
            } else if (zzamJ == 49) {
                this.Fe = zzcfxVar.readDouble();
            } else if (zzamJ == 57) {
                this.Ff = zzcfxVar.readDouble();
            } else if (zzamJ == 64) {
                this.Fg = zzcfxVar.zzamM();
            } else if (!super.zza(zzcfxVar, zzamJ)) {
                return this;
            }
        }
    }
}
