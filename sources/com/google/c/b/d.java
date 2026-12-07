package com.google.c.b;

import java.io.Serializable;

/* compiled from: IMASDK */
/* loaded from: classes2.dex */
final class d<F, T> extends x<F> implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    final com.google.c.a.b<F, ? extends T> f226a;
    final x<T> b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(com.google.c.a.b<F, ? extends T> bVar, x<T> xVar) {
        this.f226a = (com.google.c.a.b) com.google.c.a.e.a(bVar);
        this.b = (x) com.google.c.a.e.a(xVar);
    }

    @Override // com.google.c.b.x, java.util.Comparator
    public int compare(F f, F f2) {
        return this.b.compare(this.f226a.a(f), this.f226a.a(f2));
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            return this.f226a.equals(dVar.f226a) && this.b.equals(dVar.b);
        }
        return false;
    }

    public int hashCode() {
        return com.google.c.a.d.a(new Object[]{this.f226a, this.b});
    }

    public String toString() {
        String valueOf = String.valueOf(this.b);
        String valueOf2 = String.valueOf(this.f226a);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 13 + String.valueOf(valueOf2).length());
        sb.append(valueOf);
        sb.append(".onResultOf(");
        sb.append(valueOf2);
        sb.append(")");
        return sb.toString();
    }
}
