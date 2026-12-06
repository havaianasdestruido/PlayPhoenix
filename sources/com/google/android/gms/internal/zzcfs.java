package com.google.android.gms.internal;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzcfs extends zzcfz<zzcfs> {
    public String Fw = "";

    public zzcfs() {
        this.Gq = -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
    public int computeSerializedSize() {
        int computeSerializedSize = super.computeSerializedSize();
        String str = this.Fw;
        return (str == null || str.equals("")) ? computeSerializedSize : computeSerializedSize + zzcfy.zzv(1, this.Fw);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcfs) {
            zzcfs zzcfsVar = (zzcfs) obj;
            String str = this.Fw;
            if (str == null) {
                if (zzcfsVar.Fw != null) {
                    return false;
                }
            } else if (!str.equals(zzcfsVar.Fw)) {
                return false;
            }
            return (this.Gh == null || this.Gh.isEmpty()) ? zzcfsVar.Gh == null || zzcfsVar.Gh.isEmpty() : this.Gh.equals(zzcfsVar.Gh);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (getClass().getName().hashCode() + 527) * 31;
        String str = this.Fw;
        int i = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        if (this.Gh != null && !this.Gh.isEmpty()) {
            i = this.Gh.hashCode();
        }
        return hashCode2 + i;
    }

    @Override // com.google.android.gms.internal.zzcfz, com.google.android.gms.internal.zzcgg
    public void writeTo(zzcfy zzcfyVar) throws IOException {
        String str = this.Fw;
        if (str != null && !str.equals("")) {
            zzcfyVar.zzu(1, this.Fw);
        }
        super.writeTo(zzcfyVar);
    }

    @Override // com.google.android.gms.internal.zzcgg
    /* renamed from: zzaT */
    public zzcfs mergeFrom(zzcfx zzcfxVar) throws IOException {
        while (true) {
            int zzamJ = zzcfxVar.zzamJ();
            if (zzamJ == 0) {
                return this;
            }
            if (zzamJ == 10) {
                this.Fw = zzcfxVar.readString();
            } else if (!super.zza(zzcfxVar, zzamJ)) {
                return this;
            }
        }
    }
}
