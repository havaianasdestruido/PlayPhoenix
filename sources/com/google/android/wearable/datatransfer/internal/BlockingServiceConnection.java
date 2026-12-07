package com.google.android.wearable.datatransfer.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
final class BlockingServiceConnection<T> implements ServiceConnection {
    private final AtomicReference<T> mBinder = new AtomicReference<>();
    private final CountDownLatch mLatch = new CountDownLatch(1);

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName name) {
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, IBinder service) {
        this.mBinder.set((T) service);
        this.mLatch.countDown();
    }

    public T getBinder(long timeout, TimeUnit unit) throws TimeoutException, InterruptedException {
        if (!this.mLatch.await(timeout, unit)) {
            throw new TimeoutException();
        }
        return this.mBinder.get();
    }
}
