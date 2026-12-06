package com.google.android.music.store.utils;

import android.net.Uri;

/* loaded from: classes2.dex */
public final class UriParameterUtils {
    public static float getFloatParameter(Uri uri, String key, float defaultValue) {
        String stringParameter = getStringParameter(uri, key, null);
        if (stringParameter != null) {
            try {
                return Float.parseFloat(stringParameter);
            } catch (NumberFormatException e) {
                return defaultValue;
            }
        }
        return defaultValue;
    }

    public static int getIntParameter(Uri uri, String key, int defaultValue) {
        String stringParameter = getStringParameter(uri, key, null);
        if (stringParameter != null) {
            try {
                return Integer.parseInt(stringParameter);
            } catch (NumberFormatException e) {
                return defaultValue;
            }
        }
        return defaultValue;
    }

    public static String getStringParameter(Uri uri, String key, String defaultValue) {
        String queryParameter = uri.getQueryParameter(key);
        return queryParameter != null ? queryParameter : defaultValue;
    }
}
