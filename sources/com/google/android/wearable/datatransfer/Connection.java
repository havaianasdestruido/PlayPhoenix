package com.google.android.wearable.datatransfer;

import java.io.Closeable;
import java.io.InputStream;

/* loaded from: classes2.dex */
public interface Connection extends Closeable {
    InputStream getInputStream();

    long getSize();
}
