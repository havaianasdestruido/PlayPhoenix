package a1.a.a.a.a2;

/* renamed from: a.a.a.a.a.d reason: Phase01 Java package rename for package/type collision */

/* compiled from: IMASDK */
/* loaded from: classes.dex */
final class d {

    /* renamed from: a  reason: collision with root package name */
    private final Object f6a;
    private final int b;

    public d(Object obj) {
        this.b = System.identityHashCode(obj);
        this.f6a = obj;
    }

    public int hashCode() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            return this.b == dVar.b && this.f6a == dVar.f6a;
        }
        return false;
    }
}
