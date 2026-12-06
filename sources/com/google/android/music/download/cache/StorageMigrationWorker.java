package com.google.android.music.download.cache;

import android.app.NotificationManager;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import com.google.android.gsf.Gservices;
import com.google.android.music.R;
import com.google.android.music.download.cache.CacheLocationManager;
import com.google.android.music.log.Log;
import com.google.android.music.notifications.NotificationUtils;
import com.google.android.music.store.DatabaseWrapper;
import com.google.android.music.store.Schema;
import com.google.android.music.store.Store;
import com.google.android.music.utils.DbUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.LoggableHandler;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async.AsyncWorkers;
import com.google.common.io.Files;
import java.io.File;
import java.io.IOException;
import java.util.LinkedList;
import java.util.UUID;

/* loaded from: classes2.dex */
public class StorageMigrationWorker {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.CACHE);
    private LoggableHandler mBackgroundWorker;
    private Callbacks mCallbacks;
    private Context mContext;
    private final LinkedList<FileCopyDetails> mFileIdsToCopy = new LinkedList<>();
    private Bitmap mLargeIcon;
    private CacheLocationManager mLocationManager;
    private NotificationCompat.Builder mNotificationBuilder;
    private final int mNotificationId;
    private NotificationManager mNotificationManager;
    private FileCopyRunnable mScheduledRunnable;
    private CacheLocation mTargetLocation;
    private UUID mTargetLocationId;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public interface Callbacks {
        void onMigrationFinished();
    }

    public StorageMigrationWorker(Context context, int notificationId) {
        this.mContext = context.getApplicationContext();
        this.mLocationManager = CacheLocationManager.getInstance(context);
        this.mNotificationManager = (NotificationManager) context.getSystemService("notification");
        this.mNotificationId = notificationId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class FileCopyDetails {
        UUID currentVolume;
        long fileSize;
        long id;
        String path;
        int streamFidelity;
        int streamQuality;
        int type;

        private FileCopyDetails() {
        }

        boolean isValid() {
            return (this.currentVolume == null || TextUtils.isEmpty(this.path)) ? false : true;
        }

        public String toString() {
            String valueOf = String.valueOf(this.currentVolume);
            long j = this.id;
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 56);
            sb.append("FileCopyDetails{currentVolume=");
            sb.append(valueOf);
            sb.append(", id=");
            sb.append(j);
            sb.append('}');
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void beginMigration(final Callbacks callbacks, final UUID volumeId) {
        if (LOGV) {
            String valueOf = String.valueOf(this);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 15);
            sb.append("beginMigration ");
            sb.append(valueOf);
            Log.v("StorageMigrationWkr", sb.toString());
        }
        if (Gservices.getBoolean(this.mContext.getContentResolver(), "music_enable_storage_migrations", true)) {
            SharedPreferences.Editor edit = this.mContext.getSharedPreferences("migration.preferences", 0).edit();
            edit.putBoolean("storageMigrationInProgress", true);
            edit.apply();
            AsyncWorkers.runAsync(AsyncWorkers.getBackendServiceWorker(), new Runnable() { // from class: com.google.android.music.download.cache.StorageMigrationWorker.1
                @Override // java.lang.Runnable
                public void run() {
                    StorageMigrationWorker.this.initialize(callbacks, volumeId);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void resumeMigration() {
        resumeMigration(this.mCallbacks, this.mTargetLocationId);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean needsResumeMigration() {
        boolean z = this.mContext.getSharedPreferences("migration.preferences", 0).getBoolean("storageMigrationInProgress", false);
        if (LOGV) {
            StringBuilder sb = new StringBuilder(27);
            sb.append("needsResumeMigration: ");
            sb.append(z);
            Log.v("StorageMigrationWkr", sb.toString());
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void resumeMigration(final Callbacks callbacks, final UUID volumeId) {
        if (LOGV) {
            Log.v("StorageMigrationWkr", "resumeMigration");
        }
        AsyncWorkers.runAsync(AsyncWorkers.getBackendServiceWorker(), new Runnable() { // from class: com.google.android.music.download.cache.StorageMigrationWorker.2
            @Override // java.lang.Runnable
            public void run() {
                StorageMigrationWorker.this.initialize(callbacks, volumeId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void abortMigration() {
        if (LOGV) {
            Log.v("StorageMigrationWkr", "abortMigration");
        }
        AsyncWorkers.runAsync(AsyncWorkers.getBackendServiceWorker(), new Runnable() { // from class: com.google.android.music.download.cache.StorageMigrationWorker.3
            @Override // java.lang.Runnable
            public void run() {
                synchronized (StorageMigrationWorker.this.mFileIdsToCopy) {
                    StorageMigrationWorker.this.mNotificationManager.cancel(StorageMigrationWorker.this.mNotificationId);
                    StorageMigrationWorker.this.shutdownBackgroundWorker();
                    StorageMigrationWorker.this.mCallbacks = null;
                }
            }
        });
    }

    private void endMigration() {
        if (LOGV) {
            Log.v("StorageMigrationWkr", "endMigration");
        }
        SharedPreferences.Editor edit = this.mContext.getSharedPreferences("migration.preferences", 0).edit();
        edit.putBoolean("storageMigrationInProgress", false);
        edit.apply();
        this.mNotificationManager.cancel(this.mNotificationId);
        shutdownBackgroundWorker();
        notifyServiceMigrationDone();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void shutdownBackgroundWorker() {
        FileCopyRunnable fileCopyRunnable = this.mScheduledRunnable;
        if (fileCopyRunnable != null) {
            fileCopyRunnable.mAbort = true;
            this.mScheduledRunnable = null;
        }
        LoggableHandler loggableHandler = this.mBackgroundWorker;
        if (loggableHandler != null) {
            loggableHandler.quit();
            this.mBackgroundWorker = null;
        }
    }

    private void notifyServiceMigrationDone() {
        Callbacks callbacks = this.mCallbacks;
        if (callbacks != null) {
            callbacks.onMigrationFinished();
            this.mCallbacks = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initialize(Callbacks callbacks, UUID selectedVolumeId) {
        UUID uuid;
        CacheLocation cacheLocation;
        synchronized (this.mFileIdsToCopy) {
            shutdownBackgroundWorker();
            if (this.mCallbacks != null && callbacks != this.mCallbacks) {
                notifyServiceMigrationDone();
            }
            this.mCallbacks = callbacks;
            this.mNotificationManager.cancel(this.mNotificationId);
            if (!MusicUtils.isMainProcess(this.mContext)) {
                throw new UnsupportedOperationException(String.valueOf(getClass().getSimpleName()).concat(" must be run on main process"));
            }
            if (LOGV) {
                Log.v("StorageMigrationWkr", "Starting initialization");
            }
            this.mTargetLocation = null;
            this.mFileIdsToCopy.clear();
            if (selectedVolumeId == null) {
                cacheLocation = this.mLocationManager.getInternal(this.mContext);
                if (cacheLocation == null) {
                    if (LOGV) {
                        Log.w("StorageMigrationWkr", "Failed to get default internal storage location.");
                    }
                    return;
                }
                uuid = cacheLocation.getVolumeId();
            } else {
                CacheLocation knownLocationByID = this.mLocationManager.getKnownLocationByID(selectedVolumeId);
                if (knownLocationByID != null) {
                    uuid = selectedVolumeId;
                    cacheLocation = knownLocationByID;
                } else {
                    String valueOf = String.valueOf(selectedVolumeId);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 103);
                    sb.append("Selected volume for migration ");
                    sb.append(valueOf);
                    sb.append(" is not currently available. Pausing migration until it becomes available");
                    Log.i("StorageMigrationWkr", sb.toString());
                    return;
                }
            }
            CacheLocationManager.StorageMetadata storageMetadata = this.mLocationManager.getStorageMetadata(cacheLocation);
            CacheLocation asMusicCacheLocation = this.mLocationManager.asMusicCacheLocation(cacheLocation);
            if (asMusicCacheLocation == null) {
                asMusicCacheLocation = cacheLocation;
            }
            File path = asMusicCacheLocation.getPath();
            if (!path.exists() && !path.mkdirs()) {
                String valueOf2 = String.valueOf(path);
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 58);
                sb2.append("Unable to prepare target location ");
                sb2.append(valueOf2);
                sb2.append(", file migration paused.");
                Log.w("StorageMigrationWkr", sb2.toString());
                return;
            }
            this.mTargetLocation = asMusicCacheLocation;
            this.mTargetLocationId = asMusicCacheLocation.getVolumeId();
            StringBuilder sb3 = new StringBuilder();
            sb3.append("LocalCopyType");
            DbUtils.appendIN(sb3, 200, 100);
            DbUtils.addAndCondition(sb3, "LocalCopyStorageVolumeId!=?");
            Cursor executeQuery = Store.getInstance(this.mContext).executeQuery(false, "MUSIC", new String[]{"Id", "LocalCopyType", "LocalCopyPath", "LocalCopyStorageVolumeId", "LocalCopySize", "LocalCopyStreamFidelity", "LocalCopyQuality"}, sb3.toString(), new String[]{uuid.toString()}, null, null, "LocalCopyType DESC", null);
            while (executeQuery != null && executeQuery.moveToNext()) {
                if (!executeQuery.isNull(2) && !executeQuery.isNull(3)) {
                    FileCopyDetails fileCopyDetails = new FileCopyDetails();
                    fileCopyDetails.id = executeQuery.getLong(0);
                    fileCopyDetails.type = executeQuery.getInt(1);
                    fileCopyDetails.path = executeQuery.getString(2);
                    fileCopyDetails.currentVolume = MusicUtils.getUUIDFromString(executeQuery.getString(3));
                    fileCopyDetails.fileSize = executeQuery.getLong(4);
                    fileCopyDetails.streamFidelity = executeQuery.getInt(5);
                    fileCopyDetails.streamQuality = Schema.toLocalCopyQuality(executeQuery.getInt(6));
                    if (fileCopyDetails.isValid()) {
                        this.mFileIdsToCopy.add(fileCopyDetails);
                    }
                }
            }
            IOUtils.safeClose(executeQuery);
            if (LOGV) {
                String valueOf3 = String.valueOf(this.mFileIdsToCopy);
                String valueOf4 = String.valueOf(this.mTargetLocation);
                StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf3).length() + 63 + String.valueOf(valueOf4).length());
                sb4.append("initialization complete: mFileIdsToCopy.size=");
                sb4.append(valueOf3);
                sb4.append(", mTargetLocation=");
                sb4.append(valueOf4);
                Log.v("StorageMigrationWkr", sb4.toString());
            }
            this.mBackgroundWorker = new LoggableHandler(StorageMigrationWorker.class.getSimpleName());
            setupNotification(storageMetadata.getDescription(this.mContext, false, cacheLocation));
            moveToNextFileOrEnd();
        }
    }

    private void setupNotification(String description) {
        this.mNotificationBuilder = NotificationUtils.makeBaseNotificationBuilder(this.mContext, "downloads_v1").setContentTitle(this.mContext.getString(R.string.sdcard_migration_notification_title, description)).setOngoing(true).setLargeIcon(getNotificationLargeIcon()).setPriority(-1);
        updateRemainingString();
        this.mNotificationManager.notify(this.mNotificationId, this.mNotificationBuilder.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateRemainingString() {
        this.mNotificationBuilder.setContentText(this.mContext.getString(R.string.sdcard_migration_notification_message, Integer.toString(this.mFileIdsToCopy.size())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void moveToNextFileOrEnd() {
        if (this.mFileIdsToCopy.isEmpty()) {
            endMigration();
            return;
        }
        FileCopyRunnable fileCopyRunnable = new FileCopyRunnable();
        this.mScheduledRunnable = fileCopyRunnable;
        AsyncWorkers.runAsyncDelayed(this.mBackgroundWorker, fileCopyRunnable, 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class FileCopyRunnable implements Runnable {
        boolean mAbort;

        private FileCopyRunnable() {
            this.mAbort = false;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (StorageMigrationWorker.this.mFileIdsToCopy) {
                if (this.mAbort) {
                    return;
                }
                FileCopyDetails fileCopyDetails = (FileCopyDetails) StorageMigrationWorker.this.mFileIdsToCopy.removeFirst();
                try {
                    StorageMigrationWorker.this.doCopy(fileCopyDetails);
                } catch (Exception e) {
                    String valueOf = String.valueOf(fileCopyDetails);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 33);
                    sb.append("Unknown error while copying file ");
                    sb.append(valueOf);
                    Log.e("StorageMigrationWkr", sb.toString(), e);
                }
                StorageMigrationWorker.this.updateRemainingString();
                StorageMigrationWorker.this.mNotificationManager.notify(StorageMigrationWorker.this.mNotificationId, StorageMigrationWorker.this.mNotificationBuilder.build());
                StorageMigrationWorker.this.moveToNextFileOrEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean doCopy(FileCopyDetails details) {
        boolean z;
        if (LOGV) {
            String valueOf = String.valueOf(details);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 7);
            sb.append("doCopy=");
            sb.append(valueOf);
            Log.v("StorageMigrationWkr", sb.toString());
        }
        CacheLocation knownLocationByID = this.mLocationManager.getKnownLocationByID(details.currentVolume);
        File file = null;
        if (knownLocationByID != null) {
            CacheLocation asMusicCacheLocation = this.mLocationManager.asMusicCacheLocation(knownLocationByID);
            if (asMusicCacheLocation != null) {
                knownLocationByID = asMusicCacheLocation;
            }
            file = knownLocationByID.getCacheFile(details.path);
            z = true;
        } else {
            if (LOGV) {
                Log.w("StorageMigrationWkr", String.format("Source volume %s is missing, file will not be copied.", details.currentVolume));
            }
            z = false;
        }
        if (file != null) {
            if (!file.exists()) {
                if (LOGV) {
                    String absolutePath = file.getAbsolutePath();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(absolutePath).length() + 30);
                    sb2.append("Source file at ");
                    sb2.append(absolutePath);
                    sb2.append(" does not exist");
                    Log.v("StorageMigrationWkr", sb2.toString());
                    z = false;
                }
            } else {
                File cacheFile = this.mTargetLocation.getCacheFile(details.path);
                try {
                    Files.copy(file, cacheFile);
                } catch (IOException e) {
                    if (LOGV) {
                        String absolutePath2 = file.getAbsolutePath();
                        String absolutePath3 = cacheFile.getAbsolutePath();
                        StringBuilder sb3 = new StringBuilder(String.valueOf(absolutePath2).length() + 29 + String.valueOf(absolutePath3).length());
                        sb3.append("Failed to copy file from ");
                        sb3.append(absolutePath2);
                        sb3.append(" to ");
                        sb3.append(absolutePath3);
                        Log.v("StorageMigrationWkr", sb3.toString(), e);
                        z = false;
                    }
                }
            }
        }
        Store store = Store.getInstance(this.mContext);
        ContentValues contentValues = new ContentValues();
        if (z) {
            contentValues.put("LocalCopyStorageVolumeId", this.mTargetLocationId.toString());
            contentValues.put("LocalCopyPath", details.path);
            contentValues.put("LocalCopyType", Integer.valueOf(details.type));
            contentValues.put("LocalCopyStorageType", Integer.valueOf(this.mTargetLocation.getStorageType().ordinal()));
            contentValues.put("LocalCopyStreamFidelity", Integer.valueOf(details.streamFidelity));
            contentValues.put("LocalCopyQuality", Integer.valueOf(details.streamQuality));
        } else {
            contentValues.putNull("LocalCopyStorageVolumeId");
            contentValues.putNull("LocalCopyPath");
            contentValues.put("LocalCopyType", (Integer) 0);
            contentValues.put("LocalCopyStorageType", (Integer) 0);
            contentValues.put("LocalCopyStreamFidelity", (Integer) 0);
            contentValues.put("LocalCopyQuality", (Integer) 0);
        }
        DatabaseWrapper beginWriteTxn = store.beginWriteTxn();
        try {
            int update = beginWriteTxn.update("MUSIC", contentValues, "Id=?", new String[]{Long.toString(details.id)});
            store.endWriteTxn(beginWriteTxn, true);
            if (LOGV) {
                long j = details.id;
                StringBuilder sb4 = new StringBuilder(69);
                sb4.append("Updated DB for track ");
                sb4.append(j);
                sb4.append(", rows affected: ");
                sb4.append(update);
                Log.v("StorageMigrationWkr", sb4.toString());
            }
            return z;
        } catch (Throwable th) {
            store.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized Bitmap getNotificationLargeIcon() {
        if (this.mLargeIcon == null) {
            this.mLargeIcon = BitmapFactory.decodeResource(this.mContext.getResources(), R.drawable.stat_notify_musicplayer);
        }
        return this.mLargeIcon;
    }
}
