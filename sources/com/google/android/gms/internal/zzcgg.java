package com.google.android.gms.internal;

import java.io.IOException;

/* loaded from: classes.dex */
public abstract class zzcgg {
    protected volatile int Gq = -1;

    public static final <T extends zzcgg> T zza(T t, byte[] bArr) throws zzcgf {
        return (T) zzb(t, bArr, 0, bArr.length);
    }

    public static final void zza(zzcgg zzcggVar, byte[] bArr, int i, int i2) {
        try {
            zzcfy zzd = zzcfy.zzd(bArr, i, i2);
            zzcggVar.writeTo(zzd);
            zzd.zzanb();
        } catch (IOException e) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public static final <T extends zzcgg> T zzb(T t, byte[] bArr, int i, int i2) throws zzcgf {
        try {
            zzcfx zzc = zzcfx.zzc(bArr, i, i2);
            t.mergeFrom(zzc);
            zzc.zzBt(0);
            return t;
        } catch (zzcgf e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).");
        }
    }

    public static final byte[] zzf(zzcgg zzcggVar) {
        int zzano = zzcggVar.zzano();
        byte[] bArr = new byte[zzano];
        zza(zzcggVar, bArr, 0, zzano);
        return bArr;
    }

    protected int computeSerializedSize() {
        return 0;
    }

    public abstract zzcgg mergeFrom(zzcfx zzcfxVar) throws IOException;

    public String toString() {
        return zzcgh.zzg(this);
    }

    public void writeTo(zzcfy zzcfyVar) throws IOException {
    }

    @Override // 
    /* renamed from: zzand */
    public zzcgg clone() throws CloneNotSupportedException {
        return (zzcgg) super.clone();
    }

    public int zzann() {
        if (this.Gq < 0) {
            zzano();
        }
        return this.Gq;
    }

    public int zzano() {
        int computeSerializedSize = computeSerializedSize();
        this.Gq = computeSerializedSize;
        return computeSerializedSize;
    }
}
