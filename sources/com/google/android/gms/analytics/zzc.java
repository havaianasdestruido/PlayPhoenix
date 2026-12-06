package com.google.android.gms.analytics;

import android.support.v4.app.NotificationCompat;
import com.google.android.gms.analytics.internal.zzae;

/* loaded from: classes.dex */
public final class zzc {
    public static String impressionListPrefix(int i) {
        return zzc("&il", i);
    }

    public static String impressionPrefix(int i) {
        return zzc("pi", i);
    }

    public static String productPrefix(int i) {
        return zzc("&pr", i);
    }

    public static String promotionPrefix(int i) {
        return zzc("&promo", i);
    }

    public static String zzas(int i) {
        return zzc("cd", i);
    }

    public static String zzau(int i) {
        return zzc("cm", i);
    }

    public static String zzav(int i) {
        return zzc("pr", i);
    }

    public static String zzaw(int i) {
        return zzc(NotificationCompat.CATEGORY_PROMO, i);
    }

    public static String zzax(int i) {
        return zzc("il", i);
    }

    public static String zzay(int i) {
        return zzc("cd", i);
    }

    public static String zzaz(int i) {
        return zzc("cm", i);
    }

    private static String zzc(String str, int i) {
        if (i < 1) {
            zzae.zzf("index out of range for prefix", str);
            return "";
        }
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 11);
        sb.append(str);
        sb.append(i);
        return sb.toString();
    }
}
