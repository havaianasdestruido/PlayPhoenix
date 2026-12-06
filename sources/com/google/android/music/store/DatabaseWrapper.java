package com.google.android.music.store;

import android.content.ContentValues;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQueryBuilder;
import android.database.sqlite.SQLiteStatement;
import android.os.CancellationSignal;
import com.google.android.music.utils.ColumnIndexableCursor;

/* loaded from: classes2.dex */
public class DatabaseWrapper {
    private static final String NO_NULL_COLUMN_HACK = null;
    private final SQLiteDatabase mDB;

    public DatabaseWrapper(SQLiteDatabase db) {
        this.mDB = db;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isWrappingDatabase(SQLiteDatabase db) {
        return this.mDB == db;
    }

    public void beginTransaction() {
        this.mDB.beginTransaction();
    }

    public void endTransaction(boolean success) {
        if (success) {
            this.mDB.setTransactionSuccessful();
        }
        this.mDB.endTransaction();
    }

    public boolean yieldIfContendedSafely() {
        return this.mDB.yieldIfContendedSafely();
    }

    public boolean yieldIfContendedSafely(long sleepAfterYieldDelay) {
        return this.mDB.yieldIfContendedSafely(sleepAfterYieldDelay);
    }

    public SQLiteStatement compileStatement(String sql) throws SQLException {
        return this.mDB.compileStatement(sql);
    }

    public ColumnIndexableCursor query(boolean distinct, String table, String[] columns, String selection, String[] selectionArgs, String groupBy, String having, String orderBy, String limit) {
        return ColumnIndexableCursor.maybeWrapCursor(this.mDB.query(distinct, table, columns, selection, selectionArgs, groupBy, having, orderBy, limit));
    }

    public ColumnIndexableCursor query(String table, String[] columns) {
        return query(table, columns, (String) null, (String[]) null, (String) null, (String) null, (String) null);
    }

    public ColumnIndexableCursor query(String table, String[] columns, String selection, String[] selectionArgs) {
        return query(table, columns, selection, selectionArgs, (String) null, (String) null, (String) null);
    }

    public ColumnIndexableCursor query(String table, String[] columns, String selection, String[] selectionArgs, String groupBy, String having, String orderBy) {
        return ColumnIndexableCursor.maybeWrapCursor(this.mDB.query(table, columns, selection, selectionArgs, groupBy, having, orderBy));
    }

    public ColumnIndexableCursor query(String table, String[] columns, String selection, String[] selectionArgs, String groupBy, String having, String orderBy, String limit) {
        return ColumnIndexableCursor.maybeWrapCursor(this.mDB.query(table, columns, selection, selectionArgs, groupBy, having, orderBy, limit));
    }

    public ColumnIndexableCursor rawQuery(String sql, String[] selectionArgs) {
        return ColumnIndexableCursor.maybeWrapCursor(this.mDB.rawQuery(sql, selectionArgs));
    }

    public ColumnIndexableCursor rawQuery(String sql, String[] selectionArgs, CancellationSignal cancellationSignal) {
        return ColumnIndexableCursor.maybeWrapCursor(this.mDB.rawQuery(sql, selectionArgs, cancellationSignal));
    }

    public long insert(String table, ContentValues values) {
        return this.mDB.insert(table, NO_NULL_COLUMN_HACK, values);
    }

    public long insertOrThrow(String table, ContentValues values) throws SQLException {
        return this.mDB.insertOrThrow(table, NO_NULL_COLUMN_HACK, values);
    }

    public long replace(String table, String nullColumnHack, ContentValues initialValues) {
        return this.mDB.replace(table, nullColumnHack, initialValues);
    }

    public long insertWithOnConflict(String table, String nullColumnHack, ContentValues initialValues, int conflictAlgorithm) {
        return this.mDB.insertWithOnConflict(table, nullColumnHack, initialValues, conflictAlgorithm);
    }

    public int delete(String table) {
        return delete(table, null, null);
    }

    public int delete(String table, String whereClause, String[] whereArgs) {
        return this.mDB.delete(table, whereClause, whereArgs);
    }

    public int update(String table, ContentValues values, String whereClause, String[] whereArgs) {
        return this.mDB.update(table, values, whereClause, whereArgs);
    }

    public int updateWithOnConflict(String table, ContentValues values, String whereClause, String[] whereArgs, int conflictAlgorithm) {
        return this.mDB.updateWithOnConflict(table, values, whereClause, whereArgs, conflictAlgorithm);
    }

    public void execSQL(String sql) throws SQLException {
        this.mDB.execSQL(sql);
    }

    public void execSQL(String sql, Object[] bindArgs) throws SQLException {
        this.mDB.execSQL(sql, bindArgs);
    }

    public String getPath() {
        return this.mDB.getPath();
    }

    public String toString() {
        return this.mDB.toString();
    }

    public ColumnIndexableCursor query(SQLiteQueryBuilder qb, String[] projectionIn, String selection, String[] selectionArgs, String groupBy, String having, String sortOrder) {
        return ColumnIndexableCursor.maybeWrapCursor(qb.query(this.mDB, projectionIn, selection, selectionArgs, groupBy, having, sortOrder));
    }

    public ColumnIndexableCursor query(SQLiteQueryBuilder qb, String[] projectionIn, String selection, String[] selectionArgs, String groupBy, String having, String sortOrder, String limit) {
        return ColumnIndexableCursor.maybeWrapCursor(qb.query(this.mDB, projectionIn, selection, selectionArgs, groupBy, having, sortOrder, limit));
    }

    public ColumnIndexableCursor query(SQLiteQueryBuilder qb, String[] projectionIn, String selection, String[] selectionArgs, String groupBy, String having, String sortOrder, String limit, CancellationSignal cancellationSignal) {
        return ColumnIndexableCursor.maybeWrapCursor(qb.query(this.mDB, projectionIn, selection, selectionArgs, groupBy, having, sortOrder, limit, cancellationSignal));
    }
}
