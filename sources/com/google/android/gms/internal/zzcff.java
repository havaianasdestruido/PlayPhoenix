package com.google.android.gms.internal;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzcff extends zzcfz<zzcff> {
    public int DQ = 0;
    public long DR = 0;
    public int[] Fh = zzcgj.Gv;
    public int[] Fi = zzcgj.Gv;

    public zzcff() {
        this.Gq = -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
    public int computeSerializedSize() {
        int[] iArr;
        int computeSerializedSize = super.computeSerializedSize();
        int i = this.DQ;
        if (i != 0) {
            computeSerializedSize += zzcfy.zzac(1, i);
        }
        long j = this.DR;
        if (j != 0) {
            computeSerializedSize += zzcfy.zzj(2, j);
        }
        int[] iArr2 = this.Fh;
        int i2 = 0;
        if (iArr2 != null && iArr2.length > 0) {
            int i3 = 0;
            int i4 = 0;
            while (true) {
                iArr = this.Fh;
                if (i3 >= iArr.length) {
                    break;
                }
                i4 += zzcfy.zzBC(iArr[i3]);
                i3++;
            }
            computeSerializedSize = computeSerializedSize + i4 + (iArr.length * 1);
        }
        int[] iArr3 = this.Fi;
        if (iArr3 == null || iArr3.length <= 0) {
            return computeSerializedSize;
        }
        int i5 = 0;
        while (true) {
            int[] iArr4 = this.Fi;
            if (i2 >= iArr4.length) {
                return computeSerializedSize + i5 + (iArr4.length * 1);
            }
            i5 += zzcfy.zzBC(iArr4[i2]);
            i2++;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcff) {
            zzcff zzcffVar = (zzcff) obj;
            if (this.DQ == zzcffVar.DQ && this.DR == zzcffVar.DR && zzcge.equals(this.Fh, zzcffVar.Fh) && zzcge.equals(this.Fi, zzcffVar.Fi)) {
                return (this.Gh == null || this.Gh.isEmpty()) ? zzcffVar.Gh == null || zzcffVar.Gh.isEmpty() : this.Gh.equals(zzcffVar.Gh);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        long j = this.DR;
        return ((((((((((getClass().getName().hashCode() + 527) * 31) + this.DQ) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + zzcge.hashCode(this.Fh)) * 31) + zzcge.hashCode(this.Fi)) * 31) + ((this.Gh == null || this.Gh.isEmpty()) ? 0 : this.Gh.hashCode());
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
        int[] iArr = this.Fh;
        int i2 = 0;
        if (iArr != null && iArr.length > 0) {
            int i3 = 0;
            while (true) {
                int[] iArr2 = this.Fh;
                if (i3 >= iArr2.length) {
                    break;
                }
                zzcfyVar.zzaa(3, iArr2[i3]);
                i3++;
            }
        }
        int[] iArr3 = this.Fi;
        if (iArr3 != null && iArr3.length > 0) {
            while (true) {
                int[] iArr4 = this.Fi;
                if (i2 >= iArr4.length) {
                    break;
                }
                zzcfyVar.zzaa(4, iArr4[i2]);
                i2++;
            }
        }
        super.writeTo(zzcfyVar);
    }

    @Override // com.google.android.gms.internal.zzcgg
    /* renamed from: zzaG */
    public zzcff mergeFrom(zzcfx zzcfxVar) throws IOException {
        int zzBw = 0;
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
            } else if (zzamJ == 16) {
                this.DR = zzcfxVar.zzamM();
            } else if (zzamJ != 24) {
                if (zzamJ == 26) {
                    zzBw = zzcfxVar.zzBw(zzcfxVar.zzamS());
                    int position = zzcfxVar.getPosition();
                    int i = 0;
                    while (zzcfxVar.zzamX() > 0) {
                        int zzamN2 = zzcfxVar.zzamN();
                        if (zzamN2 == 0 || zzamN2 == 1 || zzamN2 == 2 || zzamN2 == 3) {
                            i++;
                        }
                    }
                    if (i != 0) {
                        zzcfxVar.zzBy(position);
                        int[] iArr = this.Fh;
                        int length = iArr == null ? 0 : iArr.length;
                        int[] iArr2 = new int[i + length];
                        if (length != 0) {
                            System.arraycopy(this.Fh, 0, iArr2, 0, length);
                        }
                        while (zzcfxVar.zzamX() > 0) {
                            int zzamN3 = zzcfxVar.zzamN();
                            if (zzamN3 == 0 || zzamN3 == 1 || zzamN3 == 2 || zzamN3 == 3) {
                                iArr2[length] = zzamN3;
                                length++;
                            }
                        }
                        this.Fh = iArr2;
                    }
                } else if (zzamJ == 32) {
                    int zzb = zzcgj.zzb(zzcfxVar, 32);
                    int[] iArr3 = new int[zzb];
                    int i2 = 0;
                    for (int i3 = 0; i3 < zzb; i3++) {
                        if (i3 != 0) {
                            zzcfxVar.zzamJ();
                        }
                        int zzamN4 = zzcfxVar.zzamN();
                        if (zzamN4 == 0 || zzamN4 == 1 || zzamN4 == 2) {
                            iArr3[i2] = zzamN4;
                            i2++;
                        }
                    }
                    if (i2 != 0) {
                        int[] iArr4 = this.Fi;
                        int length2 = iArr4 == null ? 0 : iArr4.length;
                        if (length2 == 0 && i2 == zzb) {
                            this.Fi = iArr3;
                        } else {
                            int[] iArr5 = new int[length2 + i2];
                            if (length2 != 0) {
                                System.arraycopy(this.Fi, 0, iArr5, 0, length2);
                            }
                            System.arraycopy(iArr3, 0, iArr5, length2, i2);
                            this.Fi = iArr5;
                        }
                    }
                } else if (zzamJ == 34) {
                    zzBw = zzcfxVar.zzBw(zzcfxVar.zzamS());
                    int position2 = zzcfxVar.getPosition();
                    int i4 = 0;
                    while (zzcfxVar.zzamX() > 0) {
                        int zzamN5 = zzcfxVar.zzamN();
                        if (zzamN5 == 0 || zzamN5 == 1 || zzamN5 == 2) {
                            i4++;
                        }
                    }
                    if (i4 != 0) {
                        zzcfxVar.zzBy(position2);
                        int[] iArr6 = this.Fi;
                        int length3 = iArr6 == null ? 0 : iArr6.length;
                        int[] iArr7 = new int[i4 + length3];
                        if (length3 != 0) {
                            System.arraycopy(this.Fi, 0, iArr7, 0, length3);
                        }
                        while (zzcfxVar.zzamX() > 0) {
                            int zzamN6 = zzcfxVar.zzamN();
                            if (zzamN6 == 0 || zzamN6 == 1 || zzamN6 == 2) {
                                iArr7[length3] = zzamN6;
                                length3++;
                            }
                        }
                        this.Fi = iArr7;
                    }
                } else if (!super.zza(zzcfxVar, zzamJ)) {
                    return this;
                }
                zzcfxVar.zzBx(zzBw);
            } else {
                int zzb2 = zzcgj.zzb(zzcfxVar, 24);
                int[] iArr8 = new int[zzb2];
                int i5 = 0;
                for (int i6 = 0; i6 < zzb2; i6++) {
                    if (i6 != 0) {
                        zzcfxVar.zzamJ();
                    }
                    int zzamN7 = zzcfxVar.zzamN();
                    if (zzamN7 == 0 || zzamN7 == 1 || zzamN7 == 2 || zzamN7 == 3) {
                        iArr8[i5] = zzamN7;
                        i5++;
                    }
                }
                if (i5 != 0) {
                    int[] iArr9 = this.Fh;
                    int length4 = iArr9 == null ? 0 : iArr9.length;
                    if (length4 == 0 && i5 == zzb2) {
                        this.Fh = iArr8;
                    } else {
                        int[] iArr10 = new int[length4 + i5];
                        if (length4 != 0) {
                            System.arraycopy(this.Fh, 0, iArr10, 0, length4);
                        }
                        System.arraycopy(iArr8, 0, iArr10, length4, i5);
                        this.Fh = iArr10;
                    }
                }
            }
        }
    }
}
