package com.google.android.music.store;

import android.database.Cursor;
import android.database.MergeCursor;

/* loaded from: classes2.dex */
public class CustomMergeCursor extends MergeCursor {
    public CustomMergeCursor(Cursor[] cursors) {
        super(cursors);
    }

    @Override // android.database.MergeCursor, android.database.AbstractCursor, android.database.Cursor
    public boolean requery() {
        this.mPos = -1;
        return super.requery();
    }
}
