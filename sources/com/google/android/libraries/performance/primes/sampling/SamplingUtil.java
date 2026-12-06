package com.google.android.libraries.performance.primes.sampling;

import android.content.SharedPreferences;
import com.google.android.libraries.performance.primes.PrimesLog;
import com.google.android.libraries.performance.primes.metriccapture.TimeCapture;
import com.google.android.libraries.stitch.util.ThreadUtil;

/* loaded from: classes.dex */
public final class SamplingUtil {
    public static boolean hasRecentTimeStamp(SharedPreferences sharedPrefs, String key, long maxAgeMs) {
        ThreadUtil.ensureBackgroundThread();
        long readTimeStamp = readTimeStamp(sharedPrefs, key);
        long time = TimeCapture.getTime();
        if (time < readTimeStamp) {
            if (!sharedPrefs.edit().remove(key).commit()) {
                PrimesLog.d("SamplingUtil", "Failure storing timestamp to SharedPreferences", new Object[0]);
            }
            readTimeStamp = -1;
        }
        return readTimeStamp != -1 && time <= readTimeStamp + maxAgeMs;
    }

    public static boolean writeTimeStamp(SharedPreferences sharedPrefs, String key) {
        return writeTimeStamp(sharedPrefs, key, TimeCapture.getTime());
    }

    private static boolean writeTimeStamp(SharedPreferences sharedPrefs, String key, long timeStampMs) {
        return sharedPrefs.edit().putLong(key, timeStampMs).commit();
    }

    public static long readTimeStamp(SharedPreferences sharedPrefs, String key) {
        return sharedPrefs.getLong(key, -1L);
    }
}
