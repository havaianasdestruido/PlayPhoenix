package com.google.android.gms.internal;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzceu extends zzcfz<zzceu> {
    public int DQ = 0;
    public long DR = 0;
    public int DT = 0;
    public int DU = 0;
    public int DV = 0;
    public int DW = 0;
    public int DX = 0;
    public int DY = 0;

    public zzceu() {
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
        int i2 = this.DT;
        if (i2 != 0) {
            computeSerializedSize += zzcfy.zzac(3, i2);
        }
        int i3 = this.DU;
        if (i3 != 0) {
            computeSerializedSize += zzcfy.zzac(4, i3);
        }
        int i4 = this.DV;
        if (i4 != 0) {
            computeSerializedSize += zzcfy.zzac(5, i4);
        }
        int i5 = this.DW;
        if (i5 != 0) {
            computeSerializedSize += zzcfy.zzac(6, i5);
        }
        int i6 = this.DX;
        if (i6 != 0) {
            computeSerializedSize += zzcfy.zzac(7, i6);
        }
        int i7 = this.DY;
        return i7 != 0 ? computeSerializedSize + zzcfy.zzac(8, i7) : computeSerializedSize;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzceu) {
            zzceu zzceuVar = (zzceu) obj;
            if (this.DQ == zzceuVar.DQ && this.DR == zzceuVar.DR && this.DT == zzceuVar.DT && this.DU == zzceuVar.DU && this.DV == zzceuVar.DV && this.DW == zzceuVar.DW && this.DX == zzceuVar.DX && this.DY == zzceuVar.DY) {
                return (this.Gh == null || this.Gh.isEmpty()) ? zzceuVar.Gh == null || zzceuVar.Gh.isEmpty() : this.Gh.equals(zzceuVar.Gh);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        long j = this.DR;
        return ((((((((((((((((((getClass().getName().hashCode() + 527) * 31) + this.DQ) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.DT) * 31) + this.DU) * 31) + this.DV) * 31) + this.DW) * 31) + this.DX) * 31) + this.DY) * 31) + ((this.Gh == null || this.Gh.isEmpty()) ? 0 : this.Gh.hashCode());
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
        int i2 = this.DT;
        if (i2 != 0) {
            zzcfyVar.zzaa(3, i2);
        }
        int i3 = this.DU;
        if (i3 != 0) {
            zzcfyVar.zzaa(4, i3);
        }
        int i4 = this.DV;
        if (i4 != 0) {
            zzcfyVar.zzaa(5, i4);
        }
        int i5 = this.DW;
        if (i5 != 0) {
            zzcfyVar.zzaa(6, i5);
        }
        int i6 = this.DX;
        if (i6 != 0) {
            zzcfyVar.zzaa(7, i6);
        }
        int i7 = this.DY;
        if (i7 != 0) {
            zzcfyVar.zzaa(8, i7);
        }
        super.writeTo(zzcfyVar);
    }

    @Override // com.google.android.gms.internal.zzcgg
    /* renamed from: zzap */
    public zzceu mergeFrom(zzcfx zzcfxVar) throws IOException {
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
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                        this.DQ = zzamN;
                        continue;
                }
            } else if (zzamJ == 16) {
                this.DR = zzcfxVar.zzamM();
            } else if (zzamJ == 24) {
                int zzamN2 = zzcfxVar.zzamN();
                if (zzamN2 == 0 || zzamN2 == 1 || zzamN2 == 2) {
                    this.DT = zzamN2;
                }
            } else if (zzamJ == 32) {
                int zzamN3 = zzcfxVar.zzamN();
                if (zzamN3 == 0 || zzamN3 == 1 || zzamN3 == 2) {
                    this.DU = zzamN3;
                }
            } else if (zzamJ == 40) {
                int zzamN4 = zzcfxVar.zzamN();
                if (zzamN4 == 0 || zzamN4 == 1 || zzamN4 == 2) {
                    this.DV = zzamN4;
                }
            } else if (zzamJ == 48) {
                int zzamN5 = zzcfxVar.zzamN();
                if (zzamN5 == 0 || zzamN5 == 1 || zzamN5 == 2) {
                    this.DW = zzamN5;
                }
            } else if (zzamJ == 56) {
                int zzamN6 = zzcfxVar.zzamN();
                if (zzamN6 == 0 || zzamN6 == 1 || zzamN6 == 2) {
                    this.DX = zzamN6;
                }
            } else if (zzamJ == 64) {
                int zzamN7 = zzcfxVar.zzamN();
                if (zzamN7 == 0 || zzamN7 == 1 || zzamN7 == 2) {
                    this.DY = zzamN7;
                }
            } else if (!super.zza(zzcfxVar, zzamJ)) {
                return this;
            }
        }
    }
}
