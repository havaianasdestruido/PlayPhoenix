package com.google.android.music.store;

import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteStatement;
import android.support.v4.util.ArrayMap;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Sets;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public class InsertStatement {
    private Map<String, Integer> mColumnToIndexMap;
    private Set<String> mMissingColumnBindings;
    private SQLiteStatement mSQLiteStatement;

    /* loaded from: classes2.dex */
    public static class InsertException extends Exception {
        public InsertException(String message) {
            super(message);
        }

        public InsertException(String message, Throwable throwable) {
            super(message, throwable);
        }
    }

    private InsertStatement(SQLiteStatement statement, Map<String, Integer> columnToIndexMap) {
        this.mSQLiteStatement = statement;
        this.mColumnToIndexMap = columnToIndexMap;
        this.mMissingColumnBindings = Sets.newHashSet(columnToIndexMap.keySet());
    }

    /* loaded from: classes2.dex */
    public static class Builder {
        private ImmutableList<String> mColumns;
        private DatabaseWrapper mDatabaseWrapper;
        private String mTable;

        public Builder setDatabaseWrapper(DatabaseWrapper databaseWrapper) {
            this.mDatabaseWrapper = databaseWrapper;
            return this;
        }

        public Builder setTable(String table) {
            this.mTable = table;
            return this;
        }

        public Builder setColumns(List<String> columns) {
            Preconditions.checkArgument(columns.size() > 0, "Columns cannot be empty.");
            this.mColumns = ImmutableList.copyOf((Collection) columns);
            return this;
        }

        public InsertStatement build() {
            Preconditions.checkNotNull(this.mTable, "table must be specified");
            Preconditions.checkNotNull(this.mDatabaseWrapper, "databaseWrapper must be specified");
            Preconditions.checkNotNull(this.mColumns, "columns must be specified");
            ArrayMap arrayMap = new ArrayMap();
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            int i = 0;
            while (i < this.mColumns.size()) {
                String str = this.mColumns.get(i);
                sb.append(str);
                sb.append(",");
                sb2.append("?,");
                i++;
                arrayMap.put(str, Integer.valueOf(i));
            }
            sb.replace(sb.length() - 1, sb.length(), "");
            sb2.replace(sb2.length() - 1, sb2.length(), "");
            return new InsertStatement(this.mDatabaseWrapper.compileStatement(String.format("insert into %s (%s) values (%s)", this.mTable, sb, sb2)), arrayMap);
        }
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    private int getColumnIndexOrThrow(String columnName) {
        Integer num = this.mColumnToIndexMap.get(columnName);
        if (num == null) {
            String valueOf = String.valueOf(columnName);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Unknown column:".concat(valueOf) : new String("Unknown column:"));
        }
        return num.intValue();
    }

    public InsertStatement set(String column, Integer value) {
        if (value == null) {
            this.mSQLiteStatement.bindNull(getColumnIndexOrThrow(column));
        } else {
            this.mSQLiteStatement.bindDouble(getColumnIndexOrThrow(column), value.intValue());
        }
        this.mMissingColumnBindings.remove(column);
        return this;
    }

    public InsertStatement set(String column, String value) {
        if (value == null) {
            this.mSQLiteStatement.bindNull(getColumnIndexOrThrow(column));
        } else {
            this.mSQLiteStatement.bindString(getColumnIndexOrThrow(column), value);
        }
        this.mMissingColumnBindings.remove(column);
        return this;
    }

    public long execute() throws InsertException {
        if (this.mSQLiteStatement == null) {
            throw new InsertException("Cannot execute on closed statement");
        }
        if (this.mMissingColumnBindings.size() > 0) {
            String valueOf = String.valueOf(this.mMissingColumnBindings);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 22);
            sb.append("Missing bindings for: ");
            sb.append(valueOf);
            throw new InsertException(sb.toString());
        }
        try {
            long executeInsert = this.mSQLiteStatement.executeInsert();
            if (executeInsert == -1) {
                throw new InsertException("Unable to insert: executeInsert returned -1");
            }
            clearBindings();
            return executeInsert;
        } catch (SQLiteException e) {
            throw new InsertException("Unable to insert", e);
        }
    }

    public void clearBindings() {
        this.mSQLiteStatement.clearBindings();
        this.mMissingColumnBindings.clear();
    }

    public void close() {
        this.mSQLiteStatement.close();
        this.mSQLiteStatement = null;
    }
}
