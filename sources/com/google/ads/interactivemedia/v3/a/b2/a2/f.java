package com.google.ads.interactivemedia.v3.a.b2.a2;

/* renamed from: com.google.ads.interactivemedia.v3.a.b.a.f reason: Phase01 Java package rename for package/type collision */

import com.google.ads.interactivemedia.v3.a.n;
import com.google.ads.interactivemedia.v3.a.o;
import com.google.ads.interactivemedia.v3.a.q;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public final class f extends com.google.ads.interactivemedia.v3.a.d2.c {

    /* renamed from: a  reason: collision with root package name */
    private static final Writer f36a = new Writer() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.f.1
        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            throw new AssertionError();
        }
    };
    private static final q b = new q("closed");
    private final List<com.google.ads.interactivemedia.v3.a.l> c;
    private String d;
    private com.google.ads.interactivemedia.v3.a.l e;

    public f() {
        super(f36a);
        this.c = new ArrayList();
        this.e = n.f104a;
    }

    public com.google.ads.interactivemedia.v3.a.l a() {
        if (!this.c.isEmpty()) {
            String valueOf = String.valueOf(this.c);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 34);
            sb.append("Expected one JSON element but was ");
            sb.append(valueOf);
            throw new IllegalStateException(sb.toString());
        }
        return this.e;
    }

    private com.google.ads.interactivemedia.v3.a.l j() {
        List<com.google.ads.interactivemedia.v3.a.l> list = this.c;
        return list.get(list.size() - 1);
    }

    private void a(com.google.ads.interactivemedia.v3.a.l lVar) {
        if (this.d != null) {
            if (!lVar.j() || i()) {
                ((o) j()).a(this.d, lVar);
            }
            this.d = null;
        } else if (this.c.isEmpty()) {
            this.e = lVar;
        } else {
            com.google.ads.interactivemedia.v3.a.l j = j();
            if (j instanceof com.google.ads.interactivemedia.v3.a.i) {
                ((com.google.ads.interactivemedia.v3.a.i) j).a(lVar);
                return;
            }
            throw new IllegalStateException();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.a.d2.c
    public com.google.ads.interactivemedia.v3.a.d2.c b() throws IOException {
        com.google.ads.interactivemedia.v3.a.i iVar = new com.google.ads.interactivemedia.v3.a.i();
        a(iVar);
        this.c.add(iVar);
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.a.d2.c
    public com.google.ads.interactivemedia.v3.a.d2.c c() throws IOException {
        if (this.c.isEmpty() || this.d != null) {
            throw new IllegalStateException();
        }
        if (j() instanceof com.google.ads.interactivemedia.v3.a.i) {
            List<com.google.ads.interactivemedia.v3.a.l> list = this.c;
            list.remove(list.size() - 1);
            return this;
        }
        throw new IllegalStateException();
    }

    @Override // com.google.ads.interactivemedia.v3.a.d2.c
    public com.google.ads.interactivemedia.v3.a.d2.c d() throws IOException {
        o oVar = new o();
        a(oVar);
        this.c.add(oVar);
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.a.d2.c
    public com.google.ads.interactivemedia.v3.a.d2.c e() throws IOException {
        if (this.c.isEmpty() || this.d != null) {
            throw new IllegalStateException();
        }
        if (j() instanceof o) {
            List<com.google.ads.interactivemedia.v3.a.l> list = this.c;
            list.remove(list.size() - 1);
            return this;
        }
        throw new IllegalStateException();
    }

    @Override // com.google.ads.interactivemedia.v3.a.d2.c
    public com.google.ads.interactivemedia.v3.a.d2.c a(String str) throws IOException {
        if (this.c.isEmpty() || this.d != null) {
            throw new IllegalStateException();
        }
        if (j() instanceof o) {
            this.d = str;
            return this;
        }
        throw new IllegalStateException();
    }

    @Override // com.google.ads.interactivemedia.v3.a.d2.c
    public com.google.ads.interactivemedia.v3.a.d2.c b(String str) throws IOException {
        if (str == null) {
            return f();
        }
        a(new q(str));
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.a.d2.c
    public com.google.ads.interactivemedia.v3.a.d2.c f() throws IOException {
        a(n.f104a);
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.a.d2.c
    public com.google.ads.interactivemedia.v3.a.d2.c a(boolean z) throws IOException {
        a(new q(Boolean.valueOf(z)));
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.a.d2.c
    public com.google.ads.interactivemedia.v3.a.d2.c a(long j) throws IOException {
        a(new q(Long.valueOf(j)));
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.a.d2.c
    public com.google.ads.interactivemedia.v3.a.d2.c a(Number number) throws IOException {
        if (number == null) {
            return f();
        }
        if (!g()) {
            double doubleValue = number.doubleValue();
            if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
                String valueOf = String.valueOf(number);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 33);
                sb.append("JSON forbids NaN and infinities: ");
                sb.append(valueOf);
                throw new IllegalArgumentException(sb.toString());
            }
        }
        a(new q(number));
        return this;
    }

    @Override // com.google.ads.interactivemedia.v3.a.d2.c, java.io.Flushable
    public void flush() throws IOException {
    }

    @Override // com.google.ads.interactivemedia.v3.a.d2.c, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.c.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.c.add(b);
    }
}
