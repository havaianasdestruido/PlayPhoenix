package com.google.android.libraries.performance.primes.metriccapture;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.PowerManager;
import android.os.Process;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

/* loaded from: classes.dex */
public final class ProcessStats {
    private static volatile ActivityManager activityManager = null;
    static volatile boolean callingProcessForegroundNotionEnabled;

    private ProcessStats() {
    }

    public static ActivityManager getActivityManager(Context appContext) {
        if (activityManager == null) {
            synchronized (ProcessStats.class) {
                if (activityManager == null) {
                    activityManager = (ActivityManager) appContext.getSystemService("activity");
                }
            }
        }
        return activityManager;
    }

    public static boolean isAppInForeground(Context context) {
        if (callingProcessForegroundNotionEnabled) {
            return isMyProcessInForeground(context);
        }
        return isAnyAppProcessInForeground(context);
    }

    public static boolean isAnyAppProcessInForeground(Context appContext) {
        boolean z;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) appContext.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.importance == 100 && runningAppProcessInfo.processName.contains(appContext.getPackageName())) {
                    if (Build.VERSION.SDK_INT >= 23) {
                        z = true;
                    } else {
                        z = isScreenOn(appContext);
                    }
                    if (z) {
                        return true;
                    }
                }
            }
            return false;
        }
        return false;
    }

    public static boolean isScreenOn(Context appContext) {
        PowerManager powerManager = (PowerManager) appContext.getSystemService("power");
        if (Build.VERSION.SDK_INT >= 20) {
            return powerManager.isInteractive();
        }
        return powerManager.isScreenOn();
    }

    public static boolean isMyProcessInForeground(Context appContext) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = getActivityManager(appContext).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == Process.myPid()) {
                return runningAppProcessInfo.importance == 100;
            }
        }
        return false;
    }

    public static String getShortProcessName(Context appContext) {
        return getShortProcessName(appContext.getPackageName(), getCurrentProcessName());
    }

    public static String getShortProcessName(String applicationPackage, String processName) {
        if (processName == null || applicationPackage == null) {
            return processName;
        }
        if (processName.startsWith(applicationPackage)) {
            int length = applicationPackage.length();
            if (processName.length() == length) {
                return null;
            }
            return processName.substring(length + 1);
        }
        return processName;
    }

    public static String getCurrentProcessName()  {

        try {
            return getProcessNameFromProcFile(Process.myPid());
        } catch (Throwable e2) {
        }
        return null;
    }

    private static String getProcessNameFromProcFile(int pid)  throws Throwable {
        Throwable th = null;
        BufferedReader bufferedReader = null;
        String str = null;
        str = null;
        str = null;
        BufferedReader bufferedReader2 = null;
        if (pid <= 0) {
            return null;
        }
        try {
            try {
                StringBuilder sb = new StringBuilder(25);
                sb.append("/proc/");
                sb.append(pid);
                sb.append("/cmdline");
                bufferedReader = new BufferedReader(new FileReader(sb.toString()));
            } catch (IOException e) {
                bufferedReader = null;
            } catch (Throwable th_caught) {
                th_caught = th_caught;
            }
            try {
                str = bufferedReader.readLine().trim();
                bufferedReader.close();
            } catch (IOException e2) {
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                return str;
            } catch (Throwable th2) {
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException e3) {
                    }
                }
                throw th;
            }
        } catch (IOException e4) {
        }
        return str;
    }
}
