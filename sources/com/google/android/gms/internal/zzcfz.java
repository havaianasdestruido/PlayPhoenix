package com.google.android.gms.internal;

import com.google.android.gms.internal.zzcfz;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class zzcfz<M extends zzcfz<M>> extends zzcgg {
    protected zzcgc Gh;

    private void zza(int i, zzcgi zzcgiVar) {
        zzcgd zzBK;
        zzcgc zzcgcVar = this.Gh;
        if (zzcgcVar == null) {
            this.Gh = new zzcgc();
            zzBK = null;
        } else {
            zzBK = zzcgcVar.zzBK(i);
        }
        if (zzBK == null) {
            zzBK = new zzcgd();
            this.Gh.zza(i, zzBK);
        }
        zzBK.zza(zzcgiVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzcgg
    public int computeSerializedSize() {
        if (this.Gh != null) {
            int i = 0;
            for (int i2 = 0; i2 < this.Gh.size(); i2++) {
                i += this.Gh.zzBL(i2).computeSerializedSize();
            }
            return i;
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.zzcgg
    public void writeTo(zzcfy zzcfyVar) throws IOException {
        if (this.Gh == null) {
            return;
        }
        for (int i = 0; i < this.Gh.size(); i++) {
            this.Gh.zzBL(i).writeTo(zzcfyVar);
        }
    }

    public final <T> T zza(zzcga<M, T> zzcgaVar) {
        zzcgd zzBK;
        zzcgc zzcgcVar = this.Gh;
        if (zzcgcVar == null || (zzBK = zzcgcVar.zzBK(zzcgj.zzBP(zzcgaVar.tag))) == null) {
            return null;
        }
        return (T) zzBK.zzb(zzcgaVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean zza(zzcfx zzcfxVar, int i) throws IOException {
        int position = zzcfxVar.getPosition();
        if (zzcfxVar.zzBu(i)) {
            zza(zzcgj.zzBP(i), new zzcgi(i, zzcfxVar.zzZ(position, zzcfxVar.getPosition() - position)));
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.internal.zzcgg
    /* renamed from: zzanc */
    public M clone() throws CloneNotSupportedException {
        M m = (M) super.clone();
        zzcge.zza(this, m);
        return m;
    }

    // @Override // com.google.android.gms.internal.zzcgg
    public /* synthetic */ zzcgg zzand() throws CloneNotSupportedException {
        return (zzcfz) clone();
    }
}
