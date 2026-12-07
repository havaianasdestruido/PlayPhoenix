package com.google.common.flogger.backend.android;

import android.os.Build;
import android.util.Log;
import com.google.common.flogger.AbstractLogger;
import com.google.common.flogger.LogSite;
import com.google.common.flogger.backend.LoggerBackend;
import com.google.common.flogger.backend.Platform;
import com.google.common.flogger.util.CallerFinder;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public final class AndroidPlatform extends Platform {
    private static final Platform.LogCallerFinder CALLER_FINDER;
    private static final boolean IS_ROBOLECTRIC;
    private static final Method GET_STACK_CLASS2 = findGetStackClass2();
    private static final boolean USE_FAST_ANDROID_STACK = InternalStackVerifier.isVmStackPresent();

    private static Method findGetStackClass2() {
        try {
            return Class.forName("dalvik.system.VMStack").getMethod("getStackClass2", new Class[0]);
        } catch (Throwable th) {
            return null;
        }
    }

    private static Class<?> invokeGetStackClass2() {
        if (GET_STACK_CLASS2 == null) {
            return null;
        }
        try {
            return (Class<?>) GET_STACK_CLASS2.invoke(null, new Object[0]);
        } catch (Throwable th) {
            return null;
        }
    }

    static {
        IS_ROBOLECTRIC = Build.FINGERPRINT == null || "robolectric".equals(Build.FINGERPRINT);
        Log.class.getName();
        CALLER_FINDER = new Platform.LogCallerFinder() { // from class: com.google.common.flogger.backend.android.AndroidPlatform.1
            @Override // com.google.common.flogger.backend.Platform.LogCallerFinder
            public String findLoggingClass(Class<? extends AbstractLogger<?>> loggerClass) {
                StackTraceElement findCallerOf;
                if (AndroidPlatform.USE_FAST_ANDROID_STACK) {
                    try {
                        Class<?> stackClass1 = AndroidPlatform.getStackClass1();
                        if (!loggerClass.equals(stackClass1)) {
                            String valueOf = String.valueOf(loggerClass);
                            String valueOf2 = String.valueOf(stackClass1);
                            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 43 + String.valueOf(valueOf2).length());
                            sb.append("Unexpected stack depth, expected: ");
                            sb.append(valueOf);
                            sb.append(" but was ");
                            sb.append(valueOf2);
                            throw new IllegalStateException(sb.toString());
                        }
                        Class<?> caller = AndroidPlatform.invokeGetStackClass2();
                        return caller != null ? caller.getName() : null;
                    } catch (Throwable th) {
                    }
                }
                if (AndroidPlatform.IS_ROBOLECTRIC && (findCallerOf = CallerFinder.findCallerOf(loggerClass, new Throwable(), 1)) != null) {
                    return findCallerOf.getClassName();
                }
                return null;
            }

            @Override // com.google.common.flogger.backend.Platform.LogCallerFinder
            public LogSite findLogSite(Class<?> loggerApi, int stackFramesToSkip) {
                return LogSite.INVALID;
            }
        };
    }

    static boolean isVmStackPresent() {
        try {
            return GET_STACK_CLASS2 != null && InternalStackVerifier.class.getName().equals(staticGetLoggingClassName());
        } catch (Throwable th) {
            return false;
        }
    }

    static String staticGetLoggingClassName() {
        try {
            Class<?> caller = invokeGetStackClass2();
            return caller != null ? caller.getName() : null;
        } catch (Throwable th) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class InternalStackVerifier {
        InternalStackVerifier() {
        }

        static boolean isVmStackPresent() {
            return AndroidPlatform.isVmStackPresent();
        }
    }

    static Class<?> getStackClass1() {
        return invokeGetStackClass2();
    }

    @Override // com.google.common.flogger.backend.Platform
    protected Platform.LogCallerFinder getCallerFinderImpl() {
        return CALLER_FINDER;
    }

    @Override // com.google.common.flogger.backend.Platform
    protected LoggerBackend getBackendImpl(String className) {
        return ProxyAndroidLoggerBackend.create(className);
    }

    @Override // com.google.common.flogger.backend.Platform
    protected String getConfigInfoImpl() {
        return "platform: Android";
    }
}
