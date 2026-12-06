package com.google.android.exoplayer.upstream;

/* loaded from: classes.dex */
public interface Allocator {
    Allocation allocate();

    void blockWhileTotalBytesAllocatedExceeds(int limit) throws InterruptedException;

    int getIndividualAllocationLength();

    void release(Allocation allocation);

    void release(Allocation[] allocations);

    void trim(int targetSize);
}
