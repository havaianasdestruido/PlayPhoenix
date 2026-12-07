package a1.a.a.a.b2;

/* renamed from: a.a.a.a.b.b reason: Phase01 Java package rename for package/type collision */

import java.io.Serializable;
import java.util.Map;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public abstract class b<L, R> implements Serializable, Comparable<b<L, R>>, Map.Entry<L, R> {
    public abstract L a();

    public abstract R b();

    public static <L, R> b<L, R> a(L l, R r) {
        return new a(l, r);
    }

    @Override // java.util.Map.Entry
    public final L getKey() {
        return a();
    }

    @Override // java.util.Map.Entry
    public R getValue() {
        return b();
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(b<L, R> bVar) {
        return new a1.a.a.a.a2.a().a(a(), bVar.a()).a(b(), bVar.b()).a();
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            return a1.a.a.a.b2.a(getKey(), entry.getKey()) && a1.a.a.a.b2.a(getValue(), entry.getValue());
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return (getKey() == null ? 0 : getKey().hashCode()) ^ (getValue() != null ? getValue().hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append('(');
        sb.append(a());
        sb.append(',');
        sb.append(b());
        sb.append(')');
        return sb.toString();
    }
}
