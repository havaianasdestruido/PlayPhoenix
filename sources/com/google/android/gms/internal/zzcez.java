package com.google.android.gms.internal;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzcez extends zzcfz<zzcez> {
    public long EF;
    public long EG;
    public String moduleId;
    public int version;
    public String zzbSz;

    public zzcez() {
        zzamF();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        long j = this.EF;
        if (j != 0) {
            computeSerializedSize += zzcfy.zzj(1, j);
        }
        long j2 = this.EG;
        if (j2 != 0) {
            computeSerializedSize += zzcfy.zzj(2, j2);
        }
        int i = this.version;
        if (i != 0) {
            computeSerializedSize += zzcfy.zzac(3, i);
        }
        String str = this.zzbSz;
        if (str != null && !str.equals("")) {
            computeSerializedSize += zzcfy.zzv(4, this.zzbSz);
        }
        String str2 = this.moduleId;
        return (str2 == null || str2.equals("")) ? computeSerializedSize : computeSerializedSize + zzcfy.zzv(5, this.moduleId);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcez) {
            zzcez zzcezVar = (zzcez) obj;
            if (this.EF == zzcezVar.EF && this.EG == zzcezVar.EG && this.version == zzcezVar.version) {
                String str = this.zzbSz;
                if (str == null) {
                    if (zzcezVar.zzbSz != null) {
                        return false;
                    }
                } else if (!str.equals(zzcezVar.zzbSz)) {
                    return false;
                }
                String str2 = this.moduleId;
                if (str2 == null) {
                    if (zzcezVar.moduleId != null) {
                        return false;
                    }
                } else if (!str2.equals(zzcezVar.moduleId)) {
                    return false;
                }
                return (this.Gh == null || this.Gh.isEmpty()) ? zzcezVar.Gh == null || zzcezVar.Gh.isEmpty() : this.Gh.equals(zzcezVar.Gh);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        long j = this.EF;
        long j2 = this.EG;
        int hashCode = (((((((getClass().getName().hashCode() + 527) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.version) * 31;
        String str = this.zzbSz;
        int i = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.moduleId;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        if (this.Gh != null && !this.Gh.isEmpty()) {
            i = this.Gh.hashCode();
        }
        return hashCode3 + i;
    }

    @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
    public void writeTo(zzcfy zzcfyVar) throws IOException {
        long j = this.EF;
        if (j != 0) {
            zzcfyVar.zzf(1, j);
        }
        long j2 = this.EG;
        if (j2 != 0) {
            zzcfyVar.zzf(2, j2);
        }
        int i = this.version;
        if (i != 0) {
            zzcfyVar.zzaa(3, i);
        }
        String str = this.zzbSz;
        if (str != null && !str.equals("")) {
            zzcfyVar.zzu(4, this.zzbSz);
        }
        String str2 = this.moduleId;
        if (str2 != null && !str2.equals("")) {
            zzcfyVar.zzu(5, this.moduleId);
        }
        super.writeTo(zzcfyVar);
    }

    public zzcez zzamF() {
        this.EF = 0L;
        this.EG = 0L;
        this.version = 0;
        this.zzbSz = "";
        this.moduleId = "";
        this.Gh = null;
        this.Gq = -1;
        return this;
    }

    @Override // com.google.android.gms.internal.zzcgg
    /* renamed from: zzav */
    public zzcez mergeFrom(zzcfx zzcfxVar) throws IOException {
        while (true) {
            int zzamJ = zzcfxVar.zzamJ();
            if (zzamJ == 0) {
                return this;
            }
            if (zzamJ == 8) {
                this.EF = zzcfxVar.zzamM();
            } else if (zzamJ == 16) {
                this.EG = zzcfxVar.zzamM();
            } else if (zzamJ == 24) {
                this.version = zzcfxVar.zzamN();
            } else if (zzamJ == 34) {
                this.zzbSz = zzcfxVar.readString();
            } else if (zzamJ == 42) {
                this.moduleId = zzcfxVar.readString();
            } else if (!super.zza(zzcfxVar, zzamJ)) {
                return this;
            }
        }
    }
}
