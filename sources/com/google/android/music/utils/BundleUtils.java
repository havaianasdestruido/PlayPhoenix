package com.google.android.music.utils;

import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AndroidRuntimeException;
import com.google.android.music.log.Log;

/* loaded from: classes2.dex */
public final class BundleUtils {
    private static int exceptionCount;
    private static long lastExceptionTime;

    public static boolean isValidIntent(Intent intent) {
        return intent == null || isValidBundle(intent.getExtras());
    }

    public static boolean isValidBundle(Bundle bundle) {
        if (bundle == null) {
            return true;
        }
        try {
            accessBundle(bundle);
            return true;
        } catch (AndroidRuntimeException e) {
            long uptimeMillis = SystemClock.uptimeMillis();
            int i = exceptionCount + 1;
            exceptionCount = i;
            if (uptimeMillis - lastExceptionTime > 5000) {
                lastExceptionTime = uptimeMillis;
                StringBuilder sb = new StringBuilder(36);
                sb.append("Bundle is invalid. Count=");
                sb.append(i);
                Log.w("BundleUtils", sb.toString(), e);
                return false;
            }
            return false;
        }
    }

    private static void accessBundle(Bundle bundle) {
        bundle.size();
    }
}
