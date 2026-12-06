package com.google.android.libraries.storage.protostore.common;

import android.net.Uri;
import android.os.Build;
import android.system.Os;
import android.system.StructStat;
import com.google.android.libraries.storage.file.Behavior;
import com.google.android.libraries.storage.file.SynchronousFileStorage;
import com.google.android.libraries.storage.file.openers.ReadFileOpener;
import java.io.File;
import java.io.IOException;
import java.util.Locale;

/* loaded from: classes.dex */
public final class FileDiagnostics {
    public static IOException attachFileDebugInfoV1(SynchronousFileStorage synchronousFileStorage, Uri uri, IOException iOException) {
        try {
            return attachFileStacktrace((File) synchronousFileStorage.open(uri, ReadFileOpener.create().withShortCircuit(), new Behavior[0]), iOException);
        } catch (IOException e) {
            return new IOException(iOException);
        }
    }

    private static IOException attachFileStacktrace(File file, IOException iOException) {
        if (file.exists()) {
            file.isFile();
            file.canRead();
            file.canWrite();
            return attachParentStacktrace(file, iOException);
        }
        return attachParentStacktrace(file, iOException);
    }

    private static IOException attachFilesystemMessage(File file, IOException iOException) {
        String str = "Inoperable file:";
        try {
            String valueOf = String.valueOf("Inoperable file:");
            String valueOf2 = String.valueOf(String.format(Locale.US, " canonical[%s] freeSpace[%d]", file.getCanonicalPath(), Long.valueOf(file.getFreeSpace())));
            str = valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
            if (Build.VERSION.SDK_INT >= 21) {
                try {
                    StructStat stat = Os.stat(file.getCanonicalPath());
                    String valueOf3 = String.valueOf(str);
                    String valueOf4 = String.valueOf(String.format(Locale.US, " mode[%d]", Integer.valueOf(stat.st_mode)));
                    str = valueOf4.length() != 0 ? valueOf3.concat(valueOf4) : new String(valueOf3);
                } catch (Exception e) {
                }
            }
        } catch (IOException e2) {
            str = String.valueOf(str).concat(" failed");
        }
        return new IOException(str, iOException);
    }

    private static IOException attachParentStacktrace(File file, IOException iOException) {
        File parentFile = file.getParentFile();
        if (parentFile != null && parentFile.exists()) {
            parentFile.isDirectory();
            parentFile.canRead();
            parentFile.canWrite();
            return attachFilesystemMessage(file, iOException);
        }
        return attachFilesystemMessage(file, iOException);
    }
}
