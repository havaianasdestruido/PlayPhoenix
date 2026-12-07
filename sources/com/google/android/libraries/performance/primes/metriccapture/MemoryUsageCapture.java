package com.google.android.libraries.performance.primes.metriccapture;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Debug;
import android.os.Process;
import com.google.android.libraries.performance.primes.PrimesLog;
import com.google.android.libraries.stitch.util.Preconditions;
import com.google.android.libraries.stitch.util.ThreadUtil;
import com.google.common.base.Strings;
import com.google.common.io.Files;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import logs.proto.wireless.performance.mobile.MemoryMetric;
import logs.proto.wireless.performance.mobile.ProcessProto;

/* loaded from: classes.dex */
public final class MemoryUsageCapture {
    private static final Pattern RSS_HIGH_WATERMARK_IN_KILOBYTES = Pattern.compile("VmHWM:\\s*(\\d+)\\s*kB");
    private static Method otherPssGetter;
    private static volatile boolean otherPssGetterInitialized;

    private static Method getOtherPssGetter() {
        Exception e = null;
        if (!otherPssGetterInitialized) {
            synchronized (MemoryUsageCapture.class) {
                if (!otherPssGetterInitialized) {
                    try {
                        otherPssGetter = Debug.MemoryInfo.class.getDeclaredMethod("getOtherPss", Integer.TYPE);
                    } catch (Error e_caught) {
                        e_caught = e_caught;
                        PrimesLog.e("PrimesMemoryCapture", "MemoryInfo.getOtherPss(which) failure", e_caught, new Object[0]);
                    } catch (NoSuchMethodException e2) {
                        PrimesLog.d("PrimesMemoryCapture", "MemoryInfo.getOtherPss(which) not found", e2, new Object[0]);
                    } catch (Exception e3) {
                        PrimesLog.e("PrimesMemoryCapture", "MemoryInfo.getOtherPss(which) failure", e3, new Object[0]);
                    }
                    otherPssGetterInitialized = true;
                }
            }
        }
        return otherPssGetter;
    }

    static int getOtherGraphicsPss(Debug.MemoryInfo memInfo) {
        Method otherPssGetter2 = getOtherPssGetter();
        if (otherPssGetter2 != null) {
            try {
                return ((Integer) otherPssGetter2.invoke(memInfo, 14)).intValue();
            } catch (Error | Exception e) {
                otherPssGetter = null;
                PrimesLog.e("PrimesMemoryCapture", "MemoryInfo.getOtherPss(which) invocation failure", e, new Object[0]);
                return -1;
            }
        }
        return -1;
    }

    private MemoryUsageCapture() {
    }

    public static MemoryMetric.MemoryUsageMetric getMemoryUsageMetric(MemoryMetric.MemoryUsageMetric.MemoryEventCode eventCode, Context appContext, String activityName, boolean skipMemorySummaryStats, boolean captureRssHwm) {
        return getMemoryUsageMetric(eventCode, Process.myPid(), null, appContext, activityName, skipMemorySummaryStats, captureRssHwm);
    }

    public static MemoryMetric.MemoryUsageMetric getMemoryUsageMetric(MemoryMetric.MemoryUsageMetric.MemoryEventCode eventCode, int processId, String processName, Context appContext, String activityName, boolean skipMemorySummaryStats, boolean captureRssHwm) {
        ThreadUtil.ensureBackgroundThread();
        Preconditions.checkNotNull(appContext);
        Debug.MemoryInfo[] processMemoryInfo = ProcessStats.getActivityManager(appContext).getProcessMemoryInfo(new int[]{processId});
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ProcessStats.getActivityManager(appContext).getMemoryInfo(memoryInfo);
        MemoryMetric.MemoryUsageMetric.Builder memoryEventCode = MemoryMetric.MemoryUsageMetric.newBuilder().setMemoryStats(MemoryMetric.MemoryStats.newBuilder().setAndroidMemoryStats(toAndroidMemoryStats(processMemoryInfo[0], memoryInfo, skipMemorySummaryStats, (!captureRssHwm || Build.VERSION.SDK_INT < 29) ? null : getRssHwmKb()))).setProcessStats(ProcessProto.ProcessStats.newBuilder().setAndroidProcessStats(ProcessStatsCapture.getAndroidProcessStats(processName, appContext))).setDeviceStats(MemoryMetric.DeviceStats.newBuilder().setIsScreenOn(ProcessStats.isScreenOn(appContext))).setMemoryEventCode(eventCode);
        if (activityName != null) {
            memoryEventCode.setActivityName(activityName);
        }
        return (MemoryMetric.MemoryUsageMetric) memoryEventCode.build();
    }

