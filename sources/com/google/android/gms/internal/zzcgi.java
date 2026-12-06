package com.google.android.gms.internal;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzcgi {
    final int tag;
    final byte[] zzbTc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzcgi(int i, byte[] bArr) {
        this.tag = i;
        this.zzbTc = bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int computeSerializedSize() {
        return zzcfy.zzBH(this.tag) + 0 + this.zzbTc.length;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcgi) {
            zzcgi zzcgiVar = (zzcgi) obj;
            return this.tag == zzcgiVar.tag && Arrays.equals(this.zzbTc, zzcgiVar.zzbTc);
        }
        return false;
    }

    public int hashCode() {
        return ((this.tag + 527) * 31) + Arrays.hashCode(this.zzbTc);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void writeTo(zzcfy zzcfyVar) throws IOException {
        zzcfyVar.zzBG(this.tag);
        zzcfyVar.zzav(this.zzbTc);
    }
}
