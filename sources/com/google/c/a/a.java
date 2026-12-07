package com.google.c.a;

import java.util.Arrays;

/* compiled from: IMASDK */
/* loaded from: classes2.dex */
public abstract class a implements com.google.c.a.f<Character> {

    /* renamed from: a  reason: collision with root package name */
    public static final a f212a = c();
    public static final a b = d();
    public static final a c = e();
    public static final a d = f();
    public static final a e = g();
    public static final a f = h();
    public static final a g = i();
    public static final a h = j();
    public static final a i = k();
    public static final a j = l();
    public static final a k = m();
    public static final a l = n();
    public static final a m = a();
    public static final a n = b();

    public abstract boolean a(char c2);

    public static a a() {
        return C0196a.o;
    }

    public static a b() {
        return com.google.c.a.a.n.o;
    }

    public static a c() {
        return com.google.c.a.a.q.p;
    }

    public static a d() {
        return com.google.c.a.a.c.o;
    }

    public static a e() {
        return com.google.c.a.a.b.o;
    }

    public static a f() {
        return com.google.c.a.a.d.o;
    }

    public static a g() {
        return com.google.c.a.a.g.o;
    }

    public static a h() {
        return com.google.c.a.a.i.o;
    }

    public static a i() {
        return com.google.c.a.a.j.o;
    }

    public static a j() {
        return com.google.c.a.a.l.o;
    }

    public static a k() {
        return com.google.c.a.a.k.o;
    }

    public static a l() {
        return com.google.c.a.a.h.o;
    }

    public static a m() {
        return com.google.c.a.a.f.o;
    }

    public static a n() {
        return com.google.c.a.a.p.o;
    }

    protected a() {
    }

