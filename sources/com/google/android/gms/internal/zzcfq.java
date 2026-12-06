package com.google.android.gms.internal;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzcfq extends zzcfz<zzcfq> {
    public int DQ = 0;
    public int Fu = 0;

    public zzcfq() {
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
        int i2 = this.Fu;
        return i2 != 0 ? computeSerializedSize + zzcfy.zzac(2, i2) : computeSerializedSize;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcfq) {
            zzcfq zzcfqVar = (zzcfq) obj;
            if (this.DQ == zzcfqVar.DQ && this.Fu == zzcfqVar.Fu) {
                return (this.Gh == null || this.Gh.isEmpty()) ? zzcfqVar.Gh == null || zzcfqVar.Gh.isEmpty() : this.Gh.equals(zzcfqVar.Gh);
            }
            return false;
        }
        return false;
    }

    public int hashCode() {
        return ((((((getClass().getName().hashCode() + 527) * 31) + this.DQ) * 31) + this.Fu) * 31) + ((this.Gh == null || this.Gh.isEmpty()) ? 0 : this.Gh.hashCode());
    }

    @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
    public void writeTo(zzcfy zzcfyVar) throws IOException {
        int i = this.DQ;
        if (i != 0) {
            zzcfyVar.zzaa(1, i);
        }
        int i2 = this.Fu;
        if (i2 != 0) {
            zzcfyVar.zzaa(2, i2);
        }
        super.writeTo(zzcfyVar);
    }

    @Override // com.google.android.gms.internal.zzcgg
    /* renamed from: zzaR */
    public zzcfq mergeFrom(zzcfx zzcfxVar) throws IOException {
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
            } else if (zzamJ == 16) {
                int zzamN2 = zzcfxVar.zzamN();
                switch (zzamN2) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        this.Fu = zzamN2;
                        continue;
                }
            } else if (!super.zza(zzcfxVar, zzamJ)) {
                return this;
            }
        }
    }
}
