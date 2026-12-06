package com.google.android.music.utils;

import android.content.Context;
import android.text.TextUtils;
import android.text.format.DateFormat;
import com.google.android.music.R;
import java.util.Date;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class StringUtils {
    public static final String returnStringIfNotEmpty(String value) {
        if (TextUtils.isEmpty(value)) {
            return null;
        }
        return value;
    }

    public static String makeTimeString(Context context, long milliseconds) {
        int i;
        long hours = TimeUnit.MILLISECONDS.toHours(milliseconds);
        long seconds = TimeUnit.MILLISECONDS.toSeconds(milliseconds) % 60;
        long minutes = TimeUnit.MILLISECONDS.toMinutes(milliseconds) % 60;
        if (hours > 0) {
            i = R.string.duration_format_long;
        } else {
            i = R.string.duration_format_short;
        }
        return context.getString(i, Long.valueOf(hours), Long.valueOf(minutes), Long.valueOf(seconds));
    }

    public static String makeDateString(Context context, long timestamp) {
        return DateFormat.getMediumDateFormat(context).format(new Date(timestamp));
    }

    public static boolean isBlank(String s) {
        return TextUtils.isEmpty(s) || TextUtils.getTrimmedLength(s) == 0;
    }

    public static String truncateAtMaxLength(String s, int maxLength) {
        if (maxLength > s.length()) {
            maxLength = s.length();
        }
        return s.substring(0, maxLength);
    }

    public static String getSafeAccessibilityString(Context context, int id) {
        String string = context.getString(id);
        return TextUtils.isEmpty(string) ? " " : string;
    }
}
