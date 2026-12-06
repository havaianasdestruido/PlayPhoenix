package com.google.android.play.utils;

import android.content.Context;
import android.os.Build;
import android.support.v4.view.MarginLayoutParamsCompat;
import android.view.View;
import android.view.ViewGroup;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class PlayUtils {
    private static final Pattern COMMA_PATTERN = Pattern.compile(",");
    private static final String[] EMPTY_ARRAY = new String[0];

    public static int getSideMargins(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return MarginLayoutParamsCompat.getMarginStart(marginLayoutParams) + MarginLayoutParamsCompat.getMarginEnd(marginLayoutParams);
    }

    public static int getViewLeftFromParentEnd(int i, int i2, boolean z, int i3) {
        return getViewLeftFromParentStart(i, i2, !z, i3);
    }

    public static int getViewLeftFromParentStart(int i, int i2, boolean z, int i3) {
        return z ? i3 : (i - i3) - i2;
    }

    public static boolean useLtr(Context context) {
        return Build.VERSION.SDK_INT < 17 || context.getResources().getConfiguration().getLayoutDirection() == 0;
    }
}
