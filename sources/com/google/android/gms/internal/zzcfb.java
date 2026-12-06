package com.google.android.gms.internal;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzcfb extends zzcfz<zzcfb> {
    public int DQ = 0;
    public String packageName = "";

    public zzcfb() {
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
        String str = this.packageName;
        return (str == null || str.equals("")) ? computeSerializedSize : computeSerializedSize + zzcfy.zzv(2, this.packageName);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcfb) {
            zzcfb zzcfbVar = (zzcfb) obj;
            if (this.DQ != zzcfbVar.DQ) {
                return false;
            }
            String str = this.packageName;
            if (str == null) {
                if (zzcfbVar.packageName != null) {
                    return false;
                }
            } else if (!str.equals(zzcfbVar.packageName)) {
                return false;
            }
            return (this.Gh == null || this.Gh.isEmpty()) ? zzcfbVar.Gh == null || zzcfbVar.Gh.isEmpty() : this.Gh.equals(zzcfbVar.Gh);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (((getClass().getName().hashCode() + 527) * 31) + this.DQ) * 31;
        String str = this.packageName;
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
        String str = this.packageName;
        if (str != null && !str.equals("")) {
            zzcfyVar.zzu(2, this.packageName);
        }
        super.writeTo(zzcfyVar);
    }

    @Override // com.google.android.gms.internal.zzcgg
    /* renamed from: zzax */
    public zzcfb mergeFrom(zzcfx zzcfxVar) throws IOException {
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
            } else if (zzamJ == 18) {
                this.packageName = zzcfxVar.readString();
            } else if (!super.zza(zzcfxVar, zzamJ)) {
                return this;
            }
        }
    }
}
