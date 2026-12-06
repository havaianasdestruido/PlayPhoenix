package com.google.android.gms.internal;

import java.io.UnsupportedEncodingException;
import java.lang.Character;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

@zzlz
/* loaded from: classes.dex */
public class zzdl {
    public static int zzG(String str) {
        byte[] bytes;
        try {
            bytes = str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            bytes = str.getBytes();
        }
        return com.google.android.gms.common.util.zzr.zza(bytes, 0, bytes.length, 0);
    }

    public static String[] zzH(String str) {
        return zzd(str, false);
    }

    private static boolean zza(Character.UnicodeBlock unicodeBlock) {
        return unicodeBlock == Character.UnicodeBlock.BOPOMOFO || unicodeBlock == Character.UnicodeBlock.BOPOMOFO_EXTENDED || unicodeBlock == Character.UnicodeBlock.CJK_COMPATIBILITY || unicodeBlock == Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS || unicodeBlock == Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS_SUPPLEMENT || unicodeBlock == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS || unicodeBlock == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A || unicodeBlock == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_B || unicodeBlock == Character.UnicodeBlock.ENCLOSED_CJK_LETTERS_AND_MONTHS || unicodeBlock == Character.UnicodeBlock.HANGUL_JAMO || unicodeBlock == Character.UnicodeBlock.HANGUL_SYLLABLES || unicodeBlock == Character.UnicodeBlock.HIRAGANA || unicodeBlock == Character.UnicodeBlock.KATAKANA || unicodeBlock == Character.UnicodeBlock.KATAKANA_PHONETIC_EXTENSIONS;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0064, code lost:
        if (r4 == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0071, code lost:
        if (r4 == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0073, code lost:
        r5 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0074, code lost:
        r4 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String[] zzd(java.lang.String r11, boolean r12) {
        /*
            if (r11 != 0) goto L4
            r11 = 0
            return r11
        L4:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            char[] r1 = r11.toCharArray()
            int r11 = r11.length()
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
        L15:
            if (r3 >= r11) goto L77
            int r6 = java.lang.Character.codePointAt(r1, r3)
            int r7 = java.lang.Character.charCount(r6)
            boolean r8 = zzs(r6)
            r9 = 1
            if (r8 == 0) goto L3c
            if (r4 == 0) goto L32
            java.lang.String r4 = new java.lang.String
            int r6 = r3 - r5
            r4.<init>(r1, r5, r6)
            r0.add(r4)
        L32:
            java.lang.String r4 = new java.lang.String
            r4.<init>(r1, r3, r7)
        L37:
            r0.add(r4)
            r4 = 0
            goto L75
        L3c:
            boolean r8 = java.lang.Character.isLetterOrDigit(r6)
            if (r8 != 0) goto L71
            int r8 = java.lang.Character.getType(r6)
            r10 = 6
            if (r8 == r10) goto L71
            int r8 = java.lang.Character.getType(r6)
            r10 = 8
            if (r8 != r10) goto L52
            goto L71
        L52:
            if (r12 == 0) goto L67
            int r8 = java.lang.Character.charCount(r6)
            if (r8 != r9) goto L67
            char[] r6 = java.lang.Character.toChars(r6)
            char r6 = r6[r2]
            r8 = 39
            if (r6 != r8) goto L67
            if (r4 != 0) goto L74
            goto L73
        L67:
            if (r4 == 0) goto L75
            java.lang.String r4 = new java.lang.String
            int r6 = r3 - r5
            r4.<init>(r1, r5, r6)
            goto L37
        L71:
            if (r4 != 0) goto L74
        L73:
            r5 = r3
        L74:
            r4 = 1
        L75:
            int r3 = r3 + r7
            goto L15
        L77:
            if (r4 == 0) goto L82
            java.lang.String r11 = new java.lang.String
            int r3 = r3 - r5
            r11.<init>(r1, r5, r3)
            r0.add(r11)
        L82:
            int r11 = r0.size()
            java.lang.String[] r11 = new java.lang.String[r11]
            java.lang.Object[] r11 = r0.toArray(r11)
            java.lang.String[] r11 = (java.lang.String[]) r11
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.zzdl.zzd(java.lang.String, boolean):java.lang.String[]");
    }

    static boolean zzs(int i) {
        if (Character.isLetter(i)) {
            return zza(Character.UnicodeBlock.of(i)) || zzu(i);
        }
        return false;
    }

    public static byte[] zzt(int i) {
        ByteBuffer allocate = ByteBuffer.allocate(4);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        allocate.putInt(i);
        return allocate.array();
    }

    private static boolean zzu(int i) {
        return (i >= 65382 && i <= 65437) || (i >= 65441 && i <= 65500);
    }
}
