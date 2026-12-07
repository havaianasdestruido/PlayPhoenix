package com.google.android.gms.internal;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzcfu extends zzcfz<zzcfu> {
    public zzcfs FE;
    public zzcfw FJ;
    public String FF = "";
    public int[] FG = zzcgj.Gv;
    public int FH = 0;
    public int FI = 0;
    public zzcft[] FK = zzcft.zzamI();

    public zzcfu() {
        this.Gq = -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
    public int computeSerializedSize() {
        int[] iArr;
        int computeSerializedSize = super.computeSerializedSize();
        int[] iArr2 = this.FG;
        int i = 0;
        if (iArr2 != null && iArr2.length > 0) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                iArr = this.FG;
                if (i2 >= iArr.length) {
                    break;
                }
                i3 += zzcfy.zzBC(iArr[i2]);
                i2++;
            }
            computeSerializedSize = computeSerializedSize + i3 + (iArr.length * 1);
        }
        int i4 = this.FH;
        if (i4 != 0) {
            computeSerializedSize += zzcfy.zzac(2, i4);
        }
        int i5 = this.FI;
        if (i5 != 0) {
            computeSerializedSize += zzcfy.zzac(3, i5);
        }
        zzcfw zzcfwVar = this.FJ;
        if (zzcfwVar != null) {
            computeSerializedSize += zzcfy.zzc(4, zzcfwVar);
        }
        zzcfs zzcfsVar = this.FE;
        if (zzcfsVar != null) {
            computeSerializedSize += zzcfy.zzc(5, zzcfsVar);
        }
        String str = this.FF;
        if (str != null && !str.equals("")) {
            computeSerializedSize += zzcfy.zzv(6, this.FF);
        }
        zzcft[] zzcftVarArr = this.FK;
        if (zzcftVarArr != null && zzcftVarArr.length > 0) {
            while (true) {
                zzcft[] zzcftVarArr2 = this.FK;
                if (i >= zzcftVarArr2.length) {
                    break;
                }
                zzcft zzcftVar = zzcftVarArr2[i];
                if (zzcftVar != null) {
                    computeSerializedSize += zzcfy.zzc(7, zzcftVar);
                }
                i++;
            }
        }
        return computeSerializedSize;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcfu) {
            zzcfu zzcfuVar = (zzcfu) obj;
            zzcfs zzcfsVar = this.FE;
            if (zzcfsVar == null) {
                if (zzcfuVar.FE != null) {
                    return false;
                }
            } else if (!zzcfsVar.equals(zzcfuVar.FE)) {
                return false;
            }
            String str = this.FF;
            if (str == null) {
                if (zzcfuVar.FF != null) {
                    return false;
                }
            } else if (!str.equals(zzcfuVar.FF)) {
                return false;
            }
            if (zzcge.equals(this.FG, zzcfuVar.FG) && this.FH == zzcfuVar.FH && this.FI == zzcfuVar.FI) {
                zzcfw zzcfwVar = this.FJ;
                if (zzcfwVar == null) {
                    if (zzcfuVar.FJ != null) {
                        return false;
                    }
                } else if (!zzcfwVar.equals(zzcfuVar.FJ)) {
                    return false;
                }
                if (zzcge.equals(this.FK, zzcfuVar.FK)) {
                    return (this.Gh == null || this.Gh.isEmpty()) ? zzcfuVar.Gh == null || zzcfuVar.Gh.isEmpty() : this.Gh.equals(zzcfuVar.Gh);
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (getClass().getName().hashCode() + 527) * 31;
        zzcfs zzcfsVar = this.FE;
        int i = 0;
        int hashCode2 = (hashCode + (zzcfsVar == null ? 0 : zzcfsVar.hashCode())) * 31;
        String str = this.FF;
        int hashCode3 = (((((((hashCode2 + (str == null ? 0 : str.hashCode())) * 31) + zzcge.hashCode(this.FG)) * 31) + this.FH) * 31) + this.FI) * 31;
        zzcfw zzcfwVar = this.FJ;
        int hashCode4 = (((hashCode3 + (zzcfwVar == null ? 0 : zzcfwVar.hashCode())) * 31) + zzcge.hashCode(this.FK)) * 31;
        if (this.Gh != null && !this.Gh.isEmpty()) {
            i = this.Gh.hashCode();
        }
        return hashCode4 + i;
    }

    @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
    public void writeTo(zzcfy zzcfyVar) throws IOException {
        int[] iArr = this.FG;
        int i = 0;
        if (iArr != null && iArr.length > 0) {
            int i2 = 0;
            while (true) {
                int[] iArr2 = this.FG;
                if (i2 >= iArr2.length) {
                    break;
                }
                zzcfyVar.zzaa(1, iArr2[i2]);
                i2++;
            }
        }
        int i3 = this.FH;
        if (i3 != 0) {
            zzcfyVar.zzaa(2, i3);
        }
        int i4 = this.FI;
        if (i4 != 0) {
            zzcfyVar.zzaa(3, i4);
        }
        zzcfw zzcfwVar = this.FJ;
        if (zzcfwVar != null) {
            zzcfyVar.zza(4, zzcfwVar);
        }
        zzcfs zzcfsVar = this.FE;
        if (zzcfsVar != null) {
            zzcfyVar.zza(5, zzcfsVar);
        }
        String str = this.FF;
        if (str != null && !str.equals("")) {
            zzcfyVar.zzu(6, this.FF);
        }
        zzcft[] zzcftVarArr = this.FK;
        if (zzcftVarArr != null && zzcftVarArr.length > 0) {
            while (true) {
                zzcft[] zzcftVarArr2 = this.FK;
                if (i >= zzcftVarArr2.length) {
                    break;
                }
                zzcft zzcftVar = zzcftVarArr2[i];
                if (zzcftVar != null) {
                    zzcfyVar.zza(7, zzcftVar);
                }
                i++;
            }
        }
        super.writeTo(zzcfyVar);
    }

    @Override // com.google.android.gms.internal.zzcgg
    /* renamed from: zzaW */
    public zzcfu mergeFrom(zzcfx zzcfxVar) throws IOException {
        zzcgg zzcggVar = null;
        while (true) {
            int zzamJ = zzcfxVar.zzamJ();
            if (zzamJ == 0) {
                return this;
            }
            if (zzamJ == 8) {
                int zzb = zzcgj.zzb(zzcfxVar, 8);
                int[] iArr = this.FG;
                int length = iArr == null ? 0 : iArr.length;
                int i = zzb + length;
                int[] iArr2 = new int[i];
                if (length != 0) {
                    System.arraycopy(this.FG, 0, iArr2, 0, length);
                }
                while (length < i - 1) {
                    iArr2[length] = zzcfxVar.zzamN();
                    zzcfxVar.zzamJ();
                    length++;
                }
                iArr2[length] = zzcfxVar.zzamN();
                this.FG = iArr2;
            } else if (zzamJ == 10) {
                int zzBw = zzcfxVar.zzBw(zzcfxVar.zzamS());
                int position = zzcfxVar.getPosition();
                int i2 = 0;
                while (zzcfxVar.zzamX() > 0) {
                    zzcfxVar.zzamN();
                    i2++;
                }
                zzcfxVar.zzBy(position);
                int[] iArr3 = this.FG;
                int length2 = iArr3 == null ? 0 : iArr3.length;
                int i3 = i2 + length2;
                int[] iArr4 = new int[i3];
                if (length2 != 0) {
                    System.arraycopy(this.FG, 0, iArr4, 0, length2);
                }
                while (length2 < i3) {
                    iArr4[length2] = zzcfxVar.zzamN();
                    length2++;
                }
                this.FG = iArr4;
                zzcfxVar.zzBx(zzBw);
            } else if (zzamJ == 16) {
                int zzamN = zzcfxVar.zzamN();
                if (zzamN == 0 || zzamN == 1 || zzamN == 2 || zzamN == 3) {
                    this.FH = zzamN;
                }
            } else if (zzamJ != 24) {
                if (zzamJ == 34) {
                    if (this.FJ == null) {
                        this.FJ = new zzcfw();
                    }
                    zzcggVar = this.FJ;
                } else if (zzamJ == 42) {
                    if (this.FE == null) {
                        this.FE = new zzcfs();
                    }
                    zzcggVar = this.FE;
                } else if (zzamJ == 50) {
                    this.FF = zzcfxVar.readString();
                } else if (zzamJ == 58) {
                    int zzb2 = zzcgj.zzb(zzcfxVar, 58);
                    zzcft[] zzcftVarArr = this.FK;
                    int length3 = zzcftVarArr == null ? 0 : zzcftVarArr.length;
                    int i4 = zzb2 + length3;
                    zzcft[] zzcftVarArr2 = new zzcft[i4];
                    if (length3 != 0) {
                        System.arraycopy(this.FK, 0, zzcftVarArr2, 0, length3);
                    }
                    while (length3 < i4 - 1) {
                        zzcftVarArr2[length3] = new zzcft();
                        zzcfxVar.zza(zzcftVarArr2[length3]);
                        zzcfxVar.zzamJ();
                        length3++;
                    }
                    zzcftVarArr2[length3] = new zzcft();
                    zzcfxVar.zza(zzcftVarArr2[length3]);
                    this.FK = zzcftVarArr2;
                } else if (!super.zza(zzcfxVar, zzamJ)) {
                    return this;
                }
                zzcfxVar.zza(zzcggVar);
            } else {
                int zzamN2 = zzcfxVar.zzamN();
                if (zzamN2 == 0 || zzamN2 == 1 || zzamN2 == 2) {
                    this.FI = zzamN2;
                }
            }
        }
    }
}
