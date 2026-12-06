package com.google.ads.interactivemedia.v3.impl;

import com.google.ads.interactivemedia.v3.impl.w;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public class z {

    /* renamed from: a  reason: collision with root package name */
    private final long f175a;
    private final w.a b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public z(long j, w.a aVar) {
        this.f175a = j;
        this.b = aVar;
    }

    public long a() {
        return this.f175a;
    }

    public w.a b() {
        return this.b;
    }

    public int hashCode() {
        return (((int) this.f175a) * 31) + this.b.hashCode();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        z zVar = (z) obj;
        if (this.f175a == zVar.f175a && this.b == zVar.b) {
            return true;
        }
        return false;
    }

    public String toString() {
        long j = this.f175a;
        String valueOf = String.valueOf(this.b);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 68);
        sb.append("NativeBridgeConfig [adTimeUpdateMs=");
        sb.append(j);
        sb.append(", adUiStyle=");
        sb.append(valueOf);
        sb.append("]");
        return sb.toString();
    }
}
