package com.google.android.music.download.cache;

import java.io.File;

/* loaded from: classes.dex */
public interface FileSystem {
    boolean delete(File f);

    boolean exists(File f);

    long getFreeSpace(File location);

    long getLength(File f);

    long getTotalSpace(File location);
}
