package com.google.android.gms.internal;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzcfg extends zzcfz<zzcfg> {
    public int DQ = 0;

    public zzcfg() {
        this.Gq = -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        int i = this.DQ;
        return i != 0 ? computeSerializedSize + zzcfy.zzac(1, i) : computeSerializedSize;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcfg) {
            zzcfg zzcfgVar = (zzcfg) obj;
            if (this.DQ != zzcfgVar.DQ) {
                return false;
            }
            return (this.Gh == null || this.Gh.isEmpty()) ? zzcfgVar.Gh == null || zzcfgVar.Gh.isEmpty() : this.Gh.equals(zzcfgVar.Gh);
        }
        return false;
    }

    public int hashCode() {
        return ((((getClass().getName().hashCode() + 527) * 31) + this.DQ) * 31) + ((this.Gh == null || this.Gh.isEmpty()) ? 0 : this.Gh.hashCode());
    }

    @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
    public void writeTo(zzcfy zzcfyVar) throws IOException {
        int i = this.DQ;
        if (i != 0) {
            zzcfyVar.zzaa(1, i);
        }
        super.writeTo(zzcfyVar);
    }

    @Override // com.google.android.gms.internal.zzcgg
    /* renamed from: zzaH */
    public zzcfg mergeFrom(zzcfx zzcfxVar) throws IOException {
        while (true) {
            int zzamJ = zzcfxVar.zzamJ();
            if (zzamJ == 0) {
                return this;
            }
            if (zzamJ == 8) {
                int zzamN = zzcfxVar.zzamN();
                if (zzamN == 0 || zzamN == 1 || zzamN == 2) {
                    this.DQ = zzamN;
                }
            } else if (!super.zza(zzcfxVar, zzamJ)) {
                return this;
            }
        }
    }
}
