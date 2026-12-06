package com.google.common.collect;

/* loaded from: classes2.dex */
final class Hashing {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static int smear(int hashCode) {
        return (int) (Integer.rotateLeft((int) (hashCode * (-862048943)), 15) * 461845907);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int smearedHash(Object o) {
        return smear(o == null ? 0 : o.hashCode());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int closedTableSize(int expectedEntries, double loadFactor) {
        int max = Math.max(expectedEntries, 2);
        int highestOneBit = Integer.highestOneBit(max);
        double d = highestOneBit;
        Double.isNaN(d);
        if (max > ((int) (loadFactor * d))) {
            int i = highestOneBit << 1;
            if (i > 0) {
                return i;
            }
            return 1073741824;
        }
        return highestOneBit;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean needsResizing(int size, int tableSize, double loadFactor) {
        double d = tableSize;
        Double.isNaN(d);
        return ((double) size) > loadFactor * d && tableSize < 1073741824;
    }
}
