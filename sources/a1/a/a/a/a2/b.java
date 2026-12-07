package a1.a.a.a.a2;

/* renamed from: a.a.a.a.a.b reason: Phase01 Java package rename for package/type collision */

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashSet;
import java.util.Set;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static final ThreadLocal<Set<a1.a.a.a.b2.b<d, d>>> f4a = new ThreadLocal<>();
    private boolean b = true;

    static Set<a1.a.a.a.b2.b<d, d>> a() {
        return f4a.get();
    }

    static a1.a.a.a.b2.b<d, d> a(Object obj, Object obj2) {
        return a1.a.a.a.b2.b.a(new d(obj), new d(obj2));
    }

    static boolean b(Object obj, Object obj2) {
        Set<a1.a.a.a.b2.b<d, d>> a2 = a();
        a1.a.a.a.b2.b<d, d> a3 = a(obj, obj2);
        return a2 != null && (a2.contains(a3) || a2.contains(a1.a.a.a.b2.b.a(a3.a(), a3.b())));
    }

    static void c(Object obj, Object obj2) {
        synchronized (b.class) {
            if (a() == null) {
                f4a.set(new HashSet());
            }
        }
        a().add(a(obj, obj2));
    }

    static void d(Object obj, Object obj2) {
        Set<a1.a.a.a.b2.b<d, d>> a2 = a();
        if (a2 != null) {
            a2.remove(a(obj, obj2));
            synchronized (b.class) {
                Set<a1.a.a.a.b2.b<d, d>> a3 = a();
                if (a3 != null && a3.isEmpty()) {
                    f4a.remove();
                }
            }
        }
    }

    public static boolean a(Object obj, Object obj2, String... strArr) {
        return a(obj, obj2, false, null, strArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
        if (r2.isInstance(r11) == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002c, code lost:
        if (r1.isInstance(r12) == false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x002f, code lost:
        r1 = r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(java.lang.Object r11, java.lang.Object r12, boolean r13, java.lang.Class<?> r14, java.lang.String... r15) {
        /*
            if (r11 != r12) goto L4
            r11 = 1
            return r11
        L4:
            r0 = 0
            if (r11 == 0) goto L67
            if (r12 != 0) goto Lb
            goto L67
        Lb:
            java.lang.Class r1 = r11.getClass()
            java.lang.Class r2 = r12.getClass()
            boolean r3 = r1.isInstance(r12)
            if (r3 == 0) goto L21
        L1a:
            boolean r3 = r2.isInstance(r11)
            if (r3 != 0) goto L30
            goto L2f
        L21:
            boolean r3 = r2.isInstance(r11)
            if (r3 == 0) goto L66
        L28:
            boolean r3 = r1.isInstance(r12)
            if (r3 != 0) goto L2f
            goto L30
        L2f:
            r1 = r2
        L30:
            a1.a.a.a.a2.b r10 = new a1.a.a.a.a2.b
            r10.<init>()
            boolean r2 = r1.isArray()     // Catch: java.lang.IllegalArgumentException -> L64
            if (r2 == 0) goto L3f
            r10.e(r11, r12)     // Catch: java.lang.IllegalArgumentException -> L64
            goto L5e
        L3f:
            r4 = r11
            r5 = r12
            r6 = r1
            r7 = r10
            r8 = r13
            r9 = r15
            a(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.IllegalArgumentException -> L64
        L48:
            java.lang.Class r2 = r1.getSuperclass()     // Catch: java.lang.IllegalArgumentException -> L64
            if (r2 == 0) goto L5e
            if (r1 == r14) goto L5e
            java.lang.Class r1 = r1.getSuperclass()     // Catch: java.lang.IllegalArgumentException -> L64
            r2 = r11
            r3 = r12
            r4 = r1
            r5 = r10
            r6 = r13
            r7 = r15
            a(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.IllegalArgumentException -> L64
            goto L48
        L5e:
            boolean r11 = r10.b()
            return r11
        L64:
            r11 = move-exception
            return r0
        L66:
            return r0
        L67:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: a1.a.a.a.a2.b.a(java.lang.Object, java.lang.Object, boolean, java.lang.Class, java.lang.String[]):boolean");
    }

    private static void a(Object obj, Object obj2, Class<?> cls, b bVar, boolean z, String[] strArr) {
        if (b(obj, obj2)) {
            return;
        }
        try {
            c(obj, obj2);
            Field[] declaredFields = cls.getDeclaredFields();
            AccessibleObject.setAccessible(declaredFields, true);
            for (int i = 0; i < declaredFields.length && bVar.b; i++) {
                Field field = declaredFields[i];
                if (!a1.a.a.a.a.b(strArr, field.getName()) && field.getName().indexOf(36) == -1 && ((z || !Modifier.isTransient(field.getModifiers())) && !Modifier.isStatic(field.getModifiers()))) {
                    try {
                        bVar.e(field.get(obj), field.get(obj2));
                    } catch (IllegalAccessException e) {
                        throw new InternalError("Unexpected IllegalAccessException");
                    }
                }
            }
        } finally {
            d(obj, obj2);
        }
    }

    public b e(Object obj, Object obj2) {
        if (!this.b) {
            return this;
        }
        if (obj == obj2) {
            return this;
        }
        if (obj == null || obj2 == null) {
            a(false);
            return this;
        }
        if (!obj.getClass().isArray()) {
            this.b = obj.equals(obj2);
        } else if (obj.getClass() != obj2.getClass()) {
            a(false);
        } else if (obj instanceof long[]) {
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
            a((Object[]) obj, (Object[]) obj2);
        }
        return this;
    }

    public b a(long j, long j2) {
        if (!this.b) {
            return this;
        }
        this.b = j == j2;
        return this;
    }

    public b a(int i, int i2) {
        if (!this.b) {
            return this;
        }
        this.b = i == i2;
        return this;
    }

    public b a(short s, short s2) {
        if (!this.b) {
            return this;
        }
        this.b = s == s2;
        return this;
    }

    public b a(char c, char c2) {
        if (!this.b) {
            return this;
        }
        this.b = c == c2;
        return this;
    }

    public b a(byte b, byte b2) {
        if (!this.b) {
            return this;
        }
        this.b = b == b2;
        return this;
    }

    public b a(double d, double d2) {
        if (!this.b) {
            return this;
        }
        return a(Double.doubleToLongBits(d), Double.doubleToLongBits(d2));
    }

    public b a(float f, float f2) {
        if (!this.b) {
            return this;
        }
        return a(Float.floatToIntBits(f), Float.floatToIntBits(f2));
    }

    public b a(boolean z, boolean z2) {
        if (!this.b) {
            return this;
        }
        this.b = z == z2;
        return this;
    }

    public b a(Object[] objArr, Object[] objArr2) {
        if (!this.b) {
            return this;
        }
        if (objArr == objArr2) {
            return this;
        }
        if (objArr == null || objArr2 == null) {
            a(false);
            return this;
        } else if (objArr.length != objArr2.length) {
            a(false);
            return this;
        } else {
            for (int i = 0; i < objArr.length && this.b; i++) {
                e(objArr[i], objArr2[i]);
            }
            return this;
        }
    }

    public b a(long[] jArr, long[] jArr2) {
        if (!this.b) {
            return this;
        }
        if (jArr == jArr2) {
            return this;
        }
        if (jArr == null || jArr2 == null) {
            a(false);
            return this;
        } else if (jArr.length != jArr2.length) {
            a(false);
            return this;
        } else {
            for (int i = 0; i < jArr.length && this.b; i++) {
                a(jArr[i], jArr2[i]);
            }
            return this;
        }
    }

    public b a(int[] iArr, int[] iArr2) {
        if (!this.b) {
            return this;
        }
        if (iArr == iArr2) {
            return this;
        }
        if (iArr == null || iArr2 == null) {
            a(false);
            return this;
        } else if (iArr.length != iArr2.length) {
            a(false);
            return this;
        } else {
            for (int i = 0; i < iArr.length && this.b; i++) {
                a(iArr[i], iArr2[i]);
            }
            return this;
        }
    }

    public b a(short[] sArr, short[] sArr2) {
        if (!this.b) {
            return this;
        }
        if (sArr == sArr2) {
            return this;
        }
        if (sArr == null || sArr2 == null) {
            a(false);
            return this;
        } else if (sArr.length != sArr2.length) {
            a(false);
            return this;
        } else {
            for (int i = 0; i < sArr.length && this.b; i++) {
                a(sArr[i], sArr2[i]);
            }
            return this;
        }
    }

    public b a(char[] cArr, char[] cArr2) {
        if (!this.b) {
            return this;
        }
        if (cArr == cArr2) {
            return this;
        }
        if (cArr == null || cArr2 == null) {
            a(false);
            return this;
        } else if (cArr.length != cArr2.length) {
            a(false);
            return this;
        } else {
            for (int i = 0; i < cArr.length && this.b; i++) {
                a(cArr[i], cArr2[i]);
            }
            return this;
        }
    }

    public b a(byte[] bArr, byte[] bArr2) {
        if (!this.b) {
            return this;
        }
        if (bArr == bArr2) {
            return this;
        }
        if (bArr == null || bArr2 == null) {
            a(false);
            return this;
        } else if (bArr.length != bArr2.length) {
            a(false);
            return this;
        } else {
            for (int i = 0; i < bArr.length && this.b; i++) {
                a(bArr[i], bArr2[i]);
            }
            return this;
        }
    }

    public b a(double[] dArr, double[] dArr2) {
        if (!this.b) {
            return this;
        }
        if (dArr == dArr2) {
            return this;
        }
        if (dArr == null || dArr2 == null) {
            a(false);
            return this;
        } else if (dArr.length != dArr2.length) {
            a(false);
            return this;
        } else {
            for (int i = 0; i < dArr.length && this.b; i++) {
                a(dArr[i], dArr2[i]);
            }
            return this;
        }
    }

    public b a(float[] fArr, float[] fArr2) {
        if (!this.b) {
            return this;
        }
        if (fArr == fArr2) {
            return this;
        }
        if (fArr == null || fArr2 == null) {
            a(false);
            return this;
        } else if (fArr.length != fArr2.length) {
            a(false);
            return this;
        } else {
            for (int i = 0; i < fArr.length && this.b; i++) {
                a(fArr[i], fArr2[i]);
            }
            return this;
        }
    }

    public b a(boolean[] zArr, boolean[] zArr2) {
        if (!this.b) {
            return this;
        }
        if (zArr == zArr2) {
            return this;
        }
        if (zArr == null || zArr2 == null) {
            a(false);
            return this;
        } else if (zArr.length != zArr2.length) {
            a(false);
            return this;
        } else {
            for (int i = 0; i < zArr.length && this.b; i++) {
                a(zArr[i], zArr2[i]);
            }
            return this;
        }
    }

    public boolean b() {
        return this.b;
    }

    protected void a(boolean z) {
        this.b = z;
    }
}
