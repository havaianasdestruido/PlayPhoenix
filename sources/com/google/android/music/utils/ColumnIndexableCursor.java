package com.google.android.music.utils;

import android.content.ContentResolver;
import android.database.AbstractCursor;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.google.common.base.Preconditions;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public class ColumnIndexableCursor implements Cursor {
    private Cursor mCursor;

    public ColumnIndexableCursor(Cursor cursor) {
        Preconditions.checkNotNull(cursor);
        this.mCursor = cursor;
    }

    @Override // android.database.Cursor
    public int getCount() {
        return this.mCursor.getCount();
    }

    @Override // android.database.Cursor
    public int getPosition() {
        return this.mCursor.getPosition();
    }

    @Override // android.database.Cursor
    public boolean move(int i) {
        return this.mCursor.move(i);
    }

    @Override // android.database.Cursor
    public boolean moveToPosition(int i) {
        return this.mCursor.moveToPosition(i);
    }

    @Override // android.database.Cursor
    public boolean moveToFirst() {
        return this.mCursor.moveToFirst();
    }

    @Override // android.database.Cursor
    public boolean moveToLast() {
        return this.mCursor.moveToLast();
    }

    @Override // android.database.Cursor
    public boolean moveToNext() {
        return this.mCursor.moveToNext();
    }

    @Override // android.database.Cursor
    public boolean moveToPrevious() {
        return this.mCursor.moveToPrevious();
    }

    @Override // android.database.Cursor
    public boolean isFirst() {
        return this.mCursor.isFirst();
    }

    @Override // android.database.Cursor
    public boolean isLast() {
        return this.mCursor.isLast();
    }

    @Override // android.database.Cursor
    public boolean isBeforeFirst() {
        return this.mCursor.isBeforeFirst();
    }

    @Override // android.database.Cursor
    public boolean isAfterLast() {
        return this.mCursor.isAfterLast();
    }

    @Override // android.database.Cursor
    public int getColumnIndex(String s) {
        return this.mCursor.getColumnIndex(s);
    }

    @Override // android.database.Cursor
    public int getColumnIndexOrThrow(String s) throws IllegalArgumentException {
        return this.mCursor.getColumnIndexOrThrow(s);
    }

    @Override // android.database.Cursor
    public String getColumnName(int columnIndex) {
        return this.mCursor.getColumnName(columnIndex);
    }

    @Override // android.database.Cursor
    public String[] getColumnNames() {
        return this.mCursor.getColumnNames();
    }

    @Override // android.database.Cursor
    public int getColumnCount() {
        return this.mCursor.getColumnCount();
    }

    @Override // android.database.Cursor
    public byte[] getBlob(int columnIndex) {
        return this.mCursor.getBlob(columnIndex);
    }

    public byte[] getBlob(String columnName) {
        return getBlob(getColumnIndexOrThrow(columnName));
    }

    @Override // android.database.Cursor
    public String getString(int columnIndex) {
        return this.mCursor.getString(columnIndex);
    }

    public String getString(int columnIndex, String defaultValue) {
        if (isNull(columnIndex)) {
            return defaultValue;
        }
        return getString(columnIndex);
    }

    public String getString(String columnName) {
        return getString(getColumnIndexOrThrow(columnName));
    }

    public String getString(String columnName, String defaultValue) {
        return getString(getColumnIndexOrThrow(columnName), defaultValue);
    }

    @Override // android.database.Cursor
    public void copyStringToBuffer(int i, CharArrayBuffer charArrayBuffer) {
        this.mCursor.copyStringToBuffer(i, charArrayBuffer);
    }

    @Override // android.database.Cursor
    public short getShort(int columnIndex) {
        return this.mCursor.getShort(columnIndex);
    }

    public int getInt(int columnIndex, int defaultValue) {
        if (isNull(columnIndex)) {
            return defaultValue;
        }
        return getInt(columnIndex);
    }

    @Override // android.database.Cursor
    public int getInt(int columnIndex) {
        return this.mCursor.getInt(columnIndex);
    }

    public int getInt(String columnName) {
        return getInt(getColumnIndexOrThrow(columnName));
    }

    public int getInt(String columnName, int defaultValue) {
        return getInt(getColumnIndexOrThrow(columnName), defaultValue);
    }

    public long getLong(int columnIndex, long defaultValue) {
        if (isNull(columnIndex)) {
            return defaultValue;
        }
        return getLong(columnIndex);
    }

    @Override // android.database.Cursor
    public long getLong(int columnIndex) {
        return this.mCursor.getLong(columnIndex);
    }

    public long getLong(String columnName) {
        return this.mCursor.getLong(getColumnIndexOrThrow(columnName));
    }

    public long getLong(String columnName, long defaultValue) {
        return getLong(getColumnIndexOrThrow(columnName), defaultValue);
    }

    @Override // android.database.Cursor
    public float getFloat(int columnIndex) {
        return this.mCursor.getFloat(columnIndex);
    }

    public float getFloat(int columnIndex, float defaultValue) {
        if (isNull(columnIndex)) {
            return defaultValue;
        }
        return getFloat(columnIndex);
    }

    public float getFloat(String columnName, float defaultValue) {
        return getFloat(getColumnIndexOrThrow(columnName), defaultValue);
    }

    @Override // android.database.Cursor
    public double getDouble(int columnIndex) {
        return this.mCursor.getDouble(columnIndex);
    }

    @Override // android.database.Cursor
    public int getType(int columnIndex) {
        return this.mCursor.getType(columnIndex);
    }

    @Override // android.database.Cursor
    public boolean isNull(int columnIndex) {
        return this.mCursor.isNull(columnIndex);
    }

    public boolean isNull(String columnName) {
        return isNull(getColumnIndexOrThrow(columnName));
    }

    @Override // android.database.Cursor
    public void deactivate() {
        this.mCursor.deactivate();
    }

    @Override // android.database.Cursor
    public boolean requery() {
        return this.mCursor.requery();
    }

    @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.mCursor.close();
    }

    @Override // android.database.Cursor
    public boolean isClosed() {
        return this.mCursor.isClosed();
    }

    @Override // android.database.Cursor
    public void registerContentObserver(ContentObserver contentObserver) {
        this.mCursor.registerContentObserver(contentObserver);
    }

    @Override // android.database.Cursor
    public void unregisterContentObserver(ContentObserver contentObserver) {
        this.mCursor.unregisterContentObserver(contentObserver);
    }

    @Override // android.database.Cursor
    public void registerDataSetObserver(DataSetObserver dataSetObserver) {
        this.mCursor.registerDataSetObserver(dataSetObserver);
    }

    @Override // android.database.Cursor
    public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
        this.mCursor.unregisterDataSetObserver(dataSetObserver);
    }

    @Override // android.database.Cursor
    public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
        this.mCursor.setNotificationUri(contentResolver, uri);
    }

    @Override // android.database.Cursor
    public Uri getNotificationUri() {
        return this.mCursor.getNotificationUri();
    }

    @Override // android.database.Cursor
    public boolean getWantsAllOnMoveCalls() {
        return this.mCursor.getWantsAllOnMoveCalls();
    }

    @Override // android.database.Cursor
    public void setExtras(Bundle bundle) {
        this.mCursor.setExtras(bundle);
    }

    @Override // android.database.Cursor
    public Bundle getExtras() {
        return this.mCursor.getExtras();
    }

    @Override // android.database.Cursor
    public Bundle respond(Bundle bundle) {
        return this.mCursor.respond(bundle);
    }

    public static ColumnIndexableCursor maybeWrapCursor(Cursor cursor) {
        if (cursor instanceof ColumnIndexableCursor) {
            return (ColumnIndexableCursor) cursor;
        }
        return newCursor(cursor);
    }

    protected void setExtrasInternal(Bundle in) {
        if (Build.VERSION.SDK_INT >= 23) {
            this.mCursor.setExtras(in);
            return;
        }
        try {
            Method declaredMethod = AbstractCursor.class.getDeclaredMethod("setExtras", Bundle.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(this.mCursor, in);
        } catch (IllegalAccessException e) {
        } catch (NoSuchMethodException e2) {
        } catch (InvocationTargetException e3) {
        }
    }

    public Bundle getOrCreateExtras() {
        Bundle extras = getExtras();
        if (extras.equals(Bundle.EMPTY)) {
            Bundle bundle = new Bundle();
            setExtrasInternal(bundle);
            return bundle;
        }
        return extras;
    }

    public static ColumnIndexableCursor newCursor(Cursor cursor) {
        return new ColumnIndexableCursor(cursor);
    }
}
