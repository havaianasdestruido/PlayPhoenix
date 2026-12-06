package com.google.android.music.utils;

import android.database.AbstractCursor;
import android.database.CharArrayBuffer;
import android.database.CrossProcessCursor;
import android.database.CursorWindow;
import android.os.Bundle;

/* loaded from: classes2.dex */
public abstract class RequeriableCursorWrapper extends AbstractCursor {
    private volatile CrossProcessCursor mInner;

    protected abstract CrossProcessCursor getUpdatedCursor();

    public RequeriableCursorWrapper(CrossProcessCursor inner) {
        this.mInner = inner;
    }

    private void setInnerCursor(CrossProcessCursor newInner) {
        if (newInner == null) {
            throw new NullPointerException("Inner cursor cannot be null");
        }
        if (this.mInner != newInner) {
            this.mInner.close();
            this.mInner = newInner;
        }
        this.mPos = this.mInner.getPosition();
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public final boolean requery() {
        CrossProcessCursor updatedCursor = getUpdatedCursor();
        if (updatedCursor == null) {
            return false;
        }
        setInnerCursor(updatedCursor);
        return super.requery();
    }

    @Override // android.database.AbstractCursor, android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.mInner.close();
        super.close();
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public final void copyStringToBuffer(int columnIndex, CharArrayBuffer buffer) {
        this.mInner.copyStringToBuffer(columnIndex, buffer);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public final void deactivate() {
        this.mInner.deactivate();
        super.deactivate();
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public final byte[] getBlob(int columnIndex) {
        return this.mInner.getBlob(columnIndex);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public final String getColumnName(int columnIndex) {
        return this.mInner.getColumnName(columnIndex);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public final String[] getColumnNames() {
        return this.mInner.getColumnNames();
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public final int getCount() {
        return this.mInner.getCount();
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public final double getDouble(int columnIndex) {
        return this.mInner.getDouble(columnIndex);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public final Bundle getExtras() {
        return this.mInner.getExtras();
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public final float getFloat(int columnIndex) {
        return this.mInner.getFloat(columnIndex);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public final int getInt(int columnIndex) {
        return this.mInner.getInt(columnIndex);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public final long getLong(int columnIndex) {
        return this.mInner.getLong(columnIndex);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public final short getShort(int columnIndex) {
        return this.mInner.getShort(columnIndex);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public final String getString(int columnIndex) {
        return this.mInner.getString(columnIndex);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public final int getType(int columnIndex) {
        return this.mInner.getType(columnIndex);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public final boolean getWantsAllOnMoveCalls() {
        return true;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public final boolean isNull(int columnIndex) {
        return this.mInner.isNull(columnIndex);
    }

    @Override // android.database.AbstractCursor, android.database.CrossProcessCursor
    public final boolean onMove(int oldPosition, int newPosition) {
        return this.mInner.moveToPosition(newPosition);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public final Bundle respond(Bundle extras) {
        return this.mInner.respond(extras);
    }

    @Override // android.database.AbstractCursor, android.database.CrossProcessCursor
    public final void fillWindow(int position, CursorWindow window) {
        this.mInner.fillWindow(position, window);
    }

    @Override // android.database.AbstractCursor, android.database.CrossProcessCursor
    public final CursorWindow getWindow() {
        return this.mInner.getWindow();
    }
}
