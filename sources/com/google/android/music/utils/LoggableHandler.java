package com.google.android.music.utils;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes2.dex */
public class LoggableHandler extends Handler {
    public LoggableHandler(String name) {
        this(name, 10);
    }

    public LoggableHandler(String name, int priority) {
        super(startHandlerThread(name, priority));
    }

    public LoggableHandler(Looper mainLooper) {
        super(mainLooper);
    }

    private static Looper startHandlerThread(String name, int priority) {
        HandlerThread handlerThread = new HandlerThread(name, priority);
        handlerThread.start();
        return handlerThread.getLooper();
    }

    public void quit() {
        getLooper().quit();
    }

    public void quitSafely() {
        if (Build.VERSION.SDK_INT >= 18) {
            getLooper().quitSafely();
        } else {
            getLooper().quit();
        }
    }

    @Override // android.os.Handler
    public void dispatchMessage(Message msg) {
        super.dispatchMessage(msg);
    }

    @Override // android.os.Handler
    public boolean sendMessageAtTime(Message msg, long uptimeMillis) {
        return super.sendMessageAtTime(msg, uptimeMillis);
    }
}
