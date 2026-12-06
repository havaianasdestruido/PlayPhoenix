package com.google.android.gms.internal;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zzcex extends zzcfz<zzcex> {
    public zzcex() {
        zzamD();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcex) {
            zzcex zzcexVar = (zzcex) obj;
            return (this.Gh == null || this.Gh.isEmpty()) ? zzcexVar.Gh == null || zzcexVar.Gh.isEmpty() : this.Gh.equals(zzcexVar.Gh);
        }
        return false;
    }

    public int hashCode() {
        return ((getClass().getName().hashCode() + 527) * 31) + ((this.Gh == null || this.Gh.isEmpty()) ? 0 : this.Gh.hashCode());
    }

    public zzcex zzamD() {
        this.Gh = null;
        this.Gq = -1;
        return this;
    }

    @Override // com.google.android.gms.internal.zzcgg
    /* renamed from: zzat */
    public zzcex mergeFrom(zzcfx zzcfxVar) throws IOException {
        int zzamJ;
        do {
            zzamJ = zzcfxVar.zzamJ();
            if (zzamJ == 0) {
                break;
            }
        } while (super.zza(zzcfxVar, zzamJ));
        return this;
    }
}
