package com.google.ads.interactivemedia.v3.a.b2.a2;

/* renamed from: com.google.ads.interactivemedia.v3.a.b.a.m reason: Phase01 Java package rename for package/type collision */

import com.google.ads.interactivemedia.v3.a.n;
import com.google.ads.interactivemedia.v3.a.o;
import com.google.ads.interactivemedia.v3.a.q;
import com.google.ads.interactivemedia.v3.a.t;
import com.google.ads.interactivemedia.v3.a.w;
import com.google.ads.interactivemedia.v3.a.x;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.sql.Timestamp;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public final class m {
    public static final w<StringBuffer> A;
    public static final x B;
    public static final w<URL> C;
    public static final x D;
    public static final w<URI> E;
    public static final x F;
    public static final w<InetAddress> G;
    public static final x H;
    public static final w<UUID> I;
    public static final x J;
    public static final x K;
    public static final w<Calendar> L;
    public static final x M;
    public static final w<Locale> N;
    public static final x O;
    public static final w<com.google.ads.interactivemedia.v3.a.l> P;
    public static final x Q;
    public static final x R;

    /* renamed from: a  reason: collision with root package name */
    public static final w<Class> f47a;
    public static final x b;
    public static final w<BitSet> c;
    public static final x d;
    public static final w<Boolean> e;
    public static final w<Boolean> f;
    public static final x g;
    public static final w<Number> h;
    public static final x i;
    public static final w<Number> j;
    public static final x k;
    public static final w<Number> l;
    public static final x m;
    public static final w<Number> n;
    public static final w<Number> o;
    public static final w<Number> p;
    public static final w<Number> q;
    public static final x r;
    public static final w<Character> s;
    public static final x t;
    public static final w<String> u;
    public static final w<BigDecimal> v;
    public static final w<BigInteger> w;
    public static final x x;
    public static final w<StringBuilder> y;
    public static final x z;

    static {
        w<Class> wVar = new w<Class>() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.m.1
            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, Class cls) throws IOException {
                if (cls == null) {
                    cVar.f();
                    return;
                }
                String valueOf = String.valueOf(cls.getName());
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 76);
                sb.append("Attempted to serialize java.lang.Class: ");
                sb.append(valueOf);
                sb.append(". Forgot to register a type adapter?");
                throw new UnsupportedOperationException(sb.toString());
            }

            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public Class read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
                if (aVar.f() == com.google.ads.interactivemedia.v3.a.d2.b.NULL) {
                    aVar.j();
                    return null;
                }
                throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
            }
        };
        f47a = wVar;
        b = a(Class.class, wVar);
        w<BitSet> wVar2 = new w<BitSet>() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.m.12
            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public BitSet read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
                if (aVar.f() == com.google.ads.interactivemedia.v3.a.d2.b.NULL) {
                    aVar.j();
                    return null;
                }
                BitSet bitSet = new BitSet();
                aVar.a();
                com.google.ads.interactivemedia.v3.a.d2.b f2 = aVar.f();
                int i2 = 0;
                while (f2 != com.google.ads.interactivemedia.v3.a.d2.b.END_ARRAY) {
                    int i3 = AnonymousClass26.f54a[f2.ordinal()];
                    boolean z2 = true;
                    if (i3 != 1) {
                        if (i3 == 2) {
                            z2 = aVar.i();
                        } else if (i3 == 3) {
                            String h2 = aVar.h();
                            try {
                                if (Integer.parseInt(h2) == 0) {
                                    z2 = false;
                                }
                            } catch (NumberFormatException e2) {
                                String valueOf = String.valueOf(h2);
                                throw new t(valueOf.length() != 0 ? "Error: Expecting: bitset number value (1, 0), Found: ".concat(valueOf) : new String("Error: Expecting: bitset number value (1, 0), Found: "));
                            }
                        } else {
                            String valueOf2 = String.valueOf(f2);
                            StringBuilder sb = new StringBuilder(String.valueOf(valueOf2).length() + 27);
                            sb.append("Invalid bitset value type: ");
                            sb.append(valueOf2);
                            throw new t(sb.toString());
                        }
                    } else if (aVar.m() == 0) {
                        z2 = false;
                    }
                    if (z2) {
                        bitSet.set(i2);
                    }
                    i2++;
                    f2 = aVar.f();
                }
                aVar.b();
                return bitSet;
            }

            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, BitSet bitSet) throws IOException {
                if (bitSet == null) {
                    cVar.f();
                    return;
                }
                cVar.b();
                for (int i2 = 0; i2 < bitSet.length(); i2++) {
                    cVar.a(bitSet.get(i2) ? 1L : 0L);
                }
                cVar.c();
            }
        };
        c = wVar2;
        d = a(BitSet.class, wVar2);
        e = new w<Boolean>() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.m.23
            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public Boolean read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
                if (aVar.f() == com.google.ads.interactivemedia.v3.a.d2.b.NULL) {
                    aVar.j();
                    return null;
                } else if (aVar.f() == com.google.ads.interactivemedia.v3.a.d2.b.STRING) {
                    return Boolean.valueOf(Boolean.parseBoolean(aVar.h()));
                } else {
                    return Boolean.valueOf(aVar.i());
                }
            }

            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, Boolean bool) throws IOException {
                if (bool == null) {
                    cVar.f();
                } else {
                    cVar.a(bool.booleanValue());
                }
            }
        };
        f = new w<Boolean>() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.m.27
            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public Boolean read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
                if (aVar.f() == com.google.ads.interactivemedia.v3.a.d2.b.NULL) {
                    aVar.j();
                    return null;
                }
                return Boolean.valueOf(aVar.h());
            }

            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, Boolean bool) throws IOException {
                cVar.b(bool == null ? "null" : bool.toString());
            }
        };
        g = a(Boolean.TYPE, Boolean.class, e);
        h = new w<Number>() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.m.28
            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public Number read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
                if (aVar.f() == com.google.ads.interactivemedia.v3.a.d2.b.NULL) {
                    aVar.j();
                    return null;
                }
                try {
                    return Byte.valueOf((byte) aVar.m());
                } catch (NumberFormatException e2) {
                    throw new t(e2);
                }
            }

            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, Number number) throws IOException {
                cVar.a(number);
            }
        };
        i = a(Byte.TYPE, Byte.class, h);
        j = new w<Number>() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.m.29
            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public Number read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
                if (aVar.f() == com.google.ads.interactivemedia.v3.a.d2.b.NULL) {
                    aVar.j();
                    return null;
                }
                try {
                    return Short.valueOf((short) aVar.m());
                } catch (NumberFormatException e2) {
                    throw new t(e2);
                }
            }

            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, Number number) throws IOException {
                cVar.a(number);
            }
        };
        k = a(Short.TYPE, Short.class, j);
        l = new w<Number>() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.m.30
            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public Number read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
                if (aVar.f() == com.google.ads.interactivemedia.v3.a.d2.b.NULL) {
                    aVar.j();
                    return null;
                }
                try {
                    return Integer.valueOf(aVar.m());
                } catch (NumberFormatException e2) {
                    throw new t(e2);
                }
            }

            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, Number number) throws IOException {
                cVar.a(number);
            }
        };
        m = a(Integer.TYPE, Integer.class, l);
        n = new w<Number>() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.m.31
            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public Number read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
                if (aVar.f() == com.google.ads.interactivemedia.v3.a.d2.b.NULL) {
                    aVar.j();
                    return null;
                }
                try {
                    return Long.valueOf(aVar.l());
                } catch (NumberFormatException e2) {
                    throw new t(e2);
                }
            }

            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, Number number) throws IOException {
                cVar.a(number);
            }
        };
        o = new w<Number>() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.m.32
            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public Number read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
                if (aVar.f() == com.google.ads.interactivemedia.v3.a.d2.b.NULL) {
                    aVar.j();
                    return null;
                }
                return Float.valueOf((float) aVar.k());
            }

            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, Number number) throws IOException {
                cVar.a(number);
            }
        };
        p = new w<Number>() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.m.2
            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public Number read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
                if (aVar.f() == com.google.ads.interactivemedia.v3.a.d2.b.NULL) {
                    aVar.j();
                    return null;
                }
                return Double.valueOf(aVar.k());
            }

            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, Number number) throws IOException {
                cVar.a(number);
            }
        };
        w<Number> wVar3 = new w<Number>() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.m.3
            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public Number read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
                com.google.ads.interactivemedia.v3.a.d2.b f2 = aVar.f();
                int i2 = AnonymousClass26.f54a[f2.ordinal()];
                if (i2 != 1) {
                    if (i2 == 4) {
                        aVar.j();
                        return null;
                    }
                    String valueOf = String.valueOf(f2);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 23);
                    sb.append("Expecting number, got: ");
                    sb.append(valueOf);
                    throw new t(sb.toString());
                }
                return new com.google.ads.interactivemedia.v3.a.b2.f(aVar.h());
            }

            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, Number number) throws IOException {
                cVar.a(number);
            }
        };
        q = wVar3;
        r = a(Number.class, wVar3);
        s = new w<Character>() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.m.4
            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public Character read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
                if (aVar.f() == com.google.ads.interactivemedia.v3.a.d2.b.NULL) {
                    aVar.j();
                    return null;
                }
                String h2 = aVar.h();
                if (h2.length() != 1) {
                    String valueOf = String.valueOf(h2);
                    throw new t(valueOf.length() != 0 ? "Expecting character, got: ".concat(valueOf) : new String("Expecting character, got: "));
                }
                return Character.valueOf(h2.charAt(0));
            }

            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, Character ch) throws IOException {
                cVar.b(ch == null ? null : String.valueOf(ch));
            }
        };
        t = a(Character.TYPE, Character.class, s);
        u = new w<String>() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.m.5
            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public String read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
                com.google.ads.interactivemedia.v3.a.d2.b f2 = aVar.f();
                if (f2 == com.google.ads.interactivemedia.v3.a.d2.b.NULL) {
                    aVar.j();
                    return null;
                } else if (f2 == com.google.ads.interactivemedia.v3.a.d2.b.BOOLEAN) {
                    return Boolean.toString(aVar.i());
                } else {
                    return aVar.h();
                }
            }

            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, String str) throws IOException {
                cVar.b(str);
            }
        };
        v = new w<BigDecimal>() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.m.6
            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public BigDecimal read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
                if (aVar.f() == com.google.ads.interactivemedia.v3.a.d2.b.NULL) {
                    aVar.j();
                    return null;
                }
                try {
                    return new BigDecimal(aVar.h());
                } catch (NumberFormatException e2) {
                    throw new t(e2);
                }
            }

            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, BigDecimal bigDecimal) throws IOException {
                cVar.a(bigDecimal);
            }
        };
        w = new w<BigInteger>() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.m.7
            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public BigInteger read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
                if (aVar.f() == com.google.ads.interactivemedia.v3.a.d2.b.NULL) {
                    aVar.j();
                    return null;
                }
                try {
                    return new BigInteger(aVar.h());
                } catch (NumberFormatException e2) {
                    throw new t(e2);
                }
            }

            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, BigInteger bigInteger) throws IOException {
                cVar.a(bigInteger);
            }
        };
        x = a(String.class, u);
        w<StringBuilder> wVar4 = new w<StringBuilder>() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.m.8
            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public StringBuilder read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
                if (aVar.f() == com.google.ads.interactivemedia.v3.a.d2.b.NULL) {
                    aVar.j();
                    return null;
                }
                return new StringBuilder(aVar.h());
            }

            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, StringBuilder sb) throws IOException {
                cVar.b(sb == null ? null : sb.toString());
            }
        };
        y = wVar4;
        z = a(StringBuilder.class, wVar4);
        w<StringBuffer> wVar5 = new w<StringBuffer>() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.m.9
            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public StringBuffer read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
                if (aVar.f() == com.google.ads.interactivemedia.v3.a.d2.b.NULL) {
                    aVar.j();
                    return null;
                }
                return new StringBuffer(aVar.h());
            }

            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, StringBuffer stringBuffer) throws IOException {
                cVar.b(stringBuffer == null ? null : stringBuffer.toString());
            }
        };
        A = wVar5;
        B = a(StringBuffer.class, wVar5);
        w<URL> wVar6 = new w<URL>() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.m.10
            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public URL read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
                if (aVar.f() == com.google.ads.interactivemedia.v3.a.d2.b.NULL) {
                    aVar.j();
                    return null;
                }
                String h2 = aVar.h();
                if ("null".equals(h2)) {
                    return null;
                }
                return new URL(h2);
            }

            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, URL url) throws IOException {
                cVar.b(url == null ? null : url.toExternalForm());
            }
        };
        C = wVar6;
        D = a(URL.class, wVar6);
        w<URI> wVar7 = new w<URI>() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.m.11
            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public URI read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
                if (aVar.f() == com.google.ads.interactivemedia.v3.a.d2.b.NULL) {
                    aVar.j();
                    return null;
                }
                try {
                    String h2 = aVar.h();
                    return "null".equals(h2) ? null : new URI(h2);
                } catch (URISyntaxException e2) {
                    throw new com.google.ads.interactivemedia.v3.a.m(e2);
                }
            }

            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, URI uri) throws IOException {
                cVar.b(uri == null ? null : uri.toASCIIString());
            }
        };
        E = wVar7;
        F = a(URI.class, wVar7);
        w<InetAddress> wVar8 = new w<InetAddress>() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.m.13
            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public InetAddress read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
                if (aVar.f() == com.google.ads.interactivemedia.v3.a.d2.b.NULL) {
                    aVar.j();
                    return null;
                }
                return InetAddress.getByName(aVar.h());
            }

            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, InetAddress inetAddress) throws IOException {
                cVar.b(inetAddress == null ? null : inetAddress.getHostAddress());
            }
        };
        G = wVar8;
        H = b(InetAddress.class, wVar8);
        w<UUID> wVar9 = new w<UUID>() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.m.14
            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public UUID read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
                if (aVar.f() == com.google.ads.interactivemedia.v3.a.d2.b.NULL) {
                    aVar.j();
                    return null;
                }
                return UUID.fromString(aVar.h());
            }

            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, UUID uuid) throws IOException {
                cVar.b(uuid == null ? null : uuid.toString());
            }
        };
        I = wVar9;
        J = a(UUID.class, wVar9);
        K = new x() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.m.15
            @Override // com.google.ads.interactivemedia.v3.a.x
            public <T> w<T> a(com.google.ads.interactivemedia.v3.a.f fVar, com.google.ads.interactivemedia.v3.a.c2.a<T> aVar) {
                if (aVar.a() != Timestamp.class) {
                    return null;
                }
                final w<T> a2 = fVar.a((Class) Date.class);
                return (w<T>) new w<Timestamp>() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.m.15.1
                    @Override // com.google.ads.interactivemedia.v3.a.w
                    /* renamed from: a */
                    public Timestamp read(com.google.ads.interactivemedia.v3.a.d2.a aVar2) throws IOException {
                        Date date = (Date) a2.read(aVar2);
                        if (date != null) {
                            return new Timestamp(date.getTime());
                        }
                        return null;
                    }

                    @Override // com.google.ads.interactivemedia.v3.a.w
                    /* renamed from: a */
                    public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, Timestamp timestamp) throws IOException {
                        a2.write(cVar, timestamp);
                    }
                };
            }
        };
        w<Calendar> wVar10 = new w<Calendar>() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.m.16
            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public Calendar read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
                if (aVar.f() == com.google.ads.interactivemedia.v3.a.d2.b.NULL) {
                    aVar.j();
                    return null;
                }
                aVar.c();
                int i2 = 0;
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                while (aVar.f() != com.google.ads.interactivemedia.v3.a.d2.b.END_OBJECT) {
                    String g2 = aVar.g();
                    int m2 = aVar.m();
                    if ("year".equals(g2)) {
                        i2 = m2;
                    } else if ("month".equals(g2)) {
                        i3 = m2;
                    } else if ("dayOfMonth".equals(g2)) {
                        i4 = m2;
                    } else if ("hourOfDay".equals(g2)) {
                        i5 = m2;
                    } else if ("minute".equals(g2)) {
                        i6 = m2;
                    } else if ("second".equals(g2)) {
                        i7 = m2;
                    }
                }
                aVar.d();
                return new GregorianCalendar(i2, i3, i4, i5, i6, i7);
            }

            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, Calendar calendar) throws IOException {
                if (calendar == null) {
                    cVar.f();
                    return;
                }
                cVar.d();
                cVar.a("year");
                cVar.a(calendar.get(1));
                cVar.a("month");
                cVar.a(calendar.get(2));
                cVar.a("dayOfMonth");
                cVar.a(calendar.get(5));
                cVar.a("hourOfDay");
                cVar.a(calendar.get(11));
                cVar.a("minute");
                cVar.a(calendar.get(12));
                cVar.a("second");
                cVar.a(calendar.get(13));
                cVar.e();
            }
        };
        L = wVar10;
        M = b(Calendar.class, GregorianCalendar.class, wVar10);
        w<Locale> wVar11 = new w<Locale>() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.m.17
            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public Locale read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
                String str;
                String str2;
                if (aVar.f() == com.google.ads.interactivemedia.v3.a.d2.b.NULL) {
                    aVar.j();
                    return null;
                }
                StringTokenizer stringTokenizer = new StringTokenizer(aVar.h(), "_");
                if (!stringTokenizer.hasMoreElements()) {
                    str = null;
                } else {
                    str = stringTokenizer.nextToken();
                }
                if (!stringTokenizer.hasMoreElements()) {
                    str2 = null;
                } else {
                    str2 = stringTokenizer.nextToken();
                }
                String nextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                if (str2 == null && nextToken == null) {
                    return new Locale(str);
                }
                if (nextToken == null) {
                    return new Locale(str, str2);
                }
                return new Locale(str, str2, nextToken);
            }

            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, Locale locale) throws IOException {
                cVar.b(locale == null ? null : locale.toString());
            }
        };
        N = wVar11;
        O = a(Locale.class, wVar11);
        w<com.google.ads.interactivemedia.v3.a.l> wVar12 = new w<com.google.ads.interactivemedia.v3.a.l>() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.m.18
            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public com.google.ads.interactivemedia.v3.a.l read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
                switch (AnonymousClass26.f54a[aVar.f().ordinal()]) {
                    case 1:
                        return new q(new com.google.ads.interactivemedia.v3.a.b2.f(aVar.h()));
                    case 2:
                        return new q(Boolean.valueOf(aVar.i()));
                    case 3:
                        return new q(aVar.h());
                    case 4:
                        aVar.j();
                        return n.f104a;
                    case 5:
                        com.google.ads.interactivemedia.v3.a.i iVar = new com.google.ads.interactivemedia.v3.a.i();
                        aVar.a();
                        while (aVar.e()) {
                            iVar.a(read(aVar));
                        }
                        aVar.b();
                        return iVar;
                    case 6:
                        o oVar = new o();
                        aVar.c();
                        while (aVar.e()) {
                            oVar.a(aVar.g(), read(aVar));
                        }
                        aVar.d();
                        return oVar;
                    default:
                        throw new IllegalArgumentException();
                }
            }

            @Override // com.google.ads.interactivemedia.v3.a.w
            /* renamed from: a */
            public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, com.google.ads.interactivemedia.v3.a.l lVar) throws IOException {
                if (lVar == null || lVar.j()) {
                    cVar.f();
                } else if (lVar.i()) {
                    q m2 = lVar.m();
                    if (m2.p()) {
                        cVar.a(m2.a());
                    } else if (m2.o()) {
                        cVar.a(m2.f());
                    } else {
                        cVar.b(m2.b());
                    }
                } else if (lVar.g()) {
                    cVar.b();
                    Iterator<com.google.ads.interactivemedia.v3.a.l> it = lVar.l().iterator();
                    while (it.hasNext()) {
                        write(cVar, it.next());
                    }
                    cVar.c();
                } else if (lVar.h()) {
                    cVar.d();
                    for (Map.Entry<String, com.google.ads.interactivemedia.v3.a.l> entry : lVar.k().o()) {
                        cVar.a(entry.getKey());
                        write(cVar, entry.getValue());
                    }
                    cVar.e();
                } else {
                    String valueOf = String.valueOf(lVar.getClass());
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 15);
                    sb.append("Couldn't write ");
                    sb.append(valueOf);
                    throw new IllegalArgumentException(sb.toString());
                }
            }
        };
        P = wVar12;
        Q = b(com.google.ads.interactivemedia.v3.a.l.class, wVar12);
        R = new x() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.m.19
            @Override // com.google.ads.interactivemedia.v3.a.x
            public <T> w<T> a(com.google.ads.interactivemedia.v3.a.f fVar, com.google.ads.interactivemedia.v3.a.c2.a<T> aVar) {
                Class a2 = aVar.a();
                if (!Enum.class.isAssignableFrom(a2) || a2 == Enum.class) {
                    return null;
                }
                if (!a2.isEnum()) {
                    a2 = (Class<? super Object>) a2.getSuperclass();
                }
                return new a(a2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IMASDK */
    /* renamed from: com.google.ads.interactivemedia.v3.a.b.a.m$26  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass26 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f54a;

        static {
            int[] iArr = new int[com.google.ads.interactivemedia.v3.a.d2.b.values().length];
            f54a = iArr;
            try {
                iArr[com.google.ads.interactivemedia.v3.a.d2.b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                f54a[com.google.ads.interactivemedia.v3.a.d2.b.BOOLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                f54a[com.google.ads.interactivemedia.v3.a.d2.b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                f54a[com.google.ads.interactivemedia.v3.a.d2.b.NULL.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                f54a[com.google.ads.interactivemedia.v3.a.d2.b.BEGIN_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                f54a[com.google.ads.interactivemedia.v3.a.d2.b.BEGIN_OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                f54a[com.google.ads.interactivemedia.v3.a.d2.b.END_DOCUMENT.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                f54a[com.google.ads.interactivemedia.v3.a.d2.b.NAME.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                f54a[com.google.ads.interactivemedia.v3.a.d2.b.END_OBJECT.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                f54a[com.google.ads.interactivemedia.v3.a.d2.b.END_ARRAY.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
        }
    }

    /* compiled from: IMASDK */
    /* loaded from: classes.dex */
    private static final class a<T extends Enum<T>> extends w<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Map<String, T> f55a = new HashMap();
        private final Map<T, String> b = new HashMap();

        public a(Class<T> cls) {
            T[] enumConstants;
            try {
                for (T t : cls.getEnumConstants()) {
                    String name = t.name();
                    com.google.ads.interactivemedia.v3.a.a2.c cVar = (com.google.ads.interactivemedia.v3.a.a2.c) cls.getField(name).getAnnotation(com.google.ads.interactivemedia.v3.a.a2.c.class);
                    if (cVar != null) {
                        name = cVar.a();
                        for (String str : cVar.b()) {
                            this.f55a.put(str, t);
                        }
                    }
                    this.f55a.put(name, t);
                    this.b.put(t, name);
                }
            } catch (NoSuchFieldException e) {
                throw new AssertionError();
            }
        }

        @Override // com.google.ads.interactivemedia.v3.a.w
        /* renamed from: a */
        public T read(com.google.ads.interactivemedia.v3.a.d2.a aVar) throws IOException {
            if (aVar.f() == com.google.ads.interactivemedia.v3.a.d2.b.NULL) {
                aVar.j();
                return null;
            }
            return this.f55a.get(aVar.h());
        }

        @Override // com.google.ads.interactivemedia.v3.a.w
        /* renamed from: a */
        public void write(com.google.ads.interactivemedia.v3.a.d2.c cVar, T t) throws IOException {
            cVar.b(t == null ? null : this.b.get(t));
        }
    }

    public static <TT> x a(final com.google.ads.interactivemedia.v3.a.c2.a<TT> aVar, final w<TT> wVar) {
        return new x() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.m.20
            @Override // com.google.ads.interactivemedia.v3.a.x
            public <T> w<T> a(com.google.ads.interactivemedia.v3.a.f fVar, com.google.ads.interactivemedia.v3.a.c2.a<T> aVar2) {
                if (aVar2.equals(com.google.ads.interactivemedia.v3.a.c2.a.this)) {
                    return (w<T>) (w) wVar;
                }
                return null;
            }
        };
    }

    public static <TT> x a(final Class<TT> cls, final w<TT> wVar) {
        return new x() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.m.21
            @Override // com.google.ads.interactivemedia.v3.a.x
            public <T> w<T> a(com.google.ads.interactivemedia.v3.a.f fVar, com.google.ads.interactivemedia.v3.a.c2.a<T> aVar) {
                if (aVar.a() == cls) {
                    return (w<T>) (w) wVar;
                }
                return null;
            }

            public String toString() {
                String valueOf = String.valueOf(cls.getName());
                String valueOf2 = String.valueOf(wVar);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 23 + String.valueOf(valueOf2).length());
                sb.append("Factory[type=");
                sb.append(valueOf);
                sb.append(",adapter=");
                sb.append(valueOf2);
                sb.append("]");
                return sb.toString();
            }
        };
    }

    public static <TT> x a(final Class<TT> cls, final Class<TT> cls2, final w<? super TT> wVar) {
        return new x() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.m.22
            @Override // com.google.ads.interactivemedia.v3.a.x
            public <T> w<T> a(com.google.ads.interactivemedia.v3.a.f fVar, com.google.ads.interactivemedia.v3.a.c2.a<T> aVar) {
                Class<? super T> a2 = aVar.a();
                if (a2 == cls || a2 == cls2) {
                    return wVar;
                }
                return null;
            }

            public String toString() {
                String valueOf = String.valueOf(cls2.getName());
                String valueOf2 = String.valueOf(cls.getName());
                String valueOf3 = String.valueOf(wVar);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 24 + String.valueOf(valueOf2).length() + String.valueOf(valueOf3).length());
                sb.append("Factory[type=");
                sb.append(valueOf);
                sb.append("+");
                sb.append(valueOf2);
                sb.append(",adapter=");
                sb.append(valueOf3);
                sb.append("]");
                return sb.toString();
            }
        };
    }

    public static <TT> x b(final Class<TT> cls, final Class<? extends TT> cls2, final w<? super TT> wVar) {
        return new x() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.m.24
            @Override // com.google.ads.interactivemedia.v3.a.x
            public <T> w<T> a(com.google.ads.interactivemedia.v3.a.f fVar, com.google.ads.interactivemedia.v3.a.c2.a<T> aVar) {
                Class<? super T> a2 = aVar.a();
                if (a2 == cls || a2 == cls2) {
                    return wVar;
                }
                return null;
            }

            public String toString() {
                String valueOf = String.valueOf(cls.getName());
                String valueOf2 = String.valueOf(cls2.getName());
                String valueOf3 = String.valueOf(wVar);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 24 + String.valueOf(valueOf2).length() + String.valueOf(valueOf3).length());
                sb.append("Factory[type=");
                sb.append(valueOf);
                sb.append("+");
                sb.append(valueOf2);
                sb.append(",adapter=");
                sb.append(valueOf3);
                sb.append("]");
                return sb.toString();
            }
        };
    }

    public static <TT> x b(final Class<TT> cls, final w<TT> wVar) {
        return new x() { // from class: com.google.ads.interactivemedia.v3.a.b2.a2.m.25
            @Override // com.google.ads.interactivemedia.v3.a.x
            public <T> w<T> a(com.google.ads.interactivemedia.v3.a.f fVar, com.google.ads.interactivemedia.v3.a.c2.a<T> aVar) {
                if (cls.isAssignableFrom(aVar.a())) {
                    return (w<T>) (w) wVar;
                }
                return null;
            }

            public String toString() {
                String valueOf = String.valueOf(cls.getName());
                String valueOf2 = String.valueOf(wVar);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 32 + String.valueOf(valueOf2).length());
                sb.append("Factory[typeHierarchy=");
                sb.append(valueOf);
                sb.append(",adapter=");
                sb.append(valueOf2);
                sb.append("]");
                return sb.toString();
            }
        };
    }
}
