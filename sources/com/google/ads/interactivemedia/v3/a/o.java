package com.google.ads.interactivemedia.v3.a;

import java.util.Map;
import java.util.Set;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public final class o extends l {

    /* renamed from: a  reason: collision with root package name */
    private final com.google.ads.interactivemedia.v3.a.b2.g<String, l> f105a = new com.google.ads.interactivemedia.v3.a.b2.g<>();

    public void a(String str, l lVar) {
        if (lVar == null) {
            lVar = n.f104a;
        }
        this.f105a.put(str, lVar);
    }

    public Set<Map.Entry<String, l>> o() {
        return this.f105a.entrySet();
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof o) && ((o) obj).f105a.equals(this.f105a));
    }

    public int hashCode() {
        return this.f105a.hashCode();
    }
}
