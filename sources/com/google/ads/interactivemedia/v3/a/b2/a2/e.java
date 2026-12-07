package com.google.ads.interactivemedia.v3.a.b2.a2;

import com.google.protobuf.nano.ExtendableMessageNano;
import com.google.protobuf.nano.CodedInputByteBufferNano;

/* renamed from: com.google.ads.interactivemedia.v3.a.b.a.e reason: Phase01 Java package rename for package/type collision */

import com.google.ads.interactivemedia.v3.a.n;
import com.google.ads.interactivemedia.v3.a.o;
import com.google.ads.interactivemedia.v3.a.q;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public final class e extends com.google.ads.interactivemedia.v3.a.d2.a {

    /* renamed from: a  reason: collision with root package name */
    private static final Reader f35a = new Reader() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.e.1
        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            throw new AssertionError();
        }
    };
    private static final Object b = new Object();
    private final List<Object> c;

    public e(com.google.ads.interactivemedia.v3.a.l lVar) {
        super(f35a);
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(lVar);
    }

    @Override // com.google.ads.interactivemedia.v3.a.d2.a
    public void a() throws IOException {
        a(com.google.ads.interactivemedia.v3.a.d2.b.BEGIN_ARRAY);
        this.c.add(((com.google.ads.interactivemedia.v3.a.i) r()).iterator());
    }

    @Override // com.google.ads.interactivemedia.v3.a.d2.a
    public void b() throws IOException {
        a(com.google.ads.interactivemedia.v3.a.d2.b.END_ARRAY);
        s();
        s();
    }

    @Override // com.google.ads.interactivemedia.v3.a.d2.a
    public void c() throws IOException {
        a(com.google.ads.interactivemedia.v3.a.d2.b.BEGIN_OBJECT);
        this.c.add(((o) r()).o().iterator());
    }

    @Override // com.google.ads.interactivemedia.v3.a.d2.a
    public void d() throws IOException {
        a(com.google.ads.interactivemedia.v3.a.d2.b.END_OBJECT);
        s();
        s();
    }

    @Override // com.google.ads.interactivemedia.v3.a.d2.a
    public boolean e() throws IOException {
        com.google.ads.interactivemedia.v3.a.d2.b f = f();
        return (f == com.google.ads.interactivemedia.v3.a.d2.b.END_OBJECT || f == com.google.ads.interactivemedia.v3.a.d2.b.END_ARRAY) ? false : true;
    }

    @Override // com.google.ads.interactivemedia.v3.a.d2.a
    public com.google.ads.interactivemedia.v3.a.d2.b f() throws IOException {
        if (this.c.isEmpty()) {
            return com.google.ads.interactivemedia.v3.a.d2.b.END_DOCUMENT;
        }
        Object r = r();
        if (r instanceof Iterator) {
            List<Object> list = this.c;
            boolean z = list.get(list.size() - 2) instanceof o;
            Iterator it = (Iterator) r;
            if (!it.hasNext()) {
                return z ? com.google.ads.interactivemedia.v3.a.d2.b.END_OBJECT : com.google.ads.interactivemedia.v3.a.d2.b.END_ARRAY;
            } else if (z) {
                return com.google.ads.interactivemedia.v3.a.d2.b.NAME;
            } else {
                this.c.add(it.next());
                return f();
            }
        } else if (r instanceof o) {
            return com.google.ads.interactivemedia.v3.a.d2.b.BEGIN_OBJECT;
        } else {
            if (r instanceof com.google.ads.interactivemedia.v3.a.i) {
                return com.google.ads.interactivemedia.v3.a.d2.b.BEGIN_ARRAY;
            }
            if (r instanceof q) {
                q qVar = (q) r;
                if (qVar.q()) {
                    return com.google.ads.interactivemedia.v3.a.d2.b.STRING;
                }
                if (qVar.o()) {
                    return com.google.ads.interactivemedia.v3.a.d2.b.BOOLEAN;
                }
                if (qVar.p()) {
                    return com.google.ads.interactivemedia.v3.a.d2.b.NUMBER;
                }
                throw new AssertionError();
            } else if (r instanceof n) {
                return com.google.ads.interactivemedia.v3.a.d2.b.NULL;
            } else {
                if (r == b) {
                    throw new IllegalStateException("JsonReader is closed");
                }
                throw new AssertionError();
            }
        }
    }

    private Object r() {
        List<Object> list = this.c;
        return list.get(list.size() - 1);
    }

    private Object s() {
        List<Object> list = this.c;
        return list.remove(list.size() - 1);
    }

    private void a(com.google.ads.interactivemedia.v3.a.d2.b bVar) throws IOException {
        if (f() != bVar) {
            String valueOf = String.valueOf(bVar);
            String valueOf2 = String.valueOf(f());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 18 + String.valueOf(valueOf2).length());
            sb.append("Expected ");
            sb.append(valueOf);
            sb.append(" but was ");
            sb.append(valueOf2);
            throw new IllegalStateException(sb.toString());
        }
    }

    @Override // com.google.ads.interactivemedia.v3.a.d2.a
    public String g() throws IOException {
        a(com.google.ads.interactivemedia.v3.a.d2.b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) r()).next();
        this.c.add(entry.getValue());
        return (String) entry.getKey();
    }

    @Override // com.google.ads.interactivemedia.v3.a.d2.a
    public String h() throws IOException {
        com.google.ads.interactivemedia.v3.a.d2.b f = f();
        if (f != com.google.ads.interactivemedia.v3.a.d2.b.STRING && f != com.google.ads.interactivemedia.v3.a.d2.b.NUMBER) {
            String valueOf = String.valueOf(com.google.ads.interactivemedia.v3.a.d2.b.STRING);
            String valueOf2 = String.valueOf(f);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 18 + String.valueOf(valueOf2).length());
            sb.append("Expected ");
            sb.append(valueOf);
            sb.append(" but was ");
            sb.append(valueOf2);
            throw new IllegalStateException(sb.toString());
        }
        return ((q) s()).b();
    }

    @Override // com.google.ads.interactivemedia.v3.a.d2.a
    public boolean i() throws IOException {
        a(com.google.ads.interactivemedia.v3.a.d2.b.BOOLEAN);
        return ((q) s()).f();
    }

    @Override // com.google.ads.interactivemedia.v3.a.d2.a
    public void j() throws IOException {
        a(com.google.ads.interactivemedia.v3.a.d2.b.NULL);
        s();
    }

    @Override // com.google.ads.interactivemedia.v3.a.d2.a
    public double k() throws IOException {
        com.google.ads.interactivemedia.v3.a.d2.b f = f();
        if (f != com.google.ads.interactivemedia.v3.a.d2.b.NUMBER && f != com.google.ads.interactivemedia.v3.a.d2.b.STRING) {
            String valueOf = String.valueOf(com.google.ads.interactivemedia.v3.a.d2.b.NUMBER);
            String valueOf2 = String.valueOf(f);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 18 + String.valueOf(valueOf2).length());
            sb.append("Expected ");
            sb.append(valueOf);
            sb.append(" but was ");
            sb.append(valueOf2);
            throw new IllegalStateException(sb.toString());
        }
        double c = ((q) r()).c();
        if (!p() && (Double.isNaN(c) || Double.isInfinite(c))) {
            StringBuilder sb2 = new StringBuilder(57);
            sb2.append("JSON forbids NaN and infinities: ");
            sb2.append(c);
            throw new NumberFormatException(sb2.toString());
        }
        s();
        return c;
    }

    @Override // com.google.ads.interactivemedia.v3.a.d2.a
    public long l() throws IOException {
        com.google.ads.interactivemedia.v3.a.d2.b f = f();
        if (f != com.google.ads.interactivemedia.v3.a.d2.b.NUMBER && f != com.google.ads.interactivemedia.v3.a.d2.b.STRING) {
            String valueOf = String.valueOf(com.google.ads.interactivemedia.v3.a.d2.b.NUMBER);
            String valueOf2 = String.valueOf(f);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 18 + String.valueOf(valueOf2).length());
            sb.append("Expected ");
            sb.append(valueOf);
            sb.append(" but was ");
            sb.append(valueOf2);
            throw new IllegalStateException(sb.toString());
        }
        long d = ((q) r()).d();
        s();
        return d;
    }

    @Override // com.google.ads.interactivemedia.v3.a.d2.a
    public int m() throws IOException {
        com.google.ads.interactivemedia.v3.a.d2.b f = f();
        if (f != com.google.ads.interactivemedia.v3.a.d2.b.NUMBER && f != com.google.ads.interactivemedia.v3.a.d2.b.STRING) {
            String valueOf = String.valueOf(com.google.ads.interactivemedia.v3.a.d2.b.NUMBER);
            String valueOf2 = String.valueOf(f);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 18 + String.valueOf(valueOf2).length());
            sb.append("Expected ");
            sb.append(valueOf);
            sb.append(" but was ");
            sb.append(valueOf2);
            throw new IllegalStateException(sb.toString());
        }
        int e = ((q) r()).e();
        s();
        return e;
    }

    @Override // com.google.ads.interactivemedia.v3.a.d2.a, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.c.clear();
        this.c.add(b);
    }

    @Override // com.google.ads.interactivemedia.v3.a.d2.a
    public void n() throws IOException {
        if (f() == com.google.ads.interactivemedia.v3.a.d2.b.NAME) {
            g();
        } else {
            s();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.a.d2.a
    public String toString() {
        return getClass().getSimpleName();
    }

    public void o() throws IOException {
        a(com.google.ads.interactivemedia.v3.a.d2.b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) r()).next();
        this.c.add(entry.getValue());
        this.c.add(new q((String) entry.getKey()));
    }
    /* Phase01: decompiler dropped this nested proto message; structural stub */
    public static final class a extends ExtendableMessageNano<a> {
        public a clear() {
            return this;
        }

        @Override
        public a mergeFrom(CodedInputByteBufferNano input) throws IOException {
            return this;
        }
        }
}
