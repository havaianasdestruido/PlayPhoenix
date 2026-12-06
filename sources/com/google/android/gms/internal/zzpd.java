package com.google.android.gms.internal;

import android.content.Context;
import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import java.math.BigInteger;
import java.util.Locale;

@zzlz
/* loaded from: classes.dex */
public final class zzpd {
    private static String zzWO;
    private static final Object zzuq = new Object();

    public static String zzc(Context context, String str, String str2) {
        String str3;
        synchronized (zzuq) {
            if (zzWO == null && !TextUtils.isEmpty(str)) {
                zzd(context, str, str2);
            }
            str3 = zzWO;
        }
        return str3;
    }

    private static void zzd(Context context, String str, String str2) {
        String str3;
        try {
            ClassLoader classLoader = context.createPackageContext(str2, 3).getClassLoader();
            Class<?> cls = Class.forName("com.google.ads.mediation.MediationAdapter", false, classLoader);
            BigInteger bigInteger = new BigInteger(new byte[1]);
            String[] split = str.split(",");
            BigInteger bigInteger2 = bigInteger;
            for (int i = 0; i < split.length; i++) {
                if (com.google.android.gms.ads.internal.zzw.zzcX().zza(classLoader, cls, split[i])) {
                    bigInteger2 = bigInteger2.setBit(i);
                }
            }
            str3 = String.format(Locale.US, "%X", bigInteger2);
        } catch (Throwable th) {
            str3 = NotificationCompat.CATEGORY_ERROR;
        }
        zzWO = str3;
    }

    public static String zzkK() {
        String str;
        synchronized (zzuq) {
            str = zzWO;
        }
        return str;
    }
}
