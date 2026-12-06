package repackaged.com.google.api.client.util;

import java.util.GregorianCalendar;
import java.util.TimeZone;

/* loaded from: classes2.dex */
public class DateTime {
    private static final TimeZone GMT = TimeZone.getTimeZone("GMT");
    public final boolean dateOnly;
    public final Integer tzShift;
    public final long value;

    public DateTime(final boolean dateOnly, final long value, final Integer tzShift) {
        this.dateOnly = dateOnly;
        this.value = value;
        this.tzShift = tzShift;
    }

    public String toStringRfc3339() {
        StringBuilder sb = new StringBuilder();
        GregorianCalendar gregorianCalendar = new GregorianCalendar(GMT);
        long j = this.value;
        Integer num = this.tzShift;
        if (num != null) {
            j += num.intValue() * 60000;
        }
        gregorianCalendar.setTimeInMillis(j);
        appendInt(sb, gregorianCalendar.get(1), 4);
        sb.append('-');
        appendInt(sb, gregorianCalendar.get(2) + 1, 2);
        sb.append('-');
        appendInt(sb, gregorianCalendar.get(5), 2);
        if (!this.dateOnly) {
            sb.append('T');
            appendInt(sb, gregorianCalendar.get(11), 2);
            sb.append(':');
            appendInt(sb, gregorianCalendar.get(12), 2);
            sb.append(':');
            appendInt(sb, gregorianCalendar.get(13), 2);
            if (gregorianCalendar.isSet(14)) {
                sb.append('.');
                appendInt(sb, gregorianCalendar.get(14), 3);
            }
        }
        if (num != null) {
            if (num.intValue() == 0) {
                sb.append('Z');
            } else {
                int intValue = num.intValue();
                if (num.intValue() > 0) {
                    sb.append('+');
                } else {
                    sb.append('-');
                    intValue = -intValue;
                }
                appendInt(sb, intValue / 60, 2);
                sb.append(':');
                appendInt(sb, intValue % 60, 2);
            }
        }
        return sb.toString();
    }

