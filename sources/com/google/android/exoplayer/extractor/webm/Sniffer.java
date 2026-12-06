package com.google.android.exoplayer.extractor.webm;

import com.google.android.exoplayer.extractor.ExtractorInput;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.io.IOException;

/* loaded from: classes.dex */
final class Sniffer {
    private int peekLength;
    private final ParsableByteArray scratch = new ParsableByteArray(8);

    /* JADX WARN: Code restructure failed: missing block: B:37:0x009e, code lost:
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean sniff(com.google.android.exoplayer.extractor.ExtractorInput r18) throws java.io.IOException, java.lang.InterruptedException {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            long r2 = r18.getLength()
            r4 = 1024(0x400, double:5.06E-321)
            r6 = -1
            int r8 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r8 == 0) goto L17
            int r8 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r8 <= 0) goto L15
            goto L17
        L15:
            r4 = r2
            goto L18
        L17:
        L18:
            int r5 = (int) r4
            com.google.android.exoplayer.util.ParsableByteArray r4 = r0.scratch
            byte[] r4 = r4.data
            r8 = 4
            r9 = 0
            r1.peekFully(r4, r9, r8)
            com.google.android.exoplayer.util.ParsableByteArray r4 = r0.scratch
            long r10 = r4.readUnsignedInt()
            r0.peekLength = r8
        L2a:
            r12 = 440786851(0x1a45dfa3, double:2.1777764E-315)
            r4 = 1
            int r8 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r8 == 0) goto L52
            int r8 = r0.peekLength
            int r8 = r8 + r4
            r0.peekLength = r8
            if (r8 != r5) goto L3a
            return r9
        L3a:
            com.google.android.exoplayer.util.ParsableByteArray r8 = r0.scratch
            byte[] r8 = r8.data
            r1.peekFully(r8, r9, r4)
            r4 = 8
            long r10 = r10 << r4
            r12 = -256(0xffffffffffffff00, double:NaN)
            long r10 = r10 & r12
            com.google.android.exoplayer.util.ParsableByteArray r4 = r0.scratch
            byte[] r4 = r4.data
            r4 = r4[r9]
            r4 = r4 & 255(0xff, float:3.57E-43)
            long r12 = (long) r4
            long r10 = r10 | r12
            goto L2a
        L52:
            long r10 = r17.readUint(r18)
            int r5 = r0.peekLength
            long r12 = (long) r5
            r14 = -9223372036854775808
            int r5 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            if (r5 == 0) goto La7
            int r5 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r5 == 0) goto L6a
            long r5 = r12 + r10
            int r7 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r7 < 0) goto L6a
            goto La7
        L6a:
            int r2 = r0.peekLength
            long r5 = (long) r2
            long r7 = r12 + r10
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 >= 0) goto L9f
            long r2 = r17.readUint(r18)
            int r5 = (r2 > r14 ? 1 : (r2 == r14 ? 0 : -1))
            if (r5 != 0) goto L7c
            return r9
        L7c:
            long r2 = r17.readUint(r18)
            r5 = 0
            int r7 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r7 < 0) goto L9e
            r7 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r16 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r16 <= 0) goto L8e
            goto L9e
        L8e:
            int r7 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r7 == 0) goto L9d
            int r5 = (int) r2
            r1.advancePeekPosition(r5)
            int r5 = r0.peekLength
            long r5 = (long) r5
            long r5 = r5 + r2
            int r2 = (int) r5
            r0.peekLength = r2
        L9d:
            goto L6a
        L9e:
            return r9
        L9f:
            long r1 = (long) r2
            int r3 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r3 != 0) goto La5
            goto La6
        La5:
            r4 = 0
        La6:
            return r4
        La7:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer.extractor.webm.Sniffer.sniff(com.google.android.exoplayer.extractor.ExtractorInput):boolean");
    }

    private long readUint(ExtractorInput input) throws IOException, InterruptedException {
        int i = 0;
        input.peekFully(this.scratch.data, 0, 1);
        int i2 = this.scratch.data[0] & 255;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = 128;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (i3 ^ (-1));
        input.peekFully(this.scratch.data, 1, i4);
        while (i < i4) {
            i++;
            i5 = (this.scratch.data[i] & 255) + (i5 << 8);
        }
        this.peekLength += i4 + 1;
        return i5;
    }
}
