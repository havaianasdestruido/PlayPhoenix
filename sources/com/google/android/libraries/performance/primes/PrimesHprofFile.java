package com.google.android.libraries.performance.primes;

import android.content.Context;
import com.google.android.libraries.performance.primes.metriccapture.ProcessStats;
import com.google.android.libraries.stitch.util.Preconditions;
import java.io.File;

/* loaded from: classes.dex */
final class PrimesHprofFile {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static File getHprofFile(Context context) {
        Preconditions.checkNotNull(context);
        File cacheDir = context.getCacheDir();
        String preparePrefix = preparePrefix(context);
        StringBuilder sb = new StringBuilder(String.valueOf(preparePrefix).length() + 12);
        sb.append(preparePrefix);
        sb.append("_");
        sb.append("primeshprof");
        return new File(cacheDir, sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void deleteHeapDumpIfExists(Context context) {
        File hprofFile = getHprofFile(context);
        if (hprofFile.exists()) {
            hprofFile.delete();
        }
    }

    static File getMiniHeapDumpHprofFile(Context context) {
        Preconditions.checkNotNull(context);
        File cacheDir = context.getCacheDir();
        String preparePrefix = preparePrefix(context);
        StringBuilder sb = new StringBuilder(String.valueOf(preparePrefix).length() + 17);
        sb.append(preparePrefix);
        sb.append("_");
        sb.append("primes_mhd.hprof");
        return new File(cacheDir, sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void deleteMiniHeapDumpHprofIfExists(Context context) {
        File miniHeapDumpHprofFile = getMiniHeapDumpHprofFile(context);
        if (miniHeapDumpHprofFile.exists()) {
            miniHeapDumpHprofFile.delete();
        }
    }

    private static String preparePrefix(Context context) {
        String shortProcessName = ProcessStats.getShortProcessName(context);
        if (shortProcessName != null) {
            String replaceAll = shortProcessName.replaceAll("[^a-zA-Z0-9\\._]", "_");
            return replaceAll.substring(0, Math.min(32, replaceAll.length()));
        }
        return "";
    }
}
