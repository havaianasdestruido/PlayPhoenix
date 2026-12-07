package com.google.ads.interactivemedia.v3.a.d2;

/* renamed from: com.google.ads.interactivemedia.v3.a.d.a reason: Phase01 Java package rename for package/type collision */

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;

/* compiled from: IMASDK */
/* loaded from: classes.dex */
public class a implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    private static final char[] f92a = ")]}'\n".toCharArray();
    private final Reader b;
    private boolean c = false;
    private final char[] d = new char[1024];
    private int e = 0;
    private int f = 0;
    private int g = 0;
    private int h = 0;
    private int i = 0;
    private long j;
    private int k;
    private String l;
    private int[] m;
    private int n;
    private String[] o;
    private int[] p;

    static {
        e.f75a = new e() { // from class: com.google.ads.interactivemedia.v3.a.d2.a.1
            @Override // com.google.ads.interactivemedia.v3.a.b2.e
            public void a(a aVar) throws IOException {
                if (!(aVar instanceof com.google.ads.interactivemedia.v3.a.b2.a2.e)) {
                    int i = aVar.i;
                    if (i == 0) {
                        i = aVar.o();
                    }
                    if (i == 13) {
                        aVar.i = 9;
                        return;
                    } else if (i == 12) {
                        aVar.i = 8;
                        return;
                    } else if (i == 14) {
                        aVar.i = 10;
                        return;
                    } else {
                        String valueOf = String.valueOf(aVar.f());
                        int v = aVar.v();
                        int w = aVar.w();
                        String q = aVar.q();
                        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 70 + String.valueOf(q).length());
                        sb.append("Expected a name but was ");
                        sb.append(valueOf);
                        sb.append(" ");
                        sb.append(" at line ");
                        sb.append(v);
                        sb.append(" column ");
                        sb.append(w);
                        sb.append(" path ");
                        sb.append(q);
                        throw new IllegalStateException(sb.toString());
                    }
                }
                ((com.google.ads.interactivemedia.v3.a.b2.a2.e) aVar).o();
            }
        };
    }

    public a(Reader reader) {
        int[] iArr = new int[32];
        this.m = iArr;
        this.n = 0;
        this.n = 0 + 1;
        iArr[0] = 6;
        this.o = new String[32];
        this.p = new int[32];
        if (reader == null) {
            throw new NullPointerException("in == null");
        }
        this.b = reader;
    }

    public final void a(boolean z) {
        this.c = z;
    }

    public final boolean p() {
        return this.c;
    }

    public void a() throws IOException {
        int i = this.i;
        if (i == 0) {
            i = o();
        }
        if (i == 3) {
            a(1);
            this.p[this.n - 1] = 0;
            this.i = 0;
            return;
        }
        String valueOf = String.valueOf(f());
        int v = v();
        int w = w();
        String q = q();
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 74 + String.valueOf(q).length());
        sb.append("Expected BEGIN_ARRAY but was ");
        sb.append(valueOf);
        sb.append(" at line ");
        sb.append(v);
        sb.append(" column ");
        sb.append(w);
        sb.append(" path ");
        sb.append(q);
        throw new IllegalStateException(sb.toString());
    }

    public void b() throws IOException {
        int i = this.i;
        if (i == 0) {
            i = o();
        }
        if (i == 4) {
            int i2 = this.n - 1;
            this.n = i2;
            int[] iArr = this.p;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
            this.i = 0;
            return;
        }
        String valueOf = String.valueOf(f());
        int v = v();
        int w = w();
        String q = q();
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 72 + String.valueOf(q).length());
        sb.append("Expected END_ARRAY but was ");
        sb.append(valueOf);
        sb.append(" at line ");
        sb.append(v);
        sb.append(" column ");
        sb.append(w);
        sb.append(" path ");
        sb.append(q);
        throw new IllegalStateException(sb.toString());
    }

    public void c() throws IOException {
        int i = this.i;
        if (i == 0) {
            i = o();
        }
        if (i == 1) {
            a(3);
            this.i = 0;
            return;
        }
        String valueOf = String.valueOf(f());
        int v = v();
        int w = w();
        String q = q();
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 75 + String.valueOf(q).length());
        sb.append("Expected BEGIN_OBJECT but was ");
        sb.append(valueOf);
        sb.append(" at line ");
        sb.append(v);
        sb.append(" column ");
        sb.append(w);
        sb.append(" path ");
        sb.append(q);
        throw new IllegalStateException(sb.toString());
    }

    public void d() throws IOException {
        int i = this.i;
        if (i == 0) {
            i = o();
        }
        if (i == 2) {
            int i2 = this.n - 1;
            this.n = i2;
            this.o[i2] = null;
            int[] iArr = this.p;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
            this.i = 0;
            return;
        }
        String valueOf = String.valueOf(f());
        int v = v();
        int w = w();
        String q = q();
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 73 + String.valueOf(q).length());
        sb.append("Expected END_OBJECT but was ");
        sb.append(valueOf);
        sb.append(" at line ");
        sb.append(v);
        sb.append(" column ");
        sb.append(w);
        sb.append(" path ");
        sb.append(q);
        throw new IllegalStateException(sb.toString());
    }

    public boolean e() throws IOException {
        int i = this.i;
        if (i == 0) {
            i = o();
        }
        return (i == 2 || i == 4) ? false : true;
    }

    public b f() throws IOException {
        int i = this.i;
        if (i == 0) {
            i = o();
        }
        switch (i) {
            case 1:
                return com.google.ads.interactivemedia.v3.a.d2.b.BEGIN_OBJECT;
            case 2:
                return com.google.ads.interactivemedia.v3.a.d2.b.END_OBJECT;
            case 3:
                return com.google.ads.interactivemedia.v3.a.d2.b.BEGIN_ARRAY;
            case 4:
                return com.google.ads.interactivemedia.v3.a.d2.b.END_ARRAY;
            case 5:
            case 6:
                return com.google.ads.interactivemedia.v3.a.d2.b.BOOLEAN;
            case 7:
                return com.google.ads.interactivemedia.v3.a.d2.b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return com.google.ads.interactivemedia.v3.a.d2.b.STRING;
            case 12:
            case 13:
            case 14:
                return com.google.ads.interactivemedia.v3.a.d2.b.NAME;
            case 15:
            case 16:
                return com.google.ads.interactivemedia.v3.a.d2.b.NUMBER;
            case 17:
                return com.google.ads.interactivemedia.v3.a.d2.b.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int o() throws IOException {
        int b;
        int[] iArr = this.m;
        int i = this.n;
        int i2 = iArr[i - 1];
        if (i2 == 1) {
            iArr[i - 1] = 2;
        } else if (i2 == 2) {
            int b2 = b(true);
            if (b2 != 44) {
                if (b2 != 59) {
                    if (b2 == 93) {
                        this.i = 4;
                        return 4;
                    }
                    throw b("Unterminated array");
                }
                x();
            }
        } else if (i2 == 3 || i2 == 5) {
            this.m[this.n - 1] = 4;
            if (i2 == 5 && (b = b(true)) != 44) {
                if (b != 59) {
                    if (b == 125) {
                        this.i = 2;
                        return 2;
                    }
                    throw b("Unterminated object");
                }
                x();
            }
            int b3 = b(true);
            if (b3 == 34) {
                this.i = 13;
                return 13;
            } else if (b3 != 39) {
                if (b3 == 125) {
                    if (i2 != 5) {
                        this.i = 2;
                        return 2;
                    }
                    throw b("Expected name");
                }
                x();
                this.e--;
                if (a((char) b3)) {
                    this.i = 14;
                    return 14;
                }
                throw b("Expected name");
            } else {
                x();
                this.i = 12;
                return 12;
            }
        } else if (i2 == 4) {
            iArr[i - 1] = 5;
            int b4 = b(true);
            if (b4 != 58) {
                if (b4 == 61) {
                    x();
                    if (this.e < this.f || b(1)) {
                        char[] cArr = this.d;
                        int i3 = this.e;
                        if (cArr[i3] == '>') {
                            this.e = i3 + 1;
                        }
                    }
                } else {
                    throw b("Expected ':'");
                }
            }
        } else if (i2 == 6) {
            if (this.c) {
                A();
            }
            this.m[this.n - 1] = 7;
        } else if (i2 == 7) {
            if (b(false) == -1) {
                this.i = 17;
                return 17;
            }
            x();
            this.e--;
        } else if (i2 == 8) {
            throw new IllegalStateException("JsonReader is closed");
        }
        int b5 = b(true);
        if (b5 == 34) {
            if (this.n == 1) {
                x();
            }
            this.i = 9;
            return 9;
        } else if (b5 != 39) {
            if (b5 != 44 && b5 != 59) {
                if (b5 == 91) {
                    this.i = 3;
                    return 3;
                } else if (b5 != 93) {
                    if (b5 == 123) {
                        this.i = 1;
                        return 1;
                    }
                    this.e--;
                    if (this.n == 1) {
                        x();
                    }
                    int r = r();
                    if (r != 0) {
                        return r;
                    }
                    int s = s();
                    if (s != 0) {
                        return s;
                    }
                    if (!a(this.d[this.e])) {
                        throw b("Expected value");
                    }
                    x();
                    this.i = 10;
                    return 10;
                } else if (i2 == 1) {
                    this.i = 4;
                    return 4;
                }
            }
            if (i2 == 1 || i2 == 2) {
                x();
                this.e--;
                this.i = 7;
                return 7;
            }
            throw b("Unexpected value");
        } else {
            x();
            this.i = 8;
            return 8;
        }
    }

    private int r() throws IOException {
        int i;
        String str;
        String str2;
        char c = this.d[this.e];
        if (c == 't' || c == 'T') {
            i = 5;
            str = "true";
            str2 = "TRUE";
        } else if (c == 'f' || c == 'F') {
            i = 6;
            str = "false";
            str2 = "FALSE";
        } else if (c != 'n' && c != 'N') {
            return 0;
        } else {
            i = 7;
            str = "null";
            str2 = "NULL";
        }
        int length = str.length();
        for (int i2 = 1; i2 < length; i2++) {
            if (this.e + i2 >= this.f && !b(i2 + 1)) {
                return 0;
            }
            char c2 = this.d[this.e + i2];
            if (c2 != str.charAt(i2) && c2 != str2.charAt(i2)) {
                return 0;
            }
        }
        if ((this.e + length < this.f || b(length + 1)) && a(this.d[this.e + length])) {
            return 0;
        }
        this.e += length;
        this.i = i;
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x00a0, code lost:
        if (a(r14) != false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00a3, code lost:
        if (r9 != 2) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00a5, code lost:
        if (r10 == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00ab, code lost:
        if (r11 != Long.MIN_VALUE) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00ad, code lost:
        if (r13 == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00af, code lost:
        if (r13 == false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00b2, code lost:
        r11 = -r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00b3, code lost:
        r18.j = r11;
        r18.e += r3;
        r18.i = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00be, code lost:
        return 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00bf, code lost:
        if (r9 == 2) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00c2, code lost:
        if (r9 == 4) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00c5, code lost:
        if (r9 != 7) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00c8, code lost:
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00ca, code lost:
        r18.k = r3;
        r18.i = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00d0, code lost:
        return 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00d1, code lost:
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int s() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.a.d2.a.s():int");
    }

    private boolean a(char c) throws IOException {
        if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
            if (c != '#') {
                if (c == ',') {
                    return false;
                }
                if (c != '/' && c != '=') {
                    if (c == '{' || c == '}' || c == ':') {
                        return false;
                    }
                    if (c != ';') {
                        switch (c) {
                            case '[':
                            case ']':
                                return false;
                            case '\\':
                                break;
                            default:
                                return true;
                        }
                    }
                }
            }
            x();
            return false;
        }
        return false;
    }

    public String g() throws IOException {
        String b;
        int i = this.i;
        if (i == 0) {
            i = o();
        }
        if (i == 14) {
            b = t();
        } else if (i == 12) {
            b = b('\'');
        } else if (i == 13) {
            b = b('\"');
        } else {
            String valueOf = String.valueOf(f());
            int v = v();
            int w = w();
            String q = q();
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 69 + String.valueOf(q).length());
            sb.append("Expected a name but was ");
            sb.append(valueOf);
            sb.append(" at line ");
            sb.append(v);
            sb.append(" column ");
            sb.append(w);
            sb.append(" path ");
            sb.append(q);
            throw new IllegalStateException(sb.toString());
        }
        this.i = 0;
        this.o[this.n - 1] = b;
        return b;
    }

    public String h() throws IOException {
        String str;
        int i = this.i;
        if (i == 0) {
            i = o();
        }
        if (i == 10) {
            str = t();
        } else if (i == 8) {
            str = b('\'');
        } else if (i == 9) {
            str = b('\"');
        } else if (i == 11) {
            str = this.l;
            this.l = null;
        } else if (i == 15) {
            str = Long.toString(this.j);
        } else if (i == 16) {
            str = new String(this.d, this.e, this.k);
            this.e += this.k;
        } else {
            String valueOf = String.valueOf(f());
            int v = v();
            int w = w();
            String q = q();
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 71 + String.valueOf(q).length());
            sb.append("Expected a string but was ");
            sb.append(valueOf);
            sb.append(" at line ");
            sb.append(v);
            sb.append(" column ");
            sb.append(w);
            sb.append(" path ");
            sb.append(q);
            throw new IllegalStateException(sb.toString());
        }
        this.i = 0;
        int[] iArr = this.p;
        int i2 = this.n - 1;
        iArr[i2] = iArr[i2] + 1;
        return str;
    }

    public boolean i() throws IOException {
        int i = this.i;
        if (i == 0) {
            i = o();
        }
        if (i == 5) {
            this.i = 0;
            int[] iArr = this.p;
            int i2 = this.n - 1;
            iArr[i2] = iArr[i2] + 1;
            return true;
        } else if (i == 6) {
            this.i = 0;
            int[] iArr2 = this.p;
            int i3 = this.n - 1;
            iArr2[i3] = iArr2[i3] + 1;
            return false;
        } else {
            String valueOf = String.valueOf(f());
            int v = v();
            int w = w();
            String q = q();
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 72 + String.valueOf(q).length());
            sb.append("Expected a boolean but was ");
            sb.append(valueOf);
            sb.append(" at line ");
            sb.append(v);
            sb.append(" column ");
            sb.append(w);
            sb.append(" path ");
            sb.append(q);
            throw new IllegalStateException(sb.toString());
        }
    }

    public void j() throws IOException {
        int i = this.i;
        if (i == 0) {
            i = o();
        }
        if (i == 7) {
            this.i = 0;
            int[] iArr = this.p;
            int i2 = this.n - 1;
            iArr[i2] = iArr[i2] + 1;
            return;
        }
        String valueOf = String.valueOf(f());
        int v = v();
        int w = w();
        String q = q();
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 67 + String.valueOf(q).length());
        sb.append("Expected null but was ");
        sb.append(valueOf);
        sb.append(" at line ");
        sb.append(v);
        sb.append(" column ");
        sb.append(w);
        sb.append(" path ");
        sb.append(q);
        throw new IllegalStateException(sb.toString());
    }

    public double k() throws IOException {
        int i = this.i;
        if (i == 0) {
            i = o();
        }
        if (i == 15) {
            this.i = 0;
            int[] iArr = this.p;
            int i2 = this.n - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.j;
        }
        if (i == 16) {
            this.l = new String(this.d, this.e, this.k);
            this.e += this.k;
        } else if (i == 8 || i == 9) {
            this.l = b(i == 8 ? '\'' : '\"');
        } else if (i == 10) {
            this.l = t();
        } else if (i != 11) {
            String valueOf = String.valueOf(f());
            int v = v();
            int w = w();
            String q = q();
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 71 + String.valueOf(q).length());
            sb.append("Expected a double but was ");
            sb.append(valueOf);
            sb.append(" at line ");
            sb.append(v);
            sb.append(" column ");
            sb.append(w);
            sb.append(" path ");
            sb.append(q);
            throw new IllegalStateException(sb.toString());
        }
        this.i = 11;
        double parseDouble = Double.parseDouble(this.l);
        if (!this.c && (Double.isNaN(parseDouble) || Double.isInfinite(parseDouble))) {
            int v2 = v();
            int w2 = w();
            String q2 = q();
            StringBuilder sb2 = new StringBuilder(String.valueOf(q2).length() + 102);
            sb2.append("JSON forbids NaN and infinities: ");
            sb2.append(parseDouble);
            sb2.append(" at line ");
            sb2.append(v2);
            sb2.append(" column ");
            sb2.append(w2);
            sb2.append(" path ");
            sb2.append(q2);
            throw new d(sb2.toString());
        }
        this.l = null;
        this.i = 0;
        int[] iArr2 = this.p;
        int i3 = this.n - 1;
        iArr2[i3] = iArr2[i3] + 1;
        return parseDouble;
    }

    public long l() throws IOException {
        int i = this.i;
        if (i == 0) {
            i = o();
        }
        if (i == 15) {
            this.i = 0;
            int[] iArr = this.p;
            int i2 = this.n - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.j;
        }
        if (i == 16) {
            this.l = new String(this.d, this.e, this.k);
            this.e += this.k;
        } else if (i == 8 || i == 9) {
            String b = b(i == 8 ? '\'' : '\"');
            this.l = b;
            try {
                long parseLong = Long.parseLong(b);
                this.i = 0;
                int[] iArr2 = this.p;
                int i3 = this.n - 1;
                iArr2[i3] = iArr2[i3] + 1;
                return parseLong;
            } catch (NumberFormatException e) {
            }
        } else {
            String valueOf = String.valueOf(f());
            int v = v();
            int w = w();
            String q = q();
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 69 + String.valueOf(q).length());
            sb.append("Expected a long but was ");
            sb.append(valueOf);
            sb.append(" at line ");
            sb.append(v);
            sb.append(" column ");
            sb.append(w);
            sb.append(" path ");
            sb.append(q);
            throw new IllegalStateException(sb.toString());
        }
        this.i = 11;
        double parseDouble = Double.parseDouble(this.l);
        long j = (long) parseDouble;
        if (j != parseDouble) {
            String str = this.l;
            int v2 = v();
            int w2 = w();
            String q2 = q();
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 69 + String.valueOf(q2).length());
            sb2.append("Expected a long but was ");
            sb2.append(str);
            sb2.append(" at line ");
            sb2.append(v2);
            sb2.append(" column ");
            sb2.append(w2);
            sb2.append(" path ");
            sb2.append(q2);
            throw new NumberFormatException(sb2.toString());
        }
        this.l = null;
        this.i = 0;
        int[] iArr3 = this.p;
        int i4 = this.n - 1;
        iArr3[i4] = iArr3[i4] + 1;
        return j;
    }

    private String b(char c) throws IOException {
        char[] cArr = this.d;
        StringBuilder sb = new StringBuilder();
        do {
            int i = this.e;
            int i2 = this.f;
            int i3 = i;
            while (i < i2) {
                int i4 = i + 1;
                char c2 = cArr[i];
                if (c2 == c) {
                    this.e = i4;
                    sb.append(cArr, i3, (i4 - i3) - 1);
                    return sb.toString();
                } else if (c2 == '\\') {
                    this.e = i4;
                    sb.append(cArr, i3, (i4 - i3) - 1);
                    sb.append(z());
                    i = this.e;
                    i2 = this.f;
                    i3 = i;
                } else {
                    if (c2 == '\n') {
                        this.g++;
                        this.h = i4;
                    }
                    i = i4;
                }
            }
            sb.append(cArr, i3, i - i3);
            this.e = i;
        } while (b(1));
        throw b("Unterminated string");
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x004c, code lost:
        x();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String t() throws java.io.IOException {
        /*
            r6 = this;
            r0 = 0
            r1 = 0
            r2 = r1
            r1 = 0
        L5:
            int r3 = r6.e
            int r4 = r3 + r1
            int r5 = r6.f
            if (r4 >= r5) goto L50
            char[] r4 = r6.d
            int r3 = r3 + r1
            char r3 = r4[r3]
            r4 = 9
            if (r3 == r4) goto L4f
            r4 = 10
            if (r3 == r4) goto L4f
            r4 = 12
            if (r3 == r4) goto L4f
            r4 = 13
            if (r3 == r4) goto L4f
            r4 = 32
            if (r3 == r4) goto L4f
            r4 = 35
            if (r3 == r4) goto L4c
            r4 = 44
            if (r3 == r4) goto L4f
            r4 = 47
            if (r3 == r4) goto L4c
            r4 = 61
            if (r3 == r4) goto L4c
            r4 = 123(0x7b, float:1.72E-43)
            if (r3 == r4) goto L4f
            r4 = 125(0x7d, float:1.75E-43)
            if (r3 == r4) goto L4f
            r4 = 58
            if (r3 == r4) goto L4f
            r4 = 59
            if (r3 == r4) goto L4c
            switch(r3) {
                case 91: goto L4f;
                case 92: goto L4c;
                case 93: goto L4f;
                default: goto L49;
            }
        L49:
            int r1 = r1 + 1
            goto L5
        L4c:
            r6.x()
        L4f:
            goto L5e
        L50:
            char[] r3 = r6.d
            int r3 = r3.length
            if (r1 >= r3) goto L60
            int r3 = r1 + 1
            boolean r3 = r6.b(r3)
            if (r3 == 0) goto L5e
            goto L5
        L5e:
            r0 = r1
            goto L7c
        L60:
            if (r2 != 0) goto L67
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
        L67:
            char[] r3 = r6.d
            int r4 = r6.e
            r2.append(r3, r4, r1)
            int r3 = r6.e
            int r3 = r3 + r1
            r6.e = r3
            r1 = 1
            boolean r1 = r6.b(r1)
            if (r1 != 0) goto L99
        L7c:
            if (r2 != 0) goto L88
            java.lang.String r1 = new java.lang.String
            char[] r2 = r6.d
            int r3 = r6.e
            r1.<init>(r2, r3, r0)
            goto L93
        L88:
            char[] r1 = r6.d
            int r3 = r6.e
            r2.append(r1, r3, r0)
            java.lang.String r1 = r2.toString()
        L93:
            int r2 = r6.e
            int r2 = r2 + r0
            r6.e = r2
            return r1
        L99:
            r1 = 0
            goto L5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.a.d2.a.t():java.lang.String");
    }

    private void c(char c) throws IOException {
        char[] cArr = this.d;
        do {
            int i = this.e;
            int i2 = this.f;
            while (i < i2) {
                int i3 = i + 1;
                char c2 = cArr[i];
                if (c2 == c) {
                    this.e = i3;
                    return;
                } else if (c2 == '\\') {
                    this.e = i3;
                    z();
                    i = this.e;
                    i2 = this.f;
                } else {
                    if (c2 == '\n') {
                        this.g++;
                        this.h = i3;
                    }
                    i = i3;
                }
            }
            this.e = i;
        } while (b(1));
        throw b("Unterminated string");
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0048, code lost:
        x();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void u() throws java.io.IOException {
        /*
            r4 = this;
        L0:
            r0 = 0
        L1:
            int r1 = r4.e
            int r2 = r1 + r0
            int r3 = r4.f
            if (r2 >= r3) goto L51
            char[] r2 = r4.d
            int r1 = r1 + r0
            char r1 = r2[r1]
            r2 = 9
            if (r1 == r2) goto L4b
            r2 = 10
            if (r1 == r2) goto L4b
            r2 = 12
            if (r1 == r2) goto L4b
            r2 = 13
            if (r1 == r2) goto L4b
            r2 = 32
            if (r1 == r2) goto L4b
            r2 = 35
            if (r1 == r2) goto L48
            r2 = 44
            if (r1 == r2) goto L4b
            r2 = 47
            if (r1 == r2) goto L48
            r2 = 61
            if (r1 == r2) goto L48
            r2 = 123(0x7b, float:1.72E-43)
            if (r1 == r2) goto L4b
            r2 = 125(0x7d, float:1.75E-43)
            if (r1 == r2) goto L4b
            r2 = 58
            if (r1 == r2) goto L4b
            r2 = 59
            if (r1 == r2) goto L48
            switch(r1) {
                case 91: goto L4b;
                case 92: goto L48;
                case 93: goto L4b;
                default: goto L45;
            }
        L45:
            int r0 = r0 + 1
            goto L1
        L48:
            r4.x()
        L4b:
            int r1 = r4.e
            int r1 = r1 + r0
            r4.e = r1
            return
        L51:
            int r1 = r1 + r0
            r4.e = r1
            r0 = 1
            boolean r0 = r4.b(r0)
            if (r0 != 0) goto L5c
            return
        L5c:
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.a.d2.a.u():void");
    }

    public int m() throws IOException {
        int i = this.i;
        if (i == 0) {
            i = o();
        }
        if (i == 15) {
            long j = this.j;
            int i2 = (int) j;
            if (j != i2) {
                long j2 = this.j;
                int v = v();
                int w = w();
                String q = q();
                StringBuilder sb = new StringBuilder(String.valueOf(q).length() + 89);
                sb.append("Expected an int but was ");
                sb.append(j2);
                sb.append(" at line ");
                sb.append(v);
                sb.append(" column ");
                sb.append(w);
                sb.append(" path ");
                sb.append(q);
                throw new NumberFormatException(sb.toString());
            }
            this.i = 0;
            int[] iArr = this.p;
            int i3 = this.n - 1;
            iArr[i3] = iArr[i3] + 1;
            return i2;
        }
        if (i == 16) {
            this.l = new String(this.d, this.e, this.k);
            this.e += this.k;
        } else if (i == 8 || i == 9) {
            String b = b(i == 8 ? '\'' : '\"');
            this.l = b;
            try {
                int parseInt = Integer.parseInt(b);
                this.i = 0;
                int[] iArr2 = this.p;
                int i4 = this.n - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return parseInt;
            } catch (NumberFormatException e) {
            }
        } else {
            String valueOf = String.valueOf(f());
            int v2 = v();
            int w2 = w();
            String q2 = q();
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 69 + String.valueOf(q2).length());
            sb2.append("Expected an int but was ");
            sb2.append(valueOf);
            sb2.append(" at line ");
            sb2.append(v2);
            sb2.append(" column ");
            sb2.append(w2);
            sb2.append(" path ");
            sb2.append(q2);
            throw new IllegalStateException(sb2.toString());
        }
        this.i = 11;
        double parseDouble = Double.parseDouble(this.l);
        int i5 = (int) parseDouble;
        if (i5 != parseDouble) {
            String str = this.l;
            int v3 = v();
            int w3 = w();
            String q3 = q();
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 69 + String.valueOf(q3).length());
            sb3.append("Expected an int but was ");
            sb3.append(str);
            sb3.append(" at line ");
            sb3.append(v3);
            sb3.append(" column ");
            sb3.append(w3);
            sb3.append(" path ");
            sb3.append(q3);
            throw new NumberFormatException(sb3.toString());
        }
        this.l = null;
        this.i = 0;
        int[] iArr3 = this.p;
        int i6 = this.n - 1;
        iArr3[i6] = iArr3[i6] + 1;
        return i5;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.i = 0;
        this.m[0] = 8;
        this.n = 1;
        this.b.close();
    }

    public void n() throws IOException {
        int i = 0;
        do {
            int i2 = this.i;
            if (i2 == 0) {
                i2 = o();
            }
            if (i2 == 3) {
                a(1);
                i++;
            } else if (i2 == 1) {
                a(3);
                i++;
            } else if (i2 == 4) {
                this.n--;
                i--;
            } else if (i2 == 2) {
                this.n--;
                i--;
            } else if (i2 == 14 || i2 == 10) {
                u();
            } else if (i2 == 8 || i2 == 12) {
                c('\'');
            } else if (i2 == 9 || i2 == 13) {
                c('\"');
            } else if (i2 == 16) {
                this.e += this.k;
            }
            this.i = 0;
        } while (i != 0);
        int[] iArr = this.p;
        int i3 = this.n;
        int i4 = i3 - 1;
        iArr[i4] = iArr[i4] + 1;
        this.o[i3 - 1] = "null";
    }

    private void a(int i) {
        int i2 = this.n;
        int[] iArr = this.m;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[i2 * 2];
            int[] iArr3 = new int[i2 * 2];
            String[] strArr = new String[i2 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            System.arraycopy(this.p, 0, iArr3, 0, this.n);
            System.arraycopy(this.o, 0, strArr, 0, this.n);
            this.m = iArr2;
            this.p = iArr3;
            this.o = strArr;
        }
        int[] iArr4 = this.m;
        int i3 = this.n;
        this.n = i3 + 1;
        iArr4[i3] = i;
    }

    private boolean b(int i) throws IOException {
        int i2;
        char[] cArr = this.d;
        int i3 = this.h;
        int i4 = this.e;
        this.h = i3 - i4;
        int i5 = this.f;
        if (i5 != i4) {
            int i6 = i5 - i4;
            this.f = i6;
            System.arraycopy(cArr, i4, cArr, 0, i6);
        } else {
            this.f = 0;
        }
        this.e = 0;
        do {
            Reader reader = this.b;
            int i7 = this.f;
            int read = reader.read(cArr, i7, cArr.length - i7);
            if (read == -1) {
                return false;
            }
            int i8 = this.f + read;
            this.f = i8;
            if (this.g == 0 && (i2 = this.h) == 0 && i8 > 0 && cArr[0] == 65279) {
                this.e++;
                this.h = i2 + 1;
                i++;
            }
        } while (this.f < i);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int v() {
        return this.g + 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int w() {
        return (this.e - this.h) + 1;
    }

    private int b(boolean z) throws IOException {
        char[] cArr = this.d;
        int i = this.e;
        int i2 = this.f;
        while (true) {
            if (i == i2) {
                this.e = i;
                if (b(1)) {
                    i = this.e;
                    i2 = this.f;
                } else if (z) {
                    String valueOf = String.valueOf("End of input at line ");
                    int v = v();
                    int w = w();
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 30);
                    sb.append(valueOf);
                    sb.append(v);
                    sb.append(" column ");
                    sb.append(w);
                    throw new EOFException(sb.toString());
                } else {
                    return -1;
                }
            }
            int i3 = i + 1;
            char c = cArr[i];
            if (c == '\n') {
                this.g++;
                this.h = i3;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c == '/') {
                    this.e = i3;
                    if (i3 == i2) {
                        this.e = i3 - 1;
                        boolean b = b(2);
                        this.e++;
                        if (!b) {
                            return c;
                        }
                    }
                    x();
                    int i4 = this.e;
                    char c2 = cArr[i4];
                    if (c2 != '*') {
                        if (c2 == '/') {
                            this.e = i4 + 1;
                            y();
                            i = this.e;
                            i2 = this.f;
                        } else {
                            return c;
                        }
                    } else {
                        this.e = i4 + 1;
                        if (a("*/")) {
                            i = this.e + 2;
                            i2 = this.f;
                        } else {
                            throw b("Unterminated comment");
                        }
                    }
                } else if (c == '#') {
                    this.e = i3;
                    x();
                    y();
                    i = this.e;
                    i2 = this.f;
                } else {
                    this.e = i3;
                    return c;
                }
            }
            i = i3;
        }
    }

    private void x() throws IOException {
        if (!this.c) {
            throw b("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private void y() throws IOException {
        char c;
        do {
            if (this.e < this.f || b(1)) {
                char[] cArr = this.d;
                int i = this.e;
                int i2 = i + 1;
                this.e = i2;
                c = cArr[i];
                if (c == '\n') {
                    this.g++;
                    this.h = i2;
                    return;
                }
            } else {
                return;
            }
        } while (c != '\r');
    }

    private boolean a(String str) throws IOException {
        while (true) {
            if (this.e + str.length() > this.f && !b(str.length())) {
                return false;
            }
            char[] cArr = this.d;
            int i = this.e;
            if (cArr[i] != '\n') {
                for (int i2 = 0; i2 < str.length(); i2++) {
                    if (this.d[this.e + i2] != str.charAt(i2)) {
                        break;
                    }
                }
                return true;
            }
            this.g++;
            this.h = i + 1;
            this.e++;
        }
    }

    public String toString() {
        String valueOf = String.valueOf(getClass().getSimpleName());
        int v = v();
        int w = w();
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 39);
        sb.append(valueOf);
        sb.append(" at line ");
        sb.append(v);
        sb.append(" column ");
        sb.append(w);
        return sb.toString();
    }

    public String q() {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i = this.n;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.m[i2];
            if (i3 == 1 || i3 == 2) {
                sb.append('[');
                sb.append(this.p[i2]);
                sb.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sb.append('.');
                String[] strArr = this.o;
                if (strArr[i2] != null) {
                    sb.append(strArr[i2]);
                }
            }
        }
        return sb.toString();
    }

    private char z() throws IOException {
        int i;
        if (this.e == this.f && !b(1)) {
            throw b("Unterminated escape sequence");
        }
        char[] cArr = this.d;
        int i2 = this.e;
        int i3 = i2 + 1;
        this.e = i3;
        char c = cArr[i2];
        if (c == '\n') {
            this.g++;
            this.h = i3;
        } else if (c == 'b') {
            return '\b';
        } else {
            if (c == 'f') {
                return '\f';
            }
            if (c == 'n') {
                return '\n';
            }
            if (c == 'r') {
                return '\r';
            }
            if (c == 't') {
                return '\t';
            }
            if (c == 'u') {
                if (i3 + 4 > this.f && !b(4)) {
                    throw b("Unterminated escape sequence");
                }
                char c2 = 0;
                int i4 = this.e;
                int i5 = i4 + 4;
                while (i4 < i5) {
                    char c3 = this.d[i4];
                    char c4 = (char) (c2 << 4);
                    if (c3 >= '0' && c3 <= '9') {
                        i = c3 - '0';
                    } else if (c3 >= 'a' && c3 <= 'f') {
                        i = (c3 - 'a') + 10;
                    } else if (c3 >= 'A' && c3 <= 'F') {
                        i = (c3 - 'A') + 10;
                    } else {
                        String valueOf = String.valueOf(new String(this.d, this.e, 4));
                        throw new NumberFormatException(valueOf.length() != 0 ? "\\u".concat(valueOf) : new String("\\u"));
                    }
                    c2 = (char) (c4 + i);
                    i4++;
                }
                this.e += 4;
                return c2;
            }
        }
        return c;
    }

    private IOException b(String str) throws IOException {
        int v = v();
        int w = w();
        String q = q();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 45 + String.valueOf(q).length());
        sb.append(str);
        sb.append(" at line ");
        sb.append(v);
        sb.append(" column ");
        sb.append(w);
        sb.append(" path ");
        sb.append(q);
        throw new d(sb.toString());
    }

    private void A() throws IOException {
        b(true);
        int i = this.e - 1;
        this.e = i;
        char[] cArr = f92a;
        if (i + cArr.length > this.f && !b(cArr.length)) {
            return;
        }
        int i2 = 0;
        while (true) {
            char[] cArr2 = f92a;
            if (i2 < cArr2.length) {
                if (this.d[this.e + i2] == cArr2[i2]) {
                    i2++;
                } else {
                    return;
                }
            } else {
                this.e += cArr2.length;
                return;
            }
        }
    }
}
