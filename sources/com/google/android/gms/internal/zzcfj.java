package com.google.android.gms.internal;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzcfj extends zzcfz<zzcfj> {
    public int DQ = 0;
    public double Fl = 0.0d;
    public double Fm = 0.0d;
    public long DR = 0;
    public int[] Fn = zzcgj.Gv;

    public zzcfj() {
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
        if (Double.doubleToLongBits(this.Fl) != Double.doubleToLongBits(0.0d)) {
            computeSerializedSize += zzcfy.zzb(2, this.Fl);
        }
        if (Double.doubleToLongBits(this.Fm) != Double.doubleToLongBits(0.0d)) {
            computeSerializedSize += zzcfy.zzb(3, this.Fm);
        }
        long j = this.DR;
        if (j != 0) {
            computeSerializedSize += zzcfy.zzj(4, j);
        }
        int[] iArr = this.Fn;
        if (iArr == null || iArr.length <= 0) {
            return computeSerializedSize;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int[] iArr2 = this.Fn;
            if (i2 >= iArr2.length) {
                return computeSerializedSize + i3 + (iArr2.length * 1);
            }
            i3 += zzcfy.zzBC(iArr2[i2]);
            i2++;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcfj) {
            zzcfj zzcfjVar = (zzcfj) obj;
            if (this.DQ == zzcfjVar.DQ && Double.doubleToLongBits(this.Fl) == Double.doubleToLongBits(zzcfjVar.Fl) && Double.doubleToLongBits(this.Fm) == Double.doubleToLongBits(zzcfjVar.Fm) && this.DR == zzcfjVar.DR && zzcge.equals(this.Fn, zzcfjVar.Fn)) {
                return (this.Gh == null || this.Gh.isEmpty()) ? zzcfjVar.Gh == null || zzcfjVar.Gh.isEmpty() : this.Gh.equals(zzcfjVar.Gh);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((getClass().getName().hashCode() + 527) * 31) + this.DQ;
        long doubleToLongBits = Double.doubleToLongBits(this.Fl);
        long doubleToLongBits2 = Double.doubleToLongBits(this.Fm);
        long j = this.DR;
        return (((((((((hashCode * 31) + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)))) * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)))) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + zzcge.hashCode(this.Fn)) * 31) + ((this.Gh == null || this.Gh.isEmpty()) ? 0 : this.Gh.hashCode());
    }

    @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
    public void writeTo(zzcfy zzcfyVar) throws IOException {
        int i = this.DQ;
        if (i != 0) {
            zzcfyVar.zzaa(1, i);
        }
        if (Double.doubleToLongBits(this.Fl) != Double.doubleToLongBits(0.0d)) {
            zzcfyVar.zza(2, this.Fl);
        }
        if (Double.doubleToLongBits(this.Fm) != Double.doubleToLongBits(0.0d)) {
            zzcfyVar.zza(3, this.Fm);
        }
        long j = this.DR;
        if (j != 0) {
            zzcfyVar.zzf(4, j);
        }
        int[] iArr = this.Fn;
        if (iArr != null && iArr.length > 0) {
            int i2 = 0;
            while (true) {
                int[] iArr2 = this.Fn;
                if (i2 >= iArr2.length) {
                    break;
                }
                zzcfyVar.zzaa(5, iArr2[i2]);
                i2++;
            }
        }
        super.writeTo(zzcfyVar);
    }

    @Override // com.google.android.gms.internal.zzcgg
    /* renamed from: zzaK */
    public zzcfj mergeFrom(zzcfx zzcfxVar) throws IOException {
        while (true) {
            int zzamJ = zzcfxVar.zzamJ();
            if (zzamJ == 0) {
                return this;
            }
            if (zzamJ == 8) {
                int zzamN = zzcfxVar.zzamN();
                switch (zzamN) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        this.DQ = zzamN;
                        continue;
                }
            } else if (zzamJ == 17) {
                this.Fl = zzcfxVar.readDouble();
            } else if (zzamJ == 25) {
                this.Fm = zzcfxVar.readDouble();
            } else if (zzamJ == 32) {
                this.DR = zzcfxVar.zzamM();
            } else if (zzamJ == 40) {
                int zzb = zzcgj.zzb(zzcfxVar, 40);
                int[] iArr = new int[zzb];
                int i = 0;
                for (int i2 = 0; i2 < zzb; i2++) {
                    if (i2 != 0) {
                        zzcfxVar.zzamJ();
                    }
                    int zzamN2 = zzcfxVar.zzamN();
                    if (zzamN2 == 0 || zzamN2 == 1 || zzamN2 == 2 || zzamN2 == 3 || zzamN2 == 4) {
                        iArr[i] = zzamN2;
                        i++;
                    }
                }
                if (i != 0) {
                    int[] iArr2 = this.Fn;
                    int length = iArr2 == null ? 0 : iArr2.length;
                    if (length == 0 && i == zzb) {
                        this.Fn = iArr;
                    } else {
                        int[] iArr3 = new int[length + i];
                        if (length != 0) {
                            System.arraycopy(this.Fn, 0, iArr3, 0, length);
                        }
                        System.arraycopy(iArr, 0, iArr3, length, i);
                        this.Fn = iArr3;
                    }
                }
            } else if (zzamJ == 42) {
                int zzBw = zzcfxVar.zzBw(zzcfxVar.zzamS());
                int position = zzcfxVar.getPosition();
                int i3 = 0;
                while (zzcfxVar.zzamX() > 0) {
                    int zzamN3 = zzcfxVar.zzamN();
                    if (zzamN3 == 0 || zzamN3 == 1 || zzamN3 == 2 || zzamN3 == 3 || zzamN3 == 4) {
                        i3++;
                    }
                }
                if (i3 != 0) {
                    zzcfxVar.zzBy(position);
                    int[] iArr4 = this.Fn;
                    int length2 = iArr4 == null ? 0 : iArr4.length;
                    int[] iArr5 = new int[i3 + length2];
                    if (length2 != 0) {
                        System.arraycopy(this.Fn, 0, iArr5, 0, length2);
                    }
                    while (zzcfxVar.zzamX() > 0) {
                        int zzamN4 = zzcfxVar.zzamN();
                        if (zzamN4 == 0 || zzamN4 == 1 || zzamN4 == 2 || zzamN4 == 3 || zzamN4 == 4) {
                            iArr5[length2] = zzamN4;
                            length2++;
                        }
                    }
                    this.Fn = iArr5;
                }
                zzcfxVar.zzBx(zzBw);
            } else if (!super.zza(zzcfxVar, zzamJ)) {
                return this;
            }
        }
    }
}
