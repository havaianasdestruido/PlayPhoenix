package com.google.android.music.store;

import android.accounts.Account;
import android.content.ContentValues;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.music.Factory;
import com.google.android.music.cloudclient.CloudQueueContainerJson;
import com.google.android.music.cloudclient.CloudQueueFlatQueueJson;
import com.google.android.music.cloudclient.CloudQueueItemJson;
import com.google.android.music.cloudclient.CloudQueueItemOrderingJson;
import com.google.android.music.cloudclient.CloudQueueManager;
import com.google.android.music.cloudclient.CloudQueuePlaySettingsJson;
import com.google.android.music.cloudclient.CloudQueueRadioSeedJson;
import com.google.android.music.cloudclient.TrackJson;
import com.google.android.music.log.Log;
import com.google.android.music.mix.WoodstockManager;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.Store;
import com.google.android.music.sync.google.model.Track;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.common.base.Optional;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* loaded from: classes2.dex */
public class CloudQueuePlayQueue extends BasePlayQueue {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.STORE);
    private static volatile Optional<CloudQueuePlayQueue> sInstance = Optional.absent();
    private WoodstockManager mWoodstockManager;

    CloudQueuePlayQueue(Context context, Store store, MusicPreferences musicPreferences) {
        super(context, store, musicPreferences);
    }

    public static CloudQueuePlayQueue getInstance(Context context, Store store) {
        if (!sInstance.isPresent()) {
            synchronized (CloudQueuePlayQueue.class) {
                if (!sInstance.isPresent()) {
                    sInstance = Optional.of(new CloudQueuePlayQueue(context, store, Factory.getMusicPreferences(context)));
                }
            }
        }
        return sInstance.get();
    }

    public void setWoodStockManager(WoodstockManager woodstockManager) {
        this.mWoodstockManager = woodstockManager;
    }

    @Override // com.google.android.music.store.BasePlayQueue
    public String getQueueTableName() {
        return "CLOUD_QUEUE_ITEMS";
    }

    @Override // com.google.android.music.store.BasePlayQueue
    public String getQueueIdColumnName() {
        return "CLOUD_QUEUE_ITEMS.Id";
    }

    @Override // com.google.android.music.store.BasePlayQueue
    public String getQueueItemsContainerId() {
        return "CLOUD_QUEUE_ITEMS.QueueContainerId";
    }

    @Override // com.google.android.music.store.BasePlayQueue
    protected String getQueueItemOrder() {
        return "CLOUD_QUEUE_ITEMS.ItemOrder";
    }

    @Override // com.google.android.music.store.BasePlayQueue
    public String getQueueContainerTableName() {
        return "CLOUD_QUEUE_CONTAINERS";
    }

    @Override // com.google.android.music.store.BasePlayQueue
    public String getQueueContainersId() {
        return "CLOUD_QUEUE_CONTAINERS.Id";
    }

    @Override // com.google.android.music.store.BasePlayQueue
    public String getQueueContainersType() {
        return "CLOUD_QUEUE_CONTAINERS.Type";
    }

    @Override // com.google.android.music.store.BasePlayQueue
    public String getQueueContainersExtId() {
        return "CLOUD_QUEUE_CONTAINERS.ExtId";
    }

    @Override // com.google.android.music.store.BasePlayQueue
    protected String getSharedPreferencesName() {
        return "CloudQueuePlayQueue";
    }

    @Override // com.google.android.music.store.BasePlayQueue
    protected void onBeginPlayWriteTransaction(DatabaseWrapper db, ContainerDescriptor descriptor, Cursor tracksCursor, int currentPlayPosition, Bundle extras) {
        Optional<Map<Long, String>> localRadioSeedIdToCloudQueueIdMap;
        Optional<String> absent = Optional.absent();
        boolean z = true;
        if (isCloudQueueSameAsGivenContainer(db, descriptor, tracksCursor)) {
            absent = getOnlyCloudQueueContainerId(db);
            localRadioSeedIdToCloudQueueIdMap = Optional.of(getLocalIdToCloudQueueItemIdMap(db));
            if (!absent.isPresent() || localRadioSeedIdToCloudQueueIdMap.get().size() != tracksCursor.getCount()) {
                localRadioSeedIdToCloudQueueIdMap = Optional.absent();
                absent = Optional.absent();
            } else {
                if (LOGV) {
                    Log.d("CloudQueuePlayQueue", "play: reusing container and item cloud queue ids");
                }
                z = false;
            }
        } else {
            localRadioSeedIdToCloudQueueIdMap = getLocalRadioSeedIdToCloudQueueIdMap(db, descriptor, currentPlayPosition);
            if (localRadioSeedIdToCloudQueueIdMap.isPresent() && LOGV) {
                Log.d("CloudQueuePlayQueue", "play: reusing radio seed cloud queue id");
            }
        }
        setSetQueueRequired(extras, z);
        if (absent.isPresent()) {
            extras.putString("cloud_queue_container_id_to_reuse", absent.get());
        }
        if (localRadioSeedIdToCloudQueueIdMap.isPresent()) {
            extras.putSerializable("cloud_queue_item_ids_to_reuse", absent.get());
        }
    }

    @Override // com.google.android.music.store.BasePlayQueue
    protected void onNewQueueContainer(QueueContainer container, Bundle extras) {
        if (extras.containsKey("cloud_queue_container_id_to_reuse")) {
            container.setCloudQueueId(extras.getString("cloud_queue_container_id_to_reuse"));
        } else {
            container.generateNewCloudQueueId();
        }
        container.setCloudQueueVersion(extras.getLong("cloud_queue_version"));
    }

    @Override // com.google.android.music.store.BasePlayQueue
    protected void handleUriChange(Uri uri) {
        if (LOGV) {
            Log.d("CloudQueuePlayQueue", "Ignore onChange for uri in cloud queue");
        }
    }

    @Override // com.google.android.music.store.BasePlayQueue
    public Bundle createExtrasBundle() {
        Bundle createExtrasBundle = super.createExtrasBundle();
        createExtrasBundle.putLong("cloud_queue_version", getCurrentQueueVersion() + 1);
        return createExtrasBundle;
    }

    @Override // com.google.android.music.store.BasePlayQueue
    protected void onPopulateQueueItem(QueueItem queueItem, Cursor musicCursor, Bundle extras) {
        queueItem.setVersion(extras.getLong("cloud_queue_version"));
        Map map = (Map) extras.getParcelable("cloud_queue_item_ids_to_reuse");
        if (map == null) {
            map = new HashMap();
        }
        if (musicCursor.getCount() != map.size() && map.size() != 1) {
            Log.w("CloudQueuePlayQueue", "Mismatched cursor and ids to reuse size, falling back to random id generation");
        }
        if (!map.isEmpty()) {
            String str = (String) map.get(Long.valueOf(queueItem.getMusicId()));
            if (TextUtils.isEmpty(str)) {
                queueItem.generateNewCloudQueueId();
                return;
            } else {
                queueItem.setCloudQueueId(str);
                return;
            }
        }
        queueItem.generateNewCloudQueueId();
    }

    @Override // com.google.android.music.store.BasePlayQueue
    protected void onInsertQueueItem(ContentValues values, Bundle extras) {
        values.put("CloudQueueVersion", Long.valueOf(extras.getLong("cloud_queue_version")));
    }

    @Override // com.google.android.music.store.BasePlayQueue, com.google.android.music.store.PlayQueue
    public boolean deleteItemByQueueItemId(long queueItemId) {
        Optional<String> cloudQueueItemIdForQueueItem = getCloudQueueItemIdForQueueItem(queueItemId);
        boolean deleteItemByQueueItemId = super.deleteItemByQueueItemId(queueItemId);
        if (deleteItemByQueueItemId && !TextUtils.isEmpty(cloudQueueItemIdForQueueItem.orNull())) {
            CloudQueueManager.deleteItemWithCallback(getContext(), cloudQueueItemIdForQueueItem.get(), new Runnable() { // from class: com.google.android.music.store.CloudQueuePlayQueue.1
                @Override // java.lang.Runnable
                public void run() {
                    CloudQueuePlayQueue.this.getContext().getContentResolver().notifyChange(MusicContent.CLOUD_QUEUE_RECEIVER_REFRESH_URI, (ContentObserver) null, false);
                }
            });
        }
        return deleteItemByQueueItemId;
    }

    @Override // com.google.android.music.store.BasePlayQueue, com.google.android.music.store.PlayQueue
    public void clearQueue(boolean notifyListeners) {
        super.clearQueue(notifyListeners);
        if (notifyListeners) {
            CloudQueueManager.clearQueueSynchronously(getContext());
        }
    }

    @Override // com.google.android.music.store.BasePlayQueue, com.google.android.music.store.PlayQueue
    public boolean moveItem(int fromPos, int toPos) {
        boolean moveItem = super.moveItem(fromPos, toPos);
        if (moveItem) {
            CloudQueueManager.updateQueueSynchronously(getContext());
        }
        return moveItem;
    }

    @Override // com.google.android.music.store.BasePlayQueue
    protected boolean onAddPlayQueueAdd(PlayQueueAddResult result, boolean isWoodStock) {
        if (result.getAddedSize() > 0 && result.isSetQueueRequired()) {
            if (isWoodStock) {
                return CloudQueueManager.setWoodstockQueueSynchronously(getContext(), this.mWoodstockManager);
            }
            return CloudQueueManager.setQueueSynchronously(getContext());
        } else if (result.getAddedSize() > 0) {
            return CloudQueueManager.updateQueueSynchronously(getContext());
        } else {
            return false;
        }
    }

    @Override // com.google.android.music.store.BasePlayQueue, com.google.android.music.store.PlayQueue
    public boolean clearQueueAfterPosition(int position) {
        boolean clearQueueAfterPosition = super.clearQueueAfterPosition(position);
        if (clearQueueAfterPosition) {
            CloudQueueManager.updateQueueSynchronously(getContext());
        }
        return clearQueueAfterPosition;
    }

    @Override // com.google.android.music.store.BasePlayQueue
    public boolean shuffle(int playPosition) {
        boolean shuffle = super.shuffle(playPosition);
        getStore().setCloudQueueShuffleMode(1);
        CloudQueueManager.setQueue(getContext());
        return shuffle;
    }

    @Override // com.google.android.music.store.BasePlayQueue, com.google.android.music.store.PlayQueue
    public boolean unshuffle() {
        getStore().setCloudQueueShuffleMode(0);
        CloudQueueManager.setPlaySettingsSynchronously(getContext());
        return super.unshuffle();
    }

    @Override // com.google.android.music.store.BasePlayQueue
    public void onRefreshQueue() {
        super.onRefreshQueue();
        CloudQueueManager.syncQueueSynchronously(getContext());
    }

    @Override // com.google.android.music.store.BasePlayQueue
    protected Map<String, String> getQueueCursorProjectionMap() {
        return MusicContentProvider.sCloudQueueProjection;
    }

    public void setCloudQueue(DatabaseWrapper db, CloudQueueFlatQueueJson queue, int sourceAccount) {
        db.delete("CLOUD_QUEUE_ITEMS");
        db.delete("CLOUD_QUEUE_CONTAINERS");
        addItemsFromCloudQueue(db, queue.mVersion.longValue(), queue.mItems, addTracksFromCloudQueue(db, sourceAccount, queue.mTracks), addContainersFromCloudQueue(db, sourceAccount, queue.mContainers), queue.mSettings, queue.mItemIdsInUnshuffledOrder, queue.mItemIdsInShuffledOrder);
    }

    public void updateCloudQueue(DatabaseWrapper db, int sourceAccount, long version, boolean shuffleModeChanged, boolean shuffleModeOn, List<String> itemsToDelete, List<CloudQueueItemJson> itemsToUpdate, List<TrackJson> tracksToUpdate, List<CloudQueueContainerJson> containersToUpdate, List<CloudQueueItemOrderingJson> unshuffledItemOrderings, List<CloudQueueItemOrderingJson> shuffledItemOrderings) throws IllegalStateException {
        char c;
        if (LOGV) {
            Log.v("CloudQueuePlayQueue", "Updating cloud queue.");
        }
        if (itemsToDelete != null) {
            for (String str : itemsToDelete) {
                if (LOGV) {
                    Log.v("CloudQueuePlayQueue", String.format("Deleting item %s from Cloud Queue", str));
                }
                db.delete("CLOUD_QUEUE_ITEMS", "CloudQueueId=?", new String[]{str});
            }
        }
        if (itemsToUpdate == null) {
            c = 1;
        } else if (!itemsToUpdate.isEmpty()) {
            Map<String, Long> addTracksFromCloudQueue = addTracksFromCloudQueue(db, sourceAccount, tracksToUpdate);
            Map<String, Long> addContainersFromCloudQueue = addContainersFromCloudQueue(db, sourceAccount, containersToUpdate);
            HashMap newHashMap = Maps.newHashMap();
            if (shuffleModeOn) {
                if (LOGV) {
                    Log.v("CloudQueuePlayQueue", "Shuffle is on, so applying shuffled diffs");
                }
                c = 1;
                applyDiffsFromCloudQueue(db, version, itemsToUpdate, addTracksFromCloudQueue, addContainersFromCloudQueue, shuffledItemOrderings, "ItemOrder", true, false, newHashMap);
                if (LOGV) {
                    Log.v("CloudQueuePlayQueue", "Done applying shuffled diffs, now applying unshuffled diffs");
                }
                applyDiffsFromCloudQueue(db, version, itemsToUpdate, addTracksFromCloudQueue, addContainersFromCloudQueue, unshuffledItemOrderings, "ItemUnshuffledOrder", false, true, newHashMap);
            } else {
                c = 1;
                if (LOGV) {
                    Log.v("CloudQueuePlayQueue", "Shuffle is off, so applying unshuffled diffs");
                }
                applyDiffsFromCloudQueue(db, version, itemsToUpdate, addTracksFromCloudQueue, addContainersFromCloudQueue, unshuffledItemOrderings, "ItemOrder", true, true, newHashMap);
            }
            if (LOGV) {
                Log.v("CloudQueuePlayQueue", "Done applying diffs to local version of Cloud Queue.");
            }
            if (!shuffleModeChanged && !shuffleModeOn) {
                if (LOGV) {
                    Log.v("CloudQueuePlayQueue", "Shuffle mode changed back to unshuffled.");
                }
                Object[] objArr = new Object[3];
                objArr[0] = "CLOUD_QUEUE_ITEMS";
                objArr[c] = "ItemOrder";
                objArr[2] = "ItemUnshuffledOrder";
                db.execSQL(String.format("UPDATE %s SET %s=%s", objArr));
                return;
            }
        } else {
            c = 1;
        }
        if (LOGV) {
            Log.v("CloudQueuePlayQueue", "No items to update, so done applying diffs.");
        }
        if (!shuffleModeChanged) {
        }
    }

    public Optional<String> getCloudQueueItemIdForQueueItem(DatabaseWrapper db, long queueItemId) {
        long j;
        String string;
        ColumnIndexableCursor query = db.query("CLOUD_QUEUE_ITEMS", new String[]{"Id", "CloudQueueId"});
        do {
            try {
                if (query.moveToNext()) {
                    j = query.getLong(0);
                    string = query.getString(1);
                } else {
                    IOUtils.safeClose(query);
                    StringBuilder sb = new StringBuilder(78);
                    sb.append("Couldn't find a Cloud Queue item that maps to internal id ");
                    sb.append(queueItemId);
                    Log.i("CloudQueuePlayQueue", sb.toString());
                    return Optional.absent();
                }
            } finally {
                IOUtils.safeClose(query);
            }
        } while (queueItemId != j);
        return Optional.of(string);
    }

    public Optional<String> getCloudQueueItemIdForQueueItem(long queueItemId) {
        DatabaseWrapper beginRead = getStore().beginRead();
        try {
            return getCloudQueueItemIdForQueueItem(beginRead, queueItemId);
        } finally {
            getStore().endRead(beginRead);
        }
    }

    public int getPositionInCloudQueueForItemId(String cloudQueueItemId) {
        checkThread();
        DatabaseWrapper beginRead = getStore().beginRead();
        ColumnIndexableCursor query = beginRead.query("CLOUD_QUEUE_ITEMS", new String[]{"CloudQueueId"}, (String) null, (String[]) null, (String) null, (String) null, "ItemOrder");
        if (query != null) {
            int i = 0;
            while (query.moveToNext()) {
                try {
                    if (cloudQueueItemId.equals(query.getString(0))) {
                        return i;
                    }
                    i++;
                } finally {
                    IOUtils.safeClose(query);
                    getStore().endRead(beginRead);
                }
            }
        }
        IOUtils.safeClose(query);
        getStore().endRead(beginRead);
        String valueOf = String.valueOf(cloudQueueItemId);
        Log.e("CloudQueuePlayQueue", valueOf.length() != 0 ? "Couldn't find a cloud queue item with id: ".concat(valueOf) : new String("Couldn't find a cloud queue item with id: "));
        return -1;
    }

    @Override // com.google.android.music.store.BasePlayQueue
    protected void copyQueueSqlTable(BasePlayQueue playQueue) {
        checkThread();
        DatabaseWrapper beginWriteTxn = getStore().beginWriteTxn();
        try {
            beginWriteTxn.delete("CLOUD_QUEUE_ITEMS", null, null);
            beginWriteTxn.delete("CLOUD_QUEUE_CONTAINERS", null, null);
            beginWriteTxn.execSQL(String.format("INSERT INTO %s SELECT * FROM %s;", "CLOUD_QUEUE_ITEMS", playQueue.getQueueTableName()));
            beginWriteTxn.execSQL(String.format("INSERT INTO %s SELECT * FROM %s;", "CLOUD_QUEUE_CONTAINERS", playQueue.getQueueContainerTableName()));
            assignRandomCloudQueueItemIds(beginWriteTxn);
            if (playQueue.isQueueContentChangedAfterCopy()) {
                setLatestQueueVersion(beginWriteTxn, -1L);
            }
            getStore().endWriteTxn(beginWriteTxn, true);
        } catch (Throwable th) {
            getStore().endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    private void assignRandomCloudQueueItemIds(DatabaseWrapper db) {
        ColumnIndexableCursor query = db.query("CLOUD_QUEUE_ITEMS", new String[]{"Id", "CloudQueueId"}, (String) null, (String[]) null, (String) null, (String) null, (String) null);
        if (query != null) {
            while (query.moveToNext()) {
                try {
                    if (query.isNull(0)) {
                        Log.e("CloudQueuePlayQueue", "Null queue item id when generating cq item ids");
                    } else if (TextUtils.isEmpty(query.getString(1))) {
                        long j = query.getLong(0);
                        SQLiteStatement compileStatement = db.compileStatement("update CLOUD_QUEUE_ITEMS set CloudQueueId=? where Id=?");
                        compileStatement.bindString(1, UUID.randomUUID().toString());
                        compileStatement.bindLong(2, j);
                        compileStatement.execute();
                    }
                } finally {
                    IOUtils.safeClose(query);
                }
            }
        }
    }

    public void setCloudQueueShuffleMode(int shuffleMode) {
        setColumnValueForCloudQueueTable("ShuffleMode", shuffleMode);
    }

    public void setCloudQueueRepeatMode(int repeatMode) {
        setColumnValueForCloudQueueTable("RepeatMode", repeatMode);
    }

    private void setColumnValueForCloudQueueTable(String columnName, int value) {
        checkThread();
        DatabaseWrapper beginWriteTxn = getStore().beginWriteTxn();
        try {
            setColumnValueForCloudQueueTable(beginWriteTxn, columnName, value);
            getStore().endWriteTxn(beginWriteTxn, true);
        } catch (Throwable th) {
            getStore().endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    private void setColumnValueForCloudQueueTable(DatabaseWrapper db, String columnName, int value) {
        int i;
        int i2;
        long j;
        if (!LOGV) {
            i = value;
        } else {
            StringBuilder sb = new StringBuilder(String.valueOf(columnName).length() + 49);
            sb.append("Updating Cloud Queue column ");
            sb.append(columnName);
            sb.append(" to value ");
            i = value;
            sb.append(i);
            Log.d("CloudQueuePlayQueue", sb.toString());
        }
        int i3 = 0;
        ColumnIndexableCursor query = db.query("CLOUD_QUEUE", new String[]{"Version", "RepeatMode", "ShuffleMode"}, (String) null, (String[]) null, (String) null, (String) null, (String) null);
        if (query == null) {
            i2 = 0;
            j = 0;
        } else {
            int i4 = 0;
            int i5 = 0;
            long j2 = 0;
            while (query.moveToNext()) {
                try {
                    j2 = query.getLong(0);
                    i4 = query.getInt(1);
                    i5 = query.getInt(2);
                } catch (Throwable th) {
                    IOUtils.safeClose(query);
                    throw th;
                }
            }
            i3 = i4;
            i2 = i5;
            j = j2;
        }
        if (columnName.equals("RepeatMode")) {
            i3 = i;
        } else if (columnName.equals("ShuffleMode")) {
            i2 = i;
        } else {
            StringBuilder sb2 = new StringBuilder(String.valueOf(columnName).length() + 74);
            sb2.append("Column to update wasn't repeat or shuffle mode, but was ");
            sb2.append(columnName);
            sb2.append(", so not updating.");
            Log.e("CloudQueuePlayQueue", sb2.toString());
        }
        if (LOGV) {
            StringBuilder sb3 = new StringBuilder(103);
            sb3.append("Updating cloud queue to version ");
            sb3.append(j);
            sb3.append(", repeat mode ");
            sb3.append(i3);
            sb3.append(", shuffle mode ");
            sb3.append(i2);
            Log.d("CloudQueuePlayQueue", sb3.toString());
        }
        CloudQueue.update(db, j, i3, i2);
        IOUtils.safeClose(query);
    }

    public void setLatestQueueVersion(long version) {
        DatabaseWrapper beginWriteTxn = getStore().beginWriteTxn();
        try {
            setLatestQueueVersion(beginWriteTxn, version);
            getStore().endWriteTxn(beginWriteTxn, true);
        } catch (Throwable th) {
            getStore().endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    public void setLatestQueueVersion(DatabaseWrapper db, long version) {
        if (LOGV) {
            StringBuilder sb = new StringBuilder(61);
            sb.append("Updating Cloud Queue metadata to version ");
            sb.append(version);
            Log.d("CloudQueuePlayQueue", sb.toString());
        }
        ColumnIndexableCursor query = db.query("CLOUD_QUEUE", new String[]{"RepeatMode", "ShuffleMode"});
        int i = 0;
        int i2 = 0;
        while (query.moveToNext()) {
            try {
                i = query.getInt(0);
                i2 = query.getInt(1);
            } catch (Throwable th) {
                IOUtils.safeClose(query);
                throw th;
            }
        }
        IOUtils.safeClose(query);
        CloudQueue.update(db, version, i, i2);
        saveStateAndNotifyListener(0);
    }

    public void updateQueueItemVersions(long version) {
        if (LOGV) {
            StringBuilder sb = new StringBuilder(50);
            sb.append("updating all items to version ");
            sb.append(version);
            Log.d("CloudQueuePlayQueue", sb.toString());
        }
        DatabaseWrapper beginWriteTxn = getStore().beginWriteTxn();
        try {
            QueueItem.updateQueueItemsToVersion(beginWriteTxn, version, true);
            setLatestQueueVersion(beginWriteTxn, version);
            getStore().endWriteTxn(beginWriteTxn, true);
        } catch (Throwable th) {
            getStore().endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    public long getCurrentQueueVersion() {
        DatabaseWrapper beginRead = getStore().beginRead();
        try {
            return getCurrentQueueVersion(beginRead);
        } finally {
            getStore().endRead(beginRead);
        }
    }

    public long getCurrentQueueVersion(DatabaseWrapper db) {
        ColumnIndexableCursor query = db.query("CLOUD_QUEUE", new String[]{"Version"});
        try {
            if (query.moveToNext()) {
                long j = query.getLong(0);
                if (LOGV) {
                    StringBuilder sb = new StringBuilder(56);
                    sb.append("Cloud Queue is currently at version ");
                    sb.append(j);
                    Log.d("CloudQueuePlayQueue", sb.toString());
                }
                return j;
            }
            IOUtils.safeClose(query);
            Log.i("CloudQueuePlayQueue", "Couldn't find a version set for the Cloud Queue");
            return 0L;
        } finally {
            IOUtils.safeClose(query);
        }
    }

    private static List<Track> getTracksFromCloudQueue(List<TrackJson> tracks) {
        ArrayList newArrayList = Lists.newArrayList();
        if (tracks == null) {
            return newArrayList;
        }
        for (TrackJson trackJson : tracks) {
            if (trackJson == null) {
                String valueOf = String.valueOf(tracks);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 73);
                sb.append("Couldn't add track from Cloud Queue because it was null. All tracks are: ");
                sb.append(valueOf);
                Log.e("CloudQueuePlayQueue", sb.toString());
            } else {
                newArrayList.add(Track.createTrackFromTrackJson(trackJson));
            }
        }
        return newArrayList;
    }

    private void shiftItems(DatabaseWrapper db, SQLiteStatement statement, Cursor cursor, boolean fillInOrder, boolean fillInUnshuffledOrder, long currentItemOrder, List<String> diffItemIds) {
        long j = currentItemOrder;
        while (cursor.moveToNext()) {
            String string = cursor.getString(5);
            if (!string.equals("") && !diffItemIds.contains(string)) {
                if (LOGV) {
                    String valueOf = String.valueOf(string);
                    Log.v("CloudQueuePlayQueue", valueOf.length() != 0 ? "Shifting current item down: ".concat(valueOf) : new String("Shifting current item down: "));
                }
                insertOrUpdateCloudQueueItem(Optional.fromNullable(Long.valueOf(cursor.getLong(0))), Long.valueOf(cursor.getLong(1)), Long.valueOf(cursor.getLong(2)), cursor.getInt(3), Long.valueOf(fillInOrder ? j : cursor.getLong(6)), Long.valueOf(fillInUnshuffledOrder ? j : cursor.getLong(7)), Long.valueOf(cursor.getLong(4)), cursor.getString(5), Optional.fromNullable(cursor.getString(8)), statement);
                j++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x021a A[Catch: all -> 0x0268, TryCatch #0 {all -> 0x0268, blocks: (B:54:0x020b, B:56:0x021a, B:58:0x0222, B:60:0x0227, B:65:0x0252), top: B:76:0x020b }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0227 A[Catch: all -> 0x0268, TryCatch #0 {all -> 0x0268, blocks: (B:54:0x020b, B:56:0x021a, B:58:0x0222, B:60:0x0227, B:65:0x0252), top: B:76:0x020b }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x023a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void applyDiffsFromCloudQueue(com.google.android.music.store.DatabaseWrapper r45, long r46, java.util.List<com.google.android.music.cloudclient.CloudQueueItemJson> r48, java.util.Map<java.lang.String, java.lang.Long> r49, java.util.Map<java.lang.String, java.lang.Long> r50, java.util.List<com.google.android.music.cloudclient.CloudQueueItemOrderingJson> r51, java.lang.String r52, boolean r53, boolean r54, java.util.Map<java.lang.String, java.lang.Long> r55) throws java.lang.IllegalStateException {
        /*
            Method dump skipped, instructions count: 644
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.store.CloudQueuePlayQueue.applyDiffsFromCloudQueue(com.google.android.music.store.DatabaseWrapper, long, java.util.List, java.util.Map, java.util.Map, java.util.List, java.lang.String, boolean, boolean, java.util.Map):void");
    }

    private static Map<String, Long> mapCloudQueueItemIdsToInternalIds(DatabaseWrapper db) {
        HashMap newHashMap = Maps.newHashMap();
        ColumnIndexableCursor query = db.query("CLOUD_QUEUE_ITEMS", new String[]{"CloudQueueId", "Id"});
        while (query.moveToNext()) {
            try {
                newHashMap.put(query.getString(0), Long.valueOf(query.getLong(1)));
            } finally {
                IOUtils.safeClose(query);
            }
        }
        return newHashMap;
    }

    private String applySingleDiff(DatabaseWrapper db, SQLiteStatement insertStatement, SQLiteStatement updateStatement, Map<String, CloudQueueItemJson> incomingItemIdsToItemMap, CloudQueueItemOrderingJson diff, boolean fillInOrder, boolean fillInUnshuffledOrder, long currentItemOrder, Map<String, Long> itemOrderMap, Map<String, Long> trackMap, Map<String, Long> containerMap, long version, Map<String, Long> existingItemIdsToInternalIdMap) {
        Long valueOf;
        CloudQueueItemJson cloudQueueItemJson = incomingItemIdsToItemMap.get(diff.mItemId);
        if (LOGV) {
            String valueOf2 = String.valueOf(cloudQueueItemJson);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf2).length() + 19);
            sb.append("Applying diff item ");
            sb.append(valueOf2);
            Log.v("CloudQueuePlayQueue", sb.toString());
        }
        String str = cloudQueueItemJson.mTrackId == null ? cloudQueueItemJson.mTrackNid : cloudQueueItemJson.mTrackId;
        if (fillInOrder) {
            valueOf = Long.valueOf(currentItemOrder);
            itemOrderMap.put(cloudQueueItemJson.mId, Long.valueOf(currentItemOrder));
            if (LOGV) {
                Log.v("CloudQueuePlayQueue", String.format("Put item into itemOrderMap with item id %s and item order %s", cloudQueueItemJson.mId, valueOf));
            }
        } else {
            valueOf = Long.valueOf(itemOrderMap.containsKey(cloudQueueItemJson.mId) ? itemOrderMap.get(cloudQueueItemJson.mId).longValue() : 0L);
            if (LOGV) {
                Log.v("CloudQueuePlayQueue", String.format("Got item from itemOrderMap with item id %s and item order %s", cloudQueueItemJson.mId, valueOf));
            }
        }
        Long valueOf3 = Long.valueOf(fillInUnshuffledOrder ? currentItemOrder : 1000L);
        Optional<Long> fromNullable = Optional.fromNullable(existingItemIdsToInternalIdMap.get(cloudQueueItemJson.mId));
        long insertOrUpdateCloudQueueItem = insertOrUpdateCloudQueueItem(fromNullable, trackMap.get(str), containerMap.get(cloudQueueItemJson.mContainerKey), 1, valueOf, valueOf3, Long.valueOf(version), cloudQueueItemJson.mId, Optional.fromNullable(cloudQueueItemJson.mWentryId), fromNullable.isPresent() ? updateStatement : insertStatement);
        if (!fromNullable.isPresent()) {
            if (LOGV) {
                Log.v("CloudQueuePlayQueue", String.format("Updating existing item ids map with new cq id %s, internal id %s", cloudQueueItemJson.mId, Long.valueOf(insertOrUpdateCloudQueueItem)));
            }
            existingItemIdsToInternalIdMap.put(cloudQueueItemJson.mId, Long.valueOf(insertOrUpdateCloudQueueItem));
        }
        return cloudQueueItemJson.mId;
    }

    private long shiftItemsUntilDiffPrecedingItemIsFound(DatabaseWrapper db, String currentItemId, String itemIdToFind, boolean fillInOrder, boolean fillInUnshuffledOrder, long currentItemOrder, Cursor cursor, List<String> diffItemIds, SQLiteStatement statement) {
        String str = currentItemId;
        long j = currentItemOrder;
        while (!str.equals(itemIdToFind)) {
            if (LOGV) {
                Log.v("CloudQueuePlayQueue", "No match, advancing cursor.");
            }
            if (!str.equals("") && !diffItemIds.contains(str)) {
                if (LOGV) {
                    Log.v("CloudQueuePlayQueue", "Shifting current item down");
                }
                insertOrUpdateCloudQueueItem(Optional.fromNullable(Long.valueOf(cursor.getLong(0))), Long.valueOf(cursor.getLong(1)), Long.valueOf(cursor.getLong(2)), cursor.getInt(3), Long.valueOf(fillInOrder ? j : cursor.getLong(6)), Long.valueOf(fillInUnshuffledOrder ? j : cursor.getLong(7)), Long.valueOf(cursor.getLong(4)), cursor.getString(5), Optional.fromNullable(cursor.getString(8)), statement);
            }
            if (!cursor.moveToNext()) {
                StringBuilder sb = new StringBuilder(String.valueOf(itemIdToFind).length() + 60);
                sb.append("Can't apply diff because preceding item ");
                sb.append(itemIdToFind);
                sb.append(" isn't in the queue.");
                Log.e("CloudQueuePlayQueue", sb.toString());
                throw new IllegalStateException();
            }
            if (!diffItemIds.contains(str)) {
                j++;
            }
            str = cursor.getString(5);
            if (LOGV) {
                Log.v("CloudQueuePlayQueue", String.format("Advanced cursor, currentItemId is now %s, looking for item id %s", str, itemIdToFind));
            }
        }
        return j;
    }

    private long insertOrUpdateCloudQueueItem(Optional<Long> internalId, Long musicId, Long containerId, int state, Long itemOrder, Long itemUnshuffledOrder, Long cloudQueueVersion, String cloudQueueItemId, Optional<String> wentryId, SQLiteStatement statement) {
        QueueItem queueItem = new QueueItem();
        queueItem.reset();
        queueItem.setQueueContainerId(containerId.longValue());
        queueItem.setItemOrder(itemOrder.longValue());
        queueItem.setItemUnshuffledOrder(itemUnshuffledOrder.longValue());
        queueItem.setMusicId(musicId.longValue());
        queueItem.setState(state);
        queueItem.setVersion(cloudQueueVersion.longValue());
        queueItem.setCloudQueueId(cloudQueueItemId);
        queueItem.setWentryId(wentryId.orNull());
        if (internalId.isPresent()) {
            queueItem.setId(internalId.get().longValue());
            queueItem.update(statement);
            if (LOGV) {
                Log.v("CloudQueuePlayQueue", String.format("Updating item with item order %s, itemUnshuffledOrder %s, internal id %d, cloud queue id %s", itemOrder, itemUnshuffledOrder, internalId.get(), cloudQueueItemId));
            }
            return internalId.get().longValue();
        }
        long insert = queueItem.insert(statement);
        if (LOGV) {
            Log.v("CloudQueuePlayQueue", String.format("Inserting new item with item order %s, itemUnshuffledOrder %s, internal id %d, cloud queue id %s", itemOrder, itemUnshuffledOrder, Long.valueOf(insert), cloudQueueItemId));
        }
        return insert;
    }

    private Map<String, Long> addTracksFromCloudQueue(DatabaseWrapper db, int sourceAccount, List<TrackJson> cloudQueueTracks) {
        List<Track> tracksFromCloudQueue = getTracksFromCloudQueue(cloudQueueTracks);
        List<Long> tryToInsertOrUpdateExternalSongs = getStore().tryToInsertOrUpdateExternalSongs(db, sourceAccount, tracksFromCloudQueue, false);
        HashMap newHashMap = Maps.newHashMap();
        if (tracksFromCloudQueue.size() != tryToInsertOrUpdateExternalSongs.size()) {
            int size = tracksFromCloudQueue.size();
            int size2 = tryToInsertOrUpdateExternalSongs.size();
            StringBuilder sb = new StringBuilder(110);
            sb.append("Expected track length to be the same as the track id length, but they were not: ");
            sb.append(size);
            sb.append(" versus ");
            sb.append(size2);
            Log.e("CloudQueuePlayQueue", sb.toString());
        }
        for (int i = 0; i < tryToInsertOrUpdateExternalSongs.size(); i++) {
            newHashMap.put(tracksFromCloudQueue.get(i).getEffectiveRemoteId(), tryToInsertOrUpdateExternalSongs.get(i));
        }
        return newHashMap;
    }

    private ContainerDescriptor convertCloudQueueContainerJsonToContainerDescriptor(DatabaseWrapper db, int sourceAccount, CloudQueueContainerJson container) {
        switch (container.mType) {
            case 0:
                return ContainerDescriptor.newUnknownContainerDescriptor();
            case 1:
                if (container.mReference == null || TextUtils.isEmpty(container.mReference.mPlaylistShareToken)) {
                    return ContainerDescriptor.newUnvalidatedDescriptor(ContainerDescriptor.Type.PLAYLIST, 42L, container.mName, null, null);
                }
                return ContainerDescriptor.newPlaylistDescriptor(getStore().getListIdByShareToken(db, container.mReference.mPlaylistShareToken), container.mName);
            case 2:
                if (container.mReference == null || TextUtils.isEmpty(container.mReference.mPlaylistShareToken)) {
                    String valueOf = String.valueOf(container);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 51);
                    sb.append("Missing a playlist share token for shared playlist ");
                    sb.append(valueOf);
                    Log.e("CloudQueuePlayQueue", sb.toString());
                    return ContainerDescriptor.newUnknownContainerDescriptor();
                }
                return ContainerDescriptor.newSharedWithMePlaylistDescriptor(container.mReference.mPlaylistShareToken, container.mName, null);
            case 3:
                return ContainerDescriptor.newAutoPlaylistDescriptor(ContainerDescriptor.Type.THUMBS_UP_PLAYLIST, container.mName);
            case 4:
                return ContainerDescriptor.newAutoPlaylistDescriptor(ContainerDescriptor.Type.RECENTLY_ADDED_PLAYLIST, container.mName);
            case 5:
                return ContainerDescriptor.newAutoPlaylistDescriptor(ContainerDescriptor.Type.STORE_PLAYLIST, container.mName);
            case 6:
            case 7:
            case 8:
                return ContainerDescriptor.newUnvalidatedDescriptor(ContainerDescriptor.Type.UNKNOWN, 42L, container.mName, null, null);
            case 9:
                if (container.mReference == null || container.mReference.mAlbumReference == null) {
                    String valueOf2 = String.valueOf(container);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 47);
                    sb2.append("Missing an album reference for album container ");
                    sb2.append(valueOf2);
                    Log.e("CloudQueuePlayQueue", sb2.toString());
                    return ContainerDescriptor.newUnknownContainerDescriptor();
                }
                long calculateAlbumId = MusicFile.calculateAlbumId(container.mReference.mAlbumReference.mTitle, container.mReference.mAlbumReference.mArtist, false);
                if (TextUtils.isEmpty(container.mReference.mAlbumReference.mMetajamCompactKey)) {
                    return ContainerDescriptor.newAlbumDescriptor(calculateAlbumId, container.mName);
                }
                return ContainerDescriptor.newNautilusAlbumDescriptor(calculateAlbumId, container.mReference.mAlbumReference.mMetajamCompactKey, container.mName);
            case 10:
                return ContainerDescriptor.newAutoPlaylistDescriptor(ContainerDescriptor.Type.ALL_SONGS_MY_LIBRARY, container.mName);
            case 11:
                if (container.mReference == null || container.mReference.mArtistReference == null) {
                    String valueOf3 = String.valueOf(container);
                    StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf3).length() + 49);
                    sb3.append("Missing an artist reference for artist container ");
                    sb3.append(valueOf3);
                    Log.e("CloudQueuePlayQueue", sb3.toString());
                    return ContainerDescriptor.newUnknownContainerDescriptor();
                } else if (TextUtils.isEmpty(container.mReference.mArtistReference.mMetajamCompactKey)) {
                    return ContainerDescriptor.newArtistDescriptor(getArtistIdFromArtistName(db, container.mReference.mArtistReference.mName), container.mReference.mArtistReference.mName);
                } else {
                    return ContainerDescriptor.newArtistShuffleDescriptor(container.mReference.mArtistReference.mMetajamCompactKey, container.mReference.mArtistReference.mName);
                }
            case 12:
                if (container.mReference == null || container.mReference.mArtistReference == null || TextUtils.isEmpty(container.mReference.mArtistReference.mMetajamCompactKey)) {
                    String valueOf4 = String.valueOf(container);
                    StringBuilder sb4 = new StringBuilder(String.valueOf(valueOf4).length() + 49);
                    sb4.append("Missing an artist reference for artist container ");
                    sb4.append(valueOf4);
                    Log.e("CloudQueuePlayQueue", sb4.toString());
                    return ContainerDescriptor.newUnknownContainerDescriptor();
                }
                return ContainerDescriptor.newTopSongsArtistDescriptor(container.mReference.mArtistReference.mMetajamCompactKey, container.mReference.mArtistReference.mName);
            case 13:
                if (container.mReference == null || container.mReference.mArtistReference == null) {
                    String valueOf5 = String.valueOf(container);
                    StringBuilder sb5 = new StringBuilder(String.valueOf(valueOf5).length() + 49);
                    sb5.append("Missing an artist reference for artist container ");
                    sb5.append(valueOf5);
                    Log.e("CloudQueuePlayQueue", sb5.toString());
                    return ContainerDescriptor.newUnknownContainerDescriptor();
                }
                return ContainerDescriptor.newArtistShuffleDescriptor(container.mReference.mArtistReference.mMetajamCompactKey, container.mReference.mArtistReference.mName);
            case 14:
                if (container.mReference == null || container.mReference.mRadioReference == null) {
                    String valueOf6 = String.valueOf(container);
                    StringBuilder sb6 = new StringBuilder(String.valueOf(valueOf6).length() + 46);
                    sb6.append("Missing a radio reference for radio container ");
                    sb6.append(valueOf6);
                    Log.e("CloudQueuePlayQueue", sb6.toString());
                    return ContainerDescriptor.newUnknownContainerDescriptor();
                }
                List<CloudQueueRadioSeedJson> list = container.mReference.mRadioReference.mSeeds;
                if (list != null && !list.isEmpty() && list.get(0).mSeedType.equals(String.valueOf(6))) {
                    return ContainerDescriptor.newLuckyRadioDescriptor();
                }
                long localIdFromRadioReference = getStore().getLocalIdFromRadioReference(db, sourceAccount, container.mReference.mRadioReference);
                if (localIdFromRadioReference == -1) {
                    Log.e("CloudQueuePlayQueue", "Couldn't find radio station in local tables, falling back to unknown");
                    return ContainerDescriptor.newUnknownContainerDescriptor();
                }
                Store.SeedSourceInfo seedSourceInfoFromRadioReference = getStore().getSeedSourceInfoFromRadioReference(container.mReference.mRadioReference);
                return ContainerDescriptor.newRadioDescriptor(localIdFromRadioReference, seedSourceInfoFromRadioReference != null ? seedSourceInfoFromRadioReference.getSeedSourceId() : null, container.mName);
            case 15:
                if (container.mReference == null || container.mReference.mGenreReference == null) {
                    String valueOf7 = String.valueOf(container);
                    StringBuilder sb7 = new StringBuilder(String.valueOf(valueOf7).length() + 46);
                    sb7.append("Missing a genre reference for genre container ");
                    sb7.append(valueOf7);
                    Log.e("CloudQueuePlayQueue", sb7.toString());
                    return ContainerDescriptor.newUnknownContainerDescriptor();
                }
                try {
                    return ContainerDescriptor.newAllSongsInGenreDescriptor(Long.parseLong(container.mReference.mGenreReference.mId), container.mReference.mGenreReference.mName);
                } catch (NumberFormatException e) {
                    String str = container.mReference.mGenreReference.mId;
                    StringBuilder sb8 = new StringBuilder(String.valueOf(str).length() + 72);
                    sb8.append("Couldn't parse genre ID ");
                    sb8.append(str);
                    sb8.append(" to a long, falling back to an unknown container");
                    Log.e("CloudQueuePlayQueue", sb8.toString());
                    return ContainerDescriptor.newUnknownContainerDescriptor();
                }
            case 16:
                if (container.mReference == null || container.mReference.mGenreReference == null) {
                    String valueOf8 = String.valueOf(container);
                    StringBuilder sb9 = new StringBuilder(String.valueOf(valueOf8).length() + 46);
                    sb9.append("Missing a genre reference for genre container ");
                    sb9.append(valueOf8);
                    Log.e("CloudQueuePlayQueue", sb9.toString());
                    return ContainerDescriptor.newUnknownContainerDescriptor();
                }
                return ContainerDescriptor.newTopSongsGenreDescriptor(container.mReference.mGenreReference.mId, container.mReference.mGenreReference.mName);
            case 17:
                return ContainerDescriptor.newTopSongsInAllAccessDescriptor();
            case 18:
                if (container.mReference == null) {
                    String valueOf9 = String.valueOf(container);
                    StringBuilder sb10 = new StringBuilder(String.valueOf(valueOf9).length() + 98);
                    sb10.append("No container reference present for search results container ");
                    sb10.append(valueOf9);
                    sb10.append(", falling back to an unknown container");
                    Log.w("CloudQueuePlayQueue", sb10.toString());
                    return ContainerDescriptor.newUnknownContainerDescriptor();
                } else if (container.mReference.mTrackReference == null || TextUtils.isEmpty(container.mReference.mTrackReference.mMetajamCompactKey)) {
                    String valueOf10 = String.valueOf(container);
                    StringBuilder sb11 = new StringBuilder(String.valueOf(valueOf10).length() + 100);
                    sb11.append("No track metajam key present for search results container ");
                    sb11.append(valueOf10);
                    sb11.append(", falling back to an unvalidated container");
                    Log.w("CloudQueuePlayQueue", sb11.toString());
                    return ContainerDescriptor.newUnvalidatedDescriptor(ContainerDescriptor.Type.SEARCH_RESULTS, 42L, container.mName, null, null);
                } else {
                    return ContainerDescriptor.newSearchResultsDescriptor(container.mReference.mTrackReference.mMetajamCompactKey, container.mName);
                }
            case 19:
                if (container.mReference == null || container.mReference.mTrackReference == null) {
                    String valueOf11 = String.valueOf(container);
                    StringBuilder sb12 = new StringBuilder(String.valueOf(valueOf11).length() + 52);
                    sb12.append("Missing a track reference for single song container ");
                    sb12.append(valueOf11);
                    Log.e("CloudQueuePlayQueue", sb12.toString());
                    return ContainerDescriptor.newUnknownContainerDescriptor();
                } else if (TextUtils.isEmpty(container.mReference.mTrackReference.mMetajamCompactKey)) {
                    return ContainerDescriptor.newSingleSongDescriptor(getTrackIdFromLockerId(db, container.mReference.mTrackReference.mId), container.mReference.mTrackReference.mMetajamCompactKey);
                } else {
                    return ContainerDescriptor.newNautilusSingleSongDescriptor(container.mReference.mTrackReference.mMetajamCompactKey, container.mName);
                }
            case 20:
                if (container.mReference == null || container.mReference.mPodcastReference == null || TextUtils.isEmpty(container.mReference.mPodcastReference.mEpisodeId)) {
                    String valueOf12 = String.valueOf(container);
                    StringBuilder sb13 = new StringBuilder(String.valueOf(valueOf12).length() + 108);
                    sb13.append("No complete container reference present for podcast episode container ");
                    sb13.append(valueOf12);
                    sb13.append(", falling back to an unknown container");
                    Log.w("CloudQueuePlayQueue", sb13.toString());
                    return ContainerDescriptor.newUnknownContainerDescriptor();
                }
                return ContainerDescriptor.newSingleEpisodeDescriptor(container.mReference.mPodcastReference.mEpisodeId, container.mName);
            case 21:
                if (container.mReference == null || container.mReference.mPodcastReference == null || TextUtils.isEmpty(container.mReference.mPodcastReference.mSeriesId)) {
                    String valueOf13 = String.valueOf(container);
                    StringBuilder sb14 = new StringBuilder(String.valueOf(valueOf13).length() + 107);
                    sb14.append("No complete container reference present for podcast series container ");
                    sb14.append(valueOf13);
                    sb14.append(", falling back to an unknown container");
                    Log.w("CloudQueuePlayQueue", sb14.toString());
                    return ContainerDescriptor.newUnknownContainerDescriptor();
                }
                return ContainerDescriptor.newSeriesDescriptor(container.mReference.mPodcastReference.mSeriesId, container.mName);
            case 22:
                if (container.mReference == null || container.mReference.mPodcastReference == null || TextUtils.isEmpty(container.mReference.mPodcastReference.mPodlistId)) {
                    String valueOf14 = String.valueOf(container);
                    StringBuilder sb15 = new StringBuilder(String.valueOf(valueOf14).length() + 100);
                    sb15.append("No complete container reference present for podlist container ");
                    sb15.append(valueOf14);
                    sb15.append(", falling back to an unknown container");
                    Log.w("CloudQueuePlayQueue", sb15.toString());
                    return ContainerDescriptor.newUnknownContainerDescriptor();
                }
                return ContainerDescriptor.newPodlistDescriptor(container.mReference.mPodcastReference.mPodlistId, container.mName);
            default:
                String valueOf15 = String.valueOf(container);
                StringBuilder sb16 = new StringBuilder(String.valueOf(valueOf15).length() + 20);
                sb16.append("Unhandled container ");
                sb16.append(valueOf15);
                Log.e("CloudQueuePlayQueue", sb16.toString());
                return ContainerDescriptor.newUnknownContainerDescriptor();
        }
    }

    private Map<String, Long> addContainersFromCloudQueue(DatabaseWrapper db, int sourceAccount, List<CloudQueueContainerJson> containers) {
        HashMap newHashMap = Maps.newHashMap();
        ColumnIndexableCursor query = db.query("CLOUD_QUEUE_CONTAINERS", new String[]{"CloudQueueId", "Id"});
        while (query.moveToNext()) {
            try {
                newHashMap.put(query.getString(0), Long.valueOf(query.getLong(1)));
            } catch (Throwable th) {
                IOUtils.safeClose(query);
                throw th;
            }
        }
        IOUtils.safeClose(query);
        String queueContainerTableName = getQueueContainerTableName();
        SQLiteStatement compileUpdateStatement = QueueContainer.compileUpdateStatement(db, queueContainerTableName);
        SQLiteStatement compileInsertStatement = QueueContainer.compileInsertStatement(db, queueContainerTableName);
        try {
            for (CloudQueueContainerJson cloudQueueContainerJson : containers) {
                if (cloudQueueContainerJson == null) {
                    String valueOf = String.valueOf(containers);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 79);
                    sb.append("Got a null container in container list, so skipping it. Full container list is ");
                    sb.append(valueOf);
                    Log.w("CloudQueuePlayQueue", sb.toString());
                } else {
                    ContainerDescriptor convertCloudQueueContainerJsonToContainerDescriptor = convertCloudQueueContainerJsonToContainerDescriptor(db, sourceAccount, cloudQueueContainerJson);
                    QueueContainer queueContainer = new QueueContainer();
                    queueContainer.setTracksContainerId(convertCloudQueueContainerJsonToContainerDescriptor.getLocalId());
                    queueContainer.setCloudQueueId(cloudQueueContainerJson.mKey);
                    queueContainer.setName(convertCloudQueueContainerJsonToContainerDescriptor.getName());
                    queueContainer.setType(convertCloudQueueContainerJsonToContainerDescriptor.getType().getDBValue());
                    queueContainer.setIsSevered(cloudQueueContainerJson.mSevered ? 1 : 0);
                    queueContainer.setCloudQueueVersion(cloudQueueContainerJson.mVersion);
                    queueContainer.setExtId(convertCloudQueueContainerJsonToContainerDescriptor.getExternalId());
                    queueContainer.setExtData(convertCloudQueueContainerJsonToContainerDescriptor.getExternalData());
                    if (newHashMap.containsKey(cloudQueueContainerJson.mKey)) {
                        queueContainer.setId(((Long) newHashMap.get(cloudQueueContainerJson.mKey)).longValue());
                        queueContainer.update(compileUpdateStatement);
                    } else {
                        newHashMap.put(cloudQueueContainerJson.mKey, Long.valueOf(queueContainer.insert(compileInsertStatement)));
                    }
                }
            }
            return newHashMap;
        } finally {
            IOUtils.safeClose(compileUpdateStatement);
            IOUtils.safeClose(compileInsertStatement);
        }
    }

    private void addItemsFromCloudQueue(DatabaseWrapper db, long version, List<CloudQueueItemJson> items, Map<String, Long> trackMap, Map<String, Long> containerMap, CloudQueuePlaySettingsJson playSettings, List<String> itemIdsInUnshuffledOrder, List<String> itemIdsInShuffledOrder) {
        boolean z;
        Map<String, Long> mapCloudQueueItemIdsToInternalIds = mapCloudQueueItemIdsToInternalIds(db);
        String queueTableName = getQueueTableName();
        SQLiteStatement compileUpdateStatement = QueueItem.compileUpdateStatement(db, queueTableName);
        SQLiteStatement compileInsertStatement = QueueItem.compileInsertStatement(db, queueTableName);
        boolean z2 = playSettings != null && playSettings.mShuffled;
        try {
            for (CloudQueueItemJson cloudQueueItemJson : items) {
                String str = cloudQueueItemJson.mId;
                String str2 = cloudQueueItemJson.mTrackId == null ? cloudQueueItemJson.mTrackNid : cloudQueueItemJson.mTrackId;
                String str3 = cloudQueueItemJson.mWentryId;
                Optional fromNullable = Optional.fromNullable(trackMap.get(str2));
                if (!fromNullable.isPresent()) {
                    String valueOf = String.valueOf(cloudQueueItemJson);
                    StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 79);
                    sb.append("No local data found for cloud queue item ");
                    sb.append(valueOf);
                    sb.append(", so not adding it to the local queue.");
                    Log.e("CloudQueuePlayQueue", sb.toString());
                } else {
                    QueueItem queueItem = new QueueItem();
                    queueItem.reset();
                    queueItem.setQueueContainerId(containerMap.get(cloudQueueItemJson.mContainerKey).longValue());
                    int indexOf = itemIdsInUnshuffledOrder.indexOf(str);
                    if (z2) {
                        z = z2;
                        queueItem.setItemOrder(itemIdsInShuffledOrder.indexOf(str));
                    } else {
                        z = z2;
                        queueItem.setItemOrder(indexOf);
                    }
                    queueItem.setItemUnshuffledOrder(indexOf);
                    queueItem.setMusicId(((Long) fromNullable.get()).longValue());
                    queueItem.setState(1);
                    queueItem.setVersion(version);
                    queueItem.setCloudQueueId(str);
                    queueItem.setWentryId(str3);
                    if (mapCloudQueueItemIdsToInternalIds.containsKey(cloudQueueItemJson.mId)) {
                        queueItem.setId(mapCloudQueueItemIdsToInternalIds.get(cloudQueueItemJson.mId).longValue());
                        queueItem.update(compileUpdateStatement);
                    } else {
                        mapCloudQueueItemIdsToInternalIds.put(cloudQueueItemJson.mId, Long.valueOf(queueItem.insert(compileInsertStatement)));
                    }
                    z2 = z;
                }
            }
        } finally {
            IOUtils.safeClose(compileUpdateStatement);
            IOUtils.safeClose(compileInsertStatement);
        }
    }

    private long getArtistIdFromArtistName(DatabaseWrapper db, String artistName) {
        return getValueForMusicColumn(db, "ArtistId", "Artist", artistName);
    }

    private long getTrackIdFromLockerId(DatabaseWrapper db, String lockerId) {
        return getValueForMusicColumn(db, "Id", "SourceId", lockerId);
    }

    private long getValueForMusicColumn(DatabaseWrapper db, String columnName, String key, String value) {
        String concat = String.valueOf(key).concat("=?");
        ColumnIndexableCursor query = db.query("MUSIC", new String[]{columnName}, concat, new String[]{value}, (String) null, (String) null, (String) null, TrackJson.MEDIA_TYPE_TRACK);
        try {
            if (query.moveToNext()) {
                return query.getLong(0);
            }
            IOUtils.safeClose(query);
            StringBuilder sb = new StringBuilder(String.valueOf(columnName).length() + 24 + String.valueOf(concat).length() + String.valueOf(value).length());
            sb.append("Couldn't find ");
            sb.append(columnName);
            sb.append(" where ");
            sb.append(concat);
            sb.append(" = ");
            sb.append(value);
            Log.e("CloudQueuePlayQueue", sb.toString());
            return 0L;
        } finally {
            IOUtils.safeClose(query);
        }
    }

    private boolean isCloudQueueSameAsGivenContainer(DatabaseWrapper db, ContainerDescriptor descriptor, Cursor cursor) {
        ArrayList newArrayList = Lists.newArrayList();
        while (cursor.moveToNext()) {
            newArrayList.add(cursor.getString(0));
        }
        cursor.moveToPosition(-1);
        ColumnIndexableCursor query = db.query("CLOUD_QUEUE_CONTAINERS", new String[]{"ContainerId"});
        Optional absent = Optional.absent();
        try {
            if (query.getCount() != 1) {
                return false;
            }
            if (query.moveToNext()) {
                absent = Optional.of(Long.valueOf(query.getLong(0)));
            }
            IOUtils.safeClose(query);
            return newArrayList.equals(getCloudQueueMusicIdsByItemOrder(db)) && absent.isPresent() && ((Long) absent.get()).equals(Long.valueOf(descriptor.getLocalId()));
        } finally {
            IOUtils.safeClose(query);
        }
    }

    private List<String> getCloudQueueMusicIdsByItemOrder(DatabaseWrapper db) {
        ArrayList newArrayList = Lists.newArrayList();
        ColumnIndexableCursor query = db.query("CLOUD_QUEUE_ITEMS", new String[]{"MusicId"}, (String) null, (String[]) null, (String) null, (String) null, "ItemOrder");
        while (query.moveToNext()) {
            try {
                newArrayList.add(query.getString(0));
            } finally {
                IOUtils.safeClose(query);
            }
        }
        return newArrayList;
    }

    private Optional<String> getOnlyCloudQueueContainerId(DatabaseWrapper db) {
        Optional<String> absent = Optional.absent();
        ColumnIndexableCursor query = db.query("CLOUD_QUEUE_CONTAINERS", new String[]{"CloudQueueId"});
        try {
            if (query.getCount() != 1) {
                return Optional.absent();
            }
            if (query.moveToNext()) {
                absent = Optional.of(query.getString(0));
            }
            return absent;
        } finally {
            IOUtils.safeClose(query);
        }
    }

    private Map<Long, String> getLocalIdToCloudQueueItemIdMap(DatabaseWrapper db) {
        HashMap newHashMap = Maps.newHashMap();
        ColumnIndexableCursor query = db.query("CLOUD_QUEUE_ITEMS", new String[]{"MusicId", "CloudQueueId"});
        while (query.moveToNext()) {
            try {
                newHashMap.put(Long.valueOf(query.getLong(0)), query.getString(1));
            } finally {
                IOUtils.safeClose(query);
            }
        }
        return newHashMap;
    }

    private Optional<Map<Long, String>> getLocalRadioSeedIdToCloudQueueIdMap(DatabaseWrapper db, ContainerDescriptor descriptor, int currentPlayPosition) {
        Optional fromNullable = null;
        String str;
        if (descriptor == null || descriptor.getType() != ContainerDescriptor.Type.RADIO) {
            return Optional.absent();
        }
        Optional fromNullable2 = Optional.fromNullable(RadioStation.read(getContext(), descriptor.getLocalId()));
        if (!fromNullable2.isPresent()) {
            return Optional.absent();
        }
        String seedSourceId = ((RadioStation) fromNullable2.get()).getSeedSourceId();
        Optional fromNullable3 = Optional.fromNullable(MusicUtils.getStreamingAccount(getContext()));
        if (TextUtils.isEmpty(seedSourceId) || !fromNullable3.isPresent()) {
            return Optional.absent();
        }
        try {
            fromNullable = Optional.fromNullable(Long.valueOf(Store.getMusicIdForSourceId(db, Store.computeAccountHash((Account) fromNullable3.get()), seedSourceId)));
        } catch (FileNotFoundException e) {
            Log.e("CloudQueuePlayQueue", "File not found when mapping radio seed source id to local id");
        }
        if (!fromNullable.isPresent()) {
            return Optional.absent();
        }
        List<String> cloudQueueItemIdsFromLocalId = getCloudQueueItemIdsFromLocalId(db, ((Long) fromNullable.get()).longValue());
        if (cloudQueueItemIdsFromLocalId.isEmpty()) {
            return Optional.absent();
        }
        if (getStore().isCloudQueueInShuffleMode(db)) {
            str = "ItemOrder";
        } else {
            str = "ItemUnshuffledOrder";
        }
        List<String> cloudQueueItemIdsInOrder = getStore().getCloudQueueItemIdsInOrder(db, str);
        if (currentPlayPosition < cloudQueueItemIdsInOrder.size() && currentPlayPosition >= 0) {
            String str2 = cloudQueueItemIdsInOrder.get(currentPlayPosition);
            if (cloudQueueItemIdsFromLocalId.contains(str2)) {
                HashMap newHashMap = Maps.newHashMap();
                newHashMap.put((Long) fromNullable.get(), str2);
                return Optional.of(newHashMap);
            }
            return Optional.absent();
        }
        return Optional.absent();
    }

    private List<String> getCloudQueueItemIdsFromLocalId(DatabaseWrapper db, long localId) {
        ArrayList newArrayList = Lists.newArrayList();
        ColumnIndexableCursor query = db.query("CLOUD_QUEUE_ITEMS", new String[]{"CloudQueueId"}, "MusicId=?", new String[]{Long.toString(localId)});
        while (query.moveToNext()) {
            try {
                newArrayList.add(query.getString(0));
            } finally {
                IOUtils.safeClose(query);
            }
        }
        return newArrayList;
    }
}
