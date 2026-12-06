package com.google.android.music.store.utils;

import android.content.ContentValues;
import com.google.android.music.store.DatabaseWrapper;
import com.google.android.music.utils.CloseableIterator;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.CursorIterator;
import com.google.android.music.utils.IOUtils;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public class DatabaseRepositoryHelper<T> {
    private final DatabaseWrapperProvider mDatabaseWrapperProvider;
    private final Mapper<ColumnIndexableCursor, T> mFromCursorMapper;
    private final String mIdColumnName;
    private final IdExtractor<T> mIdExtractor;
    private final String mTableName;
    private final Mapper<T, ContentValues> mToContentValuesMapper;

    public DatabaseRepositoryHelper(DatabaseWrapperProvider databaseWrapperProvider, String tableName, String idColumnName, IdExtractor<T> idExtractor, Mapper<ColumnIndexableCursor, T> fromCursorMapper, Mapper<T, ContentValues> toContentValuesMapper) {
        this.mDatabaseWrapperProvider = databaseWrapperProvider;
        this.mTableName = tableName;
        this.mIdColumnName = idColumnName;
        this.mIdExtractor = idExtractor;
        this.mFromCursorMapper = fromCursorMapper;
        this.mToContentValuesMapper = toContentValuesMapper;
    }

    public long count(String selection, String[] selectionArgs) {
        ColumnIndexableCursor query = this.mDatabaseWrapperProvider.getDatabaseWrapper().query(this.mTableName, new String[]{"count(*)"}, selection, selectionArgs);
        try {
            if (query.moveToNext()) {
                return query.getLong(0);
            }
            throw new IllegalStateException(String.format("Count query on %s with selection: %s returned no results", this.mTableName, selectionArgs));
        } finally {
            IOUtils.safeClose(query);
        }
    }

    public List<T> query(String selection, String[] selectionArgs) {
        return query(selection, selectionArgs, null);
    }

    public List<T> query(String selection, String[] selectionArgs, String orderBy) {
        CloseableIterator<T> queryWithIterator = queryWithIterator(selection, selectionArgs, orderBy);
        try {
            return ImmutableList.copyOf(queryWithIterator);
        } finally {
            IOUtils.safeClose(queryWithIterator);
        }
    }

    public CloseableIterator<T> queryWithIterator(String selection, String[] selectionArgs, String orderBy) {
        return new CursorIterator(this.mDatabaseWrapperProvider.getDatabaseWrapper().query(this.mTableName, (String[]) null, selection, selectionArgs, (String) null, (String) null, orderBy), this.mFromCursorMapper);
    }

    public long insert(T item) {
        return insert((Collection) ImmutableList.of(item)).get(0).longValue();
    }

    public List<Long> insert(Collection<T> items) {
        if (items.size() == 0) {
            return ImmutableList.of();
        }
        DatabaseWrapper databaseWrapper = this.mDatabaseWrapperProvider.getDatabaseWrapper();
        databaseWrapper.beginTransaction();
        boolean z = false;
        try {
            ImmutableList.Builder builder = new ImmutableList.Builder();
            for (T t : items) {
                builder.add((ImmutableList.Builder) Long.valueOf(databaseWrapper.insert(this.mTableName, this.mToContentValuesMapper.map(t))));
            }
            z = true;
            return builder.build();
        } finally {
            databaseWrapper.endTransaction(z);
        }
    }

    public List<Long> replace(Collection<T> items) {
        if (items.size() == 0) {
            return ImmutableList.of();
        }
        DatabaseWrapper databaseWrapper = this.mDatabaseWrapperProvider.getDatabaseWrapper();
        databaseWrapper.beginTransaction();
        boolean z = false;
        try {
            ImmutableList.Builder builder = new ImmutableList.Builder();
            for (T t : items) {
                ContentValues map = this.mToContentValuesMapper.map(t);
                map.put(this.mIdColumnName, this.mIdExtractor.getIdAsString(t));
                builder.add((ImmutableList.Builder) Long.valueOf(databaseWrapper.replace(this.mTableName, null, map)));
            }
            z = true;
            return builder.build();
        } finally {
            databaseWrapper.endTransaction(z);
        }
    }

    public List<Boolean> delete(List<T> items) {
        if (items.size() == 0) {
            return ImmutableList.of();
        }
        ImmutableList.Builder builder = new ImmutableList.Builder();
        if (items.isEmpty()) {
            return builder.build();
        }
        DatabaseWrapper databaseWrapper = this.mDatabaseWrapperProvider.getDatabaseWrapper();
        databaseWrapper.beginTransaction();
        boolean z = false;
        try {
            for (T t : items) {
                if (t == null) {
                    throw new NullPointerException("Null item in deletion list");
                }
                builder.add((ImmutableList.Builder) Boolean.valueOf(databaseWrapper.delete(this.mTableName, String.format("%s = ?", this.mIdColumnName), new String[]{this.mIdExtractor.getIdAsString(t)}) != 0));
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            ImmutableList build = builder.build();
            databaseWrapper.endTransaction(true);
            return build;
        } catch (Throwable th2) {
            th = th2;
            z = true;
            databaseWrapper.endTransaction(z);
            throw th;
        }
    }

    public int delete(String selection, String[] selectionArgs) {
        DatabaseWrapper databaseWrapper = this.mDatabaseWrapperProvider.getDatabaseWrapper();
        databaseWrapper.beginTransaction();
        try {
            int delete = databaseWrapper.delete(this.mTableName, selection, selectionArgs);
            databaseWrapper.endTransaction(true);
            return delete;
        } catch (Throwable th) {
            databaseWrapper.endTransaction(false);
            throw th;
        }
    }
}
