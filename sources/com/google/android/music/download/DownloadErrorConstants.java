package com.google.android.music.download;

/* loaded from: classes.dex */
public class DownloadErrorConstants {
    public static boolean isServerError(int type) {
        return type == 4 || type == 5 || type == 24 || type == 6 || type == 7 || type == 17;
    }
}
