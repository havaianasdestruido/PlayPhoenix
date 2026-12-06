package com.google.android.gms.internal;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzcfi extends zzcfz<zzcfi> {
    public int DQ = 0;
    public long DR = 0;
    public int[] ET = zzcgj.Gv;
    public String[] EU = zzcgj.GA;
    public long Fg = 0;
    public String[] Fk = zzcgj.GA;
    public String EX = "";

    public zzcfi() {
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
        int[] iArr2 = this.ET;
        int i2 = 0;
        if (iArr2 != null && iArr2.length > 0) {
            int i3 = 0;
            int i4 = 0;
            while (true) {
                iArr = this.ET;
                if (i3 >= iArr.length) {
                    break;
                }
                i4 += zzcfy.zzBC(iArr[i3]);
                i3++;
            }
            computeSerializedSize = computeSerializedSize + i4 + (iArr.length * 1);
        }
        String[] strArr = this.EU;
        if (strArr != null && strArr.length > 0) {
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            while (true) {
                String[] strArr2 = this.EU;
                if (i5 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i5];
                if (str != null) {
                    i7++;
                    i6 += zzcfy.zzmU(str);
                }
                i5++;
            }
            computeSerializedSize = computeSerializedSize + i6 + (i7 * 1);
        }
        long j2 = this.Fg;
        if (j2 != 0) {
            computeSerializedSize += zzcfy.zzj(5, j2);
        }
        String[] strArr3 = this.Fk;
        if (strArr3 != null && strArr3.length > 0) {
            int i8 = 0;
            int i9 = 0;
            while (true) {
                String[] strArr4 = this.Fk;
                if (i2 >= strArr4.length) {
                    break;
                }
                String str2 = strArr4[i2];
                if (str2 != null) {
                    i9++;
                    i8 += zzcfy.zzmU(str2);
                }
                i2++;
            }
            computeSerializedSize = computeSerializedSize + i8 + (i9 * 1);
        }
        String str3 = this.EX;
        return (str3 == null || str3.equals("")) ? computeSerializedSize : computeSerializedSize + zzcfy.zzv(7, this.EX);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcfi) {
            zzcfi zzcfiVar = (zzcfi) obj;
            if (this.DQ == zzcfiVar.DQ && this.DR == zzcfiVar.DR && zzcge.equals(this.ET, zzcfiVar.ET) && zzcge.equals(this.EU, zzcfiVar.EU) && this.Fg == zzcfiVar.Fg && zzcge.equals(this.Fk, zzcfiVar.Fk)) {
                String str = this.EX;
                if (str == null) {
                    if (zzcfiVar.EX != null) {
                        return false;
                    }
                } else if (!str.equals(zzcfiVar.EX)) {
                    return false;
                }
                return (this.Gh == null || this.Gh.isEmpty()) ? zzcfiVar.Gh == null || zzcfiVar.Gh.isEmpty() : this.Gh.equals(zzcfiVar.Gh);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        long j = this.DR;
        long j2 = this.Fg;
        int hashCode = (((((((((((((getClass().getName().hashCode() + 527) * 31) + this.DQ) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + zzcge.hashCode(this.ET)) * 31) + zzcge.hashCode(this.EU)) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + zzcge.hashCode(this.Fk)) * 31;
        String str = this.EX;
        int i = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        if (this.Gh != null && !this.Gh.isEmpty()) {
            i = this.Gh.hashCode();
        }
        return hashCode2 + i;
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
        int[] iArr = this.ET;
        int i2 = 0;
        if (iArr != null && iArr.length > 0) {
            int i3 = 0;
            while (true) {
                int[] iArr2 = this.ET;
                if (i3 >= iArr2.length) {
                    break;
                }
                zzcfyVar.zzaa(3, iArr2[i3]);
                i3++;
            }
        }
        String[] strArr = this.EU;
        if (strArr != null && strArr.length > 0) {
            int i4 = 0;
            while (true) {
                String[] strArr2 = this.EU;
                if (i4 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i4];
                if (str != null) {
                    zzcfyVar.zzu(4, str);
                }
                i4++;
            }
        }
        long j2 = this.Fg;
        if (j2 != 0) {
            zzcfyVar.zzf(5, j2);
        }
        String[] strArr3 = this.Fk;
        if (strArr3 != null && strArr3.length > 0) {
            while (true) {
                String[] strArr4 = this.Fk;
                if (i2 >= strArr4.length) {
                    break;
                }
                String str2 = strArr4[i2];
                if (str2 != null) {
                    zzcfyVar.zzu(6, str2);
                }
                i2++;
            }
        }
        String str3 = this.EX;
        if (str3 != null && !str3.equals("")) {
            zzcfyVar.zzu(7, this.EX);
        }
        super.writeTo(zzcfyVar);
    }

    @Override // com.google.android.gms.internal.zzcgg
    /* renamed from: zzaJ */
    public zzcfi mergeFrom(zzcfx zzcfxVar) throws IOException {
        while (true) {
            int zzamJ = zzcfxVar.zzamJ();
            if (zzamJ == 0) {
                return this;
            }
            if (zzamJ == 8) {
                int zzamN = zzcfxVar.zzamN();
                if (zzamN == 0 || zzamN == 1 || zzamN == 2 || zzamN == 3 || zzamN == 4) {
                    this.DQ = zzamN;
                }
            } else if (zzamJ == 16) {
                this.DR = zzcfxVar.zzamM();
            } else if (zzamJ == 24) {
                int zzb = zzcgj.zzb(zzcfxVar, 24);
                int[] iArr = this.ET;
                int length = iArr == null ? 0 : iArr.length;
                int i = zzb + length;
                int[] iArr2 = new int[i];
                if (length != 0) {
                    System.arraycopy(this.ET, 0, iArr2, 0, length);
                }
                while (length < i - 1) {
                    iArr2[length] = zzcfxVar.zzamN();
                    zzcfxVar.zzamJ();
                    length++;
                }
                iArr2[length] = zzcfxVar.zzamN();
                this.ET = iArr2;
            } else if (zzamJ == 26) {
                int zzBw = zzcfxVar.zzBw(zzcfxVar.zzamS());
                int position = zzcfxVar.getPosition();
                int i2 = 0;
                while (zzcfxVar.zzamX() > 0) {
                    zzcfxVar.zzamN();
                    i2++;
                }
                zzcfxVar.zzBy(position);
                int[] iArr3 = this.ET;
                int length2 = iArr3 == null ? 0 : iArr3.length;
                int i3 = i2 + length2;
                int[] iArr4 = new int[i3];
                if (length2 != 0) {
                    System.arraycopy(this.ET, 0, iArr4, 0, length2);
                }
                while (length2 < i3) {
                    iArr4[length2] = zzcfxVar.zzamN();
                    length2++;
                }
                this.ET = iArr4;
                zzcfxVar.zzBx(zzBw);
            } else if (zzamJ == 34) {
                int zzb2 = zzcgj.zzb(zzcfxVar, 34);
                String[] strArr = this.EU;
                int length3 = strArr == null ? 0 : strArr.length;
                int i4 = zzb2 + length3;
                String[] strArr2 = new String[i4];
                if (length3 != 0) {
                    System.arraycopy(this.EU, 0, strArr2, 0, length3);
                }
                while (length3 < i4 - 1) {
                    strArr2[length3] = zzcfxVar.readString();
                    zzcfxVar.zzamJ();
                    length3++;
                }
                strArr2[length3] = zzcfxVar.readString();
                this.EU = strArr2;
            } else if (zzamJ == 40) {
                this.Fg = zzcfxVar.zzamM();
            } else if (zzamJ == 50) {
                int zzb3 = zzcgj.zzb(zzcfxVar, 50);
                String[] strArr3 = this.Fk;
                int length4 = strArr3 == null ? 0 : strArr3.length;
                int i5 = zzb3 + length4;
                String[] strArr4 = new String[i5];
                if (length4 != 0) {
                    System.arraycopy(this.Fk, 0, strArr4, 0, length4);
                }
                while (length4 < i5 - 1) {
                    strArr4[length4] = zzcfxVar.readString();
                    zzcfxVar.zzamJ();
                    length4++;
                }
                strArr4[length4] = zzcfxVar.readString();
                this.Fk = strArr4;
            } else if (zzamJ == 58) {
                this.EX = zzcfxVar.readString();
            } else if (!super.zza(zzcfxVar, zzamJ)) {
                return this;
            }
        }
    }
}
