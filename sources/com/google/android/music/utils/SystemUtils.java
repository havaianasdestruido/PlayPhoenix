package com.google.android.music.utils;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.PowerManager;
import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import android.util.Log;
import android.view.accessibility.AccessibilityManager;
import com.google.android.gsf.Gservices;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* loaded from: classes2.dex */
public class SystemUtils {
    public static void setComponentEnabled(Context context, Class<?> clazz, boolean enabled) {
        int i;
        if (enabled) {
            i = 1;
        } else {
            i = 2;
        }
        context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, clazz), i, 1);
    }

    public static String getSystemProperty(String name) {
        try {
            String str = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, name);
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 20 + String.valueOf(str).length());
            sb.append("getSystemProperty: ");
            sb.append(name);
            sb.append("=");
            sb.append(str);
            Log.d("SystemUtils", sb.toString());
            return str;
        } catch (ClassNotFoundException e) {
            Log.e("SystemUtils", "Class not found", e);
            return null;
        } catch (IllegalAccessException e2) {
            Log.e("SystemUtils", "Illegal access", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            Log.e("SystemUtils", "No such method", e3);
            return null;
        } catch (InvocationTargetException e4) {
            Log.e("SystemUtils", "Exception during invocation", e4);
            return null;
        }
    }

    public static boolean isBatteryCharging(Context context) {
        int intExtra = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED")).getIntExtra(NotificationCompat.CATEGORY_STATUS, -1);
        return intExtra == 2 || intExtra == 5;
    }

    public static boolean isLowMemory(Context context) {
        return (Build.VERSION.SDK_INT >= 19 && ((ActivityManager) context.getSystemService("activity")).isLowRamDevice()) || Runtime.getRuntime().maxMemory() <= Gservices.getLong(context.getContentResolver(), "music_low_memory_threshold_bytes", 100663296L);
    }

    public static boolean isTalkbackOn(Context context) {
        return ((AccessibilityManager) context.getSystemService("accessibility")).isEnabled();
    }

    public static Intent getExplicitServiceIntent(Context context, String serviceAction, String servicePackage) {
        Intent intent = new Intent(serviceAction);
        if (!TextUtils.isEmpty(servicePackage)) {
            intent.setPackage(servicePackage);
        }
        List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (queryIntentServices == null || queryIntentServices.size() == 0) {
            return null;
        }
        ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
        return new Intent().setClassName(serviceInfo.packageName, serviceInfo.name);
    }

    public static int getPhoneskyVersionCode(Context context) {
        return getAppVersionCode(context, "com.android.vending");
    }

    public static int getGmsCoreVersionCode(Context context) {
        return getAppVersionCode(context, "com.google.android.gms");
    }

    public static int getGsaVersionCode(Context context) {
        return getAppVersionCode(context, "com.google.android.googlequicksearchbox");
    }

    private static int getAppVersionCode(Context context, String pkgName) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(pkgName, 0);
            if (packageInfo == null) {
                return 0;
            }
            return packageInfo.versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("SystemUtils", "Couldn't get package info for com.google.android.gms");
            return 0;
        }
    }

    public static boolean areAnimatorsEnabled(final Context context) {
        if (Build.VERSION.SDK_INT >= 21) {
            return !((PowerManager) context.getSystemService("power")).isPowerSaveMode();
        }
        return true;
    }
}
