package com.google.android.exoplayer.util;

/* loaded from: classes.dex */
public final class MimeTypes {
    public static boolean isAudio(String mimeType) {
        return getTopLevelType(mimeType).equals("audio");
    }

    public static boolean isVideo(String mimeType) {
        return getTopLevelType(mimeType).equals("video");
    }

    private static String getTopLevelType(String mimeType) {
        int indexOf = mimeType.indexOf(47);
        if (indexOf == -1) {
            String valueOf = String.valueOf(mimeType);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Invalid mime type: ".concat(valueOf) : new String("Invalid mime type: "));
        }
        return mimeType.substring(0, indexOf);
    }
}
