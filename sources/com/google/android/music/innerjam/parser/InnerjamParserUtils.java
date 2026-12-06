package com.google.android.music.innerjam.parser;

import android.database.MatrixCursor;

/* loaded from: classes2.dex */
final class InnerjamParserUtils {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void setFieldInRow(MatrixCursor cursor, Object[] row, Object data, String col) {
        int columnIndex = cursor.getColumnIndex(col);
        if (columnIndex < 0) {
            String valueOf = String.valueOf(col);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Tried to set data for invalid column: ".concat(valueOf) : new String("Tried to set data for invalid column: "));
        } else {
            row[columnIndex] = data;
        }
    }
}
