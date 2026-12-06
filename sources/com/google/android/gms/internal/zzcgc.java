package com.google.android.gms.internal;

/* loaded from: classes.dex */
public final class zzcgc implements Cloneable {
    private static final zzcgd Gj = new zzcgd();
    private boolean Gk;
    private int[] Gl;
    private zzcgd[] Gm;
    private int mSize;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzcgc() {
        this(10);
    }

    zzcgc(int i) {
        this.Gk = false;
        int idealIntArraySize = idealIntArraySize(i);
        this.Gl = new int[idealIntArraySize];
        this.Gm = new zzcgd[idealIntArraySize];
        this.mSize = 0;
    }

    private int idealByteArraySize(int i) {
        for (int i2 = 4; i2 < 32; i2++) {
            int i3 = (1 << i2) - 12;
            if (i <= i3) {
                return i3;
            }
        }
        return i;
    }

    private int idealIntArraySize(int i) {
        return idealByteArraySize(i * 4) / 4;
    }

    private int zzBM(int i) {
        int i2 = this.mSize - 1;
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) >>> 1;
            int i5 = this.Gl[i4];
            if (i5 < i) {
                i3 = i4 + 1;
            } else if (i5 <= i) {
                return i4;
            } else {
                i2 = i4 - 1;
            }
        }
        return i3 ^ (-1);
    }

    private boolean zza(int[] iArr, int[] iArr2, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (iArr[i2] != iArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    private boolean zza(zzcgd[] zzcgdVarArr, zzcgd[] zzcgdVarArr2, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (!zzcgdVarArr[i2].equals(zzcgdVarArr2[i2])) {
                return false;
            }
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcgc) {
            zzcgc zzcgcVar = (zzcgc) obj;
            return size() == zzcgcVar.size() && zza(this.Gl, zzcgcVar.Gl, this.mSize) && zza(this.Gm, zzcgcVar.Gm, this.mSize);
        }
        return false;
    }

    public int hashCode() {
        int i = 17;
        for (int i2 = 0; i2 < this.mSize; i2++) {
            i = (((i * 31) + this.Gl[i2]) * 31) + this.Gm[i2].hashCode();
        }
        return i;
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int size() {
        return this.mSize;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzcgd zzBK(int i) {
        int zzBM = zzBM(i);
        if (zzBM >= 0) {
            zzcgd[] zzcgdVarArr = this.Gm;
            if (zzcgdVarArr[zzBM] == Gj) {
                return null;
            }
            return zzcgdVarArr[zzBM];
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzcgd zzBL(int i) {
        return this.Gm[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void zza(int i, zzcgd zzcgdVar) {
        int zzBM = zzBM(i);
        if (zzBM >= 0) {
            this.Gm[zzBM] = zzcgdVar;
            return;
        }
        int i2 = zzBM ^ (-1);
        if (i2 < this.mSize) {
            zzcgd[] zzcgdVarArr = this.Gm;
            if (zzcgdVarArr[i2] == Gj) {
                this.Gl[i2] = i;
                zzcgdVarArr[i2] = zzcgdVar;
                return;
            }
        }
        int i3 = this.mSize;
        if (i3 >= this.Gl.length) {
            int idealIntArraySize = idealIntArraySize(i3 + 1);
            int[] iArr = new int[idealIntArraySize];
            zzcgd[] zzcgdVarArr2 = new zzcgd[idealIntArraySize];
            int[] iArr2 = this.Gl;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            zzcgd[] zzcgdVarArr3 = this.Gm;
            System.arraycopy(zzcgdVarArr3, 0, zzcgdVarArr2, 0, zzcgdVarArr3.length);
            this.Gl = iArr;
            this.Gm = zzcgdVarArr2;
        }
        int i4 = this.mSize;
        if (i4 - i2 != 0) {
            int[] iArr3 = this.Gl;
            int i5 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i5, i4 - i2);
            zzcgd[] zzcgdVarArr4 = this.Gm;
            System.arraycopy(zzcgdVarArr4, i2, zzcgdVarArr4, i5, this.mSize - i2);
        }
        this.Gl[i2] = i;
        this.Gm[i2] = zzcgdVar;
        this.mSize++;
    }

    /* renamed from: zzane */
    public final zzcgc clone() {
        int size = size();
        zzcgc zzcgcVar = new zzcgc(size);
        System.arraycopy(this.Gl, 0, zzcgcVar.Gl, 0, size);
        for (int i = 0; i < size; i++) {
            zzcgd[] zzcgdVarArr = this.Gm;
            if (zzcgdVarArr[i] != null) {
                zzcgcVar.Gm[i] = (zzcgd) zzcgdVarArr[i].clone();
            }
        }
        zzcgcVar.mSize = size;
        return zzcgcVar;
    }
}
