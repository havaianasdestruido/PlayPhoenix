package com.google.android.gms.tagmanager;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class InstallReferrerUtil {
    private static String zzcuH;
    static Map<String, String> zzcuI = new HashMap();

    public static void addClickReferrer(Context context, String str) {
        String extractComponent = extractComponent(str, "conv");
        if (extractComponent == null || extractComponent.length() <= 0) {
            return;
        }
        zzcuI.put(extractComponent, str);
        zzcr.zze(context, "gtm_click_referrers", extractComponent, str);
    }

    public static String extractComponent(String str, String str2) {
        if (str2 != null) {
            String valueOf = String.valueOf(str);
            return Uri.parse(valueOf.length() != 0 ? "http://hostname/?".concat(valueOf) : new String("http://hostname/?")).getQueryParameter(str2);
        } else if (str.length() > 0) {
            return str;
        } else {
            return null;
        }
    }

    public static String getClickReferrer(Context context, String str, String str2) {
        String str3 = zzcuI.get(str);
        if (str3 == null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("gtm_click_referrers", 0);
            str3 = sharedPreferences != null ? sharedPreferences.getString(str, "") : "";
            zzcuI.put(str, str3);
        }
        return extractComponent(str3, str2);
    }

    public static String getInstallReferrer(Context context, String str) {
        if (zzcuH == null) {
            synchronized (InstallReferrerUtil.class) {
                if (zzcuH == null) {
                    SharedPreferences sharedPreferences = context.getSharedPreferences("gtm_install_referrer", 0);
                    zzcuH = sharedPreferences != null ? sharedPreferences.getString("referrer", "") : "";
                }
            }
        }
        return extractComponent(zzcuH, str);
    }
}
