package com.google.android.gms.internal;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class zzcgd implements Cloneable {
    private zzcga<?, ?> Gn;
    private List<zzcgi> Go = new ArrayList();
    private Object value;

    private byte[] toByteArray() throws IOException {
        byte[] bArr = new byte[computeSerializedSize()];
        writeTo(zzcfy.zzas(bArr));
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int computeSerializedSize() {
        Object obj = this.value;
        if (obj != null) {
            return this.Gn.zzbh(obj);
        }
        int i = 0;
        for (zzcgi zzcgiVar : this.Go) {
            i += zzcgiVar.computeSerializedSize();
        }
        return i;
    }

    public boolean equals(Object obj) {
        List<zzcgi> list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcgd) {
            zzcgd zzcgdVar = (zzcgd) obj;
            if (this.value == null || zzcgdVar.value == null) {
                List<zzcgi> list2 = this.Go;
                if (list2 == null || (list = zzcgdVar.Go) == null) {
                    try {
                        return Arrays.equals(toByteArray(), zzcgdVar.toByteArray());
                    } catch (IOException e) {
                        throw new IllegalStateException(e);
                    }
                }
                return list2.equals(list);
            }
            zzcga<?, ?> zzcgaVar = this.Gn;
            if (zzcgaVar != zzcgdVar.Gn) {
                return false;
            }
            if (zzcgaVar.vN.isArray()) {
                Object obj2 = this.value;
                return obj2 instanceof byte[] ? Arrays.equals((byte[]) obj2, (byte[]) zzcgdVar.value) : obj2 instanceof int[] ? Arrays.equals((int[]) obj2, (int[]) zzcgdVar.value) : obj2 instanceof long[] ? Arrays.equals((long[]) obj2, (long[]) zzcgdVar.value) : obj2 instanceof float[] ? Arrays.equals((float[]) obj2, (float[]) zzcgdVar.value) : obj2 instanceof double[] ? Arrays.equals((double[]) obj2, (double[]) zzcgdVar.value) : obj2 instanceof boolean[] ? Arrays.equals((boolean[]) obj2, (boolean[]) zzcgdVar.value) : Arrays.deepEquals((Object[]) obj2, (Object[]) zzcgdVar.value);
            }
            return this.value.equals(zzcgdVar.value);
        }
        return false;
    }

    public int hashCode() {
        try {
            return Arrays.hashCode(toByteArray()) + 527;
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void writeTo(zzcfy zzcfyVar) throws IOException {
        Object obj = this.value;
        if (obj != null) {
            this.Gn.zza(obj, zzcfyVar);
            return;
        }
        for (zzcgi zzcgiVar : this.Go) {
            zzcgiVar.writeTo(zzcfyVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void zza(zzcgi zzcgiVar) {
        this.Go.add(zzcgiVar);
    }

    /* renamed from: zzanf */
    public final zzcgd clone() {
        Object clone = null;
        zzcgd zzcgdVar = new zzcgd();
        try {
            zzcgdVar.Gn = this.Gn;
            if (this.Go == null) {
                zzcgdVar.Go = null;
            } else {
                zzcgdVar.Go.addAll(this.Go);
            }
            if (this.value != null) {
                if (this.value instanceof zzcgg) {
                    clone = (zzcgg) ((zzcgg) this.value).clone();
                } else if (this.value instanceof byte[]) {
                    clone = ((byte[]) this.value).clone();
                } else {
                    int i = 0;
                    if (this.value instanceof byte[][]) {
                        byte[][] bArr = (byte[][]) this.value;
                        byte[][] bArr2 = new byte[bArr.length][];
                        zzcgdVar.value = bArr2;
                        while (i < bArr.length) {
                            bArr2[i] = (byte[]) bArr[i].clone();
                            i++;
                        }
                    } else if (this.value instanceof boolean[]) {
                        clone = ((boolean[]) this.value).clone();
                    } else if (this.value instanceof int[]) {
                        clone = ((int[]) this.value).clone();
                    } else if (this.value instanceof long[]) {
                        clone = ((long[]) this.value).clone();
                    } else if (this.value instanceof float[]) {
                        clone = ((float[]) this.value).clone();
                    } else if (this.value instanceof double[]) {
                        clone = ((double[]) this.value).clone();
                    } else if (this.value instanceof zzcgg[]) {
                        zzcgg[] zzcggVarArr = (zzcgg[]) this.value;
                        zzcgg[] zzcggVarArr2 = new zzcgg[zzcggVarArr.length];
                        zzcgdVar.value = zzcggVarArr2;
                        while (i < zzcggVarArr.length) {
                            zzcggVarArr2[i] = (zzcgg) zzcggVarArr[i].clone();
                            i++;
                        }
                    }
                }
                zzcgdVar.value = clone;
            }
            return zzcgdVar;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public <T> T zzb(zzcga<?, T> zzcgaVar) {
        if (this.value == null) {
            this.Gn = zzcgaVar;
            this.value = zzcgaVar.zzay(this.Go);
            this.Go = null;
        } else if (!this.Gn.equals(zzcgaVar)) {
            throw new IllegalStateException("Tried to getExtension with a different Extension.");
        }
        return (T) this.value;
    }
}
