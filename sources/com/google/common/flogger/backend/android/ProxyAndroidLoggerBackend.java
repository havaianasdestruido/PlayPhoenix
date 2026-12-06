package com.google.common.flogger.backend.android;

import android.os.Build;
import android.util.Log;
import com.google.common.flogger.backend.LogData;
import com.google.common.flogger.backend.LoggerBackend;
import com.google.common.flogger.backend.android.AlwaysLogBackend;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* loaded from: classes2.dex */
final class ProxyAndroidLoggerBackend extends AbstractAndroidBackend {
    private static final AtomicReference<AndroidBackendFactory> backendFactory = new AtomicReference<>();
    private static final AtomicLong bufferSize;
    static AndroidBackendFactory fallbackBackendFactory;
    private static final ConcurrentLinkedQueue<LogMapping> logBuffer;
    private volatile LoggerBackend backend;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class LazyProxyQueueHolder {
        static final ConcurrentLinkedQueue<ProxyAndroidLoggerBackend> backendlessProxyQueue = new ConcurrentLinkedQueue<>();
    }

    static {
        setFallbackBackendFactory();
        bufferSize = new AtomicLong();
        logBuffer = new ConcurrentLinkedQueue<>();
    }

    private static void setFallbackBackendFactory() {
        boolean z = false;
        boolean z2 = Build.FINGERPRINT == null || "robolectric".equals(Build.FINGERPRINT);
        z = ("goldfish".equals(Build.HARDWARE) || "ranchu".equals(Build.HARDWARE)) ? true : true;
        if (z2 || z) {
            fallbackBackendFactory = new AlwaysLogBackend.Factory();
        } else {
            fallbackBackendFactory = null;
        }
    }

    public static LoggerBackend create(String loggingClass) {
        if (backendFactory.get() != null) {
            return backendFactory.get().create(loggingClass);
        }
        ProxyAndroidLoggerBackend proxyAndroidLoggerBackend = new ProxyAndroidLoggerBackend(loggingClass.replace('$', '.'));
        LazyProxyQueueHolder.backendlessProxyQueue.offer(proxyAndroidLoggerBackend);
        if (backendFactory.get() != null) {
            attachBackends();
        }
        return proxyAndroidLoggerBackend;
    }

    private static void attachBackends() {
        while (true) {
            ProxyAndroidLoggerBackend poll = LazyProxyQueueHolder.backendlessProxyQueue.poll();
            if (poll != null) {
                poll.attachBackend();
            } else {
                flushBuffer();
                return;
            }
        }
    }

    private ProxyAndroidLoggerBackend(String name) {
        super(name);
        AndroidBackendFactory androidBackendFactory = fallbackBackendFactory;
        this.backend = androidBackendFactory != null ? androidBackendFactory.create(getLoggerName()) : null;
    }

    private void attachBackend() {
        this.backend = backendFactory.get().create(getLoggerName());
    }

    private static void flushBuffer() {
        while (true) {
            LogMapping poll = logBuffer.poll();
            if (poll != null) {
                bufferSize.getAndDecrement();
                LoggerBackend backend = poll.getBackend();
                LogData data = poll.getData();
                if (data.wasForced() || backend.isLoggable(data.getLevel())) {
                    backend.log(data);
                }
            } else {
                return;
            }
        }
    }

    @Override // com.google.common.flogger.backend.LoggerBackend
    public boolean isLoggable(Level lvl) {
        if (this.backend != null) {
            return this.backend.isLoggable(lvl);
        }
        return true;
    }

    @Override // com.google.common.flogger.backend.LoggerBackend
    public void log(LogData data) {
        if (this.backend != null) {
            this.backend.log(data);
            return;
        }
        if (bufferSize.incrementAndGet() > 20) {
            logBuffer.poll();
            Log.w("ProxyAndroidLoggerBackend", "Too many Flogger logs received before configuration. Dropping old logs.");
        }
        logBuffer.offer(new LogMapping(this, data));
        if (this.backend != null) {
            flushBuffer();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class LogMapping {
        private final LoggerBackend backend;
        private final LogData data;

        LogMapping(LoggerBackend backend, LogData data) {
            this.backend = backend;
            this.data = data;
        }

        LoggerBackend getBackend() {
            return this.backend;
        }

        LogData getData() {
            return this.data;
        }
    }
}
