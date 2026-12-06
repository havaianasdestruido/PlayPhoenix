package com.google.android.libraries.performance.primes.hprof;

/* loaded from: classes.dex */
public final class Hprofs {

    /* loaded from: classes.dex */
    public interface RootTagSizeMapper {
        void addRootSize(int tag, int size);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int[] getTypesSizes(int idSize) {
        return new int[]{0, 0, idSize, 0, 1, 2, 4, 8, 1, 2, 4, 8};
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void addRootTagSizes(int idSize, RootTagSizeMapper mapper) {
        mapper.addRootSize(137, idSize);
        mapper.addRootSize(255, idSize);
        mapper.addRootSize(139, idSize);
        mapper.addRootSize(144, idSize);
        mapper.addRootSize(138, idSize);
        mapper.addRootSize(5, idSize);
        mapper.addRootSize(7, idSize);
        mapper.addRootSize(140, idSize);
        mapper.addRootSize(141, idSize);
        mapper.addRootSize(1, idSize + idSize);
        int i = idSize + 8;
        mapper.addRootSize(3, i);
        mapper.addRootSize(2, i);
        mapper.addRootSize(8, i);
        mapper.addRootSize(142, i);
        int i2 = idSize + 4;
        mapper.addRootSize(4, i2);
        mapper.addRootSize(6, i2);
    }
}
