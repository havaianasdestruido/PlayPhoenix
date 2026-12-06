package com.google.ads.interactivemedia.v3.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public final class i extends l implements Iterable<l> {

    /* renamed from: a  reason: collision with root package name */
    private final List<l> f103a = new ArrayList();

    public void a(l lVar) {
        if (lVar == null) {
            lVar = n.f104a;
        }
        this.f103a.add(lVar);
    }

    @Override // java.lang.Iterable
    public Iterator<l> iterator() {
        return this.f103a.iterator();
    }

    @Override // com.google.ads.interactivemedia.v3.a.l
    public Number a() {
        if (this.f103a.size() == 1) {
            return this.f103a.get(0).a();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.ads.interactivemedia.v3.a.l
    public String b() {
        if (this.f103a.size() == 1) {
            return this.f103a.get(0).b();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.ads.interactivemedia.v3.a.l
    public double c() {
        if (this.f103a.size() == 1) {
            return this.f103a.get(0).c();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.ads.interactivemedia.v3.a.l
    public long d() {
        if (this.f103a.size() == 1) {
            return this.f103a.get(0).d();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.ads.interactivemedia.v3.a.l
    public int e() {
        if (this.f103a.size() == 1) {
            return this.f103a.get(0).e();
        }
        throw new IllegalStateException();
    }

    @Override // com.google.ads.interactivemedia.v3.a.l
    public boolean f() {
        if (this.f103a.size() == 1) {
            return this.f103a.get(0).f();
        }
        throw new IllegalStateException();
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof i) && ((i) obj).f103a.equals(this.f103a));
    }

    public int hashCode() {
        return this.f103a.hashCode();
    }
}
