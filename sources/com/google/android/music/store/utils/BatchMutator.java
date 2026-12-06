package com.google.android.music.store.utils;

import com.google.android.music.store.InsertStatement;
import java.io.Closeable;

/* loaded from: classes2.dex */
public interface BatchMutator<T> extends Closeable {
    long insert(T entity) throws InsertStatement.InsertException;
}
