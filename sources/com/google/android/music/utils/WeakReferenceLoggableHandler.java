package com.google.android.music.utils;

import android.os.Message;
import com.google.android.music.utils.WeakReferenceHandlerUtils;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public class WeakReferenceLoggableHandler<T> extends LoggableHandler implements WeakReferenceHandlerUtils.WeakHandler {
    private final Reference<T> reference;

    public WeakReferenceLoggableHandler(String name, T object) {
        super(name);
        this.reference = new WeakReference(object);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        super.handleMessage(msg);
        T t = this.reference.get();
        if (t != null) {
            handleMessage(msg, t);
        } else {
            WeakReferenceHandlerUtils.quit(this);
        }
    }

    @Override // com.google.android.music.utils.LoggableHandler, android.os.Handler
    public final void dispatchMessage(Message msg) {
        super.dispatchMessage(msg);
        T t = this.reference.get();
        if (t != null) {
            dispatchMessage(msg, t);
        } else {
            WeakReferenceHandlerUtils.quit(this);
        }
    }

    public void handleMessage(Message msg, T object) {
    }

    public void dispatchMessage(Message msg, T object) {
    }
}
