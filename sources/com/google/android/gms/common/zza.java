package com.google.android.gms.common;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.gms.common.internal.zzac;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
public class zza implements ServiceConnection {
    boolean zzaJM = false;
    private final BlockingQueue<IBinder> zzaJN = new LinkedBlockingQueue();

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.zzaJN.add(iBinder);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
    }

    public IBinder zza(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        zzac.zzcV("BlockingServiceConnection.getServiceWithTimeout() called on main thread");
        if (this.zzaJM) {
            throw new IllegalStateException("Cannot call get on this connection more than once");
        }
        this.zzaJM = true;
        IBinder poll = this.zzaJN.poll(j, timeUnit);
        if (poll != null) {
            return poll;
        }
        throw new TimeoutException("Timed out waiting for the service connection");
    }

    public IBinder zzwK() throws InterruptedException {
        zzac.zzcV("BlockingServiceConnection.getService() called on main thread");
        if (this.zzaJM) {
            throw new IllegalStateException("Cannot call get on this connection more than once");
        }
        this.zzaJM = true;
        return this.zzaJN.take();
    }
}
