package com.google.android.play.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Build;
import android.support.v4.view.MarginLayoutParamsCompat;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.music.R;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public class PlayUtils {
    private static final Pattern COMMA_PATTERN = Pattern.compile(",");
    private static final String[] EMPTY_ARRAY = new String[0];
    private static Boolean sIsSidewinderDevice;

    public static String getDefaultUserAgentString(Context context) {
        StringBuilder sb = new StringBuilder("Android/");
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            sb.append(packageInfo.packageName);
            sb.append("/");
            sb.append(packageInfo.versionCode);
        } catch (PackageManager.NameNotFoundException e) {
            Log.wtf("PlayUtils", e.getMessage(), e);
        }
        return sb.toString();
    }

    public static boolean isTestDevice() {
        List asList = Arrays.asList(commaUnpackStrings(Build.TAGS));
        return asList.contains("dev-keys") || asList.contains("test-keys");
    }

    private static String[] commaUnpackStrings(String stringsList) {
        if (stringsList == null || stringsList.length() == 0) {
            return EMPTY_ARRAY;
        }
        return stringsList.indexOf(44) == -1 ? new String[]{stringsList} : COMMA_PATTERN.split(stringsList);
    }

    public static boolean useLtr(Context context) {
        return Build.VERSION.SDK_INT < 17 || context.getResources().getConfiguration().getLayoutDirection() == 0;
    }

    public static int getViewLeftFromParentStart(int parentWidth, int viewWidth, boolean isLtr, int offset) {
        if (isLtr) {
            return offset;
        }
        return (parentWidth - offset) - viewWidth;
    }

    public static int getViewLeftFromParentEnd(int parentWidth, int viewWidth, boolean isLtr, int offset) {
        return getViewLeftFromParentStart(parentWidth, viewWidth, !isLtr, offset);
    }

    public static int getSideMargins(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return MarginLayoutParamsCompat.getMarginStart(marginLayoutParams) + MarginLayoutParamsCompat.getMarginEnd(marginLayoutParams);
    }

    public static synchronized boolean isSidewinderDevice(Context context) {
        boolean booleanValue;
        synchronized (PlayUtils.class) {
            if (sIsSidewinderDevice == null) {
                if (Build.VERSION.SDK_INT >= 21) {
                    sIsSidewinderDevice = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
                } else {
                    sIsSidewinderDevice = false;
                }
            }
            booleanValue = sIsSidewinderDevice.booleanValue();
        }
        return booleanValue;
    }

    public static int getStatusBarHeight(Context context, View view) {
        if (Build.VERSION.SDK_INT >= 23) {
            return view.getRootWindowInsets().getSystemWindowInsetTop();
        }
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return resources.getDimensionPixelSize(R.dimen.play_status_bar_height);
    }
}
