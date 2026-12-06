package com.google.android.gms.internal;

import java.io.IOException;

/* loaded from: classes.dex */
public interface zzak {

    /* loaded from: classes.dex */
    public static final class zza extends zzcfz<zza> {
        private static volatile zza[] zzls;
        public String string;
        public int type;
        public zza[] zzlA;
        public int[] zzlB;
        public boolean zzlC;
        public zza[] zzlt;
        public zza[] zzlu;
        public zza[] zzlv;
        public String zzlw;
        public String zzlx;
        public long zzly;
        public boolean zzlz;

        public zza() {
            zzL();
        }

        public static zza[] zzK() {
            if (zzls == null) {
                synchronized (zzcge.Gp) {
                    if (zzls == null) {
                        zzls = new zza[0];
                    }
                }
            }
            return zzls;
        }

        @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
        protected int computeSerializedSize() {
            int[] iArr;
            int computeSerializedSize = super.computeSerializedSize() + zzcfy.zzac(1, this.type);
            String str = this.string;
            if (str != null && !str.equals("")) {
                computeSerializedSize += zzcfy.zzv(2, this.string);
            }
            zza[] zzaVarArr = this.zzlt;
            int i = 0;
            if (zzaVarArr != null && zzaVarArr.length > 0) {
                int i2 = computeSerializedSize;
                int i3 = 0;
                while (true) {
                    zza[] zzaVarArr2 = this.zzlt;
                    if (i3 >= zzaVarArr2.length) {
                        break;
                    }
                    zza zzaVar = zzaVarArr2[i3];
                    if (zzaVar != null) {
                        i2 += zzcfy.zzc(3, zzaVar);
                    }
                    i3++;
                }
                computeSerializedSize = i2;
            }
            zza[] zzaVarArr3 = this.zzlu;
            if (zzaVarArr3 != null && zzaVarArr3.length > 0) {
                int i4 = computeSerializedSize;
                int i5 = 0;
                while (true) {
                    zza[] zzaVarArr4 = this.zzlu;
                    if (i5 >= zzaVarArr4.length) {
                        break;
                    }
                    zza zzaVar2 = zzaVarArr4[i5];
                    if (zzaVar2 != null) {
                        i4 += zzcfy.zzc(4, zzaVar2);
                    }
                    i5++;
                }
                computeSerializedSize = i4;
            }
            zza[] zzaVarArr5 = this.zzlv;
            if (zzaVarArr5 != null && zzaVarArr5.length > 0) {
                int i6 = computeSerializedSize;
                int i7 = 0;
                while (true) {
                    zza[] zzaVarArr6 = this.zzlv;
                    if (i7 >= zzaVarArr6.length) {
                        break;
                    }
                    zza zzaVar3 = zzaVarArr6[i7];
                    if (zzaVar3 != null) {
                        i6 += zzcfy.zzc(5, zzaVar3);
                    }
                    i7++;
                }
                computeSerializedSize = i6;
            }
            String str2 = this.zzlw;
            if (str2 != null && !str2.equals("")) {
                computeSerializedSize += zzcfy.zzv(6, this.zzlw);
            }
            String str3 = this.zzlx;
            if (str3 != null && !str3.equals("")) {
                computeSerializedSize += zzcfy.zzv(7, this.zzlx);
            }
            long j = this.zzly;
            if (j != 0) {
                computeSerializedSize += zzcfy.zzj(8, j);
            }
            boolean z = this.zzlC;
            if (z) {
                computeSerializedSize += zzcfy.zzl(9, z);
            }
            int[] iArr2 = this.zzlB;
            if (iArr2 != null && iArr2.length > 0) {
                int i8 = 0;
                int i9 = 0;
                while (true) {
                    iArr = this.zzlB;
                    if (i8 >= iArr.length) {
                        break;
                    }
                    i9 += zzcfy.zzBC(iArr[i8]);
                    i8++;
                }
                computeSerializedSize = computeSerializedSize + i9 + (iArr.length * 1);
            }
            zza[] zzaVarArr7 = this.zzlA;
            if (zzaVarArr7 != null && zzaVarArr7.length > 0) {
                while (true) {
                    zza[] zzaVarArr8 = this.zzlA;
                    if (i >= zzaVarArr8.length) {
                        break;
                    }
                    zza zzaVar4 = zzaVarArr8[i];
                    if (zzaVar4 != null) {
                        computeSerializedSize += zzcfy.zzc(11, zzaVar4);
                    }
                    i++;
                }
            }
            boolean z2 = this.zzlz;
            return z2 ? computeSerializedSize + zzcfy.zzl(12, z2) : computeSerializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof zza) {
                zza zzaVar = (zza) obj;
                if (this.type != zzaVar.type) {
                    return false;
                }
                String str = this.string;
                if (str == null) {
                    if (zzaVar.string != null) {
                        return false;
                    }
                } else if (!str.equals(zzaVar.string)) {
                    return false;
                }
                if (zzcge.equals(this.zzlt, zzaVar.zzlt) && zzcge.equals(this.zzlu, zzaVar.zzlu) && zzcge.equals(this.zzlv, zzaVar.zzlv)) {
                    String str2 = this.zzlw;
                    if (str2 == null) {
                        if (zzaVar.zzlw != null) {
                            return false;
                        }
                    } else if (!str2.equals(zzaVar.zzlw)) {
                        return false;
                    }
                    String str3 = this.zzlx;
                    if (str3 == null) {
                        if (zzaVar.zzlx != null) {
                            return false;
                        }
                    } else if (!str3.equals(zzaVar.zzlx)) {
                        return false;
                    }
                    if (this.zzly == zzaVar.zzly && this.zzlz == zzaVar.zzlz && zzcge.equals(this.zzlA, zzaVar.zzlA) && zzcge.equals(this.zzlB, zzaVar.zzlB) && this.zzlC == zzaVar.zzlC) {
                        return (this.Gh == null || this.Gh.isEmpty()) ? zzaVar.Gh == null || zzaVar.Gh.isEmpty() : this.Gh.equals(zzaVar.Gh);
                    }
                    return false;
                }
                return false;
            }
            return false;
        }

