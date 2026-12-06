package com.google.android.gms.internal;

import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public class zzt {
    public static String TAG = "Volley";
    public static boolean DEBUG = Log.isLoggable("Volley", 2);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class zza {
        public static final boolean zzai = zzt.DEBUG;
        private final List<C0138zza> zzaj = new ArrayList();
        private boolean zzak = false;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.google.android.gms.internal.zzt$zza$zza  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0138zza {
            public final String name;
            public final long time;
            public final long zzal;

            public C0138zza(String str, long j, long j2) {
                this.name = str;
                this.zzal = j;
                this.time = j2;
            }
        }

        private long getTotalDuration() {
            if (this.zzaj.size() == 0) {
                return 0L;
            }
            long j = this.zzaj.get(0).time;
            List<C0138zza> list = this.zzaj;
            return list.get(list.size() - 1).time - j;
        }

        protected void finalize() throws Throwable {
            if (this.zzak) {
                return;
            }
            zzd("Request on the loose");
            zzt.zzc("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
        }

        public synchronized void zza(String str, long j) {
            if (this.zzak) {
                throw new IllegalStateException("Marker added to finished log");
            }
            this.zzaj.add(new C0138zza(str, j, SystemClock.elapsedRealtime()));
        }

        public synchronized void zzd(String str) {
            this.zzak = true;
            long totalDuration = getTotalDuration();
            if (totalDuration <= 0) {
                return;
            }
            long j = this.zzaj.get(0).time;
            zzt.zzb("(%-4d ms) %s", Long.valueOf(totalDuration), str);
            for (C0138zza c0138zza : this.zzaj) {
                long j2 = c0138zza.time;
                zzt.zzb("(+%-4d) [%2d] %s", Long.valueOf(j2 - j), Long.valueOf(c0138zza.zzal), c0138zza.name);
                j = j2;
            }
        }
    }

    public static void zza(String str, Object... objArr) {
        if (DEBUG) {
            Log.v(TAG, zzd(str, objArr));
        }
    }

    public static void zza(Throwable th, String str, Object... objArr) {
        Log.e(TAG, zzd(str, objArr), th);
    }

    public static void zzb(String str, Object... objArr) {
        Log.d(TAG, zzd(str, objArr));
    }

    public static void zzc(String str, Object... objArr) {
        Log.e(TAG, zzd(str, objArr));
    }

    private static String zzd(String str, Object... objArr) {
        String str2;
        if (objArr != null) {
            str = String.format(Locale.US, str, objArr);
        }
        StackTraceElement[] stackTrace = new Throwable().fillInStackTrace().getStackTrace();
        int i = 2;
        while (true) {
            if (i >= stackTrace.length) {
                str2 = "<unknown>";
                break;
            } else if (!stackTrace[i].getClass().equals(zzt.class)) {
                String className = stackTrace[i].getClassName();
                String substring = className.substring(className.lastIndexOf(46) + 1);
                str2 = substring.substring(substring.lastIndexOf(36) + 1) + "." + stackTrace[i].getMethodName();
                break;
            } else {
                i++;
            }
        }
        return String.format(Locale.US, "[%d] %s: %s", Long.valueOf(Thread.currentThread().getId()), str2, str);
    }
}
