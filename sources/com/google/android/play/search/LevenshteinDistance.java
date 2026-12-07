package com.google.android.play.search;

import java.lang.reflect.Array;

/* loaded from: classes2.dex */
public class LevenshteinDistance {
    private final int[][] mDistanceTable;
    private final int[][] mEditTypeTable;
    private final Token[] mSource;
    private final Token[] mTarget;

    public LevenshteinDistance(Token[] source, Token[] target) {
        int length = source.length;
        int length2 = target.length;
        int i = length + 1;
        int i2 = length2 + 1;
        int[][] iArr = (int[][]) Array.newInstance(int.class, i, i2);
        int[][] iArr2 = (int[][]) Array.newInstance(int.class, i, i2);
        iArr[0][0] = 3;
        iArr2[0][0] = 0;
        for (int i3 = 1; i3 <= length; i3++) {
            iArr[i3][0] = 0;
            iArr2[i3][0] = i3;
        }
        for (int i4 = 1; i4 <= length2; i4++) {
            iArr[0][i4] = 1;
            iArr2[0][i4] = i4;
        }
        this.mEditTypeTable = iArr;
        this.mDistanceTable = iArr2;
        this.mSource = source;
        this.mTarget = target;
    }

    public int calculate() {
        int i;
        Token[] tokenArr = this.mSource;
        Token[] tokenArr2 = this.mTarget;
        int length = tokenArr.length;
        int length2 = tokenArr2.length;
        int[][] iArr = this.mDistanceTable;
        int[][] iArr2 = this.mEditTypeTable;
        for (int i2 = 1; i2 <= length; i2++) {
            int i3 = i2 - 1;
            Token token = tokenArr[i3];
            for (int i4 = 1; i4 <= length2; i4++) {
                int i5 = i4 - 1;
                int i6 = (!token.prefixOf(tokenArr2[i5])) ? 1 : 0;
                int i7 = iArr[i3][i4] + 1;
                int i8 = iArr[i2][i5] + 1;
                if (i8 >= i7) {
                    i8 = i7;
                    i = 0;
                } else {
                    i = 1;
                }
                int i9 = iArr[i3][i5] + i6;
                if (i9 < i8) {
                    i = i6 == 0 ? 3 : 2;
                    i8 = i9;
                }
                iArr[i2][i4] = i8;
                iArr2[i2][i4] = i;
            }
        }
        return iArr[length][length2];
    }

    public EditOperation[] getTargetOperations() {
        int length = this.mTarget.length;
        EditOperation[] editOperationArr = new EditOperation[length];
        int length2 = this.mSource.length;
        int[][] iArr = this.mEditTypeTable;
        while (length > 0) {
            int i = iArr[length2][length];
            if (i == 0) {
                length2--;
            } else if (i == 1) {
                length--;
                editOperationArr[length] = new EditOperation(i, length2);
            } else if (i == 2 || i == 3) {
                length--;
                length2--;
                editOperationArr[length] = new EditOperation(i, length2);
            }
        }
        return editOperationArr;
    }

    /* loaded from: classes2.dex */
    public static final class EditOperation {
        private final int mPosition;
        private final int mType;

        public EditOperation(int type, int position) {
            this.mType = type;
            this.mPosition = position;
        }

        public int getType() {
            return this.mType;
        }

        public int getPosition() {
            return this.mPosition;
        }
    }

    /* loaded from: classes2.dex */
    public static final class Token implements CharSequence {
        private final char[] mContainer;
        public final int mEnd;
        public final int mStart;

        public Token(char[] container, int start, int end) {
            this.mContainer = container;
            this.mStart = start;
            this.mEnd = end;
        }

        @Override // java.lang.CharSequence
        public int length() {
            return this.mEnd - this.mStart;
        }

        @Override // java.lang.CharSequence
        public String toString() {
            return subSequence(0, length());
        }

        public boolean prefixOf(final Token that) {
            int length = length();
            if (length > that.length()) {
                return false;
            }
            int i = this.mStart;
            int i2 = that.mStart;
            char[] cArr = this.mContainer;
            char[] cArr2 = that.mContainer;
            for (int i3 = 0; i3 < length; i3++) {
                if (Character.toLowerCase(cArr[i + i3]) != Character.toLowerCase(cArr2[i2 + i3])) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.lang.CharSequence
        public char charAt(int index) {
            return this.mContainer[index + this.mStart];
        }

        @Override // java.lang.CharSequence
        public String subSequence(int start, int end) {
            return new String(this.mContainer, this.mStart + start, length());
        }
    }
}