        public int hashCode() {
            int hashCode = (((getClass().getName().hashCode() + 527) * 31) + this.type) * 31;
            String str = this.string;
            int i = 0;
            int hashCode2 = (((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + zzcge.hashCode(this.zzlt)) * 31) + zzcge.hashCode(this.zzlu)) * 31) + zzcge.hashCode(this.zzlv)) * 31;
            String str2 = this.zzlw;
            int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.zzlx;
            int hashCode4 = str3 == null ? 0 : str3.hashCode();
            long j = this.zzly;
            int hashCode5 = (((((((((((hashCode3 + hashCode4) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.zzlz ? 1231 : 1237)) * 31) + zzcge.hashCode(this.zzlA)) * 31) + zzcge.hashCode(this.zzlB)) * 31) + (this.zzlC ? 1231 : 1237)) * 31;
            if (this.Gh != null && !this.Gh.isEmpty()) {
                i = this.Gh.hashCode();
            }
            return hashCode5 + i;
        }

        @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
        public void writeTo(zzcfy zzcfyVar) throws IOException {
            zzcfyVar.zzaa(1, this.type);
            String str = this.string;
            if (str != null && !str.equals("")) {
                zzcfyVar.zzu(2, this.string);
            }
            zza[] zzaVarArr = this.zzlt;
            int i = 0;
            if (zzaVarArr != null && zzaVarArr.length > 0) {
                int i2 = 0;
                while (true) {
                    zza[] zzaVarArr2 = this.zzlt;
                    if (i2 >= zzaVarArr2.length) {
                        break;
                    }
                    zza zzaVar = zzaVarArr2[i2];
                    if (zzaVar != null) {
                        zzcfyVar.zza(3, zzaVar);
                    }
                    i2++;
                }
            }
            zza[] zzaVarArr3 = this.zzlu;
            if (zzaVarArr3 != null && zzaVarArr3.length > 0) {
                int i3 = 0;
                while (true) {
                    zza[] zzaVarArr4 = this.zzlu;
                    if (i3 >= zzaVarArr4.length) {
                        break;
                    }
                    zza zzaVar2 = zzaVarArr4[i3];
                    if (zzaVar2 != null) {
                        zzcfyVar.zza(4, zzaVar2);
                    }
                    i3++;
                }
            }
            zza[] zzaVarArr5 = this.zzlv;
            if (zzaVarArr5 != null && zzaVarArr5.length > 0) {
                int i4 = 0;
                while (true) {
                    zza[] zzaVarArr6 = this.zzlv;
                    if (i4 >= zzaVarArr6.length) {
                        break;
                    }
                    zza zzaVar3 = zzaVarArr6[i4];
                    if (zzaVar3 != null) {
                        zzcfyVar.zza(5, zzaVar3);
                    }
                    i4++;
                }
            }
            String str2 = this.zzlw;
            if (str2 != null && !str2.equals("")) {
                zzcfyVar.zzu(6, this.zzlw);
            }
            String str3 = this.zzlx;
            if (str3 != null && !str3.equals("")) {
                zzcfyVar.zzu(7, this.zzlx);
            }
            long j = this.zzly;
            if (j != 0) {
                zzcfyVar.zzf(8, j);
            }
            boolean z = this.zzlC;
            if (z) {
                zzcfyVar.zzk(9, z);
            }
            int[] iArr = this.zzlB;
            if (iArr != null && iArr.length > 0) {
                int i5 = 0;
                while (true) {
                    int[] iArr2 = this.zzlB;
                    if (i5 >= iArr2.length) {
                        break;
                    }
                    zzcfyVar.zzaa(10, iArr2[i5]);
                    i5++;
                }
            }
            zza[] zzaVarArr7 = this.zzlA;
            if (zzaVarArr7 != null && zzaVarArr7.length > 0) {
                while (true) {
                    zza[] zzaVarArr8 = this.zzlA;
                    if (i >= zzaVarArr8.length) {
                        break;
                    }
                    zza zzaVar4 = zzaVarArr8[i];
                    if (zzaVar4 != null) {
                        zzcfyVar.zza(11, zzaVar4);
                    }
                    i++;
                }
            }
            boolean z2 = this.zzlz;
            if (z2) {
                zzcfyVar.zzk(12, z2);
            }
            super.writeTo(zzcfyVar);
        }

        public zza zzL() {
            this.type = 1;
            this.string = "";
            this.zzlt = zzK();
            this.zzlu = zzK();
            this.zzlv = zzK();
            this.zzlw = "";
            this.zzlx = "";
            this.zzly = 0L;
            this.zzlz = false;
            this.zzlA = zzK();
            this.zzlB = zzcgj.Gv;
            this.zzlC = false;
            this.Gh = null;
            this.Gq = -1;
            return this;
        }

        @Override // com.google.android.gms.internal.zzcgg
        /* renamed from: zzw */
        public zza mergeFrom(zzcfx zzcfxVar) throws IOException {
            while (true) {
                int zzamJ = zzcfxVar.zzamJ();
                switch (zzamJ) {
                    case 0:
                        return this;
                    case 8:
                        int zzamN = zzcfxVar.zzamN();
                        switch (zzamN) {
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                                this.type = zzamN;
                                continue;
                        }
                    case 18:
                        this.string = zzcfxVar.readString();
                        break;
                    case 26:
                        int zzb = zzcgj.zzb(zzcfxVar, 26);
                        zza[] zzaVarArr = this.zzlt;
                        int length = zzaVarArr == null ? 0 : zzaVarArr.length;
                        int i = zzb + length;
                        zza[] zzaVarArr2 = new zza[i];
                        if (length != 0) {
                            System.arraycopy(this.zzlt, 0, zzaVarArr2, 0, length);
                        }
                        while (length < i - 1) {
                            zzaVarArr2[length] = new zza();
                            zzcfxVar.zza(zzaVarArr2[length]);
                            zzcfxVar.zzamJ();
                            length++;
                        }
                        zzaVarArr2[length] = new zza();
                        zzcfxVar.zza(zzaVarArr2[length]);
                        this.zzlt = zzaVarArr2;
                        break;
                    case 34:
                        int zzb2 = zzcgj.zzb(zzcfxVar, 34);
                        zza[] zzaVarArr3 = this.zzlu;
                        int length2 = zzaVarArr3 == null ? 0 : zzaVarArr3.length;
                        int i2 = zzb2 + length2;
                        zza[] zzaVarArr4 = new zza[i2];
                        if (length2 != 0) {
                            System.arraycopy(this.zzlu, 0, zzaVarArr4, 0, length2);
                        }
                        while (length2 < i2 - 1) {
                            zzaVarArr4[length2] = new zza();
                            zzcfxVar.zza(zzaVarArr4[length2]);
                            zzcfxVar.zzamJ();
                            length2++;
                        }
                        zzaVarArr4[length2] = new zza();
                        zzcfxVar.zza(zzaVarArr4[length2]);
                        this.zzlu = zzaVarArr4;
                        break;
                    case 42:
                        int zzb3 = zzcgj.zzb(zzcfxVar, 42);
                        zza[] zzaVarArr5 = this.zzlv;
                        int length3 = zzaVarArr5 == null ? 0 : zzaVarArr5.length;
                        int i3 = zzb3 + length3;
                        zza[] zzaVarArr6 = new zza[i3];
                        if (length3 != 0) {
                            System.arraycopy(this.zzlv, 0, zzaVarArr6, 0, length3);
                        }
                        while (length3 < i3 - 1) {
                            zzaVarArr6[length3] = new zza();
                            zzcfxVar.zza(zzaVarArr6[length3]);
                            zzcfxVar.zzamJ();
                            length3++;
                        }
                        zzaVarArr6[length3] = new zza();
                        zzcfxVar.zza(zzaVarArr6[length3]);
                        this.zzlv = zzaVarArr6;
                        break;
                    case 50:
                        this.zzlw = zzcfxVar.readString();
                        break;
                    case 58:
                        this.zzlx = zzcfxVar.readString();
                        break;
                    case 64:
                        this.zzly = zzcfxVar.zzamM();
                        break;
                    case 72:
                        this.zzlC = zzcfxVar.zzamP();
                        break;
                    case 80:
                        int zzb4 = zzcgj.zzb(zzcfxVar, 80);
                        int[] iArr = new int[zzb4];
                        int i4 = 0;
                        for (int i5 = 0; i5 < zzb4; i5++) {
                            if (i5 != 0) {
                                zzcfxVar.zzamJ();
                            }
                            int zzamN2 = zzcfxVar.zzamN();
                            switch (zzamN2) {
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
                                    iArr[i4] = zzamN2;
                                    i4++;
                                    break;
                            }
                        }
                        if (i4 == 0) {
                            break;
                        } else {
                            int[] iArr2 = this.zzlB;
                            int length4 = iArr2 == null ? 0 : iArr2.length;
                            if (length4 != 0 || i4 != zzb4) {
                                int[] iArr3 = new int[length4 + i4];
                                if (length4 != 0) {
                                    System.arraycopy(this.zzlB, 0, iArr3, 0, length4);
                                }
                                System.arraycopy(iArr, 0, iArr3, length4, i4);
                                this.zzlB = iArr3;
                                break;
                            } else {
                                this.zzlB = iArr;
                                break;
                            }
                        }
                    case 82:
                        int zzBw = zzcfxVar.zzBw(zzcfxVar.zzamS());
                        int position = zzcfxVar.getPosition();
                        int i6 = 0;
                        while (zzcfxVar.zzamX() > 0) {
                            switch (zzcfxVar.zzamN()) {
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
                                    i6++;
                                    break;
                            }
                        }
                        if (i6 != 0) {
                            zzcfxVar.zzBy(position);
                            int[] iArr4 = this.zzlB;
                            int length5 = iArr4 == null ? 0 : iArr4.length;
                            int[] iArr5 = new int[i6 + length5];
                            if (length5 != 0) {
                                System.arraycopy(this.zzlB, 0, iArr5, 0, length5);
                            }
                            while (zzcfxVar.zzamX() > 0) {
                                int zzamN3 = zzcfxVar.zzamN();
                                switch (zzamN3) {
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
                                        iArr5[length5] = zzamN3;
                                        length5++;
                                        break;
                                }
                            }
                            this.zzlB = iArr5;
                        }
                        zzcfxVar.zzBx(zzBw);
                        break;
                    case 90:
                        int zzb5 = zzcgj.zzb(zzcfxVar, 90);
                        zza[] zzaVarArr7 = this.zzlA;
                        int length6 = zzaVarArr7 == null ? 0 : zzaVarArr7.length;
                        int i7 = zzb5 + length6;
                        zza[] zzaVarArr8 = new zza[i7];
                        if (length6 != 0) {
                            System.arraycopy(this.zzlA, 0, zzaVarArr8, 0, length6);
                        }
                        while (length6 < i7 - 1) {
                            zzaVarArr8[length6] = new zza();
                            zzcfxVar.zza(zzaVarArr8[length6]);
                            zzcfxVar.zzamJ();
                            length6++;
                        }
                        zzaVarArr8[length6] = new zza();
                        zzcfxVar.zza(zzaVarArr8[length6]);
                        this.zzlA = zzaVarArr8;
                        break;
                    case 96:
                        this.zzlz = zzcfxVar.zzamP();
                        break;
                    default:
                        if (super.zza(zzcfxVar, zzamJ)) {
                            break;
                        } else {
                            return this;
                        }
                }
            }
        }
    }
}
