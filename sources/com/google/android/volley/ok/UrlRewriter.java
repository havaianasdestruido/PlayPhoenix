package com.google.android.volley.ok;

import java.io.IOException;

/* loaded from: classes2.dex */
public interface UrlRewriter {
    String rewriteUrl(String url) throws BlockedRequestException;

    /* loaded from: classes2.dex */
    public static class BlockedRequestException extends IOException {
        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public BlockedRequestException(java.lang.String r3) {
            /*
                r2 = this;
                java.lang.String r3 = java.lang.String.valueOf(r3)
                int r0 = r3.length()
                java.lang.String r1 = "Blocked by rule: "
                if (r0 == 0) goto L11
                java.lang.String r3 = r1.concat(r3)
                goto L16
            L11:
                java.lang.String r3 = new java.lang.String
                r3.<init>(r1)
            L16:
                r2.<init>(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.volley.ok.UrlRewriter.BlockedRequestException.<init>(java.lang.String):void");
        }
    }
}
