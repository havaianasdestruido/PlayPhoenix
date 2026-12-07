package a1.a.a.a.b2;

/* renamed from: a.a.a.a.b.a reason: Phase01 Java package rename for package/type collision */

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public final class a<L, R> extends b<L, R> {

    /* renamed from: a  reason: collision with root package name */
    public final L f8a;
    public final R b;

    public a(L l, R r) {
        this.f8a = l;
        this.b = r;
    }

    @Override // a1.a.a.a.b2.b
    public L a() {
        return this.f8a;
    }

    @Override // a1.a.a.a.b2.b
    public R b() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public R setValue(R r) {
        throw new UnsupportedOperationException();
    }
}
