package com.google.android.exoplayer.upstream;

import com.google.android.exoplayer.util.Assertions;
import com.google.android.exoplayer.util.Util;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class DefaultAllocator implements Allocator {
    private int allocatedCount;
    private Allocation[] availableAllocations;
    private int availableCount;
    private final int individualAllocationSize;
    private final byte[] initialAllocationBlock;

    public DefaultAllocator(int individualAllocationSize) {
        this(individualAllocationSize, 0);
    }

    public DefaultAllocator(int individualAllocationSize, int initialAllocationCount) {
        Assertions.checkArgument(individualAllocationSize > 0);
        Assertions.checkArgument(initialAllocationCount >= 0);
        this.individualAllocationSize = individualAllocationSize;
        this.availableCount = initialAllocationCount;
        this.availableAllocations = new Allocation[initialAllocationCount + 100];
        if (initialAllocationCount > 0) {
            this.initialAllocationBlock = new byte[initialAllocationCount * individualAllocationSize];
            for (int i = 0; i < initialAllocationCount; i++) {
                this.availableAllocations[i] = new Allocation(this.initialAllocationBlock, i * individualAllocationSize);
            }
            return;
        }
        this.initialAllocationBlock = null;
    }

    @Override // com.google.android.exoplayer.upstream.Allocator
    public synchronized Allocation allocate() {
        Allocation allocation;
        this.allocatedCount++;
        if (this.availableCount > 0) {
            Allocation[] allocationArr = this.availableAllocations;
            int i = this.availableCount - 1;
            this.availableCount = i;
            allocation = allocationArr[i];
            this.availableAllocations[i] = null;
        } else {
            allocation = new Allocation(new byte[this.individualAllocationSize], 0);
        }
        return allocation;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022 A[Catch: all -> 0x0040, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0008, B:10:0x0013, B:12:0x0022, B:13:0x0031), top: B:19:0x0001 }] */
    @Override // com.google.android.exoplayer.upstream.Allocator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void release(com.google.android.exoplayer.upstream.Allocation r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            byte[] r0 = r4.data     // Catch: java.lang.Throwable -> L40
            byte[] r1 = r3.initialAllocationBlock     // Catch: java.lang.Throwable -> L40
            r2 = 1
            if (r0 == r1) goto L12
            byte[] r0 = r4.data     // Catch: java.lang.Throwable -> L40
            int r0 = r0.length     // Catch: java.lang.Throwable -> L40
            int r1 = r3.individualAllocationSize     // Catch: java.lang.Throwable -> L40
            if (r0 != r1) goto L10
            goto L12
        L10:
            r0 = 0
            goto L13
        L12:
            r0 = 1
        L13:
            com.google.android.exoplayer.util.Assertions.checkArgument(r0)     // Catch: java.lang.Throwable -> L40
            int r0 = r3.allocatedCount     // Catch: java.lang.Throwable -> L40
            int r0 = r0 - r2
            r3.allocatedCount = r0     // Catch: java.lang.Throwable -> L40
            int r0 = r3.availableCount     // Catch: java.lang.Throwable -> L40
            com.google.android.exoplayer.upstream.Allocation[] r1 = r3.availableAllocations     // Catch: java.lang.Throwable -> L40
            int r1 = r1.length     // Catch: java.lang.Throwable -> L40
            if (r0 != r1) goto L31
            com.google.android.exoplayer.upstream.Allocation[] r0 = r3.availableAllocations     // Catch: java.lang.Throwable -> L40
            com.google.android.exoplayer.upstream.Allocation[] r1 = r3.availableAllocations     // Catch: java.lang.Throwable -> L40
            int r1 = r1.length     // Catch: java.lang.Throwable -> L40
            int r1 = r1 * 2
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)     // Catch: java.lang.Throwable -> L40
            com.google.android.exoplayer.upstream.Allocation[] r0 = (com.google.android.exoplayer.upstream.Allocation[]) r0     // Catch: java.lang.Throwable -> L40
            r3.availableAllocations = r0     // Catch: java.lang.Throwable -> L40
        L31:
            com.google.android.exoplayer.upstream.Allocation[] r0 = r3.availableAllocations     // Catch: java.lang.Throwable -> L40
            int r1 = r3.availableCount     // Catch: java.lang.Throwable -> L40
            int r2 = r1 + 1
            r3.availableCount = r2     // Catch: java.lang.Throwable -> L40
            r0[r1] = r4     // Catch: java.lang.Throwable -> L40
            r3.notifyAll()     // Catch: java.lang.Throwable -> L40
            monitor-exit(r3)
            return
        L40:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer.upstream.DefaultAllocator.release(com.google.android.exoplayer.upstream.Allocation):void");
    }

    @Override // com.google.android.exoplayer.upstream.Allocator
    public synchronized void release(Allocation[] allocations) {
        boolean z;
        if (this.availableCount + allocations.length >= this.availableAllocations.length) {
            this.availableAllocations = (Allocation[]) Arrays.copyOf(this.availableAllocations, Math.max(this.availableAllocations.length * 2, this.availableCount + allocations.length));
        }
        for (Allocation allocation : allocations) {
            if (allocation.data != this.initialAllocationBlock && allocation.data.length != this.individualAllocationSize) {
                z = false;
                Assertions.checkArgument(z);
                Allocation[] allocationArr = this.availableAllocations;
                int i = this.availableCount;
                this.availableCount = i + 1;
                allocationArr[i] = allocation;
            }
            z = true;
            Assertions.checkArgument(z);
            Allocation[] allocationArr2 = this.availableAllocations;
            int i2 = this.availableCount;
            this.availableCount = i2 + 1;
            allocationArr2[i2] = allocation;
        }
        this.allocatedCount -= allocations.length;
        notifyAll();
    }

    @Override // com.google.android.exoplayer.upstream.Allocator
    public synchronized void trim(int targetSize) {
        int i = 0;
        int max = Math.max(0, Util.ceilDivide(targetSize, this.individualAllocationSize) - this.allocatedCount);
        if (max >= this.availableCount) {
            return;
        }
        if (this.initialAllocationBlock != null) {
            int i2 = this.availableCount - 1;
            while (i <= i2) {
                Allocation allocation = this.availableAllocations[i];
                if (allocation.data == this.initialAllocationBlock) {
                    i++;
                } else {
                    Allocation allocation2 = this.availableAllocations[i2];
                    if (allocation2.data != this.initialAllocationBlock) {
                        i2--;
                    } else {
                        this.availableAllocations[i] = allocation2;
                        this.availableAllocations[i2] = allocation;
                        i2--;
                        i++;
                    }
                }
            }
            max = Math.max(max, i);
            if (max >= this.availableCount) {
                return;
            }
        }
        Arrays.fill(this.availableAllocations, max, this.availableCount, (Object) null);
        this.availableCount = max;
    }

    public synchronized int getTotalBytesAllocated() {
        return this.allocatedCount * this.individualAllocationSize;
    }

    @Override // com.google.android.exoplayer.upstream.Allocator
    public synchronized void blockWhileTotalBytesAllocatedExceeds(int limit) throws InterruptedException {
        while (getTotalBytesAllocated() > limit) {
            wait();
        }
    }

    @Override // com.google.android.exoplayer.upstream.Allocator
    public int getIndividualAllocationLength() {
        return this.individualAllocationSize;
    }
}
