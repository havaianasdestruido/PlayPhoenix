package a1.a.a.a;

import java.io.Serializable;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static final a f7a = new a();

    @Deprecated
    public static boolean a(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj == null || obj2 == null) {
            return false;
        }
        return obj.equals(obj2);
    }

    public String toString() {
        return super.toString();
    }

    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    public static class a implements Serializable {
        a() {
        }
    }
}
