package com.google.common.flogger.backend.android;

import android.os.Build;
import android.util.Log;
import com.google.common.flogger.backend.LogData;
import com.google.common.flogger.backend.LoggerBackend;
import com.google.common.flogger.backend.android.SimpleAndroidLoggerBackend;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* loaded from: classes.dex */
final class ProxyAndroidLoggerBackend extends AbstractAndroidBackend {
    private static final AtomicReference<AndroidBackendFactory> backendFactory = new AtomicReference<>();
    private static final AtomicLong bufferSize = new AtomicLong();
    private static final ConcurrentLinkedQueue<LogMapping> logBuffer = new ConcurrentLinkedQueue<>();
    private volatile LoggerBackend backend;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class LazyProxyQueueHolder {
        static final ConcurrentLinkedQueue<ProxyAndroidLoggerBackend> backendlessProxyQueue = new ConcurrentLinkedQueue<>();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class LogMapping {
        private final LoggerBackend backend;
        private final LogData data;

        LogMapping(LoggerBackend loggerBackend, LogData logData) {
            this.backend = loggerBackend;
            this.data = logData;
        }

        LoggerBackend getBackend() {
            return this.backend;
        }

        LogData getData() {
            return this.data;
        }
    }

    private ProxyAndroidLoggerBackend(String str) {
        super(str);
        boolean z = true;
        boolean z2 = Build.FINGERPRINT == null || "robolectric".equals(Build.FINGERPRINT);
        boolean z3 = "goldfish".equals(Build.HARDWARE) || "ranchu".equals(Build.HARDWARE);
        if (!"eng".equals(Build.TYPE) && !"userdebug".equals(Build.TYPE)) {
            z = false;
        }
        this.backend = (z2 || z3) ? new AlwaysLogBackend$Factory().create(getLoggerName()) : z ? new SimpleAndroidLoggerBackend.Factory().withIncludeFormatArguments(false).create(getLoggerName()) : null;
    }

    private void attachBackend() {
        this.backend = backendFactory.get().create(getLoggerName());
    }

    private static void attachBackends() {
        while (true) {
            ProxyAndroidLoggerBackend poll = LazyProxyQueueHolder.backendlessProxyQueue.poll();
            if (poll == null) {
                flushBuffer();
                return;
            }
            poll.attachBackend();
        }
    }

    public static LoggerBackend create(String str) {
        AtomicReference<AndroidBackendFactory> atomicReference = backendFactory;
        if (atomicReference.get() != null) {
            return atomicReference.get().create(str);
        }
        ProxyAndroidLoggerBackend proxyAndroidLoggerBackend = new ProxyAndroidLoggerBackend(str.replace('$', '.'));
        LazyProxyQueueHolder.backendlessProxyQueue.offer(proxyAndroidLoggerBackend);
        if (atomicReference.get() != null) {
            attachBackends();
        }
        return proxyAndroidLoggerBackend;
    }

    private static void flushBuffer() {
        while (true) {
            LogMapping poll = logBuffer.poll();
            if (poll == null) {
                return;
            }
            bufferSize.getAndDecrement();
            LoggerBackend backend = poll.getBackend();
            LogData data = poll.getData();
            if (data.wasForced() || backend.isLoggable(data.getLevel())) {
                backend.log(data);
            }
        }
    }

    @Override // com.google.common.flogger.backend.LoggerBackend
    public boolean isLoggable(Level level) {
        if (this.backend != null) {
            return this.backend.isLoggable(level);
        }
        return true;
    }

    @Override // com.google.common.flogger.backend.LoggerBackend
    public void log(LogData logData) {
        if (this.backend != null) {
            this.backend.log(logData);
            return;
        }
        if (bufferSize.incrementAndGet() > 20) {
            logBuffer.poll();
            Log.w("ProxyAndroidLoggerBackend", "Too many Flogger logs received before configuration. Dropping old logs.");
        }
        logBuffer.offer(new LogMapping(this, logData));
        if (this.backend != null) {
            flushBuffer();
        }
    }
}
