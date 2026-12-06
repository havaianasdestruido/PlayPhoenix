package com.google.android.music.store;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.os.Build;
import android.provider.MediaStore;
import android.util.Log;
import com.google.android.music.Factory;
import com.google.android.music.download.EncapsulatedBroadcastReceiver;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.LoggableHandler;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.PermissionUtils;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public class MediaStoreImportHelper {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.STORE_IMPORTER);
    private final Context mContext;
    private final Store mStore;
    private final LoggableHandler mWorker = new LoggableHandler("MediaStoreImportHelper");
    private final AtomicBoolean mImportPending = new AtomicBoolean(false);
    private final AtomicBoolean mPerformFullImport = new AtomicBoolean(false);
    private long mLastImportTime = 0;
    private long mFirstChangeTimeSinceLastImport = 0;
    private Runnable mDelayedImport = new Runnable() { // from class: com.google.android.music.store.MediaStoreImportHelper.1
        @Override // java.lang.Runnable
        public void run() {
            long currentTimeMillis = (System.currentTimeMillis() - MediaStoreImportHelper.this.mLastImportTime) - 10000;
            if (currentTimeMillis >= 0) {
                MediaStoreImportHelper.this.importMediaStore();
            } else {
                MediaStoreImportHelper.this.mWorker.postDelayed(MediaStoreImportHelper.this.mDelayedImport, Math.max(currentTimeMillis, 200L));
            }
        }
    };
    private Runnable mContentChangeProcessor = new Runnable() { // from class: com.google.android.music.store.MediaStoreImportHelper.2
        /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
        /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                r7 = this;
                long r0 = java.lang.System.currentTimeMillis()
                com.google.android.music.store.MediaStoreImportHelper r2 = com.google.android.music.store.MediaStoreImportHelper.this
                long r2 = com.google.android.music.store.MediaStoreImportHelper.access$400(r2)
                r4 = 0
                int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r6 <= 0) goto L20
                com.google.android.music.store.MediaStoreImportHelper r2 = com.google.android.music.store.MediaStoreImportHelper.this
                long r2 = com.google.android.music.store.MediaStoreImportHelper.access$400(r2)
                long r0 = r0 - r2
                r2 = 30000(0x7530, double:1.4822E-319)
                int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r4 <= 0) goto L25
                r0 = 0
                goto L26
            L20:
                com.google.android.music.store.MediaStoreImportHelper r2 = com.google.android.music.store.MediaStoreImportHelper.this
                com.google.android.music.store.MediaStoreImportHelper.access$402(r2, r0)
            L25:
                r0 = 1
            L26:
                if (r0 == 0) goto L48
                com.google.android.music.store.MediaStoreImportHelper r0 = com.google.android.music.store.MediaStoreImportHelper.this
                com.google.android.music.utils.LoggableHandler r0 = com.google.android.music.store.MediaStoreImportHelper.access$300(r0)
                com.google.android.music.store.MediaStoreImportHelper r1 = com.google.android.music.store.MediaStoreImportHelper.this
                java.lang.Runnable r1 = com.google.android.music.store.MediaStoreImportHelper.access$200(r1)
                r0.removeCallbacks(r1)
                com.google.android.music.store.MediaStoreImportHelper r0 = com.google.android.music.store.MediaStoreImportHelper.this
                com.google.android.music.utils.LoggableHandler r0 = com.google.android.music.store.MediaStoreImportHelper.access$300(r0)
                com.google.android.music.store.MediaStoreImportHelper r1 = com.google.android.music.store.MediaStoreImportHelper.this
                java.lang.Runnable r1 = com.google.android.music.store.MediaStoreImportHelper.access$200(r1)
                r2 = 1000(0x3e8, double:4.94E-321)
                r0.postDelayed(r1, r2)
            L48:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.store.MediaStoreImportHelper.AnonymousClass2.run():void");
        }
    };
    private final ContentObserver mContentObserver = new ContentObserver(this.mWorker) { // from class: com.google.android.music.store.MediaStoreImportHelper.3
        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange) {
            if (MediaStoreImportHelper.LOGV) {
                Log.d("MediaStoreImportHelper", "Media Store Updated");
            }
            MediaStoreImportHelper.this.mWorker.post(MediaStoreImportHelper.this.mContentChangeProcessor);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void importMediaStore() {
        if (Build.VERSION.SDK_INT >= 23 && !PermissionUtils.checkReadStoragePermission(this.mContext)) {
            Log.i("MediaStoreImportHelper", "Skipping media store import due to missing read permission");
            return;
        }
        this.mImportPending.set(true);
        try {
            this.mStore.importMediaStore(this.mContext, this.mPerformFullImport.get());
            this.mImportPending.set(false);
            this.mPerformFullImport.set(false);
            this.mContext.sendBroadcast(new Intent("com.google.android.music.IMPORT_COMPLETE"));
            this.mLastImportTime = System.currentTimeMillis();
            this.mFirstChangeTimeSinceLastImport = 0L;
        } catch (Throwable th) {
            this.mImportPending.set(false);
            this.mPerformFullImport.set(false);
            this.mContext.sendBroadcast(new Intent("com.google.android.music.IMPORT_COMPLETE"));
            throw th;
        }
    }

    public MediaStoreImportHelper(Context context, Store store) {
        MusicUtils.assertMainProcess(context, "Can only be created in main process");
        this.mContext = context.getApplicationContext();
        this.mStore = store;
    }

    public void registerContentObserver() {
        if (LOGV) {
            Log.d("MediaStoreImportHelper", "registerContentObserver");
        }
        this.mWorker.post(this.mContentChangeProcessor);
        this.mContext.getContentResolver().registerContentObserver(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, true, this.mContentObserver);
        this.mContext.getContentResolver().registerContentObserver(MediaStore.Audio.Playlists.EXTERNAL_CONTENT_URI, true, this.mContentObserver);
    }

    public void unregisterContentObserver() {
        if (LOGV) {
            Log.d("MediaStoreImportHelper", "unregisterContentObserver");
        }
        this.mContext.getContentResolver().unregisterContentObserver(this.mContentObserver);
    }

    public void requestImport(boolean performFullImport) {
        if (performFullImport) {
            this.mPerformFullImport.set(true);
        }
        if (LOGV) {
            StringBuilder sb = new StringBuilder(38);
            sb.append("requestImport performFullImport: ");
            sb.append(performFullImport);
            Log.d("MediaStoreImportHelper", sb.toString());
        }
        this.mWorker.removeCallbacks(this.mDelayedImport);
        this.mWorker.post(this.mDelayedImport);
    }

    /* loaded from: classes2.dex */
    public static class Receiver extends EncapsulatedBroadcastReceiver {
        private final MediaStoreImportHelper mImportHelper;

        public Receiver(Context context) {
            this(context, Factory.getMediaStoreImportHelper(context));
        }

        public Receiver(Context context, MediaStoreImportHelper helper) {
            super(context);
            this.mImportHelper = helper;
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x004f, code lost:
            if (r1 != 4) goto L27;
         */
        @Override // com.google.android.music.download.EncapsulatedBroadcastReceiver
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        protected void onBroadcastReceived(android.content.Context r9, android.content.Intent r10) {
            /*
                r8 = this;
                java.lang.String r0 = r10.getAction()
                if (r0 != 0) goto L7
                return
            L7:
                r1 = -1
                int r2 = r0.hashCode()
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                r7 = 0
                switch(r2) {
                    case -1623233246: goto L3e;
                    case -1514214344: goto L34;
                    case -1142424621: goto L2a;
                    case 1412829408: goto L20;
                    case 2136003239: goto L16;
                    default: goto L15;
                }
            L15:
                goto L47
            L16:
                java.lang.String r2 = "startImport"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L15
                r1 = 4
                goto L47
            L20:
                java.lang.String r2 = "android.intent.action.MEDIA_SCANNER_STARTED"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L15
                r1 = 1
                goto L47
            L2a:
                java.lang.String r2 = "android.intent.action.MEDIA_SCANNER_FINISHED"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L15
                r1 = 2
                goto L47
            L34:
                java.lang.String r2 = "android.intent.action.MEDIA_MOUNTED"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L15
                r1 = 3
                goto L47
            L3e:
                java.lang.String r2 = "android.provider.action.MTP_SESSION_END"
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L15
                r1 = 0
            L47:
                if (r1 == 0) goto L88
                if (r1 == r6) goto L77
                if (r1 == r5) goto L63
                if (r1 == r4) goto L54
                if (r1 == r3) goto L52
                goto L86
            L52:
                goto L8a
            L54:
                java.lang.String r9 = r10.getDataString()
                boolean r9 = r8.isInternalDataUri(r9)
                if (r9 == 0) goto L5f
                goto L86
            L5f:
                r8.sendImportPending(r6)
                goto L86
            L63:
                java.lang.String r10 = r10.getDataString()
                boolean r10 = r8.isInternalDataUri(r10)
                if (r10 == 0) goto L6f
                r6 = 0
                goto L8a
            L6f:
                com.google.android.music.store.MediaStoreImporter.requestMediaStoreVersionCheck(r9)
                r8.sendImportPending(r7)
                goto L8a
            L77:
                java.lang.String r9 = r10.getDataString()
                boolean r9 = r8.isInternalDataUri(r9)
                if (r9 == 0) goto L82
                goto L86
            L82:
                r8.sendImportPending(r7)
            L86:
                r6 = 0
                goto L8a
            L88:
            L8a:
                if (r6 == 0) goto L91
                com.google.android.music.store.MediaStoreImportHelper r9 = r8.mImportHelper
                r9.requestImport(r7)
            L91:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.store.MediaStoreImportHelper.Receiver.onBroadcastReceived(android.content.Context, android.content.Intent):void");
        }

        private boolean isInternalDataUri(String uri) {
            return uri != null && uri.startsWith("file:///system/");
        }

        private void sendImportPending(boolean performFullImport) {
            this.mImportHelper.notifyPendingImport(performFullImport);
        }

        @Override // com.google.android.music.download.EncapsulatedBroadcastReceiver
        protected IntentFilter getIntentFilter() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.MEDIA_SCANNER_STARTED");
            intentFilter.addAction("android.intent.action.MEDIA_SCANNER_FINISHED");
            intentFilter.addAction("android.intent.action.MEDIA_MOUNTED");
            intentFilter.addAction("android.provider.action.MTP_SESSION_END");
            intentFilter.addAction("startImport");
            return intentFilter;
        }
    }

    void notifyPendingImport(boolean performFullImport) {
        this.mPerformFullImport.set(performFullImport);
        this.mImportPending.set(true);
    }

    public static void requestDifferentialImport(Context context) {
        context.sendBroadcast(new Intent("startImport"));
    }
}
