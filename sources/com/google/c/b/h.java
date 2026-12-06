package com.google.c.b;

/* compiled from: IMASDK */
/* loaded from: classes2.dex */
final class h {

    /* renamed from: a  reason: collision with root package name */
    private static int f229a = 1073741824;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(int i) {
        return Integer.rotateLeft(i * (-862048943), 15) * 461845907;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(Object obj) {
        return a(obj == null ? 0 : obj.hashCode());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(int i, double d) {
        int max = Math.max(i, 2);
        int highestOneBit = Integer.highestOneBit(max);
        double d2 = highestOneBit;
        Double.isNaN(d2);
        if (max > ((int) (d * d2))) {
            int i2 = highestOneBit << 1;
            return i2 > 0 ? i2 : f229a;
        }
        return highestOneBit;
    }
}
