package com.google.android.wearable.datatransfer;

import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import com.google.android.wearable.datatransfer.internal.BatteryPolicy;
import com.google.android.wearable.datatransfer.internal.BatteryPolicyImpl;
import com.google.android.wearable.datatransfer.internal.DataSyncServiceHelper;
import com.google.android.wearable.datatransfer.internal.DebugLog;
import com.google.android.wearable.datatransfer.internal.RetryPolicy;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* loaded from: classes2.dex */
public final class DataSyncService extends Service {
    private final IBinder mBinder = new DataSyncServiceBinder();
    private DataSyncServiceHelper mHelper;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.mBinder;
    }

    @Override // android.app.Service
    public void onCreate() {
        RetryPolicy retryPolicy;
        BatteryPolicy batteryPolicyImpl;
        Bundle serviceMetadata = getServiceMetadata();
        if (serviceMetadata != null) {
            retryPolicy = getRetryPolicyFromMetadata(serviceMetadata);
        } else {
            retryPolicy = RetryPolicy.DEFAULT;
        }
        if (serviceMetadata != null) {
            batteryPolicyImpl = getBatteryPolicyFromMetadata(serviceMetadata);
        } else {
            batteryPolicyImpl = new BatteryPolicyImpl(this);
        }
        if (DebugLog.isLoggable("DataSyncService")) {
            Log.d("DataSyncService", String.format("Data transfer library, version %s", "1.1.1"));
            String valueOf = String.valueOf(retryPolicy);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 28);
            sb.append("Starting with retry policy: ");
            sb.append(valueOf);
            Log.d("DataSyncService", sb.toString());
            String valueOf2 = String.valueOf(batteryPolicyImpl);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 16);
            sb2.append("battery policy: ");
            sb2.append(valueOf2);
            Log.d("DataSyncService", sb2.toString());
        }
        this.mHelper = DataSyncServiceHelper.newInstance(this, retryPolicy, batteryPolicyImpl);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        this.mHelper.onIntentReceived(intent, new MyCompletionListener(startId));
        return 3;
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.mHelper.onStopped();
        this.mHelper = null;
        super.onDestroy();
    }

    @Override // android.app.Service
    public void dump(FileDescriptor fd, PrintWriter writer, String[] args) {
        writer.format("Data transfer library, version %s.\n", "1.1.1");
    }

    private Bundle getServiceMetadata() {
        ComponentName componentName = new ComponentName(this, getClass());
        PackageManager packageManager = getPackageManager();
        if (packageManager != null) {
            try {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(componentName, 128);
                if (serviceInfo != null) {
                    return serviceInfo.metaData;
                }
                return null;
            } catch (PackageManager.NameNotFoundException e) {
                Log.w("DataSyncService", "Can't load meta-data tags.", e);
                return null;
            }
        }
        return null;
    }

    private BatteryPolicy getBatteryPolicyFromMetadata(Bundle metadata) {
        return new BatteryPolicyImpl(this, metadata.getInt("OFF_POWER_BATTERY_THRESHOLD", 50));
    }

    private static RetryPolicy getRetryPolicyFromMetadata(Bundle metadata) {
        return new RetryPolicy(metadata.getInt("RETRY_BASE_DELAY_MILLIS", RetryPolicy.DEFAULT.retryBaseDelayMillis), metadata.getInt("RETRY_MAX_DELAY_MILLIS", RetryPolicy.DEFAULT.retryMaxDelayMillis), metadata.getInt("RETRY_COUNT_MAX", RetryPolicy.DEFAULT.retryCountMax));
    }

    /* loaded from: classes2.dex */
    public final class DataSyncServiceBinder extends Binder {
        public DataSyncServiceBinder() {
        }
    }

    /* loaded from: classes2.dex */
    private final class MyCompletionListener implements DataSyncServiceHelper.CompletionListener {
        private final int mStartId;

        public MyCompletionListener(int startId) {
            this.mStartId = startId;
        }

        @Override // com.google.android.wearable.datatransfer.internal.DataSyncServiceHelper.CompletionListener
        public void onIntentProcessed(boolean runInBackground) {
            if (!runInBackground) {
                DataSyncService.this.stopSelf(this.mStartId);
            }
        }
    }
}
