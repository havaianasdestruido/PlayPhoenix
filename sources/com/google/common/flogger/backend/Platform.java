package com.google.common.flogger.backend;

import com.google.common.flogger.AbstractLogger;
import com.google.common.flogger.LogSite;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* loaded from: classes2.dex */
public abstract class Platform {
    private static String ANDROID_PLATFORM = "com.google.common.flogger.backend.android.AndroidPlatform";
    private static String GOOGLE_PLATFORM = "com.google.common.flogger.backend.google.GooglePlatform";
    private static String DEFAULT_PLATFORM = "com.google.common.flogger.backend.system.DefaultPlatform";
    private static final String[] AVAILABLE_PLATFORMS = {"com.google.common.flogger.backend.android.AndroidPlatform", "com.google.common.flogger.backend.google.GooglePlatform", "com.google.common.flogger.backend.system.DefaultPlatform"};

    /* loaded from: classes2.dex */
    public static abstract class LogCallerFinder {
        public abstract LogSite findLogSite(Class<?> loggerApi, int stackFramesToSkip);

        public abstract String findLoggingClass(Class<? extends AbstractLogger<?>> loggerClass);
    }

    protected abstract LoggerBackend getBackendImpl(String className);

    protected abstract LogCallerFinder getCallerFinderImpl();

    protected abstract String getConfigInfoImpl();

    /* loaded from: classes2.dex */
    private static final class LazyHolder {
        private static final Platform INSTANCE = loadFirstAvailablePlatform(Platform.AVAILABLE_PLATFORMS);

        private static Platform loadFirstAvailablePlatform(String[] platformClass) {
            Platform platform;
            StringBuilder sb = new StringBuilder();
            try {
                platform = PlatformProvider.getPlatform();
            } catch (NoClassDefFoundError e) {
                platform = null;
            }
            if (platform != null) {
                return platform;
            }
            for (String str : platformClass) {
                try {
                    return (Platform) Class.forName(str).getConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    th = th;
                    if (th instanceof InvocationTargetException) {
                        th = th.getCause();
                    }
                    sb.append('\n');
                    sb.append(str);
                    sb.append(": ");
                    sb.append(th);
                }
            }
            throw new IllegalStateException(sb.insert(0, "No logging platforms found:").toString());
        }
    }

    public static LogCallerFinder getCallerFinder() {
        return LazyHolder.INSTANCE.getCallerFinderImpl();
    }

    public static LoggerBackend getBackend(String className) {
        return LazyHolder.INSTANCE.getBackendImpl(className);
    }

    public static boolean shouldForceLogging(String loggerName, Level level, boolean isEnabled) {
        return LazyHolder.INSTANCE.shouldForceLoggingImpl(loggerName, level, isEnabled);
    }

    protected boolean shouldForceLoggingImpl(String loggerName, Level level, boolean isEnabled) {
        return false;
    }

    public static Tags getInjectedTags() {
        return LazyHolder.INSTANCE.getInjectedTagsImpl();
    }

    protected Tags getInjectedTagsImpl() {
        return Tags.empty();
    }

    public static long getCurrentTimeNanos() {
        return LazyHolder.INSTANCE.getCurrentTimeNanosImpl();
    }

    protected long getCurrentTimeNanosImpl() {
        return TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
    }

    public static String getConfigInfo() {
        return LazyHolder.INSTANCE.getConfigInfoImpl();
    }
}