    private static Long getRssHwmKb() {
        try {
            String str = new String(Files.asByteSource(new File("/proc/self/status")).read(), Charset.defaultCharset());
            if (Strings.isNullOrEmpty(str)) {
                PrimesLog.e("PrimesMemoryCapture", "Null or empty proc status", new Object[0]);
                return null;
            }
            return tryParseLong(RSS_HIGH_WATERMARK_IN_KILOBYTES, str);
        } catch (IOException e) {
            PrimesLog.e("PrimesMemoryCapture", "Error reading proc status", e, new Object[0]);
            return null;
        }
    }

    private static Long tryParseLong(Pattern pattern, String input) {
        Matcher matcher = pattern.matcher(input);
        try {
            if (matcher.find()) {
                return Long.valueOf(Long.parseLong(matcher.group(1)));
            }
            return null;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    static MemoryMetric.AndroidMemoryStats toAndroidMemoryStats(Debug.MemoryInfo debugInfo, ActivityManager.MemoryInfo memInfo, boolean skipMemorySummaryStats, Long rssHwmKb) {
        int otherGraphicsPss;
        MemoryMetric.AndroidMemoryStats.Builder totalPssByMemInfoKb = MemoryMetric.AndroidMemoryStats.newBuilder().setDalvikPssKb(debugInfo.dalvikPss).setNativePssKb(debugInfo.nativePss).setOtherPssKb(debugInfo.otherPss).setDalvikPrivateDirtyKb(debugInfo.dalvikPrivateDirty).setNativePrivateDirtyKb(debugInfo.nativePrivateDirty).setOtherPrivateDirtyKb(debugInfo.otherPrivateDirty).setTotalPssByMemInfoKb(debugInfo.getTotalPss());
        if (Build.VERSION.SDK_INT >= 19) {
            totalPssByMemInfoKb.setTotalPrivateCleanKb(debugInfo.getTotalPrivateClean()).setTotalSwappablePssKb(debugInfo.getTotalSwappablePss());
        }
        totalPssByMemInfoKb.setTotalSharedDirtyKb(debugInfo.getTotalSharedDirty());
        if (Build.VERSION.SDK_INT >= 19 && (otherGraphicsPss = getOtherGraphicsPss(debugInfo)) != -1) {
            totalPssByMemInfoKb.setOtherGraphicsPssKb(otherGraphicsPss);
        }
        if (rssHwmKb != null) {
            totalPssByMemInfoKb.setRssHwmKb(rssHwmKb.longValue());
        }
        if (Build.VERSION.SDK_INT >= 23 && !skipMemorySummaryStats) {
            try {
                Map<String, String> memoryStats = debugInfo.getMemoryStats();
                Integer integer = toInteger(memoryStats.get("summary.code"));
                if (integer != null) {
                    totalPssByMemInfoKb.setSummaryCodeKb(integer.intValue());
                }
                Integer integer2 = toInteger(memoryStats.get("summary.stack"));
                if (integer2 != null) {
                    totalPssByMemInfoKb.setSummaryStackKb(integer2.intValue());
                }
                Integer integer3 = toInteger(memoryStats.get("summary.graphics"));
                if (integer3 != null) {
                    totalPssByMemInfoKb.setSummaryGraphicsKb(integer3.intValue());
                }
                Integer integer4 = toInteger(memoryStats.get("summary.system"));
                if (integer4 != null) {
                    totalPssByMemInfoKb.setSummarySystemKb(integer4.intValue());
                }
                Integer integer5 = toInteger(memoryStats.get("summary.java-heap"));
                if (integer5 != null) {
                    totalPssByMemInfoKb.setSummaryJavaHeapKb(integer5.intValue());
                }
                Integer integer6 = toInteger(memoryStats.get("summary.private-other"));
                if (integer6 != null) {
                    totalPssByMemInfoKb.setSummaryPrivateOtherKb(integer6.intValue());
                }
            } catch (NumberFormatException e) {
                PrimesLog.e("PrimesMemoryCapture", "failed to collect memory summary stats", new Object[0]);
            }
        }
        return totalPssByMemInfoKb.setAvailableMemoryKb((int) (memInfo.availMem >> 10)).setTotalMemoryMb((int) (memInfo.totalMem >> 20)).build();
    }

    private static Integer toInteger(String stats) {
        if (stats == null) {
            return null;
        }
        return Integer.valueOf(Integer.parseInt(stats));
    }
}
