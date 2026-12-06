package com.google.ads.interactivemedia.v3.a.b;

import com.google.ads.interactivemedia.v3.a.l;
import com.google.ads.interactivemedia.v3.a.m;
import com.google.ads.interactivemedia.v3.a.n;
import com.google.ads.interactivemedia.v3.a.p;
import com.google.ads.interactivemedia.v3.a.t;
import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public final class j {
    public static l a(com.google.ads.interactivemedia.v3.a.d.a aVar) throws p {
        boolean z;
        try {
            try {
                aVar.f();
                z = false;
            } catch (com.google.ads.interactivemedia.v3.a.d.d e) {
                throw new t(e);
            } catch (IOException e2) {
                throw new m(e2);
            } catch (NumberFormatException e3) {
                throw new t(e3);
            }
        } catch (EOFException e4) {
            e = e4;
            z = true;
        }
        try {
            return com.google.ads.interactivemedia.v3.a.b.a.m.P.read(aVar);
        } catch (EOFException e5) {
            e = e5;
            if (z) {
                return n.f104a;
            }
            throw new t(e);
        }
    }

    public static void a(l lVar, com.google.ads.interactivemedia.v3.a.d.c cVar) throws IOException {
        com.google.ads.interactivemedia.v3.a.b.a.m.P.write(cVar, lVar);
    }

    public static Writer a(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new a(appendable);
    }

    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    private static final class a extends Writer {

        /* renamed from: a  reason: collision with root package name */
        private final Appendable f84a;
        private final C0005a b;

        private a(Appendable appendable) {
            this.b = new C0005a();
            this.f84a = appendable;
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) throws IOException {
            this.b.f85a = cArr;
            this.f84a.append(this.b, i, i2 + i);
        }

        @Override // java.io.Writer
        public void write(int i) throws IOException {
            this.f84a.append((char) i);
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        /* compiled from: IMASDK */
        /* renamed from: com.google.ads.interactivemedia.v3.a.b.j$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        static class C0005a implements CharSequence {

            /* renamed from: a  reason: collision with root package name */
            char[] f85a;

            C0005a() {
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.f85a.length;
            }

            @Override // java.lang.CharSequence
            public char charAt(int i) {
                return this.f85a[i];
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i, int i2) {
                return new String(this.f85a, i, i2 - i);
            }
        }
    }
}
