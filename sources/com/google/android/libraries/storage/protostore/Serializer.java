package com.google.android.libraries.storage.protostore;

import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes.dex */
public interface Serializer<T> {
    T defaultValue();

    T readFrom(InputStream inputStream);

    void writeTo(T t, OutputStream outputStream);
}
