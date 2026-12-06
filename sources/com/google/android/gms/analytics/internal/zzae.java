package com.google.android.gms.analytics.internal;

import android.util.Log;
import com.google.android.gms.analytics.Logger;

@Deprecated
/* loaded from: classes.dex */
public class zzae {
    private static volatile Logger zzafk;

    static {
        setLogger(new zzt());
    }

    public static Logger getLogger() {
        return zzafk;
    }

    public static void setLogger(Logger logger) {
        zzafk = logger;
    }

    public static void w(String str) {
        zzaf zzpv = zzaf.zzpv();
        if (zzpv != null) {
            zzpv.zzbu(str);
        } else if (zzao(2)) {
            Log.w(G.loggingTag.get(), str);
        }
        Logger logger = zzafk;
        if (logger != null) {
            logger.warn(str);
        }
    }

    public static boolean zzao(int i) {
        return getLogger() != null && getLogger().getLogLevel() <= i;
    }

    public static void zzf(String str, Object obj) {
        String str2;
        zzaf zzpv = zzaf.zzpv();
        if (zzpv != null) {
            zzpv.zze(str, obj);
        } else if (zzao(3)) {
            if (obj != null) {
                String valueOf = String.valueOf(obj);
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(valueOf).length());
                sb.append(str);
                sb.append(":");
                sb.append(valueOf);
                str2 = sb.toString();
            } else {
                str2 = str;
            }
            Log.e(G.loggingTag.get(), str2);
        }
        Logger logger = zzafk;
        if (logger != null) {
            logger.error(str);
        }
    }
}
