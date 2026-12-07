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
        return C_n.o;
    }

    public static a c() {
        return com.google.c.a.a.q.p;
    }

    public static a d() {
        return C_c.o;
    }

    public static a e() {
        return C_b.o;
    }

    public static a f() {
        return C_d.o;
    }

    public static a g() {
        return C_g.o;
    }

    public static a h() {
        return C_i.o;
    }

    public static a i() {
        return C_j.o;
    }

    public static a j() {
        return C_l.o;
    }

    public static a k() {
        return C_k.o;
    }

    public static a l() {
        return C_h.o;
    }

    public static a m() {
        return C_f.o;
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
    public static final class C_n extends m {
        static final C_n o = new C_n();

        private C_n() {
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
    public static final class C_c extends a {
        static final a o = new C_c();

        private C_c() {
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
    public static final class C_b extends m {
        static final C_b o = new C_b();

        C_b() {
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
    public static final class C_d extends o {
        static final C_d o = new C_d();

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

        private C_d() {
            super("CharMatcher.digit()", o(), p());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: IMASDK */
    /* loaded from: classes2.dex */
    public static final class C_g extends a {
        static final C_g o = new C_g();

        private C_g() {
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
    public static final class C_i extends a {
        static final C_i o = new C_i();

        private C_i() {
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
    public static final class C_j extends a {
        static final C_j o = new C_j();

        private C_j() {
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
    public static final class C_l extends a {
        static final C_l o = new C_l();

        private C_l() {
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
    public static final class C_k extends a {
        static final C_k o = new C_k();

        private C_k() {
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
    public static final class C_h extends m {
        static final C_h o = new C_h();

        private C_h() {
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
    public static final class C_f extends o {
        static final C_f o = new C_f();

        private C_f() {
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
