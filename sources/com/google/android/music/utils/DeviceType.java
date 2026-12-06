package com.google.android.music.utils;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.WindowManager;
import com.google.android.gsf.Gservices;

/* loaded from: classes2.dex */
public final class DeviceType {
    public static boolean isSmartphone(Context context) {
        if (!isSmartphoneDeviceType(context)) {
            return false;
        }
        if (isActiveCellularCheckEnabled(context)) {
            return isActiveCellularSubscriber(context);
        }
        return true;
    }

    private static boolean isSmartphoneDeviceType(Context context) {
        int i = Gservices.getInt(context.getContentResolver(), "music_device_type", 0);
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return false;
                }
                StringBuilder sb = new StringBuilder(50);
                sb.append("Unexpected gservice device type value: ");
                sb.append(i);
                Log.e("MusicDevice", sb.toString());
                return guessIsSmartphoneDeviceType(context);
            }
            return true;
        }
        return guessIsSmartphoneDeviceType(context);
    }

    private static boolean guessIsSmartphoneDeviceType(Context context) {
        return isCellCapable(context) && isSmartphoneScreenSize(context) && hasDialerActivity(context);
    }

    private static double calculateDefaultScreenSizeInInches(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (Build.VERSION.SDK_INT >= 17) {
            windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        } else {
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        }
        return calculateScreenSizeInInches(displayMetrics);
    }

    static double calculateScreenSizeInInches(DisplayMetrics display) {
        if (display.xdpi == 0.0f || display.ydpi == 0.0f) {
            return 0.0d;
        }
        double d = display.widthPixels;
        double d2 = display.xdpi;
        Double.isNaN(d);
        Double.isNaN(d2);
        double d3 = d / d2;
        double d4 = display.heightPixels;
        double d5 = display.ydpi;
        Double.isNaN(d4);
        Double.isNaN(d5);
        double d6 = d4 / d5;
        return Math.sqrt((d3 * d3) + (d6 * d6));
    }

    private static boolean isCellCapable(Context context) {
        TelephonyManager telephonyManager;
        int phoneType;
        if (context.getPackageManager().hasSystemFeature("android.hardware.telephony") && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null && (phoneType = telephonyManager.getPhoneType()) != 0) {
            if (phoneType == 1 || phoneType == 2) {
                return true;
            }
            if (phoneType != 3) {
                StringBuilder sb = new StringBuilder(34);
                sb.append("Unexpected phone type: ");
                sb.append(phoneType);
                Log.e("MusicDevice", sb.toString());
                return false;
            }
        }
        return false;
    }

    private static boolean hasDialerActivity(Context context) {
        return context.getPackageManager().resolveActivity(new Intent("android.intent.action.DIAL"), 65536) != null;
    }

    private static boolean isSmartphoneScreenSize(Context context) {
        int i = Gservices.getInt(context.getContentResolver(), "music_smartphone_min_screen_size_in_tenth_of_inch", 30);
        int i2 = Gservices.getInt(context.getContentResolver(), "music_smartphone_max_screen_size_in_tenth_of_inch", 60);
        double d = i;
        Double.isNaN(d);
        double d2 = i2;
        Double.isNaN(d2);
        double d3 = d2 / 10.0d;
        double calculateDefaultScreenSizeInInches = calculateDefaultScreenSizeInInches(context);
        return calculateDefaultScreenSizeInInches >= d / 10.0d && calculateDefaultScreenSizeInInches <= d3;
    }

    private static boolean isActiveCellularCheckEnabled(Context context) {
        return Gservices.getBoolean(context.getContentResolver(), "music_device_enable_active_check", true);
    }

    private static boolean isActiveCellularSubscriber(Context context) {
        int phoneType;
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager == null || (phoneType = telephonyManager.getPhoneType()) == 0) {
            return false;
        }
        if (phoneType == 1) {
            return isSimCardPresent(telephonyManager) && isRegisteredOnNetwork(telephonyManager);
        } else if (phoneType != 2) {
            if (phoneType == 3) {
                return false;
            }
            StringBuilder sb = new StringBuilder(34);
            sb.append("Unexpected phone type: ");
            sb.append(phoneType);
            Log.e("MusicDevice", sb.toString());
            return false;
        } else {
            return true;
        }
    }

    private static boolean isSimCardPresent(TelephonyManager telephony) {
        return telephony.getSimState() != 1;
    }

    private static boolean isRegisteredOnNetwork(TelephonyManager telephony) {
        return !TextUtils.isEmpty(telephony.getNetworkOperator());
    }
}
