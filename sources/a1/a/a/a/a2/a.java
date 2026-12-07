package a1.a.a.a.a2;

/* renamed from: a.a.a.a.a.a reason: Phase01 Java package rename for package/type collision */

import java.util.Comparator;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private int f3a = 0;

    public a a(Object obj, Object obj2) {
        return a(obj, obj2, (Comparator<?>) null);
    }

    public a a(Object obj, Object obj2, Comparator<?> comparator) {
        if (this.f3a != 0) {
            return this;
        }
        if (obj == obj2) {
            return this;
        }
        if (obj == null) {
            this.f3a = -1;
            return this;
        } else if (obj2 == null) {
            this.f3a = 1;
            return this;
        } else {
            if (obj.getClass().isArray()) {
                if (obj instanceof long[]) {
                    a((long[]) obj, (long[]) obj2);
                } else if (obj instanceof int[]) {
                    a((int[]) obj, (int[]) obj2);
                } else if (obj instanceof short[]) {
                    a((short[]) obj, (short[]) obj2);
                } else if (obj instanceof char[]) {
                    a((char[]) obj, (char[]) obj2);
                } else if (obj instanceof byte[]) {
                    a((byte[]) obj, (byte[]) obj2);
                } else if (obj instanceof double[]) {
                    a((double[]) obj, (double[]) obj2);
                } else if (obj instanceof float[]) {
                    a((float[]) obj, (float[]) obj2);
                } else if (obj instanceof boolean[]) {
                    a((boolean[]) obj, (boolean[]) obj2);
                } else {
                    a((Object[]) obj, (Object[]) obj2, comparator);
                }
            } else if (comparator == null) {
                this.f3a = ((Comparable) obj).compareTo(obj2);
            } else {
                this.f3a = comparator.compare(obj, obj2);
            }
            return this;
        }
    }

    public a a(long j, long j2) {
        if (this.f3a != 0) {
            return this;
        }
        this.f3a = j < j2 ? -1 : j > j2 ? 1 : 0;
        return this;
    }

    public a a(int i, int i2) {
        if (this.f3a != 0) {
            return this;
        }
        this.f3a = i < i2 ? -1 : i > i2 ? 1 : 0;
        return this;
    }

    public a a(short s, short s2) {
        if (this.f3a != 0) {
            return this;
        }
        this.f3a = s < s2 ? -1 : s > s2 ? 1 : 0;
        return this;
    }

    public a a(char c, char c2) {
        if (this.f3a != 0) {
            return this;
        }
        this.f3a = c < c2 ? -1 : c > c2 ? 1 : 0;
        return this;
    }

    public a a(byte b, byte b2) {
        if (this.f3a != 0) {
            return this;
        }
        this.f3a = b < b2 ? -1 : b > b2 ? 1 : 0;
        return this;
    }

    public a a(double d, double d2) {
        if (this.f3a != 0) {
            return this;
        }
        this.f3a = Double.compare(d, d2);
        return this;
    }

    public a a(float f, float f2) {
        if (this.f3a != 0) {
            return this;
        }
        this.f3a = Float.compare(f, f2);
        return this;
    }

    public a a(boolean z, boolean z2) {
        if (this.f3a != 0) {
            return this;
        }
        if (z == z2) {
            return this;
        }
        if (!z) {
            this.f3a = -1;
        } else {
            this.f3a = 1;
        }
        return this;
    }

    public a a(Object[] objArr, Object[] objArr2, Comparator<?> comparator) {
        if (this.f3a != 0) {
            return this;
        }
        if (objArr == objArr2) {
            return this;
        }
        if (objArr == null) {
            this.f3a = -1;
            return this;
        } else if (objArr2 == null) {
            this.f3a = 1;
            return this;
        } else if (objArr.length != objArr2.length) {
            this.f3a = objArr.length >= objArr2.length ? 1 : -1;
            return this;
        } else {
            for (int i = 0; i < objArr.length && this.f3a == 0; i++) {
                a(objArr[i], objArr2[i], comparator);
            }
            return this;
        }
    }

    public a a(long[] jArr, long[] jArr2) {
        if (this.f3a != 0) {
            return this;
        }
        if (jArr == jArr2) {
            return this;
        }
        if (jArr == null) {
            this.f3a = -1;
            return this;
        } else if (jArr2 == null) {
            this.f3a = 1;
            return this;
        } else if (jArr.length != jArr2.length) {
            this.f3a = jArr.length >= jArr2.length ? 1 : -1;
            return this;
        } else {
            for (int i = 0; i < jArr.length && this.f3a == 0; i++) {
                a(jArr[i], jArr2[i]);
            }
            return this;
        }
    }

    public a a(int[] iArr, int[] iArr2) {
        if (this.f3a != 0) {
            return this;
        }
        if (iArr == iArr2) {
            return this;
        }
        if (iArr == null) {
            this.f3a = -1;
            return this;
        } else if (iArr2 == null) {
            this.f3a = 1;
            return this;
        } else if (iArr.length != iArr2.length) {
            this.f3a = iArr.length >= iArr2.length ? 1 : -1;
            return this;
        } else {
            for (int i = 0; i < iArr.length && this.f3a == 0; i++) {
                a(iArr[i], iArr2[i]);
            }
            return this;
        }
    }

    public a a(short[] sArr, short[] sArr2) {
        if (this.f3a != 0) {
            return this;
        }
        if (sArr == sArr2) {
            return this;
        }
        if (sArr == null) {
            this.f3a = -1;
            return this;
        } else if (sArr2 == null) {
            this.f3a = 1;
            return this;
        } else if (sArr.length != sArr2.length) {
            this.f3a = sArr.length >= sArr2.length ? 1 : -1;
            return this;
        } else {
            for (int i = 0; i < sArr.length && this.f3a == 0; i++) {
                a(sArr[i], sArr2[i]);
            }
            return this;
        }
    }

    public a a(char[] cArr, char[] cArr2) {
        if (this.f3a != 0) {
            return this;
        }
        if (cArr == cArr2) {
            return this;
        }
        if (cArr == null) {
            this.f3a = -1;
            return this;
        } else if (cArr2 == null) {
            this.f3a = 1;
            return this;
        } else if (cArr.length != cArr2.length) {
            this.f3a = cArr.length >= cArr2.length ? 1 : -1;
            return this;
        } else {
            for (int i = 0; i < cArr.length && this.f3a == 0; i++) {
                a(cArr[i], cArr2[i]);
            }
            return this;
        }
    }

    public a a(byte[] bArr, byte[] bArr2) {
        if (this.f3a != 0) {
            return this;
        }
        if (bArr == bArr2) {
            return this;
        }
        if (bArr == null) {
            this.f3a = -1;
            return this;
        } else if (bArr2 == null) {
            this.f3a = 1;
            return this;
        } else if (bArr.length != bArr2.length) {
            this.f3a = bArr.length >= bArr2.length ? 1 : -1;
            return this;
        } else {
            for (int i = 0; i < bArr.length && this.f3a == 0; i++) {
                a(bArr[i], bArr2[i]);
            }
            return this;
        }
    }

    public a a(double[] dArr, double[] dArr2) {
        if (this.f3a != 0) {
            return this;
        }
        if (dArr == dArr2) {
            return this;
        }
        if (dArr == null) {
            this.f3a = -1;
            return this;
        } else if (dArr2 == null) {
            this.f3a = 1;
            return this;
        } else if (dArr.length != dArr2.length) {
            this.f3a = dArr.length >= dArr2.length ? 1 : -1;
            return this;
        } else {
            for (int i = 0; i < dArr.length && this.f3a == 0; i++) {
                a(dArr[i], dArr2[i]);
            }
            return this;
        }
    }

    public a a(float[] fArr, float[] fArr2) {
        if (this.f3a != 0) {
            return this;
        }
        if (fArr == fArr2) {
            return this;
        }
        if (fArr == null) {
            this.f3a = -1;
            return this;
        } else if (fArr2 == null) {
            this.f3a = 1;
            return this;
        } else if (fArr.length != fArr2.length) {
            this.f3a = fArr.length >= fArr2.length ? 1 : -1;
            return this;
        } else {
            for (int i = 0; i < fArr.length && this.f3a == 0; i++) {
                a(fArr[i], fArr2[i]);
            }
            return this;
        }
    }

    public a a(boolean[] zArr, boolean[] zArr2) {
        if (this.f3a != 0) {
            return this;
        }
        if (zArr == zArr2) {
            return this;
        }
        if (zArr == null) {
            this.f3a = -1;
            return this;
        } else if (zArr2 == null) {
            this.f3a = 1;
            return this;
        } else if (zArr.length != zArr2.length) {
            this.f3a = zArr.length >= zArr2.length ? 1 : -1;
            return this;
        } else {
            for (int i = 0; i < zArr.length && this.f3a == 0; i++) {
                a(zArr[i], zArr2[i]);
            }
            return this;
        }
    }

    public int a() {
        return this.f3a;
    }
}