    public boolean a(CharSequence charSequence) {
        for (int length = charSequence.length() - 1; length >= 0; length--) {
            if (!a(charSequence.charAt(length))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.c.a.f
    @Deprecated
    public boolean a(Character ch) {
        return a(ch.charValue());
    }

    public String toString() {
        return super.toString();
    }

    /* compiled from: IMASDK */
    /* loaded from: classes2.dex */
    static abstract class e extends a {
        e() {
        }

        @Override // com.google.c.a.a, com.google.c.a.f
        @Deprecated
        public /* bridge */ /* synthetic */ boolean a(Character ch) {
            return super.a(ch);
        }
    }

    /* compiled from: IMASDK */
    /* loaded from: classes2.dex */
    static abstract class m extends e {
        private final String o;

        m(String str) {
            this.o = (String) com.google.c.a.e.a(str);
        }

        @Override // com.google.c.a.a
        public final String toString() {
            return this.o;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: IMASDK */
    /* renamed from: com.google.c.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0196a extends m {
        static final C0196a o = new C0196a();

        private C0196a() {
            super("CharMatcher.any()");
        }

        @Override // com.google.c.a.a
        public boolean a(char c) {
            return true;
        }

        @Override // com.google.c.a.a
        public boolean a(CharSequence charSequence) {
            com.google.c.a.e.a(charSequence);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: IMASDK */
    /* loaded from: classes2.dex */
    public static final class n extends m {
        static final n o = new n();

        private n() {
            super("CharMatcher.none()");
        }

        @Override // com.google.c.a.a
        public boolean a(char c) {
            return false;
        }

        @Override // com.google.c.a.a
        public boolean a(CharSequence charSequence) {
            return charSequence.length() == 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: IMASDK */
    /* loaded from: classes2.dex */
    public static final class q extends m {
        static final int o = Integer.numberOfLeadingZeros("\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".length() - 1);
        static final q p = new q();

        q() {
            super("CharMatcher.whitespace()");
        }

        @Override // com.google.c.a.a
        public boolean a(char c) {
            return "\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".charAt((48906 * c) >>> o) == c;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: IMASDK */
    /* loaded from: classes2.dex */
    public static final class c extends a {
        static final a o = new c();

        private c() {
        }

        @Override // com.google.c.a.a, com.google.c.a.f
        @Deprecated
        public /* bridge */ /* synthetic */ boolean a(Character ch) {
            return super.a(ch);
        }

        @Override // com.google.c.a.a
        public boolean a(char c) {
            if (c != ' ' && c != 133 && c != 5760) {
                if (c == 8199) {
                    return false;
                }
                if (c != 8287 && c != 12288 && c != 8232 && c != 8233) {
                    switch (c) {
                        case '\t':
                        case '\n':
                        case 11:
                        case '\f':
                        case '\r':
                            break;
                        default:
                            return c >= 8192 && c <= 8202;
                    }
                }
            }
            return true;
        }

        @Override // com.google.c.a.a
        public String toString() {
            return "CharMatcher.breakingWhitespace()";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: IMASDK */
    /* loaded from: classes2.dex */
    public static final class b extends m {
        static final b o = new b();

        b() {
            super("CharMatcher.ascii()");
        }

        @Override // com.google.c.a.a
        public boolean a(char c) {
            return c <= 127;
        }
    }

    /* compiled from: IMASDK */
    /* loaded from: classes2.dex */
    private static class o extends a {
        private final String o;
        private final char[] p;
        private final char[] q;

        @Override // com.google.c.a.a, com.google.c.a.f
        @Deprecated
        public /* bridge */ /* synthetic */ boolean a(Character ch) {
            return super.a(ch);
        }

        o(String str, char[] cArr, char[] cArr2) {
            this.o = str;
            this.p = cArr;
            this.q = cArr2;
            com.google.c.a.e.a(cArr.length == cArr2.length);
            int i = 0;
            while (i < cArr.length) {
                com.google.c.a.e.a(cArr[i] <= cArr2[i]);
                int i2 = i + 1;
                if (i2 < cArr.length) {
                    com.google.c.a.e.a(cArr2[i] < cArr[i2]);
                }
                i = i2;
            }
        }

        @Override // com.google.c.a.a
        public boolean a(char c) {
            int binarySearch = Arrays.binarySearch(this.p, c);
            if (binarySearch >= 0) {
                return true;
            }
            int i = (binarySearch ^ (-1)) - 1;
            return i >= 0 && c <= this.q[i];
        }

        @Override // com.google.c.a.a
        public String toString() {
            return this.o;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: IMASDK */
    /* loaded from: classes2.dex */
    public static final class d extends o {
        static final d o = new d();

        private static char[] o() {
            return "0٠۰߀०০੦૦୦௦౦೦൦๐໐༠၀႐០᠐᥆᧐᭐᮰᱀᱐꘠꣐꤀꩐０".toCharArray();
        }

        private static char[] p() {
            char[] cArr = new char["0٠۰߀०০੦૦୦௦౦೦൦๐໐༠၀႐០᠐᥆᧐᭐᮰᱀᱐꘠꣐꤀꩐０".length()];
            for (int i = 0; i < "0٠۰߀०০੦૦୦௦౦೦൦๐໐༠၀႐០᠐᥆᧐᭐᮰᱀᱐꘠꣐꤀꩐０".length(); i++) {
                cArr[i] = (char) ("0٠۰߀०০੦૦୦௦౦೦൦๐໐༠၀႐០᠐᥆᧐᭐᮰᱀᱐꘠꣐꤀꩐０".charAt(i) + '\t');
            }
            return cArr;
        }

        private d() {
            super("CharMatcher.digit()", o(), p());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: IMASDK */
    /* loaded from: classes2.dex */
    public static final class g extends a {
        static final g o = new g();

        private g() {
        }

        @Override // com.google.c.a.a, com.google.c.a.f
        @Deprecated
        public /* bridge */ /* synthetic */ boolean a(Character ch) {
            return super.a(ch);
        }

        @Override // com.google.c.a.a
        public boolean a(char c) {
            return Character.isDigit(c);
        }

        @Override // com.google.c.a.a
        public String toString() {
            return "CharMatcher.javaDigit()";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: IMASDK */
    /* loaded from: classes2.dex */
    public static final class i extends a {
        static final i o = new i();

        private i() {
        }

        @Override // com.google.c.a.a, com.google.c.a.f
        @Deprecated
        public /* bridge */ /* synthetic */ boolean a(Character ch) {
            return super.a(ch);
        }

        @Override // com.google.c.a.a
        public boolean a(char c) {
            return Character.isLetter(c);
        }

        @Override // com.google.c.a.a
        public String toString() {
            return "CharMatcher.javaLetter()";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: IMASDK */
    /* loaded from: classes2.dex */
    public static final class j extends a {
        static final j o = new j();

        private j() {
        }

        @Override // com.google.c.a.a, com.google.c.a.f
        @Deprecated
        public /* bridge */ /* synthetic */ boolean a(Character ch) {
            return super.a(ch);
        }

        @Override // com.google.c.a.a
        public boolean a(char c) {
            return Character.isLetterOrDigit(c);
        }

        @Override // com.google.c.a.a
        public String toString() {
            return "CharMatcher.javaLetterOrDigit()";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: IMASDK */
    /* loaded from: classes2.dex */
    public static final class l extends a {
        static final l o = new l();

        private l() {
        }

        @Override // com.google.c.a.a, com.google.c.a.f
        @Deprecated
        public /* bridge */ /* synthetic */ boolean a(Character ch) {
            return super.a(ch);
        }

        @Override // com.google.c.a.a
        public boolean a(char c) {
            return Character.isUpperCase(c);
        }

        @Override // com.google.c.a.a
        public String toString() {
            return "CharMatcher.javaUpperCase()";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: IMASDK */
    /* loaded from: classes2.dex */
    public static final class k extends a {
        static final k o = new k();

        private k() {
        }

        @Override // com.google.c.a.a, com.google.c.a.f
        @Deprecated
        public /* bridge */ /* synthetic */ boolean a(Character ch) {
            return super.a(ch);
        }

        @Override // com.google.c.a.a
        public boolean a(char c) {
            return Character.isLowerCase(c);
        }

        @Override // com.google.c.a.a
        public String toString() {
            return "CharMatcher.javaLowerCase()";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: IMASDK */
    /* loaded from: classes2.dex */
    public static final class h extends m {
        static final h o = new h();

        private h() {
            super("CharMatcher.javaIsoControl()");
        }

        @Override // com.google.c.a.a
        public boolean a(char c) {
            return c <= 31 || (c >= 127 && c <= 159);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: IMASDK */
    /* loaded from: classes2.dex */
    public static final class f extends o {
        static final f o = new f();

        private f() {
            super("CharMatcher.invisible()", "\u0000\u007f\u00ad\u0600\u061c\u06dd\u070f\u1680\u180e\u2000\u2028\u205f\u2066\u2067\u2068\u2069\u206a\u3000\ud800\ufeff\ufff9\ufffa".toCharArray(), "  \u00ad\u0604\u061c\u06dd\u070f\u1680\u180e\u200f \u2064\u2066\u2067\u2068\u2069\u206f\u3000\uf8ff\ufeff\ufff9\ufffb".toCharArray());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: IMASDK */
    /* loaded from: classes2.dex */
    public static final class p extends o {
        static final p o = new p();

        private p() {
            super("CharMatcher.singleWidth()", "\u0000־א׳\u0600ݐ\u0e00Ḁ℀ﭐﹰ｡".toCharArray(), "ӹ־ת״ۿݿ\u0e7f₯℺\ufdff\ufeffￜ".toCharArray());
        }
    }
}
