package com.google.android.music.art;

import android.graphics.Bitmap;
import android.os.Build;
import com.google.android.music.art.ManagedBitmapCache;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ManagedBitmapUtils {
    public static int getManagedBitmapByteCount(ManagedBitmapCache.ManagedBitmap managedBitmap) {
        return getBitmapByteCount(managedBitmap.getBitmap());
    }

    public static int getBitmapByteCount(Bitmap bitmap) {
        if (Build.VERSION.SDK_INT >= 19) {
            return bitmap.getAllocationByteCount();
        }
        return bitmap.getByteCount();
    }

    public static void throwRuntimeException(String msg) {
        throw new IllegalStateException(msg);
    }

    public static Set<ManagedBitmapCache.ManagedBitmap> createSet() {
        return new LinkedHashSet();
    }
}
