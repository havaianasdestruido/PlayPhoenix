package com.google.android.music.download.cache;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.IBinder;
import android.support.v4.content.ContextCompat;
import com.google.android.music.R;
import com.google.android.music.download.EncapsulatedBroadcastReceiver;
import com.google.android.music.download.cache.StorageMigrationWorker;
import com.google.android.music.log.Log;
import com.google.android.music.notifications.NotificationUtils;
import com.google.android.music.service.ForegroundService;
import com.google.android.music.utils.DebugUtils;
import java.util.UUID;

/* loaded from: classes.dex */
public class StorageMigrationService extends ForegroundService {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.CACHE);
    private static volatile StorageMigrationWorker sMigrationWorker;
    private boolean mIsDestroyed = false;

    /* loaded from: classes.dex */
    private static class ServiceCallbacks implements StorageMigrationWorker.Callbacks {
        private Handler mCallbackHandler = new Handler();
        private StorageMigrationService mService;
        private final int mStartId;

        ServiceCallbacks(StorageMigrationService service, int startId) {
            this.mService = service;
            this.mStartId = startId;
        }

        @Override // com.google.android.music.download.cache.StorageMigrationWorker.Callbacks
        public void onMigrationFinished() {
            this.mCallbackHandler.post(new Runnable() { // from class: com.google.android.music.download.cache.StorageMigrationService.ServiceCallbacks.1
                @Override // java.lang.Runnable
                public void run() {
                    if (ServiceCallbacks.this.mService != null) {
                        try {
                            ServiceCallbacks.this.mService.onMigrationFinished(ServiceCallbacks.this.mStartId);
                        } finally {
                            if (ServiceCallbacks.this.mService.isForeground()) {
                                ServiceCallbacks.this.mService.stopForegroundService(true);
                            }
                            ServiceCallbacks.this.mService = null;
                        }
                    }
                }
            });
        }
    }

    public static void startMigration(Context context, UUID targetVolumeId) {
        Intent intent = new Intent("com.google.android.music.StartStorageMigration");
        if (targetVolumeId != null) {
            intent.putExtra("targetVolumeId", targetVolumeId.toString());
        }
        context.sendBroadcast(intent);
    }

    public static void resumeMigrationIfNeeded(Context context, UUID targetVolumeId) {
        Intent intent = new Intent("com.google.android.music.ResumeStorageMigration");
        if (targetVolumeId != null) {
            intent.putExtra("targetVolumeId", targetVolumeId.toString());
        }
        context.sendBroadcast(intent);
    }

    @Override // com.google.android.music.lifecycle.LifecycleLoggedService, android.app.Service
    public void onCreate() {
        super.onCreate();
        createWorkerIfNecessary(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void createWorkerIfNecessary(Context context) {
        if (sMigrationWorker == null) {
            synchronized (StorageMigrationService.class) {
                if (sMigrationWorker == null) {
                    sMigrationWorker = new StorageMigrationWorker(context, 1061);
                }
            }
        }
    }

    @Override // com.google.android.music.lifecycle.LifecycleLoggedService, android.app.Service
    public void onDestroy() {
        if (LOGV) {
            Log.v("StorageMigrationSvc", "Service destroyed");
        }
        this.mIsDestroyed = true;
        sMigrationWorker.abortMigration();
        super.onDestroy();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (intent == null) {
            Log.wtf("StorageMigrationSvc", "started with null Intent", new Throwable());
            stopSelf(startId);
            return 2;
        }
        String action = intent.getAction();
        if (LOGV) {
            StringBuilder sb = new StringBuilder(String.valueOf(action).length() + 29);
            sb.append("Started ");
            sb.append(action);
            sb.append(" startId: ");
            sb.append(startId);
            Log.v("StorageMigrationSvc", sb.toString());
        }
        if (action == null) {
            Log.wtf("StorageMigrationSvc", "started with null-action intent", new Throwable());
            stopSelf(startId);
            return 2;
        } else if (action.equals("com.google.android.music.StartStorageMigration")) {
            startForegroundService(1061, createBasicNotification());
            sMigrationWorker.beginMigration(new ServiceCallbacks(this, startId), getTargetVolume(intent));
            return 3;
        } else if (action.equals("com.google.android.music.ResumeStorageMigration")) {
            ServiceCallbacks serviceCallbacks = new ServiceCallbacks(this, startId);
            startForegroundService(1061, createBasicNotification());
            sMigrationWorker.resumeMigration(serviceCallbacks, getTargetVolume(intent));
            return 3;
        } else {
            String valueOf = String.valueOf(action);
            Log.wtf("StorageMigrationSvc", valueOf.length() != 0 ? "Unknown action: ".concat(valueOf) : new String("Unknown action: "), new Throwable());
            stopSelf(startId);
            return 2;
        }
    }

    private UUID getTargetVolume(Intent intent) {
        String stringExtra = intent.getStringExtra("targetVolumeId");
        if (stringExtra == null) {
            return null;
        }
        return UUID.fromString(stringExtra);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onMigrationFinished(int startId) {
        if (this.mIsDestroyed) {
            Log.w("StorageMigrationSvc", "The service is destroyed by the time migration is finished");
        } else if (startId != -1) {
            if (LOGV) {
                StringBuilder sb = new StringBuilder(30);
                sb.append(" Stopping startId: ");
                sb.append(startId);
                Log.v("StorageMigrationSvc", sb.toString());
            }
            stopSelf(startId);
        }
    }

    private Notification createBasicNotification() {
        return NotificationUtils.makeBaseNotificationBuilder(this, "downloads_v1").setContentTitle(getString(R.string.app_name)).setContentText("").setLargeIcon(sMigrationWorker.getNotificationLargeIcon()).build();
    }

    /* loaded from: classes.dex */
    public static class StorageMigrationReceiver extends EncapsulatedBroadcastReceiver {
        public StorageMigrationReceiver(Context context) {
            super(context);
        }

        @Override // com.google.android.music.download.EncapsulatedBroadcastReceiver
        protected void onBroadcastReceived(Context context, Intent intent) {
            char c;
            StorageMigrationService.createWorkerIfNecessary(context);
            String action = intent.getAction();
            int hashCode = action.hashCode();
            if (hashCode == -891090196) {
                if (action.equals("com.google.android.music.download.cache.CacheLocationManager.LocationsChanged")) {
                    c = 2;
                }
                c = 65535;
            } else if (hashCode != 162866352) {
                if (hashCode == 1818111813 && action.equals("com.google.android.music.StartStorageMigration")) {
                    c = 0;
                }
                c = 65535;
            } else {
                if (action.equals("com.google.android.music.ResumeStorageMigration")) {
                    c = 1;
                }
                c = 65535;
            }
            if (c == 0) {
                Intent intent2 = new Intent(intent);
                intent2.setClass(context, StorageMigrationService.class);
                ContextCompat.startForegroundService(context, intent2);
            } else if (c != 1) {
                if (StorageMigrationService.sMigrationWorker.needsResumeMigration()) {
                    StorageMigrationService.sMigrationWorker.resumeMigration();
                }
            } else if (StorageMigrationService.sMigrationWorker.needsResumeMigration()) {
                Intent intent3 = new Intent(intent);
                intent3.setClass(context, StorageMigrationService.class);
                ContextCompat.startForegroundService(context, intent3);
            }
        }

        @Override // com.google.android.music.download.EncapsulatedBroadcastReceiver
        protected IntentFilter getIntentFilter() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.google.android.music.download.cache.CacheLocationManager.LocationsChanged");
            intentFilter.addAction("com.google.android.music.StartStorageMigration");
            intentFilter.addAction("com.google.android.music.ResumeStorageMigration");
            return intentFilter;
        }
    }
}
