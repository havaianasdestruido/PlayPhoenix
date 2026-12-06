package com.google.ads.interactivemedia.v3.impl;

import com.google.ads.interactivemedia.v3.impl.g;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: IMASDK */
/* loaded from: classes.dex */
public final class m extends g.b {
    private final int appVersion;
    private final String packageName;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(int i, String str) {
        this.appVersion = i;
        if (str == null) {
            throw new NullPointerException("Null packageName");
        }
        this.packageName = str;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.g.b
    public int appVersion() {
        return this.appVersion;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.g.b
    public String packageName() {
        return this.packageName;
    }

    public String toString() {
        String valueOf = String.valueOf("MarketAppInfo{appVersion=");
        int i = this.appVersion;
        String str = this.packageName;
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 26 + String.valueOf(str).length());
        sb.append(valueOf);
        sb.append(i);
        sb.append(", ");
        sb.append("packageName=");
        sb.append(str);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g.b) {
            g.b bVar = (g.b) obj;
            return this.appVersion == bVar.appVersion() && this.packageName.equals(bVar.packageName());
        }
        return false;
    }

    public int hashCode() {
        return ((this.appVersion ^ 1000003) * 1000003) ^ this.packageName.hashCode();
    }
}
