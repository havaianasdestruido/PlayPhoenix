package com.google.android.gms.internal;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzcfp extends zzcfz<zzcfp> {
    public zzcfa Ft;
    public int DQ = 0;
    public String Fr = "";
    public long zzaYi = 0;
    public long Fs = 0;

    public zzcfp() {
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
        String str = this.Fr;
        if (str != null && !str.equals("")) {
            computeSerializedSize += zzcfy.zzv(2, this.Fr);
        }
        long j = this.zzaYi;
        if (j != 0) {
            computeSerializedSize += zzcfy.zzj(3, j);
        }
        long j2 = this.Fs;
        if (j2 != 0) {
            computeSerializedSize += zzcfy.zzj(4, j2);
        }
        zzcfa zzcfaVar = this.Ft;
        return zzcfaVar != null ? computeSerializedSize + zzcfy.zzc(5, zzcfaVar) : computeSerializedSize;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcfp) {
            zzcfp zzcfpVar = (zzcfp) obj;
            if (this.DQ != zzcfpVar.DQ) {
                return false;
            }
            String str = this.Fr;
            if (str == null) {
                if (zzcfpVar.Fr != null) {
                    return false;
                }
            } else if (!str.equals(zzcfpVar.Fr)) {
                return false;
            }
            if (this.zzaYi == zzcfpVar.zzaYi && this.Fs == zzcfpVar.Fs) {
                zzcfa zzcfaVar = this.Ft;
                if (zzcfaVar == null) {
                    if (zzcfpVar.Ft != null) {
                        return false;
                    }
                } else if (!zzcfaVar.equals(zzcfpVar.Ft)) {
                    return false;
                }
                return (this.Gh == null || this.Gh.isEmpty()) ? zzcfpVar.Gh == null || zzcfpVar.Gh.isEmpty() : this.Gh.equals(zzcfpVar.Gh);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (((getClass().getName().hashCode() + 527) * 31) + this.DQ) * 31;
        String str = this.Fr;
        int i = 0;
        int hashCode2 = str == null ? 0 : str.hashCode();
        long j = this.zzaYi;
        long j2 = this.Fs;
        int i2 = (((((hashCode + hashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        zzcfa zzcfaVar = this.Ft;
        int hashCode3 = (i2 + (zzcfaVar == null ? 0 : zzcfaVar.hashCode())) * 31;
        if (this.Gh != null && !this.Gh.isEmpty()) {
            i = this.Gh.hashCode();
        }
        return hashCode3 + i;
    }

    @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
    public void writeTo(zzcfy zzcfyVar) throws IOException {
        int i = this.DQ;
        if (i != 0) {
            zzcfyVar.zzaa(1, i);
        }
        String str = this.Fr;
        if (str != null && !str.equals("")) {
            zzcfyVar.zzu(2, this.Fr);
        }
        long j = this.zzaYi;
        if (j != 0) {
            zzcfyVar.zzf(3, j);
        }
        long j2 = this.Fs;
        if (j2 != 0) {
            zzcfyVar.zzf(4, j2);
        }
        zzcfa zzcfaVar = this.Ft;
        if (zzcfaVar != null) {
            zzcfyVar.zza(5, zzcfaVar);
        }
        super.writeTo(zzcfyVar);
    }

    @Override // com.google.android.gms.internal.zzcgg
    /* renamed from: zzaQ */
    public zzcfp mergeFrom(zzcfx zzcfxVar) throws IOException {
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
                        this.DQ = zzamN;
                        continue;
                }
            } else if (zzamJ == 18) {
                this.Fr = zzcfxVar.readString();
            } else if (zzamJ == 24) {
                this.zzaYi = zzcfxVar.zzamM();
            } else if (zzamJ == 32) {
                this.Fs = zzcfxVar.zzamM();
            } else if (zzamJ == 42) {
                if (this.Ft == null) {
                    this.Ft = new zzcfa();
                }
                zzcfxVar.zza(this.Ft);
            } else if (!super.zza(zzcfxVar, zzamJ)) {
                return this;
            }
        }
    }
}
