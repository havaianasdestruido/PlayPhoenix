package com.google.android.music.utils;

import com.google.android.music.store.utils.Mapper;
import java.io.IOException;
import java.util.NoSuchElementException;

/* loaded from: classes2.dex */
public class CursorIterator<T> implements CloseableIterator<T> {
    private ColumnIndexableCursor mCursor;
    private Mapper<ColumnIndexableCursor, T> mMapper;

    public CursorIterator(ColumnIndexableCursor cursor, Mapper<ColumnIndexableCursor, T> mapper) {
        this.mCursor = cursor;
        this.mMapper = mapper;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.mCursor.close();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return (this.mCursor.isLast() || this.mCursor.isAfterLast()) ? false : true;
    }

    @Override // java.util.Iterator
    public T next() {
        if (!this.mCursor.moveToNext()) {
            throw new NoSuchElementException("next() called on exhausted Cursor");
        }
        return this.mMapper.map(this.mCursor);
    }
}
