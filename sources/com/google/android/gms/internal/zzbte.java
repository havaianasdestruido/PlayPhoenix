package com.google.android.gms.internal;

import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzbte extends zzcfz<zzbte> {
    public zza[] eW;

    /* loaded from: classes.dex */
    public static final class zza extends zzcfz<zza> {
        private static volatile zza[] eX;
        public C0066zza eY;
        public String name;

        /* renamed from: com.google.android.gms.internal.zzbte$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0066zza extends zzcfz<C0066zza> {
            private static volatile C0066zza[] eZ;
            public C0067zza fa;
            public int type;

            /* renamed from: com.google.android.gms.internal.zzbte$zza$zza$zza  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            public static final class C0067zza extends zzcfz<C0067zza> {
                public byte[] fb;
                public String fc;
                public double fd;
                public float fe;
                public long ff;
                public int fg;
                public int fh;
                public boolean fi;
                public zza[] fj;
                public C0066zza[] fk;
                public String[] fl;
                public long[] fm;
                public float[] fn;
                public long fo;

                public C0067zza() {
                    zzacv();
                }

                @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
                protected int computeSerializedSize() {
                    long[] jArr;
                    int computeSerializedSize = super.computeSerializedSize();
                    if (!Arrays.equals(this.fb, zzcgj.GC)) {
                        computeSerializedSize += zzcfy.zzc(1, this.fb);
                    }
                    String str = this.fc;
                    if (str != null && !str.equals("")) {
                        computeSerializedSize += zzcfy.zzv(2, this.fc);
                    }
                    if (Double.doubleToLongBits(this.fd) != Double.doubleToLongBits(0.0d)) {
                        computeSerializedSize += zzcfy.zzb(3, this.fd);
                    }
                    if (Float.floatToIntBits(this.fe) != Float.floatToIntBits(0.0f)) {
                        computeSerializedSize += zzcfy.zzd(4, this.fe);
                    }
                    long j = this.ff;
                    if (j != 0) {
                        computeSerializedSize += zzcfy.zzj(5, j);
                    }
                    int i = this.fg;
                    if (i != 0) {
                        computeSerializedSize += zzcfy.zzac(6, i);
                    }
                    int i2 = this.fh;
                    if (i2 != 0) {
                        computeSerializedSize += zzcfy.zzad(7, i2);
                    }
                    boolean z = this.fi;
                    if (z) {
                        computeSerializedSize += zzcfy.zzl(8, z);
                    }
                    zza[] zzaVarArr = this.fj;
                    int i3 = 0;
                    if (zzaVarArr != null && zzaVarArr.length > 0) {
                        int i4 = computeSerializedSize;
                        int i5 = 0;
                        while (true) {
                            zza[] zzaVarArr2 = this.fj;
                            if (i5 >= zzaVarArr2.length) {
                                break;
                            }
                            zza zzaVar = zzaVarArr2[i5];
                            if (zzaVar != null) {
                                i4 += zzcfy.zzc(9, zzaVar);
                            }
                            i5++;
                        }
                        computeSerializedSize = i4;
                    }
                    C0066zza[] c0066zzaArr = this.fk;
                    if (c0066zzaArr != null && c0066zzaArr.length > 0) {
                        int i6 = computeSerializedSize;
                        int i7 = 0;
                        while (true) {
                            C0066zza[] c0066zzaArr2 = this.fk;
                            if (i7 >= c0066zzaArr2.length) {
                                break;
                            }
                            C0066zza c0066zza = c0066zzaArr2[i7];
                            if (c0066zza != null) {
                                i6 += zzcfy.zzc(10, c0066zza);
                            }
                            i7++;
                        }
                        computeSerializedSize = i6;
                    }
                    String[] strArr = this.fl;
                    if (strArr != null && strArr.length > 0) {
                        int i8 = 0;
                        int i9 = 0;
                        int i10 = 0;
                        while (true) {
                            String[] strArr2 = this.fl;
                            if (i8 >= strArr2.length) {
                                break;
                            }
                            String str2 = strArr2[i8];
                            if (str2 != null) {
                                i10++;
                                i9 += zzcfy.zzmU(str2);
                            }
                            i8++;
                        }
                        computeSerializedSize = computeSerializedSize + i9 + (i10 * 1);
                    }
                    long[] jArr2 = this.fm;
                    if (jArr2 != null && jArr2.length > 0) {
                        int i11 = 0;
                        while (true) {
                            jArr = this.fm;
                            if (i3 >= jArr.length) {
                                break;
                            }
                            i11 += zzcfy.zzbw(jArr[i3]);
                            i3++;
                        }
                        computeSerializedSize = computeSerializedSize + i11 + (jArr.length * 1);
                    }
                    long j2 = this.fo;
                    if (j2 != 0) {
                        computeSerializedSize += zzcfy.zzj(13, j2);
                    }
                    float[] fArr = this.fn;
                    return (fArr == null || fArr.length <= 0) ? computeSerializedSize : computeSerializedSize + (fArr.length * 4) + (fArr.length * 1);
                }

                public boolean equals(Object obj) {
                    if (obj == this) {
                        return true;
                    }
                    if (obj instanceof C0067zza) {
                        C0067zza c0067zza = (C0067zza) obj;
                        if (Arrays.equals(this.fb, c0067zza.fb)) {
                            String str = this.fc;
                            if (str == null) {
                                if (c0067zza.fc != null) {
                                    return false;
                                }
                            } else if (!str.equals(c0067zza.fc)) {
                                return false;
                            }
                            if (Double.doubleToLongBits(this.fd) == Double.doubleToLongBits(c0067zza.fd) && Float.floatToIntBits(this.fe) == Float.floatToIntBits(c0067zza.fe) && this.ff == c0067zza.ff && this.fg == c0067zza.fg && this.fh == c0067zza.fh && this.fi == c0067zza.fi && zzcge.equals(this.fj, c0067zza.fj) && zzcge.equals(this.fk, c0067zza.fk) && zzcge.equals(this.fl, c0067zza.fl) && zzcge.equals(this.fm, c0067zza.fm) && zzcge.equals(this.fn, c0067zza.fn) && this.fo == c0067zza.fo) {
                                return (this.Gh == null || this.Gh.isEmpty()) ? c0067zza.Gh == null || c0067zza.Gh.isEmpty() : this.Gh.equals(c0067zza.Gh);
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }

                public int hashCode() {
                    int hashCode = (((getClass().getName().hashCode() + 527) * 31) + Arrays.hashCode(this.fb)) * 31;
                    String str = this.fc;
                    int i = 0;
                    int hashCode2 = str == null ? 0 : str.hashCode();
                    long doubleToLongBits = Double.doubleToLongBits(this.fd);
                    long j = this.ff;
                    int floatToIntBits = (((((((((((hashCode + hashCode2) * 31) + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)))) * 31) + Float.floatToIntBits(this.fe)) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.fg) * 31) + this.fh) * 31;
                    int i2 = this.fi ? 1231 : 1237;
                    long j2 = this.fo;
                    int hashCode3 = (((((((((((((floatToIntBits + i2) * 31) + zzcge.hashCode(this.fj)) * 31) + zzcge.hashCode(this.fk)) * 31) + zzcge.hashCode(this.fl)) * 31) + zzcge.hashCode(this.fm)) * 31) + zzcge.hashCode(this.fn)) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
                    if (this.Gh != null && !this.Gh.isEmpty()) {
                        i = this.Gh.hashCode();
                    }
                    return hashCode3 + i;
                }

                @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
                public void writeTo(zzcfy zzcfyVar) throws IOException {
                    if (!Arrays.equals(this.fb, zzcgj.GC)) {
                        zzcfyVar.zzb(1, this.fb);
                    }
                    String str = this.fc;
                    if (str != null && !str.equals("")) {
                        zzcfyVar.zzu(2, this.fc);
                    }
                    if (Double.doubleToLongBits(this.fd) != Double.doubleToLongBits(0.0d)) {
                        zzcfyVar.zza(3, this.fd);
                    }
                    if (Float.floatToIntBits(this.fe) != Float.floatToIntBits(0.0f)) {
                        zzcfyVar.zzc(4, this.fe);
                    }
                    long j = this.ff;
                    if (j != 0) {
                        zzcfyVar.zzf(5, j);
                    }
                    int i = this.fg;
                    if (i != 0) {
                        zzcfyVar.zzaa(6, i);
                    }
                    int i2 = this.fh;
                    if (i2 != 0) {
                        zzcfyVar.zzab(7, i2);
                    }
                    boolean z = this.fi;
                    if (z) {
                        zzcfyVar.zzk(8, z);
                    }
                    zza[] zzaVarArr = this.fj;
                    int i3 = 0;
                    if (zzaVarArr != null && zzaVarArr.length > 0) {
                        int i4 = 0;
                        while (true) {
                            zza[] zzaVarArr2 = this.fj;
                            if (i4 >= zzaVarArr2.length) {
                                break;
                            }
                            zza zzaVar = zzaVarArr2[i4];
                            if (zzaVar != null) {
                                zzcfyVar.zza(9, zzaVar);
                            }
                            i4++;
                        }
                    }
                    C0066zza[] c0066zzaArr = this.fk;
                    if (c0066zzaArr != null && c0066zzaArr.length > 0) {
                        int i5 = 0;
                        while (true) {
                            C0066zza[] c0066zzaArr2 = this.fk;
                            if (i5 >= c0066zzaArr2.length) {
                                break;
                            }
                            C0066zza c0066zza = c0066zzaArr2[i5];
                            if (c0066zza != null) {
                                zzcfyVar.zza(10, c0066zza);
                            }
                            i5++;
                        }
                    }
                    String[] strArr = this.fl;
                    if (strArr != null && strArr.length > 0) {
                        int i6 = 0;
                        while (true) {
                            String[] strArr2 = this.fl;
                            if (i6 >= strArr2.length) {
                                break;
                            }
                            String str2 = strArr2[i6];
                            if (str2 != null) {
                                zzcfyVar.zzu(11, str2);
                            }
                            i6++;
                        }
                    }
                    long[] jArr = this.fm;
                    if (jArr != null && jArr.length > 0) {
                        int i7 = 0;
                        while (true) {
                            long[] jArr2 = this.fm;
                            if (i7 >= jArr2.length) {
                                break;
                            }
                            zzcfyVar.zzf(12, jArr2[i7]);
                            i7++;
                        }
                    }
                    long j2 = this.fo;
                    if (j2 != 0) {
                        zzcfyVar.zzf(13, j2);
                    }
                    float[] fArr = this.fn;
                    if (fArr != null && fArr.length > 0) {
                        while (true) {
                            float[] fArr2 = this.fn;
                            if (i3 >= fArr2.length) {
                                break;
                            }
                            zzcfyVar.zzc(14, fArr2[i3]);
                            i3++;
                        }
                    }
                    super.writeTo(zzcfyVar);
                }

                public C0067zza zzacv() {
                    this.fb = zzcgj.GC;
                    this.fc = "";
                    this.fd = 0.0d;
                    this.fe = 0.0f;
                    this.ff = 0L;
                    this.fg = 0;
                    this.fh = 0;
                    this.fi = false;
                    this.fj = zza.zzacr();
                    this.fk = C0066zza.zzact();
                    this.fl = zzcgj.GA;
                    this.fm = zzcgj.Gw;
                    this.fn = zzcgj.Gx;
                    this.fo = 0L;
                    this.Gh = null;
                    this.Gq = -1;
                    return this;
                }

                @Override // com.google.android.gms.internal.zzcgg
                /* renamed from: zzad */
                public C0067zza mergeFrom(zzcfx zzcfxVar) throws IOException {
                    while (true) {
                        int zzamJ = zzcfxVar.zzamJ();
                        switch (zzamJ) {
                            case 0:
                                return this;
                            case 10:
                                this.fb = zzcfxVar.readBytes();
                                break;
                            case 18:
                                this.fc = zzcfxVar.readString();
                                break;
                            case 25:
                                this.fd = zzcfxVar.readDouble();
                                break;
                            case 37:
                                this.fe = zzcfxVar.readFloat();
                                break;
                            case 40:
                                this.ff = zzcfxVar.zzamM();
                                break;
                            case 48:
                                this.fg = zzcfxVar.zzamN();
                                break;
                            case 56:
                                this.fh = zzcfxVar.zzamQ();
                                break;
                            case 64:
                                this.fi = zzcfxVar.zzamP();
                                break;
                            case 74:
                                int zzb = zzcgj.zzb(zzcfxVar, 74);
                                zza[] zzaVarArr = this.fj;
                                int length = zzaVarArr == null ? 0 : zzaVarArr.length;
                                int i = zzb + length;
                                zza[] zzaVarArr2 = new zza[i];
                                if (length != 0) {
                                    System.arraycopy(this.fj, 0, zzaVarArr2, 0, length);
                                }
                                while (length < i - 1) {
                                    zzaVarArr2[length] = new zza();
                                    zzcfxVar.zza(zzaVarArr2[length]);
                                    zzcfxVar.zzamJ();
                                    length++;
                                }
                                zzaVarArr2[length] = new zza();
                                zzcfxVar.zza(zzaVarArr2[length]);
                                this.fj = zzaVarArr2;
                                break;
                            case 82:
                                int zzb2 = zzcgj.zzb(zzcfxVar, 82);
                                C0066zza[] c0066zzaArr = this.fk;
                                int length2 = c0066zzaArr == null ? 0 : c0066zzaArr.length;
                                int i2 = zzb2 + length2;
                                C0066zza[] c0066zzaArr2 = new C0066zza[i2];
                                if (length2 != 0) {
                                    System.arraycopy(this.fk, 0, c0066zzaArr2, 0, length2);
                                }
                                while (length2 < i2 - 1) {
                                    c0066zzaArr2[length2] = new C0066zza();
                                    zzcfxVar.zza(c0066zzaArr2[length2]);
                                    zzcfxVar.zzamJ();
                                    length2++;
                                }
                                c0066zzaArr2[length2] = new C0066zza();
                                zzcfxVar.zza(c0066zzaArr2[length2]);
                                this.fk = c0066zzaArr2;
                                break;
                            case 90:
                                int zzb3 = zzcgj.zzb(zzcfxVar, 90);
                                String[] strArr = this.fl;
                                int length3 = strArr == null ? 0 : strArr.length;
                                int i3 = zzb3 + length3;
                                String[] strArr2 = new String[i3];
                                if (length3 != 0) {
                                    System.arraycopy(this.fl, 0, strArr2, 0, length3);
                                }
                                while (length3 < i3 - 1) {
                                    strArr2[length3] = zzcfxVar.readString();
                                    zzcfxVar.zzamJ();
                                    length3++;
                                }
                                strArr2[length3] = zzcfxVar.readString();
                                this.fl = strArr2;
                                break;
                            case 96:
                                int zzb4 = zzcgj.zzb(zzcfxVar, 96);
                                long[] jArr = this.fm;
                                int length4 = jArr == null ? 0 : jArr.length;
                                int i4 = zzb4 + length4;
                                long[] jArr2 = new long[i4];
                                if (length4 != 0) {
                                    System.arraycopy(this.fm, 0, jArr2, 0, length4);
                                }
                                while (length4 < i4 - 1) {
                                    jArr2[length4] = zzcfxVar.zzamM();
                                    zzcfxVar.zzamJ();
                                    length4++;
                                }
                                jArr2[length4] = zzcfxVar.zzamM();
                                this.fm = jArr2;
                                break;
                            case 98:
                                int zzBw = zzcfxVar.zzBw(zzcfxVar.zzamS());
                                int position = zzcfxVar.getPosition();
                                int i5 = 0;
                                while (zzcfxVar.zzamX() > 0) {
                                    zzcfxVar.zzamM();
                                    i5++;
                                }
                                zzcfxVar.zzBy(position);
                                long[] jArr3 = this.fm;
                                int length5 = jArr3 == null ? 0 : jArr3.length;
                                int i6 = i5 + length5;
                                long[] jArr4 = new long[i6];
                                if (length5 != 0) {
                                    System.arraycopy(this.fm, 0, jArr4, 0, length5);
                                }
                                while (length5 < i6) {
                                    jArr4[length5] = zzcfxVar.zzamM();
                                    length5++;
                                }
                                this.fm = jArr4;
                                zzcfxVar.zzBx(zzBw);
                                break;
                            case 104:
                                this.fo = zzcfxVar.zzamM();
                                break;
                            case 114:
                                int zzamS = zzcfxVar.zzamS();
                                int zzBw2 = zzcfxVar.zzBw(zzamS);
                                int i7 = zzamS / 4;
                                float[] fArr = this.fn;
                                int length6 = fArr == null ? 0 : fArr.length;
                                int i8 = i7 + length6;
                                float[] fArr2 = new float[i8];
                                if (length6 != 0) {
                                    System.arraycopy(this.fn, 0, fArr2, 0, length6);
                                }
                                while (length6 < i8) {
                                    fArr2[length6] = zzcfxVar.readFloat();
                                    length6++;
                                }
                                this.fn = fArr2;
                                zzcfxVar.zzBx(zzBw2);
                                break;
                            case 117:
                                int zzb5 = zzcgj.zzb(zzcfxVar, 117);
                                float[] fArr3 = this.fn;
                                int length7 = fArr3 == null ? 0 : fArr3.length;
                                int i9 = zzb5 + length7;
                                float[] fArr4 = new float[i9];
                                if (length7 != 0) {
                                    System.arraycopy(this.fn, 0, fArr4, 0, length7);
                                }
                                while (length7 < i9 - 1) {
                                    fArr4[length7] = zzcfxVar.readFloat();
                                    zzcfxVar.zzamJ();
                                    length7++;
                                }
                                fArr4[length7] = zzcfxVar.readFloat();
                                this.fn = fArr4;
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

            public C0066zza() {
                zzacu();
            }

            public static C0066zza[] zzact() {
                if (eZ == null) {
                    synchronized (zzcge.Gp) {
                        if (eZ == null) {
                            eZ = new C0066zza[0];
                        }
                    }
                }
                return eZ;
            }

            @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
            protected int computeSerializedSize() {
                int computeSerializedSize = super.computeSerializedSize() + zzcfy.zzac(1, this.type);
                C0067zza c0067zza = this.fa;
                return c0067zza != null ? computeSerializedSize + zzcfy.zzc(2, c0067zza) : computeSerializedSize;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (obj instanceof C0066zza) {
                    C0066zza c0066zza = (C0066zza) obj;
                    if (this.type != c0066zza.type) {
                        return false;
                    }
                    C0067zza c0067zza = this.fa;
                    if (c0067zza == null) {
                        if (c0066zza.fa != null) {
                            return false;
                        }
                    } else if (!c0067zza.equals(c0066zza.fa)) {
                        return false;
                    }
                    return (this.Gh == null || this.Gh.isEmpty()) ? c0066zza.Gh == null || c0066zza.Gh.isEmpty() : this.Gh.equals(c0066zza.Gh);
                }
                return false;
            }

            public int hashCode() {
                int hashCode = (((getClass().getName().hashCode() + 527) * 31) + this.type) * 31;
                C0067zza c0067zza = this.fa;
                int i = 0;
                int hashCode2 = (hashCode + (c0067zza == null ? 0 : c0067zza.hashCode())) * 31;
                if (this.Gh != null && !this.Gh.isEmpty()) {
                    i = this.Gh.hashCode();
                }
                return hashCode2 + i;
            }

            @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
            public void writeTo(zzcfy zzcfyVar) throws IOException {
                zzcfyVar.zzaa(1, this.type);
                C0067zza c0067zza = this.fa;
                if (c0067zza != null) {
                    zzcfyVar.zza(2, c0067zza);
                }
                super.writeTo(zzcfyVar);
            }

            @Override // com.google.android.gms.internal.zzcgg
            /* renamed from: zzac */
            public C0066zza mergeFrom(zzcfx zzcfxVar) throws IOException {
                while (true) {
                    int zzamJ = zzcfxVar.zzamJ();
                    if (zzamJ == 0) {
                        return this;
                    }
                    if (zzamJ == 8) {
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
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                            case 15:
                                this.type = zzamN;
                                continue;
                        }
                    } else if (zzamJ == 18) {
                        if (this.fa == null) {
                            this.fa = new C0067zza();
                        }
                        zzcfxVar.zza(this.fa);
                    } else if (!super.zza(zzcfxVar, zzamJ)) {
                        return this;
                    }
                }
            }

            public C0066zza zzacu() {
                this.type = 1;
                this.fa = null;
                this.Gh = null;
                this.Gq = -1;
                return this;
            }
        }

        public zza() {
            zzacs();
        }

        public static zza[] zzacr() {
            if (eX == null) {
                synchronized (zzcge.Gp) {
                    if (eX == null) {
                        eX = new zza[0];
                    }
                }
            }
            return eX;
        }

        @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
        protected int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize() + zzcfy.zzv(1, this.name);
            C0066zza c0066zza = this.eY;
            return c0066zza != null ? computeSerializedSize + zzcfy.zzc(2, c0066zza) : computeSerializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof zza) {
                zza zzaVar = (zza) obj;
                String str = this.name;
                if (str == null) {
                    if (zzaVar.name != null) {
                        return false;
                    }
                } else if (!str.equals(zzaVar.name)) {
                    return false;
                }
                C0066zza c0066zza = this.eY;
                if (c0066zza == null) {
                    if (zzaVar.eY != null) {
                        return false;
                    }
                } else if (!c0066zza.equals(zzaVar.eY)) {
                    return false;
                }
                return (this.Gh == null || this.Gh.isEmpty()) ? zzaVar.Gh == null || zzaVar.Gh.isEmpty() : this.Gh.equals(zzaVar.Gh);
            }
            return false;
        }

        public int hashCode() {
            int hashCode = (getClass().getName().hashCode() + 527) * 31;
            String str = this.name;
            int i = 0;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            C0066zza c0066zza = this.eY;
            int hashCode3 = (hashCode2 + (c0066zza == null ? 0 : c0066zza.hashCode())) * 31;
            if (this.Gh != null && !this.Gh.isEmpty()) {
                i = this.Gh.hashCode();
            }
            return hashCode3 + i;
        }

        @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
        public void writeTo(zzcfy zzcfyVar) throws IOException {
            zzcfyVar.zzu(1, this.name);
            C0066zza c0066zza = this.eY;
            if (c0066zza != null) {
                zzcfyVar.zza(2, c0066zza);
            }
            super.writeTo(zzcfyVar);
        }

        @Override // com.google.android.gms.internal.zzcgg
        /* renamed from: zzab */
        public zza mergeFrom(zzcfx zzcfxVar) throws IOException {
            while (true) {
                int zzamJ = zzcfxVar.zzamJ();
                if (zzamJ == 0) {
                    return this;
                }
                if (zzamJ == 10) {
                    this.name = zzcfxVar.readString();
                } else if (zzamJ == 18) {
                    if (this.eY == null) {
                        this.eY = new C0066zza();
                    }
                    zzcfxVar.zza(this.eY);
                } else if (!super.zza(zzcfxVar, zzamJ)) {
                    return this;
                }
            }
        }

        public zza zzacs() {
            this.name = "";
            this.eY = null;
            this.Gh = null;
            this.Gq = -1;
            return this;
        }
    }

    public zzbte() {
        zzacq();
    }

    public static zzbte zzae(byte[] bArr) throws zzcgf {
        return (zzbte) zzcgg.zza(new zzbte(), bArr);
    }

    @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
    protected int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        zza[] zzaVarArr = this.eW;
        if (zzaVarArr != null && zzaVarArr.length > 0) {
            int i = 0;
            while (true) {
                zza[] zzaVarArr2 = this.eW;
                if (i >= zzaVarArr2.length) {
                    break;
                }
                zza zzaVar = zzaVarArr2[i];
                if (zzaVar != null) {
                    computeSerializedSize += zzcfy.zzc(1, zzaVar);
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
        if (obj instanceof zzbte) {
            zzbte zzbteVar = (zzbte) obj;
            if (zzcge.equals(this.eW, zzbteVar.eW)) {
                return (this.Gh == null || this.Gh.isEmpty()) ? zzbteVar.Gh == null || zzbteVar.Gh.isEmpty() : this.Gh.equals(zzbteVar.Gh);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        return ((((getClass().getName().hashCode() + 527) * 31) + zzcge.hashCode(this.eW)) * 31) + ((this.Gh == null || this.Gh.isEmpty()) ? 0 : this.Gh.hashCode());
    }

    @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
    public void writeTo(zzcfy zzcfyVar) throws IOException {
        zza[] zzaVarArr = this.eW;
        if (zzaVarArr != null && zzaVarArr.length > 0) {
            int i = 0;
            while (true) {
                zza[] zzaVarArr2 = this.eW;
                if (i >= zzaVarArr2.length) {
                    break;
                }
                zza zzaVar = zzaVarArr2[i];
                if (zzaVar != null) {
                    zzcfyVar.zza(1, zzaVar);
                }
                i++;
            }
        }
        super.writeTo(zzcfyVar);
    }

    @Override // com.google.android.gms.internal.zzcgg
    /* renamed from: zzaa */
    public zzbte mergeFrom(zzcfx zzcfxVar) throws IOException {
        while (true) {
            int zzamJ = zzcfxVar.zzamJ();
            if (zzamJ == 0) {
                return this;
            }
            if (zzamJ == 10) {
                int zzb = zzcgj.zzb(zzcfxVar, 10);
                zza[] zzaVarArr = this.eW;
                int length = zzaVarArr == null ? 0 : zzaVarArr.length;
                int i = zzb + length;
                zza[] zzaVarArr2 = new zza[i];
                if (length != 0) {
                    System.arraycopy(this.eW, 0, zzaVarArr2, 0, length);
                }
                while (length < i - 1) {
                    zzaVarArr2[length] = new zza();
                    zzcfxVar.zza(zzaVarArr2[length]);
                    zzcfxVar.zzamJ();
                    length++;
                }
                zzaVarArr2[length] = new zza();
                zzcfxVar.zza(zzaVarArr2[length]);
                this.eW = zzaVarArr2;
            } else if (!super.zza(zzcfxVar, zzamJ)) {
                return this;
            }
        }
    }

    public zzbte zzacq() {
        this.eW = zza.zzacr();
        this.Gh = null;
        this.Gq = -1;
        return this;
    }
}
