package com.google.android.music.store;

import android.content.Context;
import android.os.Message;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.LoggableHandler;
import com.google.android.music.utils.async.AsyncWorkers;

/* loaded from: classes2.dex */
public class BlacklistItemsManager {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.STORE);
    private static final int UPDATE_BLACKLIST_ITEMS_MESSAGE_TYPE = AsyncWorkers.getUniqueMessageType(AsyncWorkers.getBackendServiceWorker());

    private static void cleanupDuplicateItems(DatabaseWrapper db) {
        db.delete("MAINSTAGE_BLACKLIST", "Id IN (SELECT Id FROM MAINSTAGE_BLACKLIST AS MB1 WHERE EXISTS (SELECT 1 FROM MAINSTAGE_BLACKLIST AS MB2 WHERE (MB1.Id!=MB2.Id AND MB1.ReasonType=MB2.ReasonType AND (MB1.DismissDate<MB2.DismissDate OR (MB1.DismissDate=MB2.DismissDate AND MB1.Id<MB2.Id)) AND ((MB1.AlbumMetajamId NOT NULL AND MB2.AlbumMetajamId NOT NULL AND MB1.AlbumLocalId=MB2.AlbumLocalId AND MB1.AlbumMetajamId=MB2.AlbumMetajamId) OR (MB1.AlbumMetajamId IS NULL AND MB2.AlbumMetajamId IS NULL AND MB1.AlbumLocalId=MB2.AlbumLocalId) OR (MB1.ListShareToken=MB2.ListShareToken) OR (MB1.RadioSeedId=MB2.RadioSeedId AND MB1.RadioSeedType=MB2.RadioSeedType)))))", null);
    }

    public static void cleanupDuplicateItemsAsync(final Context context) {
        LoggableHandler backendServiceWorker = AsyncWorkers.getBackendServiceWorker();
        backendServiceWorker.removeMessages(UPDATE_BLACKLIST_ITEMS_MESSAGE_TYPE);
        Message obtain = Message.obtain(backendServiceWorker, new Runnable() { // from class: com.google.android.music.store.BlacklistItemsManager.1
            @Override // java.lang.Runnable
            public void run() {
                BlacklistItemsManager.cleanupDuplicateItems(context);
            }
        });
        obtain.what = UPDATE_BLACKLIST_ITEMS_MESSAGE_TYPE;
        backendServiceWorker.sendMessage(obtain);
    }

    public static void cleanupDuplicateItems(Context context) {
        Store store = Store.getInstance(context);
        DatabaseWrapper beginWriteTxn = store.beginWriteTxn();
        try {
            cleanupDuplicateItems(beginWriteTxn);
            store.endWriteTxn(beginWriteTxn, true);
        } catch (Throwable th) {
            store.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }
}
