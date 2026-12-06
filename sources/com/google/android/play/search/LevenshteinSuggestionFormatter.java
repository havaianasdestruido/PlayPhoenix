package com.google.android.play.search;

import android.content.Context;
import android.text.SpannableString;
import android.text.Spanned;
import com.google.android.play.search.LevenshteinDistance;

/* loaded from: classes2.dex */
public class LevenshteinSuggestionFormatter extends SuggestionFormatter {
    public LevenshteinSuggestionFormatter(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.play.search.SuggestionFormatter
    public Spanned formatSuggestion(String query, String suggestion, int matchedStyle, int unmatchedStyle) {
        int i;
        LevenshteinDistance.Token[] tokenArr = tokenize(normalizeQuery(query));
        LevenshteinDistance.Token[] tokenArr2 = tokenize(suggestion);
        int[] findMatches = findMatches(tokenArr, tokenArr2);
        SpannableString spannableString = new SpannableString(suggestion);
        int length = findMatches.length;
        for (int i2 = 0; i2 < length; i2++) {
            LevenshteinDistance.Token token = tokenArr2[i2];
            int i3 = findMatches[i2];
            if (i3 < 0) {
                i = 0;
            } else {
                i = tokenArr[i3].length();
            }
            applyTextStyle(unmatchedStyle, spannableString, token.mStart + i, token.mEnd);
            applyTextStyle(matchedStyle, spannableString, token.mStart, token.mStart + i);
        }
        return spannableString;
    }

    private String normalizeQuery(String query) {
        return query.toLowerCase();
    }

    protected int[] findMatches(LevenshteinDistance.Token[] source, LevenshteinDistance.Token[] target) {
        LevenshteinDistance levenshteinDistance = new LevenshteinDistance(source, target);
        levenshteinDistance.calculate();
        int length = target.length;
        int[] iArr = new int[length];
        LevenshteinDistance.EditOperation[] targetOperations = levenshteinDistance.getTargetOperations();
        for (int i = 0; i < length; i++) {
            if (targetOperations[i].getType() == 3) {
                iArr[i] = targetOperations[i].getPosition();
            } else {
                iArr[i] = -1;
            }
        }
        return iArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x003c, code lost:
        r1[r4] = new com.google.android.play.search.LevenshteinDistance.Token(r11, r3, r8);
        r4 = r4 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected com.google.android.play.search.LevenshteinDistance.Token[] tokenize(final java.lang.String r11) {
        /*
            r10 = this;
            int r0 = r11.length()
            char[] r11 = r11.toCharArray()
            com.google.android.play.search.LevenshteinDistance$Token[] r1 = new com.google.android.play.search.LevenshteinDistance.Token[r0]
            r2 = 0
            r3 = 0
            r4 = 0
        Le:
            if (r3 >= r0) goto L48
        L10:
            r5 = 34
            r6 = 9
            r7 = 32
            if (r3 >= r0) goto L27
            char r8 = r11[r3]
            if (r8 == r7) goto L24
            char r8 = r11[r3]
            if (r8 == r6) goto L24
            char r8 = r11[r3]
            if (r8 != r5) goto L27
        L24:
            int r3 = r3 + 1
            goto L10
        L27:
            r8 = r3
        L28:
            if (r8 >= r0) goto L39
            char r9 = r11[r8]
            if (r9 == r7) goto L39
            char r9 = r11[r8]
            if (r9 == r6) goto L39
            char r9 = r11[r8]
            if (r9 == r5) goto L39
            int r8 = r8 + 1
            goto L28
        L39:
            if (r3 == r8) goto L46
            int r5 = r4 + 1
            com.google.android.play.search.LevenshteinDistance$Token r6 = new com.google.android.play.search.LevenshteinDistance$Token
            r6.<init>(r11, r3, r8)
            r1[r4] = r6
            r4 = r5
        L46:
            r3 = r8
            goto Le
        L48:
            com.google.android.play.search.LevenshteinDistance$Token[] r11 = new com.google.android.play.search.LevenshteinDistance.Token[r4]
            java.lang.System.arraycopy(r1, r2, r11, r2, r4)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.play.search.LevenshteinSuggestionFormatter.tokenize(java.lang.String):com.google.android.play.search.LevenshteinDistance$Token[]");
    }
}
