package com.google.android.music.provider.framework.utils;

import android.os.ParcelFileDescriptor;
import java.io.IOException;

/* loaded from: classes2.dex */
public class ParcelFileDescriptorFactory {
    private PipeFactory mPipeFactory = new PipeFactory();

    /* JADX WARN: Removed duplicated region for block: B:16:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.os.ParcelFileDescriptor newForBytes(byte[] r7) throws java.io.IOException {
        /*
            r6 = this;
            com.google.android.music.provider.framework.utils.ParcelFileDescriptorFactory$PipeFactory r0 = r6.mPipeFactory
            android.os.ParcelFileDescriptor[] r0 = r0.createPipe()
            r1 = 1
            r2 = 0
            r3 = 0
            android.os.ParcelFileDescriptor$AutoCloseOutputStream r4 = new android.os.ParcelFileDescriptor$AutoCloseOutputStream     // Catch: java.lang.Throwable -> L23
            r5 = r0[r1]     // Catch: java.lang.Throwable -> L23
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L23
            r4.write(r7)     // Catch: java.lang.Throwable -> L20
            r7 = r0[r2]     // Catch: java.lang.Throwable -> L1d
            com.google.android.music.utils.IOUtils.safeClose(r4)
            return r7
        L1d:
            r7 = move-exception
            r3 = r4
            goto L25
        L20:
            r7 = move-exception
            r3 = r4
            goto L24
        L23:
            r7 = move-exception
        L24:
            r1 = 0
        L25:
            com.google.android.music.utils.IOUtils.safeClose(r3)
            if (r1 != 0) goto L2f
            r0 = r0[r2]
            com.google.android.music.utils.IOUtils.safeClose(r0)
        L2f:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.provider.framework.utils.ParcelFileDescriptorFactory.newForBytes(byte[]):android.os.ParcelFileDescriptor");
    }

    /* loaded from: classes2.dex */
    public static class PipeFactory {
        public ParcelFileDescriptor[] createPipe() throws IOException {
            return ParcelFileDescriptor.createPipe();
        }
    }
}
