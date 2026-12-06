package com.google.android.music.utils;

import android.database.MatrixCursor;
import com.google.common.collect.ImmutableMap;
import java.util.List;

/* loaded from: classes2.dex */
public class MatrixCursorBuilder {
    private final ImmutableMap<String, Integer> mColumnNameMap;
    private final MatrixCursor mMatrixCursor;

    public MatrixCursorBuilder(List<String> columnNames, int initialCapacity) {
        this.mMatrixCursor = new MatrixCursor((String[]) columnNames.toArray(new String[columnNames.size()]), initialCapacity);
        ImmutableMap.Builder builder = ImmutableMap.builder();
        for (int i = 0; i < columnNames.size(); i++) {
            builder.put(columnNames.get(i), Integer.valueOf(i));
        }
        this.mColumnNameMap = builder.build();
    }

    public RowBuilder newRowBuilder() {
        return new RowBuilder();
    }

    public MatrixCursor build() {
        return this.mMatrixCursor;
    }

    /* loaded from: classes2.dex */
    public class RowBuilder {
        private Object[] mRow;

        private RowBuilder() {
            this.mRow = new Object[MatrixCursorBuilder.this.mColumnNameMap.size()];
        }

        public RowBuilder setIfPresent(String columnName, String value) {
            return setIfPresentInternal(columnName, value);
        }

        public RowBuilder setIfPresent(String columnName, Integer value) {
            return setIfPresentInternal(columnName, value);
        }

        public RowBuilder setIfPresent(String columnName, Long value) {
            return setIfPresentInternal(columnName, value);
        }

        public RowBuilder reset() {
            for (int i = 0; i < MatrixCursorBuilder.this.mColumnNameMap.size(); i++) {
                this.mRow[i] = null;
            }
            return this;
        }

        public RowBuilder addRowAndReset() {
            MatrixCursorBuilder.this.mMatrixCursor.addRow(this.mRow);
            reset();
            return this;
        }

        private RowBuilder setIfPresentInternal(String columnName, Object value) {
            Integer num = (Integer) MatrixCursorBuilder.this.mColumnNameMap.get(columnName);
            if (num != null) {
                this.mRow[num.intValue()] = value;
            }
            return this;
        }
    }
}
