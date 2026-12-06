package com.google.android.music.utils;

import android.database.Cursor;
import android.database.MatrixCursor;
import android.text.TextUtils;
import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class DbUtils {
    public static final String escapeForLikeOperator(String valueToEscape, char escapeChar) {
        int length = valueToEscape.length();
        StringBuilder sb = new StringBuilder(length + 10);
        for (int i = 0; i < length; i++) {
            char charAt = valueToEscape.charAt(i);
            if (charAt == '%' || charAt == '_') {
                sb.append(escapeChar);
            } else if (charAt == escapeChar) {
                sb.append(escapeChar);
            }
            sb.append(charAt);
        }
        return sb.toString();
    }

    public static final String quoteStringValue(String valueToQuote) {
        int length = valueToQuote.length();
        StringBuilder sb = new StringBuilder(length + 2 + 12);
        sb.append('\'');
        for (int i = 0; i < length; i++) {
            char charAt = valueToQuote.charAt(i);
            sb.append(charAt);
            if (charAt == '\'') {
                sb.append('\'');
            }
        }
        sb.append('\'');
        return sb.toString();
    }

    public static StringBuffer appendIN(StringBuffer buffer, Collection<Long> longs) {
        if (longs.isEmpty()) {
            throw new IllegalArgumentException("No values for IN operator");
        }
        buffer.ensureCapacity((longs.size() + 1) * 6);
        buffer.append(" IN (");
        for (Long l : longs) {
            buffer.append(l.longValue());
            buffer.append(',');
        }
        buffer.setLength(buffer.length() - 1);
        buffer.append(") ");
        return buffer;
    }

    public static void appendIN(StringBuilder buffer, Collection<Long> longs) {
        if (longs.isEmpty()) {
            throw new IllegalArgumentException("No values for IN operator");
        }
        buffer.append(" IN (");
        for (Long l : longs) {
            buffer.append(l.longValue());
            buffer.append(',');
        }
        buffer.setLength(buffer.length() - 1);
        buffer.append(") ");
    }

    public static void stringAppendIN(StringBuilder buffer, Collection<String> strings) {
        if (strings.isEmpty()) {
            throw new IllegalArgumentException("No values for IN operator");
        }
        buffer.append(" IN (");
        for (String str : strings) {
            buffer.append(quoteStringValue(str));
            buffer.append(',');
        }
        buffer.setLength(buffer.length() - 1);
        buffer.append(") ");
    }

    public static void appendIN(StringBuilder buffer, long... longs) {
        if (longs == null || longs.length == 0) {
            throw new IllegalArgumentException("No values for IN operator");
        }
        buffer.append(" IN (");
        for (long j : longs) {
            buffer.append(j);
            buffer.append(',');
        }
        buffer.setLength(buffer.length() - 1);
        buffer.append(") ");
    }

    public static void appendIN(StringBuilder buffer, int[] ints) {
        if (ints == null || ints.length == 0) {
            throw new IllegalArgumentException("No values for IN operator");
        }
        buffer.append(" IN (");
        for (int i : ints) {
            buffer.append(i);
            buffer.append(',');
        }
        buffer.setLength(buffer.length() - 1);
        buffer.append(") ");
    }

    public static String getNotInClause(String column, Collection<Long> excludeIds) {
        if (excludeIds != null && !excludeIds.isEmpty() && !TextUtils.isEmpty(column)) {
            StringBuilder sb = new StringBuilder();
            sb.append(column);
            sb.append(" NOT");
            appendIN(sb, excludeIds);
            return sb.toString();
        }
        return "";
    }

    public static String getStringNotInClause(String column, Collection<String> excludeStrings) {
        if (excludeStrings != null && !excludeStrings.isEmpty() && !TextUtils.isEmpty(column)) {
            StringBuilder sb = new StringBuilder();
            sb.append(column);
            sb.append(" NOT");
            stringAppendIN(sb, excludeStrings);
            return sb.toString();
        }
        return "";
    }

    public static String formatProjection(String[] projection, Map<String, String> map) {
        if (projection == null || projection.length == 0) {
            throw new IllegalArgumentException("Projection must not be empty");
        }
        StringBuilder sb = new StringBuilder();
        for (String str : projection) {
            String str2 = map.get(str);
            if (str2 != null && str2.length() > 0) {
                sb.append(str2);
            } else {
                sb.append(str);
            }
            sb.append(',');
        }
        sb.setLength(sb.length() - 1);
        return sb.toString();
    }

    public static final StringBuilder addAndCondition(StringBuilder existingConditions, String andCondition) {
        return addCondition(existingConditions, andCondition, "AND");
    }

    public static StringBuilder addOrCondition(StringBuilder existingConditions, String orCondition) {
        return addCondition(existingConditions, orCondition, "OR");
    }

    private static StringBuilder addCondition(StringBuilder existingConditions, String condition, String operator) {
        if (TextUtils.isEmpty(condition)) {
            return existingConditions;
        }
        if (existingConditions == null) {
            existingConditions = new StringBuilder();
        }
        if (existingConditions.length() == 0) {
            existingConditions.append(condition);
        } else {
            existingConditions.append(' ');
            existingConditions.append(operator);
            existingConditions.append(' ');
            existingConditions.append(condition);
        }
        return existingConditions;
    }

    public static long getNullableLong(Cursor c, int columnIndex, long defaultValue) {
        if (c.isNull(columnIndex)) {
            return defaultValue;
        }
        return c.getLong(columnIndex);
    }

    public static void addRowToMatrixCursor(MatrixCursor matrixCursor, Cursor rowToAdd) {
        MatrixCursor.RowBuilder newRow = matrixCursor.newRow();
        int columnCount = matrixCursor.getColumnCount();
        for (int i = 0; i < columnCount; i++) {
            if (rowToAdd.isNull(i)) {
                newRow.add(null);
            } else {
                newRow.add(rowToAdd.getString(i));
            }
        }
    }

    public static void addRowToMatrixCursorWithFallback(MatrixCursor matrixCursor, Cursor rowToAdd, Cursor fallbackRowToAdd, List<Integer> fallbackOnMergeColsIdx) {
        MatrixCursor.RowBuilder newRow = matrixCursor.newRow();
        int columnCount = matrixCursor.getColumnCount();
        for (int i = 0; i < columnCount; i++) {
            if (rowToAdd.isNull(i)) {
                if (fallbackOnMergeColsIdx.contains(Integer.valueOf(i)) && !fallbackRowToAdd.isNull(i)) {
                    newRow.add(fallbackRowToAdd.getString(i));
                } else {
                    newRow.add(null);
                }
            } else {
                newRow.add(rowToAdd.getString(i));
            }
        }
    }

    public static String[] injectColumnIntoProjection(String[] projection, String column) {
        boolean z;
        if (projection == null || projection.length == 0 || TextUtils.isEmpty(column)) {
            return null;
        }
        int length = projection.length;
        int i = 0;
        while (true) {
            if (i < length) {
                if (!column.equals(projection[i])) {
                    i++;
                } else {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        if (!z) {
            int length2 = projection.length + 1;
            String[] strArr = new String[length2];
            for (int i2 = 0; i2 < projection.length; i2++) {
                strArr[i2] = projection[i2];
            }
            strArr[length2 - 1] = column;
            return strArr;
        }
        return projection;
    }

    public static String makePlaceHolders(int numberOfPlaceholders) {
        Preconditions.checkArgument(numberOfPlaceholders > 0, "numberOfPlaceholders must be greater than 0");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < numberOfPlaceholders; i++) {
            sb.append("?, ");
        }
        sb.setLength(sb.length() - 2);
        return sb.toString();
    }
}
