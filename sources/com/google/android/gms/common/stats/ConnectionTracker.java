package com.google.android.gms.common.stats;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.util.Log;
import com.google.android.gms.common.internal.BuildConstants;
import com.google.android.gms.common.internal.GmsClientTracer;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.ClientLibraryUtils;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class ConnectionTracker {
    private static volatile ConnectionTracker sInstance;
    public ConcurrentHashMap<ServiceConnection, ServiceConnection> connectionMap = new ConcurrentHashMap<>();
    private static final Object sSingletonLock = new Object();
    static boolean sIsPackageSide = BuildConstants.IS_PACKAGE_SIDE;

    private ConnectionTracker() {
    }

    private boolean bindService(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i, boolean z) {
        if (z && bindingToStoppedPackage(context, intent)) {
            Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
            return false;
        } else if (enableWrapServiceConnection(serviceConnection)) {
            ServiceConnection traceServiceConnection = GmsClientTracer.traceServiceConnection(serviceConnection);
            ServiceConnection putIfAbsent = this.connectionMap.putIfAbsent(serviceConnection, traceServiceConnection);
            if (putIfAbsent != null && traceServiceConnection != putIfAbsent) {
                String format = String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction());
                Log.w("ConnectionTracker", format);
                if (GmsClientTracer.enableThrowExceptionWhenDoubleBind()) {
                    throw new IllegalStateException(format);
                }
            }
            try {
                boolean bindService = context.bindService(intent, traceServiceConnection, i);
                return bindService ? bindService : bindService;
            } finally {
                this.connectionMap.remove(serviceConnection, traceServiceConnection);
            }
        } else {
            return context.bindService(intent, serviceConnection, i);
        }
    }

    private boolean bindingToStoppedPackage(Context context, Intent intent) {
        ComponentName component = intent.getComponent();
        if (component == null) {
            return false;
        }
        return ClientLibraryUtils.isPackageStopped(context, component.getPackageName());
    }

    private static boolean enableWrapServiceConnection(ServiceConnection serviceConnection) {
        return !(serviceConnection instanceof GmsClientTracer.AlreadyTraced);
    }

    public static ConnectionTracker getInstance() {
        if (sInstance == null) {
            synchronized (sSingletonLock) {
                if (sInstance == null) {
                    sInstance = new ConnectionTracker();
                }
            }
        }
        return (ConnectionTracker) Preconditions.checkNotNull(sInstance);
    }

    private static void unbindServiceUnwrapped(Context context, ServiceConnection serviceConnection) {
        if (!GmsClientTracer.enableSafeUnbind()) {
            context.unbindService(serviceConnection);
            return;
        }
        try {
            context.unbindService(serviceConnection);
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException e) {
        }
    }

    public boolean bindService(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i) {
        return bindService(context, str, intent, serviceConnection, i, true);
    }

    public void unbindService(Context context, ServiceConnection serviceConnection) {
        if (!enableWrapServiceConnection(serviceConnection) || !this.connectionMap.containsKey(serviceConnection)) {
            unbindServiceUnwrapped(context, serviceConnection);
            return;
        }
        try {
            unbindServiceUnwrapped(context, this.connectionMap.get(serviceConnection));
        } finally {
            this.connectionMap.remove(serviceConnection);
        }
    }
}
