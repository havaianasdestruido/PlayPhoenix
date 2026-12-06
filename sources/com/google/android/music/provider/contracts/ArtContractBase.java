package com.google.android.music.provider.contracts;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.music.utils.IOUtils;

/* loaded from: classes2.dex */
public class ArtContractBase {
    private static final String PARAM_MODE_VALUE_NO_DOWNLOAD = String.valueOf(DownloadMode.NO_DOWNLOAD.ordinal());
    private static final String PARAM_MODE_VALUE_ASYNC_DOWNLOAD = String.valueOf(DownloadMode.DOWNLOAD_IF_MISSING.ordinal());

    /* loaded from: classes2.dex */
    public enum DownloadMode {
        NO_DOWNLOAD,
        DOWNLOAD_IF_MISSING
    }

    public static DownloadMode getMode(Uri uri) {
        String queryParameter = uri.getQueryParameter("mode");
        if (TextUtils.isEmpty(queryParameter)) {
            return null;
        }
        return DownloadMode.values()[Integer.parseInt(queryParameter)];
    }

    public static void appendWidthAndHeightIfAvailable(Uri.Builder builder, int width, int height) {
        if (width > 0 && height > 0) {
            appendWidth(builder, width);
            appendHeight(builder, height);
        }
    }

    public static void appendWidth(Uri.Builder builder, int width) {
        builder.appendQueryParameter("w", Integer.toString(width));
    }

    public static void appendHeight(Uri.Builder builder, int height) {
        builder.appendQueryParameter("h", Integer.toString(height));
    }

    public static int getHeight(Uri uri, int defaultValue) {
        return IOUtils.getIntParameter(uri, "h", defaultValue);
    }

    public static int getWidth(Uri uri, int defaultValue) {
        return IOUtils.getIntParameter(uri, "w", defaultValue);
    }

    public static void appendMode(Uri.Builder builder, DownloadMode mode) {
        String modeString = getModeString(mode);
        if (TextUtils.isEmpty(modeString)) {
            modeString = PARAM_MODE_VALUE_ASYNC_DOWNLOAD;
        }
        builder.appendQueryParameter("mode", modeString);
    }

    public static String getModeString(DownloadMode mode) {
        if (mode == null) {
            return null;
        }
        return String.valueOf(mode.ordinal());
    }
}
