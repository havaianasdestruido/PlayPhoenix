package com.google.ads.interactivemedia.v3.impl;

import com.google.ads.interactivemedia.v3.impl.ae;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
final class n extends ae.a {
    private final String TXXX;

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(String str) {
        if (str == null) {
            throw new NullPointerException("Null TXXX");
        }
        this.TXXX = str;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.ae.a
    public String TXXX() {
        return this.TXXX;
    }

    public String toString() {
        String valueOf = String.valueOf("TimedMetadataWithKeys{TXXX=");
        String str = this.TXXX;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 1 + String.valueOf(str).length());
        sb.append(valueOf);
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ae.a) {
            return this.TXXX.equals(((ae.a) obj).TXXX());
        }
        return false;
    }

    public int hashCode() {
        return this.TXXX.hashCode() ^ 1000003;
    }
}
