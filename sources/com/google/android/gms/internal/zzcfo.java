package com.google.android.gms.internal;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzcfo extends zzcfz<zzcfo> {
    public int type;
    public long zzaYi;
    public long zzaYj;

    public zzcfo() {
        zzamH();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        int i = this.type;
        if (i != 3) {
            computeSerializedSize += zzcfy.zzac(1, i);
        }
        long j = this.zzaYi;
        if (j != 0) {
            computeSerializedSize += zzcfy.zzj(2, j);
        }
        long j2 = this.zzaYj;
        return j2 != 0 ? computeSerializedSize + zzcfy.zzj(3, j2) : computeSerializedSize;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcfo) {
            zzcfo zzcfoVar = (zzcfo) obj;
            if (this.type == zzcfoVar.type && this.zzaYi == zzcfoVar.zzaYi && this.zzaYj == zzcfoVar.zzaYj) {
                return (this.Gh == null || this.Gh.isEmpty()) ? zzcfoVar.Gh == null || zzcfoVar.Gh.isEmpty() : this.Gh.equals(zzcfoVar.Gh);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        long j = this.zzaYi;
        long j2 = this.zzaYj;
        return ((((((((getClass().getName().hashCode() + 527) * 31) + this.type) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((this.Gh == null || this.Gh.isEmpty()) ? 0 : this.Gh.hashCode());
    }

    @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
    public void writeTo(zzcfy zzcfyVar) throws IOException {
        int i = this.type;
        if (i != 3) {
            zzcfyVar.zzaa(1, i);
        }
        long j = this.zzaYi;
        if (j != 0) {
            zzcfyVar.zzf(2, j);
        }
        long j2 = this.zzaYj;
        if (j2 != 0) {
            zzcfyVar.zzf(3, j2);
        }
        super.writeTo(zzcfyVar);
    }

    @Override // com.google.android.gms.internal.zzcgg
    /* renamed from: zzaP */
    public zzcfo mergeFrom(zzcfx zzcfxVar) throws IOException {
        while (true) {
            int zzamJ = zzcfxVar.zzamJ();
            if (zzamJ == 0) {
                return this;
            }
            if (zzamJ == 8) {
                int zzamN = zzcfxVar.zzamN();
                if (zzamN == 1 || zzamN == 2 || zzamN == 3) {
                    this.type = zzamN;
                }
            } else if (zzamJ == 16) {
                this.zzaYi = zzcfxVar.zzamM();
            } else if (zzamJ == 24) {
                this.zzaYj = zzcfxVar.zzamM();
            } else if (!super.zza(zzcfxVar, zzamJ)) {
                return this;
            }
        }
    }

    public zzcfo zzamH() {
        this.type = 3;
        this.zzaYi = 0L;
        this.zzaYj = 0L;
        this.Gh = null;
        this.Gq = -1;
        return this;
    }
}
