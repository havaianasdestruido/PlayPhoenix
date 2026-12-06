package com.google.android.gms.internal;

import java.io.IOException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class zzcev extends zzcfz<zzcev> {
    public int DQ = 0;
    public long DR = 0;
    public zza[] DZ = zza.zzamB();

    /* loaded from: classes.dex */
    public static final class zza extends zzcfz<zza> {
        private static volatile zza[] Ea;
        public String zzaTl = "";
        public String type = "";
        public byte[] content = zzcgj.GC;

        public zza() {
            this.Gq = -1;
        }

        public static zza[] zzamB() {
            if (Ea == null) {
                synchronized (zzcge.Gp) {
                    if (Ea == null) {
                        Ea = new zza[0];
                    }
                }
            }
            return Ea;
        }

        public static zza zzan(byte[] bArr) throws zzcgf {
            return (zza) zzcgg.zza(new zza(), bArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
        public int computeSerializedSize() {
            int computeSerializedSize = super.computeSerializedSize();
            String str = this.zzaTl;
            if (str != null && !str.equals("")) {
                computeSerializedSize += zzcfy.zzv(1, this.zzaTl);
            }
            String str2 = this.type;
            if (str2 != null && !str2.equals("")) {
                computeSerializedSize += zzcfy.zzv(2, this.type);
            }
            return !Arrays.equals(this.content, zzcgj.GC) ? computeSerializedSize + zzcfy.zzc(3, this.content) : computeSerializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof zza) {
                zza zzaVar = (zza) obj;
                String str = this.zzaTl;
                if (str == null) {
                    if (zzaVar.zzaTl != null) {
                        return false;
                    }
                } else if (!str.equals(zzaVar.zzaTl)) {
                    return false;
                }
                String str2 = this.type;
                if (str2 == null) {
                    if (zzaVar.type != null) {
                        return false;
                    }
                } else if (!str2.equals(zzaVar.type)) {
                    return false;
                }
                if (Arrays.equals(this.content, zzaVar.content)) {
                    return (this.Gh == null || this.Gh.isEmpty()) ? zzaVar.Gh == null || zzaVar.Gh.isEmpty() : this.Gh.equals(zzaVar.Gh);
                }
                return false;
            }
            return false;
        }

        public int hashCode() {
            int hashCode = (getClass().getName().hashCode() + 527) * 31;
            String str = this.zzaTl;
            int i = 0;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.type;
            int hashCode3 = (((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Arrays.hashCode(this.content)) * 31;
            if (this.Gh != null && !this.Gh.isEmpty()) {
                i = this.Gh.hashCode();
            }
            return hashCode3 + i;
        }

        @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
        public void writeTo(zzcfy zzcfyVar) throws IOException {
            String str = this.zzaTl;
            if (str != null && !str.equals("")) {
                zzcfyVar.zzu(1, this.zzaTl);
            }
            String str2 = this.type;
            if (str2 != null && !str2.equals("")) {
                zzcfyVar.zzu(2, this.type);
            }
            if (!Arrays.equals(this.content, zzcgj.GC)) {
                zzcfyVar.zzb(3, this.content);
            }
            super.writeTo(zzcfyVar);
        }

        @Override // com.google.android.gms.internal.zzcgg
        /* renamed from: zzar */
        public zza mergeFrom(zzcfx zzcfxVar) throws IOException {
            while (true) {
                int zzamJ = zzcfxVar.zzamJ();
                if (zzamJ == 0) {
                    return this;
                }
                if (zzamJ == 10) {
                    this.zzaTl = zzcfxVar.readString();
                } else if (zzamJ == 18) {
                    this.type = zzcfxVar.readString();
                } else if (zzamJ == 26) {
                    this.content = zzcfxVar.readBytes();
                } else if (!super.zza(zzcfxVar, zzamJ)) {
                    return this;
                }
            }
        }
    }

    public zzcev() {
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
            computeSerializedSize += zzcfy.zzj(3, j);
        }
        zza[] zzaVarArr = this.DZ;
        if (zzaVarArr != null && zzaVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                zza[] zzaVarArr2 = this.DZ;
                if (i2 >= zzaVarArr2.length) {
                    break;
                }
                zza zzaVar = zzaVarArr2[i2];
                if (zzaVar != null) {
                    computeSerializedSize += zzcfy.zzc(4, zzaVar);
                }
                i2++;
            }
        }
        return computeSerializedSize;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcev) {
            zzcev zzcevVar = (zzcev) obj;
            if (this.DQ == zzcevVar.DQ && this.DR == zzcevVar.DR && zzcge.equals(this.DZ, zzcevVar.DZ)) {
                return (this.Gh == null || this.Gh.isEmpty()) ? zzcevVar.Gh == null || zzcevVar.Gh.isEmpty() : this.Gh.equals(zzcevVar.Gh);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        long j = this.DR;
        return ((((((((getClass().getName().hashCode() + 527) * 31) + this.DQ) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + zzcge.hashCode(this.DZ)) * 31) + ((this.Gh == null || this.Gh.isEmpty()) ? 0 : this.Gh.hashCode());
    }

    @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
    public void writeTo(zzcfy zzcfyVar) throws IOException {
        int i = this.DQ;
        if (i != 0) {
            zzcfyVar.zzaa(1, i);
        }
        long j = this.DR;
        if (j != 0) {
            zzcfyVar.zzf(3, j);
        }
        zza[] zzaVarArr = this.DZ;
        if (zzaVarArr != null && zzaVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                zza[] zzaVarArr2 = this.DZ;
                if (i2 >= zzaVarArr2.length) {
                    break;
                }
                zza zzaVar = zzaVarArr2[i2];
                if (zzaVar != null) {
                    zzcfyVar.zza(4, zzaVar);
                }
                i2++;
            }
        }
        super.writeTo(zzcfyVar);
    }

    @Override // com.google.android.gms.internal.zzcgg
    /* renamed from: zzaq */
    public zzcev mergeFrom(zzcfx zzcfxVar) throws IOException {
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
            } else if (zzamJ == 24) {
                this.DR = zzcfxVar.zzamM();
            } else if (zzamJ == 34) {
                int zzb = zzcgj.zzb(zzcfxVar, 34);
                zza[] zzaVarArr = this.DZ;
                int length = zzaVarArr == null ? 0 : zzaVarArr.length;
                int i = zzb + length;
                zza[] zzaVarArr2 = new zza[i];
                if (length != 0) {
                    System.arraycopy(this.DZ, 0, zzaVarArr2, 0, length);
                }
                while (length < i - 1) {
                    zzaVarArr2[length] = new zza();
                    zzcfxVar.zza(zzaVarArr2[length]);
                    zzcfxVar.zzamJ();
                    length++;
                }
                zzaVarArr2[length] = new zza();
                zzcfxVar.zza(zzaVarArr2[length]);
                this.DZ = zzaVarArr2;
            } else if (!super.zza(zzcfxVar, zzamJ)) {
                return this;
            }
        }
    }
}