    public String toString() {
        return toStringRfc3339();
    }

    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof DateTime) {
            DateTime dateTime = (DateTime) o;
            return this.dateOnly == dateTime.dateOnly && this.value == dateTime.value;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0046 A[Catch: StringIndexOutOfBoundsException -> 0x00db, TryCatch #0 {StringIndexOutOfBoundsException -> 0x00db, blocks: (B:2:0x0000, B:4:0x0030, B:11:0x0046, B:16:0x008f, B:18:0x0096, B:26:0x00d1, B:21:0x00a3, B:25:0x00ca, B:27:0x00d5, B:12:0x004a, B:14:0x007c), top: B:32:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004a A[Catch: StringIndexOutOfBoundsException -> 0x00db, TryCatch #0 {StringIndexOutOfBoundsException -> 0x00db, blocks: (B:2:0x0000, B:4:0x0030, B:11:0x0046, B:16:0x008f, B:18:0x0096, B:26:0x00d1, B:21:0x00a3, B:25:0x00ca, B:27:0x00d5, B:12:0x004a, B:14:0x007c), top: B:32:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0096 A[Catch: StringIndexOutOfBoundsException -> 0x00db, TryCatch #0 {StringIndexOutOfBoundsException -> 0x00db, blocks: (B:2:0x0000, B:4:0x0030, B:11:0x0046, B:16:0x008f, B:18:0x0096, B:26:0x00d1, B:21:0x00a3, B:25:0x00ca, B:27:0x00d5, B:12:0x004a, B:14:0x007c), top: B:32:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static repackaged.com.google.api.client.util.DateTime parseRfc3339(final java.lang.String r15) throws java.lang.NumberFormatException {
        /*
            java.util.GregorianCalendar r7 = new java.util.GregorianCalendar     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
            java.util.TimeZone r0 = repackaged.com.google.api.client.util.DateTime.GMT     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
            r7.<init>(r0)     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
            r0 = 4
            r8 = 0
            java.lang.String r0 = r15.substring(r8, r0)     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
            int r1 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
            r0 = 5
            r2 = 7
            java.lang.String r0 = r15.substring(r0, r2)     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
            r2 = 1
            int r3 = r0 + (-1)
            r0 = 8
            r4 = 10
            java.lang.String r0 = r15.substring(r0, r4)     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
            int r5 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
            int r9 = r15.length()     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
            if (r9 <= r4) goto L3f
            char r0 = r15.charAt(r4)     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
            char r0 = java.lang.Character.toUpperCase(r0)     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
            r6 = 84
            if (r0 == r6) goto L3d
            goto L3f
        L3d:
            r10 = 0
            goto L40
        L3f:
            r10 = 1
        L40:
            r11 = 23
            r12 = 19
            if (r10 == 0) goto L4a
            r7.set(r1, r3, r5)     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
            goto L8f
        L4a:
            r0 = 11
            r2 = 13
            java.lang.String r0 = r15.substring(r0, r2)     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
            int r4 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
            r0 = 16
            r13 = 14
            java.lang.String r0 = r15.substring(r13, r0)     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
            int r6 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
            r0 = 17
            java.lang.String r0 = r15.substring(r0, r12)     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
            int r14 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
            r0 = r7
            r2 = r3
            r3 = r5
            r5 = r6
            r6 = r14
            r0.set(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
            char r0 = r15.charAt(r12)     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
            r1 = 46
            if (r0 != r1) goto L8d
            r0 = 20
            java.lang.String r0 = r15.substring(r0, r11)     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
            r7.set(r13, r0)     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
            r4 = 23
            goto L8f
        L8d:
            r4 = 19
        L8f:
            r0 = 0
            long r1 = r7.getTimeInMillis()     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
            if (r9 <= r4) goto Ld5
            char r0 = r15.charAt(r4)     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
            char r0 = java.lang.Character.toUpperCase(r0)     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
            r3 = 90
            if (r0 != r3) goto La3
            goto Ld1
        La3:
            int r0 = r4 + 1
            int r3 = r4 + 3
            java.lang.String r0 = r15.substring(r0, r3)     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
            int r0 = r0 * 60
            int r3 = r4 + 4
            int r5 = r4 + 6
            java.lang.String r3 = r15.substring(r3, r5)     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
            int r3 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
            int r0 = r0 + r3
            char r15 = r15.charAt(r4)     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
            r3 = 45
            if (r15 != r3) goto Lc9
            int r15 = -r0
            r8 = r15
            goto Lca
        Lc9:
            r8 = r0
        Lca:
            r15 = 60000(0xea60, float:8.4078E-41)
            int r15 = r15 * r8
            long r3 = (long) r15     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
            long r1 = r1 - r3
        Ld1:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
        Ld5:
            repackaged.com.google.api.client.util.DateTime r15 = new repackaged.com.google.api.client.util.DateTime     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
            r15.<init>(r10, r1, r0)     // Catch: java.lang.StringIndexOutOfBoundsException -> Ldb
            return r15
        Ldb:
            r15 = move-exception
            java.lang.NumberFormatException r15 = new java.lang.NumberFormatException
            java.lang.String r0 = "Invalid date/time format."
            r15.<init>(r0)
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: repackaged.com.google.api.client.util.DateTime.parseRfc3339(java.lang.String):repackaged.com.google.api.client.util.DateTime");
    }

    private static void appendInt(final StringBuilder sb, int num, int numDigits) {
        if (num < 0) {
            sb.append('-');
            num = -num;
        }
        int i = numDigits;
        int i2 = num;
        while (i2 > 0) {
            i2 /= 10;
            i--;
        }
        for (int i3 = 0; i3 < i; i3++) {
            sb.append('0');
        }
        if (num != 0) {
            sb.append(num);
        }
    }
}
