package com.google.android.music.utils.async;

import android.os.Handler;
import android.os.Message;
import com.google.android.music.utils.LoggableHandler;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public class AsyncWorkers {
    private static LoggableHandler sUIBackgroundWorker = new LoggableHandler("UIAsyncWorker");
    private static LoggableHandler sBackendServiceWorker = new LoggableHandler("BGAsyncWorker");
    private static final HashMap<LoggableHandler, AtomicInteger> sUniqueMessageTypes = new HashMap<>(1);

    public static void runAsync(LoggableHandler worker, Runnable r) {
        worker.post(new TraceableRunnable(r));
    }

    public static void runAsync(LoggableHandler worker, int msgType, Runnable r, boolean clearPrevious) {
        runAsyncDelayed(worker, msgType, r, clearPrevious, 0);
    }

    public static void runAsyncDelayed(LoggableHandler worker, int msgType, Runnable r, boolean clearPrevious, int delayMillis) {
        if (clearPrevious) {
            worker.removeMessages(msgType);
        }
        Message obtain = Message.obtain(worker, new TraceableRunnable(r));
        obtain.what = msgType;
        worker.sendMessageDelayed(obtain, delayMillis);
    }

    public static void runAsyncDelayed(LoggableHandler worker, Runnable r, int delay) {
        worker.postDelayed(new TraceableRunnable(r), delay);
    }

    public static void runAsyncWithCallback(LoggableHandler worker, final AsyncRunner runner) {
        worker.post(new CallbackRunnable(new Handler(), runner));
    }

    public static synchronized int getUniqueMessageType(LoggableHandler worker) {
        int incrementAndGet;
        synchronized (AsyncWorkers.class) {
            AtomicInteger atomicInteger = sUniqueMessageTypes.get(worker);
            if (atomicInteger == null) {
                atomicInteger = new AtomicInteger(0);
                sUniqueMessageTypes.put(worker, atomicInteger);
            }
            incrementAndGet = atomicInteger.incrementAndGet();
        }
        return incrementAndGet;
    }

    public static synchronized LoggableHandler getUIBackgroundWorker() {
        LoggableHandler loggableHandler;
        synchronized (AsyncWorkers.class) {
            if (sUIBackgroundWorker == null) {
                sUIBackgroundWorker = new LoggableHandler("UIAsyncWorker");
            }
            loggableHandler = sUIBackgroundWorker;
        }
        return loggableHandler;
    }

    public static synchronized LoggableHandler getBackendServiceWorker() {
        LoggableHandler loggableHandler;
        synchronized (AsyncWorkers.class) {
            if (sBackendServiceWorker == null) {
                sBackendServiceWorker = new LoggableHandler("BGAsyncWorker");
            }
            loggableHandler = sBackendServiceWorker;
        }
        return loggableHandler;
    }
}
