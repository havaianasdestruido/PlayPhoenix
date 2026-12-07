package com.google.android.music.store;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.sqlite.SQLiteQueryBuilder;
import android.database.sqlite.SQLiteStatement;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.support.v4.util.Pair;
import com.google.android.music.Factory;
import com.google.android.music.api.PublicContentProviderConstants;
import com.google.android.music.cloudclient.TrackJson;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.log.Log;
import com.google.android.music.medialist.ExternalSongList;
import com.google.android.music.medialist.SelectedSongList;
import com.google.android.music.medialist.SongList;
import com.google.android.music.medialist.TracksSongList;
import com.google.android.music.playback2.PlayQueueItem;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.provider.contracts.AlbumContract;
import com.google.android.music.store.ContainerDescriptor;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.PlayQueue;
import com.google.android.music.store.QueueUtils;
import com.google.android.music.sync.google.model.Track;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.DbUtils;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async.AsyncWorkers;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* loaded from: classes2.dex */
public abstract class BasePlayQueue implements PlayQueue {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.STORE);
    private final Context mContext;
    private PlayQueue.Listener mListener;
    private final MusicPreferences mMusicPreferences;
    private SharedPreferences mSharedPreferences;
    private boolean mShowFutureItems;
    private final Store mStore;
    private final String[] PLAY_QUEUE_ITEM_PROJECTION = {"audio_id", "_id", "Domain", "wentryId", "Rating", "title", "artist", "album", "AlbumArtist", "AlbumArtLocation", "Genre", "duration", "LocalCopyStreamAuthIdExists", "LocalCopyPathExists", "sourceId", "sourceAccount", "SourceType", "Size", "Nid", "CloudQueueId", "album_id"};
    private boolean mIsQueueContentChangedAfterCopy = false;
    private int mCurrentPosition = -1;
    private int mShuffleMode = -1;
    private final String[] QUEUE_SONGLIST_PROJECTION = {"audio_id"};

    protected abstract void copyQueueSqlTable(BasePlayQueue playQueue);

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract String getQueueContainerTableName();

    protected abstract String getQueueContainersExtId();

    protected abstract String getQueueContainersId();

    protected abstract String getQueueContainersType();

    protected abstract Map<String, String> getQueueCursorProjectionMap();

    protected abstract String getQueueIdColumnName();

    protected abstract String getQueueItemOrder();

    protected abstract String getQueueItemsContainerId();

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract String getQueueTableName();

    protected abstract String getSharedPreferencesName();

    /* JADX INFO: Access modifiers changed from: protected */
    public BasePlayQueue(Context context, Store store, MusicPreferences musicPreferences) {
        MusicUtils.assertMainProcess(context, "Can only be created in main process");
        this.mContext = context;
        this.mStore = store;
        this.mMusicPreferences = musicPreferences;
        ContentObserver contentObserver = new ContentObserver(AsyncWorkers.getBackendServiceWorker()) { // from class: com.google.android.music.store.BasePlayQueue.1
            @Override // android.database.ContentObserver
            public void onChange(boolean selfChange) {
                onChange(selfChange, null);
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean selfChange, Uri uri) {
                BasePlayQueue.this.handleUriChange(uri);
            }
        };
        ContentObserver contentObserver2 = new ContentObserver(AsyncWorkers.getBackendServiceWorker()) { // from class: com.google.android.music.store.BasePlayQueue.2
            @Override // android.database.ContentObserver
            public void onChange(boolean selfChange, Uri uri) {
                checkDeletedTracks();
            }

            private void checkDeletedTracks() {
                boolean z;
                DatabaseWrapper beginWriteTxn = BasePlayQueue.this.mStore.beginWriteTxn();
                try {
                    if (BasePlayQueue.this.deleteOrphanedQueueTracks(beginWriteTxn) > 0) {
                        BasePlayQueue.this.deleteOrphanedContainers(beginWriteTxn);
                        z = true;
                    } else {
                        z = false;
                    }
                    BasePlayQueue.this.mStore.endWriteTxn(beginWriteTxn, z);
                    if (z) {
                        BasePlayQueue.this.saveStateAndNotifyListener(0);
                    }
                } catch (Throwable th) {
                    BasePlayQueue.this.mStore.endWriteTxn(beginWriteTxn, false);
                    throw th;
                }
            }
        };
        ContentResolver contentResolver = this.mContext.getContentResolver();
        contentResolver.registerContentObserver(MusicContent.Playlists.CONTENT_URI, true, contentObserver);
        contentResolver.registerContentObserver(MusicContent.AutoPlaylists.CONTENT_URI, true, contentObserver);
        contentResolver.registerContentObserver(AlbumContract.CONTENT_URI, true, contentObserver);
        contentResolver.registerContentObserver(MusicContent.CONTENT_URI, false, contentObserver2);
        reloadState();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Store getStore() {
        return this.mStore;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Context getContext() {
        return this.mContext;
    }

    private void appendQueueItems(DatabaseWrapper db, Cursor musicCursor, int maxSizeToAdd, long queueContainerId, int state, long startItemOrder, long startItemUnshuffledOrder, List<Track> woodstockTracks, Bundle extras) {
        if (musicCursor == null) {
            return;
        }
        if (woodstockTracks != null && woodstockTracks.size() != musicCursor.getCount()) {
            if (woodstockTracks.size() < musicCursor.getCount()) {
                throw new IllegalArgumentException(String.format("musicCursor and woodStockTracks mismatch cursorSize=%s tracksSize=%s", Integer.valueOf(musicCursor.getCount()), Integer.valueOf(woodstockTracks.size())));
            }
            Log.w("BasePlayQueue", String.format("Mismatched cursor and woodStockTracks size. cursorSize=%stracksSize=%s", Integer.valueOf(musicCursor.getCount()), Integer.valueOf(woodstockTracks.size())));
        }
        SQLiteStatement compileInsertStatement = QueueItem.compileInsertStatement(db, getQueueTableName());
        int i = maxSizeToAdd;
        long j = startItemOrder;
        long j2 = startItemUnshuffledOrder;
        int i2 = 0;
        while (musicCursor.moveToNext()) {
            try {
                int i3 = i - 1;
                if (i <= 0) {
                    break;
                }
                QueueItem queueItem = new QueueItem();
                long j3 = musicCursor.getLong(0);
                queueItem.reset();
                queueItem.setMusicId(j3);
                queueItem.setQueueContainerId(queueContainerId);
                queueItem.setState(state);
                long j4 = j + 1;
                queueItem.setItemOrder(j);
                long j5 = j2 + 1;
                queueItem.setItemUnshuffledOrder(j2);
                try {
                    onPopulateQueueItem(queueItem, musicCursor, extras);
                    if (woodstockTracks != null) {
                        queueItem.setWentryId(woodstockTracks.get(i2).mWentryId);
                        i2++;
                    }
                    queueItem.insert(compileInsertStatement);
                    j2 = j5;
                    i = i3;
                    j = j4;
                } catch (Throwable th) {
                    th = th;
                    IOUtils.safeClose(compileInsertStatement);
                    throw th;
                }
            } catch (Throwable th2) {
                /* JADX unused: th = th2; */
            }
        }
        IOUtils.safeClose(compileInsertStatement);
    }

    protected void onPopulateQueueItem(QueueItem item, Cursor musicCursor, Bundle extras) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int deleteOrphanedQueueTracks(DatabaseWrapper db) {
        return db.delete(getQueueTableName(), "MusicId NOT IN (SELECT DISTINCT Id FROM MUSIC)", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deleteOrphanedContainers(DatabaseWrapper db) {
        String queueTableName = getQueueTableName();
        StringBuilder sb = new StringBuilder(String.valueOf(queueTableName).length() + 50);
        sb.append("Id NOT IN (SELECT DISTINCT QueueContainerId FROM ");
        sb.append(queueTableName);
        sb.append(")");
        db.delete(getQueueContainerTableName(), sb.toString(), null);
    }

    private Pair<Long, Long> getItemOrdersMin(DatabaseWrapper db, String condition) {
        return getItemOrdersExtreme(db, true, condition);
    }

    private Pair<Long, Long> getItemOrdersMax(DatabaseWrapper db, String condition) {
        return getItemOrdersExtreme(db, false, condition);
    }

    private Pair<Long, Long> getItemOrdersExtreme(DatabaseWrapper db, boolean isMin, String condition) {
        long j;
        String str = isMin ? "MIN" : "MAX";
        String queueTableName = getQueueTableName();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 48 + String.valueOf(str).length() + String.valueOf(queueTableName).length());
        sb.append("SELECT ");
        sb.append(str);
        sb.append("(");
        sb.append("ItemOrder");
        sb.append("), ");
        sb.append(str);
        sb.append("(");
        sb.append("ItemUnshuffledOrder");
        sb.append(")  FROM ");
        sb.append(queueTableName);
        String sb2 = sb.toString();
        if (condition != null) {
            String valueOf = String.valueOf(sb2);
            StringBuilder sb3 = new StringBuilder(String.valueOf(valueOf).length() + 7 + String.valueOf(condition).length());
            sb3.append(valueOf);
            sb3.append(" WHERE ");
            sb3.append(condition);
            sb2 = sb3.toString();
        }
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            columnIndexableCursor = db.rawQuery(sb2, null);
            long j2 = 0;
            if (columnIndexableCursor != null && columnIndexableCursor.moveToFirst()) {
                j2 = columnIndexableCursor.getLong(0);
                j = columnIndexableCursor.getLong(1);
            } else {
                j = 0;
            }
            IOUtils.safeClose(columnIndexableCursor);
            if (LOGV) {
                StringBuilder sb4 = new StringBuilder(47);
                sb4.append("getItemOrderExtreme: order=");
                sb4.append(j2);
                Log.d("BasePlayQueue", sb4.toString());
            }
            return new Pair<>(Long.valueOf(j2), Long.valueOf(j));
        } catch (Throwable th) {
            IOUtils.safeClose(columnIndexableCursor);
            throw th;
        }
    }

    private int getItemCount(DatabaseWrapper db) {
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            int i = 0;
            columnIndexableCursor = db.query(getQueueTableName(), new String[]{"count(*)"}, (String) null, (String[]) null, (String) null, (String) null, (String) null);
            if (columnIndexableCursor != null && columnIndexableCursor.moveToFirst()) {
                i = columnIndexableCursor.getInt(0);
            }
            return i;
        } finally {
            IOUtils.safeClose(columnIndexableCursor);
        }
    }

    private boolean deleteFromTheEdge(DatabaseWrapper db, int size, boolean isFromTop) {
        String str = isFromTop ? " ASC " : " DESC ";
        String queueTableName = getQueueTableName();
        String num = Integer.toString(size);
        StringBuilder sb = new StringBuilder(String.valueOf(queueTableName).length() + 51 + String.valueOf(str).length() + String.valueOf(num).length());
        sb.append("Id IN (SELECT Id FROM ");
        sb.append(queueTableName);
        sb.append(" ORDER BY ");
        sb.append("ItemOrder");
        sb.append(str);
        sb.append(" LIMIT  ");
        sb.append(num);
        sb.append(" )");
        String sb2 = sb.toString();
        severConnectionsForItems(db, sb2);
        return db.delete(getQueueTableName(), sb2, null) == size;
    }

    private boolean deleteFromTheBottom(DatabaseWrapper db, int size) {
        return deleteFromTheEdge(db, size, false);
    }

    private boolean deleteFromTheTop(DatabaseWrapper db, int size) {
        return deleteFromTheEdge(db, size, true);
    }

    private PlayQueueAddResult play(ContainerDescriptor descriptor, Cursor tracksCursor, boolean shuffleContainer, int currentPlayPosition, int containerPlayPosition, boolean sprinkle, boolean shouldClearQueue, List<Track> woodstockTracks) {
        return play(descriptor, tracksCursor, shuffleContainer, currentPlayPosition, containerPlayPosition, sprinkle, shouldClearQueue, woodstockTracks, createExtrasBundle());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Bundle createExtrasBundle() {
        return new Bundle();
    }

    private PlayQueueAddResult play(ContainerDescriptor descriptor, Cursor tracksCursor, boolean shuffleContainer, int currentPlayPosition, int containerPlayPosition, boolean sprinkle, boolean shouldClearQueue, List<Track> woodstockTracks, Bundle extras) {
        int i;
        int i2;
        DatabaseWrapper databaseWrapper;
        boolean z;
        long j;
        SQLiteStatement sQLiteStatement;
        int i3;
        MatrixCursor createShuffledCursor;
        int i4;
        String valueOf = String.valueOf(descriptor.toString());
        Log.i("BasePlayQueue", valueOf.length() != 0 ? "play: descriptor=".concat(valueOf) : new String("play: descriptor="));
        if (LOGV) {
            Log.d("BasePlayQueue", String.format("play: descriptor=%s tracksCursor.size=%s shuffleContainer=%s currentPlayPosition=%s containerPlayPosition=%s sprinkle=%s woodstockTracks=%S", descriptor, Integer.valueOf(tracksCursor.getCount()), Boolean.valueOf(shuffleContainer), Integer.valueOf(currentPlayPosition), Integer.valueOf(containerPlayPosition), Boolean.valueOf(sprinkle), woodstockTracks));
        }
        int dBValue = descriptor.getType().getDBValue();
        long localId = descriptor.getLocalId();
        int count = tracksCursor.getCount();
        if (count > 1000) {
            Log.w("BasePlayQueue", String.format("play: Requested size=%s is bigger than the max queue size=%s", Integer.valueOf(count), 1000));
            if (containerPlayPosition >= 1000) {
                int i5 = (count - containerPlayPosition) - 1;
                if (LOGV) {
                    StringBuilder sb = new StringBuilder(34);
                    sb.append("play: sizeAfterPlayPos=");
                    sb.append(i5);
                    Log.d("BasePlayQueue", sb.toString());
                }
                if (i5 < 1000) {
                    int i6 = (1000 - i5) - 1;
                    if (LOGV) {
                        StringBuilder sb2 = new StringBuilder(35);
                        sb2.append("play: sizeBeforePlayPos=");
                        sb2.append(i6);
                        Log.d("BasePlayQueue", sb2.toString());
                    }
                    if (!tracksCursor.move(containerPlayPosition - i6)) {
                        Log.e("BasePlayQueue", "Failed to move tracks cursor");
                        return new PlayQueueAddResult(0, count, 0);
                    }
                    i = i6;
                    i2 = 1000;
                } else if (!tracksCursor.move(containerPlayPosition)) {
                    Log.e("BasePlayQueue", "Failed to move tracks cursor");
                    return new PlayQueueAddResult(0, count, 0);
                } else {
                    i = 0;
                    i2 = 1000;
                }
            } else {
                i = containerPlayPosition;
                i2 = 1000;
            }
        } else {
            i = containerPlayPosition;
            i2 = count;
        }
        if (i2 <= 0) {
            StringBuilder sb3 = new StringBuilder(32);
            sb3.append("Invalid request size=");
            sb3.append(i2);
            Log.e("BasePlayQueue", sb3.toString());
            return new PlayQueueAddResult(0, count, 0);
        }
        DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
        SQLiteStatement sQLiteStatement2 = null;
        int i7 = i;
        try {
            onBeginPlayWriteTransaction(beginWriteTxn, descriptor, tracksCursor, currentPlayPosition, extras);
            if (shouldClearQueue) {
                clearQueue(false);
            }
            severConnectionsForItems(beginWriteTxn, "State=1");
            beginWriteTxn.delete(getQueueTableName(), "State=1", null);
            int itemCount = getItemCount(beginWriteTxn);
            int i8 = (itemCount + i2) - 1000;
            if (i8 > 0) {
                Log.w("BasePlayQueue", String.format("Max queue size reached queueSize=%s maxSize=%s ", Integer.valueOf(itemCount), 1000));
                if (!deleteFromTheBottom(beginWriteTxn, i8)) {
                    StringBuilder sb4 = new StringBuilder(43);
                    sb4.append("Failed to make space: overSize= ");
                    sb4.append(i8);
                    Log.e("BasePlayQueue", sb4.toString());
                    PlayQueueAddResult playQueueAddResult = new PlayQueueAddResult(0, count, 0);
                    this.mStore.endWriteTxn(beginWriteTxn, false);
                    IOUtils.safeClose(null);
                    return playQueueAddResult;
                }
            }
            deleteOrphanedContainers(beginWriteTxn);
            if (LOGV) {
                Log.d("BasePlayQueue", String.format("play: queueSize=%s requestedSize=%s sizeToAdd=%s", Integer.valueOf(itemCount), Integer.valueOf(count), Integer.valueOf(i2)));
            }
            Pair<Long, Long> itemOrdersMin = getItemOrdersMin(beginWriteTxn, null);
            if (descriptor.getType().isRadio()) {
                j = getQueueContainerId(beginWriteTxn, dBValue, localId);
                if (LOGV) {
                    StringBuilder sb5 = new StringBuilder(55);
                    sb5.append("play: found radio queueContainerId=");
                    sb5.append(j);
                    Log.d("BasePlayQueue", sb5.toString());
                }
            } else {
                j = -1;
            }
            if (j == -1) {
                QueueContainer createQueueContainer = createQueueContainer(descriptor);
                onNewQueueContainer(createQueueContainer, extras);
                SQLiteStatement compileInsertStatement = QueueContainer.compileInsertStatement(beginWriteTxn, getQueueContainerTableName());
                try {
                    sQLiteStatement = compileInsertStatement;
                    j = createQueueContainer.insert(compileInsertStatement);
                } catch (Throwable th) {
                    th = th;
                    sQLiteStatement2 = compileInsertStatement;
                    databaseWrapper = beginWriteTxn;
                    z = false;
                    this.mStore.endWriteTxn(databaseWrapper, z);
                    IOUtils.safeClose(sQLiteStatement2);
                    throw th;
                }
            } else {
                sQLiteStatement = null;
            }
            if (shuffleContainer) {
                try {
                    severContainerConnection(beginWriteTxn, j);
                    i3 = i7;
                    if (!tracksCursor.moveToPosition(i3)) {
                        StringBuilder sb6 = new StringBuilder(59);
                        sb6.append("Failed to move to the container plays position: ");
                        sb6.append(i3);
                        Log.e("BasePlayQueue", sb6.toString());
                        PlayQueueAddResult playQueueAddResult2 = new PlayQueueAddResult(0, count, 0);
                        this.mStore.endWriteTxn(beginWriteTxn, false);
                        IOUtils.safeClose(sQLiteStatement);
                        return playQueueAddResult2;
                    }
                    createShuffledCursor = Store.createShuffledCursor(tracksCursor, 0, i2);
                } catch (Throwable th) {
                    databaseWrapper = beginWriteTxn;
                    sQLiteStatement2 = sQLiteStatement;
                    z = false;
                    this.mStore.endWriteTxn(databaseWrapper, z);
                    IOUtils.safeClose(sQLiteStatement2);
                    throw th;
                }
            } else {
                i3 = i7;
                createShuffledCursor = (MatrixCursor) tracksCursor;
            }
            try {
                int i9 = i3;
                long j2 = i2;
                int i10 = i2;
                z = false;
                int i11 = 0;
                z = false;
                try {
                    appendQueueItems(beginWriteTxn, createShuffledCursor, i2, j, 1, itemOrdersMin.first.longValue() - j2, itemOrdersMin.second.longValue() - j2, woodstockTracks, extras);
                    if (sprinkle) {
                        databaseWrapper = beginWriteTxn;
                        i4 = i10;
                        try {
                            sprinkleIntoQueue(databaseWrapper, i4, i9, false);
                        } catch (Throwable th) {
                            sQLiteStatement2 = sQLiteStatement;
                            this.mStore.endWriteTxn(databaseWrapper, z);
                            IOUtils.safeClose(sQLiteStatement2);
                            throw th;
                        }
                    } else {
                        databaseWrapper = beginWriteTxn;
                        i4 = i10;
                        i11 = i9;
                    }
                    this.mStore.endWriteTxn(databaseWrapper, true);
                    IOUtils.safeClose(sQLiteStatement);
                    return new PlayQueueAddResult(i4, count, i11, extras.getBoolean("set_queue_required"));
                } catch (Throwable th4) {
                    /* JADX unused: th = th4; */
                    databaseWrapper = beginWriteTxn;
                }
            } catch (Throwable th5) {
                /* JADX unused: th = th5; */
                databaseWrapper = beginWriteTxn;
                z = false;
            }
        } catch (Throwable th6) {
            /* JADX unused: th = th6; */
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setSetQueueRequired(Bundle extras, boolean required) {
        extras.putBoolean("set_queue_required", required);
    }

    private QueueContainer createQueueContainer(ContainerDescriptor descriptor) {
        QueueContainer queueContainer = new QueueContainer();
        queueContainer.setName(descriptor.getName());
        queueContainer.setType(descriptor.getType().getDBValue());
        queueContainer.setTracksContainerId(descriptor.getLocalId());
        queueContainer.setExtId(descriptor.getExternalId());
        queueContainer.setExtData(descriptor.getExternalData());
        queueContainer.generateNewCloudQueueId();
        return queueContainer;
    }

    protected void onNewQueueContainer(QueueContainer container, Bundle extras) {
    }

    protected void onBeginPlayWriteTransaction(DatabaseWrapper db, ContainerDescriptor descriptor, Cursor tracksCursor, int currentPlayPosition, Bundle extras) {
    }

    private QueueUtils.ItemIdAndOrders getItemIdAndOrders(DatabaseWrapper db, int position) throws FileNotFoundException {
        try {
            String queueTableName = getQueueTableName();
            String l = Long.toString(position);
            StringBuilder sb = new StringBuilder(String.valueOf(queueTableName).length() + 82 + String.valueOf(l).length());
            sb.append("SELECT Id, ItemOrder, ItemUnshuffledOrder FROM ");
            sb.append(queueTableName);
            sb.append(" ORDER BY ");
            sb.append("ItemOrder");
            sb.append(" LIMIT 1 OFFSET ");
            sb.append(l);
            ColumnIndexableCursor rawQuery = db.rawQuery(sb.toString(), null);
            if (rawQuery != null && rawQuery.moveToFirst()) {
                long j = rawQuery.getLong(0);
                long j2 = rawQuery.getLong(1);
                long j3 = rawQuery.getLong(2);
                if (LOGV) {
                    Log.d("BasePlayQueue", String.format("getItemIdAndOrder: id=%s order=%s", Long.valueOf(j), Long.valueOf(j2)));
                }
                QueueUtils.ItemIdAndOrders itemIdAndOrders = new QueueUtils.ItemIdAndOrders(j, j2, j3);
                IOUtils.safeClose(rawQuery);
                return itemIdAndOrders;
            }
            StringBuilder sb2 = new StringBuilder(44);
            sb2.append("Failed to get order for position=");
            sb2.append(position);
            throw new FileNotFoundException(sb2.toString());
        } catch (Throwable th) {
            IOUtils.safeClose(null);
            throw th;
        }
    }

    private long getQueueContainerId(DatabaseWrapper db, int containerTypeDBValue, long containerId) {
        long j;
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            columnIndexableCursor = db.query(getQueueContainerTableName(), new String[]{"Id"}, "Type =? AND ContainerId =? ", new String[]{Integer.toString(containerTypeDBValue), Long.toString(containerId)}, (String) null, (String) null, (String) null);
            if (columnIndexableCursor != null && columnIndexableCursor.moveToFirst()) {
                j = columnIndexableCursor.getLong(0);
            } else {
                j = -1;
            }
            return j;
        } finally {
            IOUtils.safeClose(columnIndexableCursor);
        }
    }

    private long getQueueItemMusicId(DatabaseWrapper db, long queueItemId) {
        long j;
        String[] strArr = {"MusicId"};
        String[] strArr2 = {Long.toString(queueItemId)};
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            columnIndexableCursor = db.query("QUEUE_ITEMS", strArr, "QUEUE_ITEMS.Id=?", strArr2, (String) null, (String) null, (String) null, TrackJson.MEDIA_TYPE_TRACK);
            if (columnIndexableCursor != null && columnIndexableCursor.moveToFirst()) {
                j = columnIndexableCursor.getLong(0);
            } else {
                j = -1;
            }
            return j;
        } finally {
            IOUtils.safeClose(columnIndexableCursor);
        }
    }

    private ContainerDescriptor getContainerSummary(DatabaseWrapper db, long queueItemId) {
        ColumnIndexableCursor columnIndexableCursor;
        String str;
        String str2;
        String str3;
        String[] strArr = {PublicContentProviderConstants.Account.TYPE_COLUMN, "ContainerId", PublicContentProviderConstants.Account.NAME_COLUMN, "ExtId", "ExtData"};
        String concat = String.valueOf(getQueueIdColumnName()).concat("=?");
        String[] strArr2 = {Long.toString(queueItemId)};
        String queueContainerTableName = getQueueContainerTableName();
        String queueTableName = getQueueTableName();
        String queueContainersId = getQueueContainersId();
        String queueItemsContainerId = getQueueItemsContainerId();
        StringBuilder sb = new StringBuilder(String.valueOf(queueContainerTableName).length() + 21 + String.valueOf(queueTableName).length() + String.valueOf(queueContainersId).length() + String.valueOf(queueItemsContainerId).length());
        sb.append(queueContainerTableName);
        sb.append(" LEFT JOIN ");
        sb.append(queueTableName);
        sb.append(" ON (");
        sb.append(queueContainersId);
        sb.append(" = ");
        sb.append(queueItemsContainerId);
        sb.append(") ");
        ContainerDescriptor containerDescriptor = null;
        try {
            columnIndexableCursor = db.query(sb.toString(), strArr, concat, strArr2, (String) null, (String) null, (String) null, TrackJson.MEDIA_TYPE_TRACK);
            if (columnIndexableCursor != null) {
                try {
                    if (columnIndexableCursor.moveToFirst()) {
                        int i = columnIndexableCursor.getInt(0);
                        long j = columnIndexableCursor.getLong(1);
                        if (columnIndexableCursor.isNull(2)) {
                            str = null;
                        } else {
                            str = columnIndexableCursor.getString(2);
                        }
                        if (columnIndexableCursor.isNull(3)) {
                            str2 = null;
                        } else {
                            str2 = columnIndexableCursor.getString(3);
                        }
                        if (columnIndexableCursor.isNull(4)) {
                            str3 = null;
                        } else {
                            str3 = columnIndexableCursor.getString(4);
                        }
                        containerDescriptor = ContainerDescriptor.newUnvalidatedDescriptor(ContainerDescriptor.Type.fromDBValue(i), j, str, str2, str3);
                    }
                } catch (Throwable th) {
                    th = th;
                    IOUtils.safeClose(columnIndexableCursor);
                    throw th;
                }
            }
            IOUtils.safeClose(columnIndexableCursor);
            return containerDescriptor;
        } catch (Throwable th2) {
            /* JADX unused: th = th2; */
            columnIndexableCursor = null;
        }
        return null;
    }

    private ContainerDescriptor getContainerAndUpdatePlayState(int position, boolean shouldUpdate) {
        DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
        try {
            QueueUtils.ItemIdAndOrders itemIdAndOrders = getItemIdAndOrders(beginWriteTxn, position);
            if (shouldUpdate) {
                String valueOf = String.valueOf("ItemOrder <= ");
                String valueOf2 = String.valueOf(Long.toString(itemIdAndOrders.mOrder));
                String concat = valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
                ContentValues contentValues = new ContentValues();
                contentValues.put("State", (Integer) 1);
                if (beginWriteTxn.update(getQueueTableName(), contentValues, concat, new String[0]) < 1) {
                    return null;
                }
            }
            boolean r2 = false;
            ContainerDescriptor containerSummary = getContainerSummary(beginWriteTxn, itemIdAndOrders.mId);
            r2 = containerSummary != null;
            return containerSummary;
        } catch (FileNotFoundException e) {
            Log.e("BasePlayQueue", "Failed to make the current song as Play", e);
            return null;
        } finally {
            this.mStore.endWriteTxn(beginWriteTxn, false);
        }
    }

    private boolean sprinkleIntoQueue(DatabaseWrapper db, int howMany, int currentPlayPosition, boolean isFromBottom) {
        if (LOGV) {
            Log.d("BasePlayQueue", String.format("sprinkleIntoQueue: howMany=%s currentPlayPosition=%s isFromBottom=%s", Integer.valueOf(howMany), Integer.valueOf(currentPlayPosition), Boolean.valueOf(isFromBottom)));
        }
        if (howMany < 1 || currentPlayPosition < 0) {
            Log.wtf("BasePlayQueue", String.format("sprinkleIntoQueue: Invalid input howMany=%s pos=%s", Integer.valueOf(howMany), Integer.valueOf(currentPlayPosition)));
            return false;
        }
        LinkedList linkedList = new LinkedList();
        ColumnIndexableCursor columnIndexableCursor = null;
        int i = Integer.MAX_VALUE;
        try {
            columnIndexableCursor = db.query(getQueueTableName(), new String[]{"Id", "ItemOrder"}, (String) null, (String[]) null, (String) null, (String) null, "ItemOrder");
            if (columnIndexableCursor != null) {
                while (columnIndexableCursor.moveToNext()) {
                    linkedList.add(Long.valueOf(columnIndexableCursor.getLong(0)));
                    int i2 = columnIndexableCursor.getInt(1);
                    if (i2 < i) {
                        i = i2;
                    }
                }
                IOUtils.safeClose(columnIndexableCursor);
                int size = linkedList.size();
                if (size <= 1) {
                    if (LOGV) {
                        StringBuilder sb = new StringBuilder(41);
                        sb.append("Queue size too small bailing: ");
                        sb.append(size);
                        Log.d("BasePlayQueue", sb.toString());
                    }
                    return false;
                }
                if (isFromBottom) {
                    int i3 = size - howMany;
                    if (i3 < 0 || (currentPlayPosition >= i3 && currentPlayPosition != 0)) {
                        Log.wtf("BasePlayQueue", String.format("sprinkleIntoQueue: Invalid sizes queueSize=%s oldQueueSize=%s pos=%s", Integer.valueOf(size), Integer.valueOf(i3), Integer.valueOf(currentPlayPosition)));
                        return false;
                    }
                    Random random = new Random();
                    if (i3 != 0) {
                        for (int i4 = 0; i4 < howMany; i4++) {
                            int i5 = currentPlayPosition + 1;
                            int i6 = (i3 - currentPlayPosition) + i4;
                            if (i6 != 0) {
                                i5 += random.nextInt(i6);
                            }
                            int i7 = i3 + i4;
                            if (i5 != i7 && i5 < linkedList.size()) {
                                linkedList.add(i5, (Long) linkedList.remove(i7));
                            }
                        }
                    } else {
                        int i8 = 0;
                        while (i8 < howMany) {
                            int i9 = i8 + 1;
                            int nextInt = random.nextInt(i9);
                            if (nextInt != i8 && nextInt < linkedList.size()) {
                                linkedList.add(nextInt, (Long) linkedList.remove(i8));
                            }
                            i8 = i9;
                        }
                    }
                } else if (howMany > size || currentPlayPosition >= size || size <= 1) {
                    Log.wtf("BasePlayQueue", String.format("sprinkleIntoQueue: Invalid sizes queueSize=%s howMany=%s pos=%s", Integer.valueOf(size), Integer.valueOf(howMany), Integer.valueOf(currentPlayPosition)));
                    return false;
                } else {
                    linkedList.add(0, (Long) linkedList.remove(currentPlayPosition));
                    Random random2 = new Random();
                    for (int i10 = 1; i10 < howMany; i10++) {
                        linkedList.add((howMany - i10) + random2.nextInt((size - howMany) + i10), (Long) linkedList.remove(1));
                    }
                }
                ContentValues contentValues = new ContentValues(1);
                String[] strArr = new String[1];
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    int i11 = i + 1;
                    contentValues.put("ItemOrder", Integer.valueOf(i));
                    strArr[0] = Long.toString(((Long) it.next()).longValue());
                    int update = db.update(getQueueTableName(), contentValues, "Id=?", strArr);
                    if (update != 1) {
                        StringBuilder sb2 = new StringBuilder(57);
                        sb2.append("Unexpected update result when shuffling queue:");
                        sb2.append(update);
                        Log.e("BasePlayQueue", sb2.toString());
                    }
                    i = i11;
                }
                if (LOGV) {
                    Log.d("BasePlayQueue", "Done sprinkling");
                }
                return true;
            }
            return false;
        } finally {
            IOUtils.safeClose(columnIndexableCursor);
        }
    }

    @Override // com.google.android.music.store.PlayQueue
    public boolean queueAtStart(SongList songList, int containerPosition, boolean shuffleList) {
        checkThread();
        return queue(songList, containerPosition, 0, 1, shuffleList);
    }

    @Override // com.google.android.music.store.PlayQueue
    public boolean queueAfterCurrent(SongList songList) {
        checkThread();
        return queue(songList, 0, 1, 2, false);
    }

    @Override // com.google.android.music.store.PlayQueue
    public boolean queueAtEndAsQueueState(SongList songList) {
        checkThread();
        return queue(songList, 0, 2, 2, false);
    }

    @Override // com.google.android.music.store.PlayQueue
    public boolean queueAtEndAsPlayState(SongList songList) {
        checkThread();
        return queue(songList, 0, 2, 1, false);
    }

    protected PlayQueueAddResult queue(ContainerDescriptor descriptor, Cursor tracksCursor, int queueItemState, int currentPlayPosition, boolean sprinkle, List<Track> woodstockTracks) {
        return queue(descriptor, tracksCursor, queueItemState, currentPlayPosition, sprinkle, woodstockTracks, createExtrasBundle());
    }

    private PlayQueueAddResult queue(ContainerDescriptor descriptor, Cursor tracksCursor, int queueItemState, int currentPlayPosition, boolean sprinkle, List<Track> woodstockTracks, Bundle extras) {
        int i;
        DatabaseWrapper databaseWrapper;
        BasePlayQueue basePlayQueue;
        int i2;
        long j;
        long j2;
        SQLiteStatement sQLiteStatement;
        int i3;
        int i4 = currentPlayPosition;
        String valueOf = String.valueOf(descriptor.toString());
        Log.i("BasePlayQueue", valueOf.length() != 0 ? "queue: descriptor=".concat(valueOf) : new String("queue: descriptor="));
        int dBValue = descriptor.getType().getDBValue();
        long localId = descriptor.getLocalId();
        int count = tracksCursor.getCount();
        if (count > 1000) {
            Log.w("BasePlayQueue", String.format("queue: Requested size=%s is bigger than the max queue size=%s", Integer.valueOf(count), 1000));
            i = 1000;
        } else {
            i = count;
        }
        if (i <= 0) {
            StringBuilder sb = new StringBuilder(32);
            sb.append("Invalid size to add: ");
            sb.append(i);
            Log.e("BasePlayQueue", sb.toString());
            return new PlayQueueAddResult(0, count, i4);
        }
        DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
        SQLiteStatement sQLiteStatement2 = null;
        try {
            int itemCount = getItemCount(beginWriteTxn);
            if (descriptor.getType().isRadio() && itemCount + i > 1000) {
                if (!deleteFromTheTop(beginWriteTxn, i)) {
                    StringBuilder sb2 = new StringBuilder(39);
                    sb2.append("Failed to make space: size= ");
                    sb2.append(i);
                    Log.e("BasePlayQueue", sb2.toString());
                    PlayQueueAddResult playQueueAddResult = new PlayQueueAddResult(0, count, 0);
                    this.mStore.endWriteTxn(beginWriteTxn, false);
                    IOUtils.safeClose(null);
                    return playQueueAddResult;
                }
                deleteOrphanedContainers(beginWriteTxn);
                itemCount = getItemCount(beginWriteTxn);
            }
            if (itemCount + i > 1000) {
                Log.w("BasePlayQueue", String.format("Max queue size reached queueSize=%s maxSize=%s ", Integer.valueOf(itemCount), 1000));
                int i5 = 1000 - itemCount;
                if (i5 <= 0) {
                    StringBuilder sb3 = new StringBuilder(45);
                    sb3.append("Queue full - invalid size to add: ");
                    sb3.append(i5);
                    Log.e("BasePlayQueue", sb3.toString());
                    PlayQueueAddResult playQueueAddResult2 = new PlayQueueAddResult(0, count, i4);
                    this.mStore.endWriteTxn(beginWriteTxn, false);
                    IOUtils.safeClose(null);
                    return playQueueAddResult2;
                }
                i2 = i5;
            } else {
                i2 = i;
            }
            if (LOGV) {
                Log.d("BasePlayQueue", String.format("queue: queueSize=%s requestedSize=%s actualSize=%s", Integer.valueOf(itemCount), Integer.valueOf(count), Integer.valueOf(i2)));
            }
            Pair<Long, Long> itemOrdersMax = getItemOrdersMax(beginWriteTxn, null);
            if (descriptor.getType().isRadio()) {
                j = getQueueContainerId(beginWriteTxn, dBValue, localId);
                if (LOGV) {
                    StringBuilder sb4 = new StringBuilder(56);
                    sb4.append("queue: found radio queueContainerId=");
                    sb4.append(j);
                    Log.d("BasePlayQueue", sb4.toString());
                }
            } else {
                j = -1;
            }
            if (j == -1) {
                QueueContainer createQueueContainer = createQueueContainer(descriptor);
                onNewQueueContainer(createQueueContainer, extras);
                SQLiteStatement compileInsertStatement = QueueContainer.compileInsertStatement(beginWriteTxn, getQueueContainerTableName());
                j2 = createQueueContainer.insert(compileInsertStatement);
                sQLiteStatement = compileInsertStatement;
            } else {
                j2 = j;
                sQLiteStatement = null;
            }
            try {
                int i6 = i2;
                databaseWrapper = beginWriteTxn;
                try {
                    appendQueueItems(beginWriteTxn, tracksCursor, i2, j2, queueItemState, itemOrdersMax.first.longValue() + 1, itemOrdersMax.second.longValue() + 1, woodstockTracks, extras);
                    if (sprinkle) {
                        if (i4 == -1) {
                            i4 = 0;
                        }
                        basePlayQueue = this;
                        i3 = i6;
                        try {
                            basePlayQueue.sprinkleIntoQueue(databaseWrapper, i3, i4, true);
                        } catch (Throwable th) {
                            th = th;
                            sQLiteStatement2 = sQLiteStatement;
                            basePlayQueue.mStore.endWriteTxn(databaseWrapper, false);
                            IOUtils.safeClose(sQLiteStatement2);
                            throw th;
                        }
                    } else {
                        basePlayQueue = this;
                        i3 = i6;
                    }
                    basePlayQueue.mStore.endWriteTxn(databaseWrapper, true);
                    IOUtils.safeClose(sQLiteStatement);
                    return new PlayQueueAddResult(i3, count, i4);
                } catch (Throwable th2) {
                    /* JADX unused: th = th2; */
                    basePlayQueue = this;
                }
            } catch (Throwable th3) {
                /* JADX unused: th = th3; */
                databaseWrapper = beginWriteTxn;
                basePlayQueue = this;
            }
        } catch (Throwable th4) {
            /* JADX unused: th = th4; */
            databaseWrapper = beginWriteTxn;
            basePlayQueue = this;
        }
        return null;
    }

    protected PlayQueueAddResult playNext(ContainerDescriptor descriptor, Cursor tracksCursor, boolean shuffleContainer, int currentQueuePlayPosition) {
        return playNext(descriptor, tracksCursor, shuffleContainer, currentQueuePlayPosition, createExtrasBundle());
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x00ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0162 A[Catch: all -> 0x0218, TryCatch #7 {all -> 0x0218, blocks: (B:56:0x014f, B:60:0x015e, B:62:0x0162, B:63:0x0183), top: B:108:0x014f }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019b A[Catch: all -> 0x0214, TryCatch #3 {all -> 0x0214, blocks: (B:64:0x0195, B:66:0x019b, B:68:0x01a2, B:72:0x01b7, B:74:0x01bf), top: B:102:0x0195 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01ed A[Catch: all -> 0x0210, TRY_LEAVE, TryCatch #0 {all -> 0x0210, blocks: (B:76:0x01e8, B:78:0x01ed), top: B:97:0x01e8 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.google.android.music.store.PlayQueueAddResult playNext(com.google.android.music.store.ContainerDescriptor r30, android.database.Cursor r31, boolean r32, int r33, android.os.Bundle r34) {
        /*
            Method dump skipped, instructions count: 550
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.store.BasePlayQueue.playNext(com.google.android.music.store.ContainerDescriptor, android.database.Cursor, boolean, int, android.os.Bundle):com.google.android.music.store.PlayQueueAddResult");
    }

    @Override // com.google.android.music.store.PlayQueue
    public boolean shuffle() {
        checkThread();
        return shuffle(getCurrentPosition());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean shuffle(int currentPlayPosition) {
        int i = currentPlayPosition;
        if (LOGV) {
            StringBuilder sb = new StringBuilder(40);
            sb.append("shuffle: currentPlayPosition=");
            sb.append(i);
            Log.d("BasePlayQueue", sb.toString());
        }
        DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
        if (i < 0) {
            i = 0;
        }
        try {
            int itemCount = getItemCount(beginWriteTxn);
            if (itemCount > 1) {
                if (i >= itemCount) {
                    StringBuilder sb2 = new StringBuilder(48);
                    sb2.append("Current play position out of bounds: ");
                    sb2.append(i);
                    Log.wtf("BasePlayQueue", sb2.toString(), new Exception());
                    return false;
                }
                long[] jArr = new long[itemCount];
                long[] jArr2 = new long[itemCount];
                ColumnIndexableCursor columnIndexableCursor = null;
                try {
                    ColumnIndexableCursor query = beginWriteTxn.query(getQueueTableName(), new String[]{"Id", "ItemOrder"}, (String) null, (String[]) null, (String) null, (String) null, "ItemOrder");
                    int i2 = 0;
                    if (query != null) {
                        while (query.moveToNext()) {
                            try {
                                jArr[i2] = query.getLong(0);
                                jArr2[i2] = query.getLong(1);
                                i2++;
                            } catch (Throwable th) {
                                th = th;
                                columnIndexableCursor = query;
                                IOUtils.safeClose(columnIndexableCursor);
                                throw th;
                            }
                        }
                    }
                    IOUtils.safeClose(query);
                    if (i2 != itemCount) {
                        Log.wtf("BasePlayQueue", "Unexpected number of items when shuffling. ", new Exception());
                        return false;
                    }
                    long j = jArr[0];
                    jArr[0] = jArr[i];
                    jArr[i] = j;
                    Random random = new Random();
                    for (int i3 = 1; i3 < i2; i3++) {
                        int nextInt = random.nextInt(i2 - i3) + i3;
                        if (nextInt != i3) {
                            long j2 = jArr2[i3];
                            jArr2[i3] = jArr2[nextInt];
                            jArr2[nextInt] = j2;
                        }
                    }
                    ContentValues contentValues = new ContentValues(1);
                    String[] strArr = new String[1];
                    for (int i4 = 0; i4 < i2; i4++) {
                        contentValues.put("ItemOrder", Long.valueOf(jArr2[i4]));
                        strArr[0] = Long.toString(jArr[i4]);
                        int update = beginWriteTxn.update(getQueueTableName(), contentValues, "Id=?", strArr);
                        if (update != 1) {
                            StringBuilder sb3 = new StringBuilder(57);
                            sb3.append("Unexpected update result when shuffling queue:");
                            sb3.append(update);
                            Log.e("BasePlayQueue", sb3.toString());
                        }
                    }
                } catch (Throwable th2) {
                    /* JADX unused: th = th2; */
                }
            }
            this.mStore.endWriteTxn(beginWriteTxn, true);
            this.mCurrentPosition = 0;
            setShuffleMode(1);
            return true;
        } finally {
            this.mStore.endWriteTxn(beginWriteTxn, false);
        }
    }

    private boolean setShuffleMode(int mode) {
        if (mode != this.mShuffleMode) {
            this.mShuffleMode = mode;
            saveStateAndNotifyListener(2);
            return true;
        }
        return false;
    }

    @Override // com.google.android.music.store.PlayQueue
    public int getCurrentPosition() {
        checkThread();
        return this.mCurrentPosition;
    }

    @Override // com.google.android.music.store.PlayQueue
    public boolean unshuffle() {
        checkThread();
        PlayQueueItem playQueueItem = getPlayQueueItem(this.mCurrentPosition);
        DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
        try {
            String queueTableName = getQueueTableName();
            StringBuilder sb = new StringBuilder(String.valueOf(queueTableName).length() + 41);
            sb.append("UPDATE ");
            sb.append(queueTableName);
            sb.append(" SET ");
            sb.append("ItemOrder");
            sb.append("=");
            sb.append("ItemUnshuffledOrder");
            beginWriteTxn.execSQL(sb.toString());
            this.mStore.endWriteTxn(beginWriteTxn, true);
            if (playQueueItem != null) {
                this.mCurrentPosition = getPosition(playQueueItem.getQueueItemId());
            }
            setShuffleMode(0);
            return true;
        } catch (Throwable th) {
            this.mStore.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    private void severConnection(DatabaseWrapper db, long queueItemId) {
        String valueOf = String.valueOf("Id=");
        String valueOf2 = String.valueOf(Long.toString(queueItemId));
        severConnectionsForItems(db, valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf));
    }

    private void severConnectionsForItems(DatabaseWrapper db, String condition) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("IS_SEVERED", (Integer) 1);
        String queueTableName = getQueueTableName();
        StringBuilder sb = new StringBuilder(String.valueOf(queueTableName).length() + 44 + String.valueOf(condition).length());
        sb.append("Id IN (select QueueContainerId from ");
        sb.append(queueTableName);
        sb.append(" where ");
        sb.append(condition);
        sb.append(")");
        db.update(getQueueContainerTableName(), contentValues, sb.toString(), null);
    }

    private boolean severContainerConnection(DatabaseWrapper db, long queueContainerId) {
        if (LOGV) {
            Log.d("BasePlayQueue", String.format("severContainerConnection: queueContainerId=%s", Long.valueOf(queueContainerId)));
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("IS_SEVERED", (Integer) 1);
        return db.update(getQueueContainerTableName(), contentValues, String.valueOf(getQueueContainersId()).concat("=?"), new String[]{Long.toString(queueContainerId)}) == 1;
    }

    private void shiftOrders(DatabaseWrapper db, long startOrder, int delta) {
        if (LOGV) {
            Log.d("BasePlayQueue", String.format("shiftOrders: startOrder=%s delta=%s", Long.valueOf(startOrder), Integer.valueOf(delta)));
        }
        String queueTableName = getQueueTableName();
        String num = Integer.toString(delta);
        String l = Long.toString(startOrder);
        StringBuilder sb = new StringBuilder(String.valueOf(queueTableName).length() + 55 + String.valueOf(num).length() + String.valueOf(l).length());
        sb.append("UPDATE ");
        sb.append(queueTableName);
        sb.append(" SET ");
        sb.append("ItemOrder");
        sb.append(" = ");
        sb.append("ItemOrder");
        sb.append(" + ");
        sb.append(num);
        sb.append(" WHERE ");
        sb.append("ItemOrder");
        sb.append(" > ");
        sb.append(l);
        db.execSQL(sb.toString());
    }

    private void shiftUnshuffledOrders(DatabaseWrapper db, long startUnshuffledOrder, int delta) {
        if (LOGV) {
            Log.d("BasePlayQueue", String.format("shiftUnshuffledOrders: startUnshuffledOrder=%s delta=%s", Long.valueOf(startUnshuffledOrder), Integer.valueOf(delta)));
        }
        String queueTableName = getQueueTableName();
        String num = Integer.toString(delta);
        String l = Long.toString(startUnshuffledOrder);
        StringBuilder sb = new StringBuilder(String.valueOf(queueTableName).length() + 85 + String.valueOf(num).length() + String.valueOf(l).length());
        sb.append("UPDATE ");
        sb.append(queueTableName);
        sb.append(" SET ");
        sb.append("ItemUnshuffledOrder");
        sb.append(" = ");
        sb.append("ItemUnshuffledOrder");
        sb.append(" + ");
        sb.append(num);
        sb.append(" WHERE ");
        sb.append("ItemUnshuffledOrder");
        sb.append(" > ");
        sb.append(l);
        db.execSQL(sb.toString());
    }

    private Cursor getItems(DatabaseWrapper db, String[] projection, long queueContainerId) {
        return db.query(getQueueTableName(), projection, "QueueContainerId=?", new String[]{Long.toString(queueContainerId)}, (String) null, (String) null, "ItemUnshuffledOrder");
    }

    private boolean isSameContent(Cursor oldIdsCursor, Cursor newIdsCursor) {
        if (oldIdsCursor.getCount() != newIdsCursor.getCount()) {
            return false;
        }
        while (oldIdsCursor.moveToNext() && newIdsCursor.moveToNext()) {
            if (oldIdsCursor.getLong(1) != newIdsCursor.getLong(0)) {
                return false;
            }
        }
        return true;
    }

    boolean updateContainer(int containerType, long queueContainerId, long containerId, String containerExtId, int currentPlayPosition, boolean isShuffleMode) {
        Cursor cursor;
        Cursor cursor2;
        String str;
        if (LOGV) {
            Log.d("BasePlayQueue", String.format("updateContainer: containerType=%s queueContainerId=%s containerId=%s containerExtId=%s currentPlayPosition=%s isShuffleMode=%s", Integer.valueOf(containerType), Long.valueOf(queueContainerId), Long.valueOf(containerId), containerExtId, Integer.valueOf(currentPlayPosition), Boolean.valueOf(isShuffleMode)));
        }
        DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
        try {
            cursor2 = QueueUtils.getTracksCursor(this.mContext, ContainerDescriptor.Type.fromDBValue(containerType), containerId, containerExtId);
            try {
                if (cursor2 == null) {
                    Log.w("BasePlayQueue", "updateContainer: Failed to get cursor");
                    IOUtils.safeClose(cursor2);
                    IOUtils.safeClose(null);
                    this.mStore.endWriteTxn(beginWriteTxn, false);
                    return false;
                }
                cursor = getItems(beginWriteTxn, QueueItem.PROJECTION, queueContainerId);
                try {
                    if (cursor == null) {
                        Log.w("BasePlayQueue", "updateContainer: Failed to move old items cursor");
                        IOUtils.safeClose(cursor2);
                        IOUtils.safeClose(cursor);
                        this.mStore.endWriteTxn(beginWriteTxn, false);
                        return false;
                    }
                    try {
                        if (LOGV) {
                            int count = cursor.getCount();
                            StringBuilder sb = new StringBuilder(42);
                            sb.append("updateContainer: oldItems.size=");
                            sb.append(count);
                            Log.d("BasePlayQueue", sb.toString());
                        }
                        if (isSameContent(cursor, cursor2)) {
                            if (LOGV) {
                                Log.d("BasePlayQueue", "Same content - ignoring update.");
                            }
                            IOUtils.safeClose(cursor2);
                            IOUtils.safeClose(cursor);
                            this.mStore.endWriteTxn(beginWriteTxn, false);
                            return false;
                        }
                        cursor.move(-1);
                        cursor2.move(-1);
                        StringBuilder sb2 = new StringBuilder(39);
                        sb2.append("QueueContainerId = ");
                        sb2.append(queueContainerId);
                        Pair<Long, Long> itemOrdersMin = getItemOrdersMin(beginWriteTxn, sb2.toString());
                        long longValue = itemOrdersMin.first.longValue();
                        long longValue2 = itemOrdersMin.second.longValue();
                        int count2 = cursor2.getCount();
                        int count3 = cursor.getCount();
                        int i = count2 - count3;
                        if (i <= 0) {
                            str = "BasePlayQueue";
                        } else if ((getItemCount(beginWriteTxn) + i) - 1000 > 0) {
                            Log.w("BasePlayQueue", "updateContainer: ignoring update as the queue is full");
                            IOUtils.safeClose(cursor2);
                            IOUtils.safeClose(cursor);
                            this.mStore.endWriteTxn(beginWriteTxn, false);
                            return false;
                        } else {
                            str = "BasePlayQueue";
                            shiftOrders(beginWriteTxn, longValue - 1, i);
                            shiftUnshuffledOrders(beginWriteTxn, longValue2 - 1, i);
                        }
                        int delete = beginWriteTxn.delete(getQueueTableName(), "QueueContainerId=?", new String[]{Long.toString(queueContainerId)});
                        if (delete != count3) {
                            Log.w(str, "updateContainer: failed to remove old items");
                            IOUtils.safeClose(cursor2);
                            IOUtils.safeClose(cursor);
                            this.mStore.endWriteTxn(beginWriteTxn, false);
                            return false;
                        }
                        String str2 = str;
                        if (LOGV) {
                            StringBuilder sb3 = new StringBuilder(51);
                            sb3.append("updateContainer: deleted old items size=");
                            sb3.append(delete);
                            Log.d(str2, sb3.toString());
                        }
                        try {
                            boolean appendUpdatedContainerItems = appendUpdatedContainerItems(beginWriteTxn, cursor, cursor2, queueContainerId, longValue, longValue2, isShuffleMode);
                            IOUtils.safeClose(cursor2);
                            IOUtils.safeClose(cursor);
                            this.mStore.endWriteTxn(beginWriteTxn, appendUpdatedContainerItems);
                            return appendUpdatedContainerItems;
                        } catch (Throwable th) {
                            th = th;
                            cursor = cursor;
                            IOUtils.safeClose(cursor2);
                            IOUtils.safeClose(cursor);
                            this.mStore.endWriteTxn(beginWriteTxn, false);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        /* JADX unused: th = th2; */
                    }
                } catch (Throwable th3) {
                    /* JADX unused: th = th3; */
                }
            } catch (Throwable th4) {
                /* JADX unused: th = th4; */
                cursor = null;
            }
        } catch (Throwable th5) {
            /* JADX unused: th = th5; */
            cursor = null;
            cursor2 = null;
        }
        return false;
    }

    private synchronized boolean appendUpdatedContainerItems(DatabaseWrapper db, Cursor existingItemsCursor, Cursor musicCursor, long queueContainerId, long startItemOrder, long startItemUnshuffledOrder, boolean isShuffleMode) {
        long j;
        int i = 5;
        int i2 = 4;
        int i3 = 0;
        if (LOGV) {
            Log.d("BasePlayQueue", String.format("appendUpdatedContainerItems: existingItemsCursor.size=%s musicCursor.size=%s queueContainerId=%s startItemOrder=%s startItemUnshuffledOrder=%s isShuffleMode=%s", Integer.valueOf(existingItemsCursor.getCount()), Integer.valueOf(musicCursor.getCount()), Long.valueOf(queueContainerId), Long.valueOf(startItemOrder), Long.valueOf(startItemUnshuffledOrder), Boolean.valueOf(isShuffleMode)));
        }
        HashMap hashMap = new HashMap();
        existingItemsCursor.move(-1);
        boolean z = true;
        while (existingItemsCursor.moveToNext()) {
            if (existingItemsCursor.getInt(3) != 1) {
                z = false;
            }
            long j2 = existingItemsCursor.getLong(1);
            long j3 = existingItemsCursor.getLong(i2);
            long j4 = existingItemsCursor.getLong(i);
            if (LOGV) {
                Log.d("BasePlayQueue", String.format("appendUpdatedContainerItems: musicId=%s order=%s unshuffledOrder=%s", Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(j4)));
            }
            List list = (List) hashMap.get(Long.valueOf(j2));
            if (list == null) {
                list = new ArrayList();
            }
            list.add(Long.valueOf(j3));
            hashMap.put(Long.valueOf(j2), list);
            i = 5;
            i2 = 4;
        }
        int count = musicCursor.getCount();
        SQLiteStatement compileInsertStatement = QueueItem.compileInsertStatement(db, getQueueTableName());
        QueueItem queueItem = new QueueItem();
        long longValue = getItemOrdersMax(db, null).first.longValue();
        musicCursor.moveToPosition(-1);
        long j5 = startItemUnshuffledOrder;
        long j6 = longValue;
        long j7 = startItemOrder;
        while (musicCursor.moveToNext()) {
            int i4 = count - 1;
            if (count <= 0) {
                break;
            }
            long j8 = musicCursor.getLong(i3);
            queueItem.reset();
            if (isShuffleMode) {
                List list2 = (List) hashMap.get(Long.valueOf(j8));
                if (list2 != null && !list2.isEmpty()) {
                    long longValue2 = ((Long) list2.remove(i3)).longValue();
                    if (list2.isEmpty()) {
                        hashMap.remove(Long.valueOf(j8));
                    } else {
                        hashMap.put(Long.valueOf(j8), list2);
                    }
                    queueItem.setItemOrder(longValue2);
                    j = j6;
                } else {
                    j = j6 + 1;
                    queueItem.setItemOrder(j);
                }
                j6 = j;
            } else {
                queueItem.setItemOrder(j7);
                j7++;
            }
            long j9 = j5 + 1;
            queueItem.setItemUnshuffledOrder(j5);
            queueItem.setMusicId(j8);
            queueItem.setQueueContainerId(queueContainerId);
            queueItem.generateNewCloudQueueId();
            if (LOGV) {
                Log.d("BasePlayQueue", String.format("appendUpdatedContainerItems: updates musicId=%s order=%s unshuffledOrder=%s", Long.valueOf(queueItem.getMusicId()), Long.valueOf(queueItem.getItemOrder()), Long.valueOf(queueItem.getItemUnshuffledOrder())));
            }
            if (z) {
                queueItem.setState(1);
            } else {
                queueItem.setState(2);
            }
            queueItem.insert(compileInsertStatement);
            j5 = j9;
            count = i4;
            i3 = 0;
        }
        IOUtils.safeClose(compileInsertStatement);
        return true;
    }

    protected void handleUriChange(Uri uri) {
        if (LOGV) {
            String valueOf = String.valueOf(uri);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 17);
            sb.append("onChange for uri ");
            sb.append(valueOf);
            Log.d("BasePlayQueue", sb.toString());
        }
        if (MusicContent.Playlists.RECENTS_URI.equals(uri)) {
            if (LOGV) {
                Log.d("BasePlayQueue", "ignore playlists/recents uri for container update");
                return;
            }
            return;
        }
        int i = this.mCurrentPosition;
        if (i == -1) {
            if (LOGV) {
                Log.v("BasePlayQueue", "mCurrentPosition is invalid. Ignore onChange for uri");
                return;
            }
            return;
        }
        PlayQueueItem playQueueItem = getPlayQueueItem(i);
        if (refreshQueue(this.mCurrentPosition, this.mShuffleMode == 1)) {
            if (playQueueItem != null && playQueueItem.getId() != null) {
                updateQueuePositionOnChange(playQueueItem.getId().getId());
            }
            saveStateAndNotifyListener(0);
        }
    }

    private boolean refreshQueue(int currentPlayPosition, boolean isShuffleMode) {
        ColumnIndexableCursor columnIndexableCursor;
        ColumnIndexableCursor columnIndexableCursor2;
        boolean z;
        boolean z2;
        DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
        ColumnIndexableCursor columnIndexableCursor3 = null;
        try {
            int i = 1;
            int i2 = 2;
            columnIndexableCursor3 = beginWriteTxn.query(getQueueContainerTableName(), new String[]{"Id", PublicContentProviderConstants.Account.TYPE_COLUMN, "ContainerId", "ExtId", "IS_SEVERED"}, (String) null, (String[]) null, (String) null, (String) null, (String) null);
            if (columnIndexableCursor3 == null) {
                columnIndexableCursor2 = columnIndexableCursor3;
                z = false;
                z2 = false;
            } else {
                boolean z3 = false;
                while (columnIndexableCursor3.moveToNext()) {
                    long j = columnIndexableCursor3.getLong(0);
                    int i3 = columnIndexableCursor3.getInt(i);
                    long j2 = columnIndexableCursor3.getLong(i2);
                    String string = columnIndexableCursor3.getString(3);
                    if ((columnIndexableCursor3.getInt(4) == i) || !ContainerDescriptor.Type.isDynamic(i3)) {
                        columnIndexableCursor = columnIndexableCursor3;
                    } else if (!isValidContainerIdForRefreshQueue(i3, j2)) {
                        columnIndexableCursor = columnIndexableCursor3;
                    } else {
                        columnIndexableCursor = columnIndexableCursor3;
                        try {
                            if (updateContainer(i3, j, j2, string, currentPlayPosition, isShuffleMode)) {
                                z3 = true;
                            }
                            if (LOGV) {
                                StringBuilder sb = new StringBuilder(51);
                                sb.append("refreshQueue: queueContainerId=");
                                sb.append(j);
                                Log.d("BasePlayQueue", sb.toString());
                            }
                        } catch (Throwable th) {
                            th = th;
                            this.mStore.endWriteTxn(beginWriteTxn, false);
                            IOUtils.safeClose(columnIndexableCursor);
                            throw th;
                        }
                    }
                    columnIndexableCursor3 = columnIndexableCursor;
                    i = 1;
                    i2 = 2;
                }
                columnIndexableCursor2 = columnIndexableCursor3;
                z2 = z3;
                z = true;
            }
            this.mStore.endWriteTxn(beginWriteTxn, z);
            IOUtils.safeClose(columnIndexableCursor2);
            return z && z2;
        } catch (Throwable th2) {
            /* JADX unused: th = th2; */
            columnIndexableCursor = columnIndexableCursor3;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.store.BasePlayQueue$3  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type;

        static {
            int[] iArr = new int[ContainerDescriptor.Type.values().length];
            $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type = iArr;
            try {
                iArr[ContainerDescriptor.Type.ALBUM.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.PLAYLIST.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    private boolean isValidContainerIdForRefreshQueue(int containerType, long containerId) {
        int i = AnonymousClass3.$SwitchMap$com$google$android$music$store$ContainerDescriptor$Type[ContainerDescriptor.Type.fromDBValue(containerType).ordinal()];
        return !(i == 1 || i == 2) || containerId > 0;
    }

    private void updateQueuePositionOnChange(long id) {
        ColumnIndexableCursor playQueueCursor = getPlayQueueCursor();
        while (playQueueCursor.moveToNext()) {
            if (playQueueCursor.getLong(0) == id) {
                this.mCurrentPosition = playQueueCursor.getPosition();
            }
        }
    }

    @Override // com.google.android.music.store.PlayQueue
    public boolean moveItem(int fromPos, int toPos) {
        checkThread();
        return moveItem(fromPos, toPos, createExtrasBundle());
    }

    private boolean moveItem(int fromPos, int toPos, Bundle extras) {
        long j;
        if (fromPos == toPos) {
            return false;
        }
        DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
        try {
            QueueUtils.ItemIdAndOrders itemIdAndOrders = getItemIdAndOrders(beginWriteTxn, fromPos);
            QueueUtils.ItemIdAndOrders itemIdAndOrders2 = getItemIdAndOrders(beginWriteTxn, toPos);
            severConnection(beginWriteTxn, itemIdAndOrders.mId);
            severConnection(beginWriteTxn, itemIdAndOrders2.mId);
            if (toPos > fromPos) {
                j = itemIdAndOrders2.mOrder + 1;
                shiftOrders(beginWriteTxn, itemIdAndOrders2.mOrder, 1);
            } else {
                j = itemIdAndOrders2.mOrder;
                shiftOrders(beginWriteTxn, itemIdAndOrders2.mOrder - 1, 1);
            }
            String[] strArr = {Long.toString(itemIdAndOrders.mId)};
            ContentValues contentValues = new ContentValues();
            contentValues.put("ItemOrder", Long.valueOf(j));
            onInsertQueueItem(contentValues, extras);
            if (beginWriteTxn.update(getQueueTableName(), contentValues, "Id=?", strArr) < 1) {
                return false;
            }
            this.mStore.endWriteTxn(beginWriteTxn, true);
            int i = this.mCurrentPosition;
            if (fromPos == i) {
                this.mCurrentPosition = toPos;
            } else if (fromPos >= i || toPos < i) {
                int i2 = this.mCurrentPosition;
                if (fromPos > i2 && toPos <= i2) {
                    this.mCurrentPosition = i2 + 1;
                }
            } else {
                this.mCurrentPosition = i - 1;
            }
            saveStateAndNotifyListener(0);
            return true;
        } catch (FileNotFoundException e) {
            Log.wtf("BasePlayQueue", "Failed to get item id and order", e);
            return false;
        } finally {
            this.mStore.endWriteTxn(beginWriteTxn, false);
        }
    }

    protected void onInsertQueueItem(ContentValues values, Bundle extras) {
    }

    protected boolean deleteItemByQueueItemId(DatabaseWrapper db, long queueItemId) {
        Factory.getMusicEventLogger(this.mContext).logRemoveFromQueue(getQueueItemMusicId(db, queueItemId), getContainerSummary(db, queueItemId));
        String[] strArr = {Long.toString(queueItemId)};
        severConnection(db, queueItemId);
        if (db.delete(getQueueTableName(), "Id=?", strArr) != 1) {
            return false;
        }
        deleteOrphanedContainers(db);
        return true;
    }

    @Override // com.google.android.music.store.PlayQueue
    public boolean deleteItemByQueueItemId(long queueItemId) {
        checkThread();
        int position = getPosition(queueItemId);
        if (position == -1) {
            return false;
        }
        DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
        try {
            boolean deleteItemByQueueItemId = deleteItemByQueueItemId(beginWriteTxn, queueItemId);
            this.mStore.endWriteTxn(beginWriteTxn, deleteItemByQueueItemId);
            if (getQueueLength() == 0) {
                this.mCurrentPosition = -1;
            } else {
                int i = this.mCurrentPosition;
                if (position <= i) {
                    this.mCurrentPosition = i - 1;
                }
            }
            saveStateAndNotifyListener(0);
            return deleteItemByQueueItemId;
        } catch (Throwable th) {
            this.mStore.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    private int getPosition(long queueItemId) {
        ColumnIndexableCursor playQueueCursor = getPlayQueueCursor();
        int i = -1;
        if (playQueueCursor == null) {
            return -1;
        }
        while (playQueueCursor.moveToNext() && playQueueCursor.getInt(1) != queueItemId) {
            try {
            } finally {
                IOUtils.safeClose(playQueueCursor);
            }
        }
        if (!playQueueCursor.isAfterLast()) {
            i = playQueueCursor.getPosition();
        }
        return i;
    }

    @Override // com.google.android.music.store.PlayQueue
    public void clearQueue(boolean notifyListeners) {
        checkThread();
        DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
        try {
            beginWriteTxn.delete(getQueueContainerTableName(), null, null);
            beginWriteTxn.delete(getQueueTableName(), null, null);
            this.mStore.endWriteTxn(beginWriteTxn, true);
            this.mCurrentPosition = -1;
            if (notifyListeners) {
                saveStateAndNotifyListener(0);
            }
            Factory.getMusicEventLogger().flush();
        } catch (Throwable th) {
            this.mStore.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    @Override // com.google.android.music.store.PlayQueue
    public PlayQueue.PlayQueueState getPlayQueueState() {
        checkThread();
        return new PlayQueue.PlayQueueState(this.mCurrentPosition, getQueueLength(), getPlayQueueItem(this.mCurrentPosition), this.mShuffleMode);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void saveStateAndNotifyListener(int type) {
        saveState();
        if (type != 1) {
            this.mIsQueueContentChangedAfterCopy = true;
        }
        PlayQueue.Listener listener = this.mListener;
        if (listener != null) {
            if (LOGV) {
                StringBuilder sb = new StringBuilder(38);
                sb.append("saveStateAndNotifyListener ");
                sb.append(type);
                Log.d("BasePlayQueue", sb.toString());
            }
            if (type == 1) {
                int i = this.mCurrentPosition;
                listener.onQueuePositionChanged(i, getPlayQueueItem(i));
            } else if (type == 2) {
                listener.onShuffleModeChanged(this.mShuffleMode, this.mCurrentPosition);
            } else {
                listener.onQueueChanged(new PlayQueue.PlayQueueState(this.mCurrentPosition, getQueueLength(), getPlayQueueItem(this.mCurrentPosition), this.mShuffleMode));
            }
        }
    }

    protected void saveState() {
        SharedPreferences.Editor edit = this.mSharedPreferences.edit();
        try {
            edit.putInt("currentPosition", this.mCurrentPosition).putInt("shuffleMode", this.mShuffleMode).putBoolean("showFutureItems", this.mShowFutureItems);
        } finally {
            edit.apply();
        }
    }

    private void reloadState() {
        checkThread();
        if (this.mSharedPreferences != null) {
            throw new IllegalStateException("Already reloaded");
        }
        SharedPreferences sharedPreferences = this.mContext.getSharedPreferences(getSharedPreferencesName(), 0);
        this.mSharedPreferences = sharedPreferences;
        this.mCurrentPosition = sharedPreferences.getInt("currentPosition", 0);
        this.mShuffleMode = this.mSharedPreferences.getInt("shuffleMode", 0);
        this.mShowFutureItems = this.mSharedPreferences.getBoolean("showFutureItems", true);
    }

    @Override // com.google.android.music.store.PlayQueue
    public boolean clearQueueAfterPosition(int position) {
        checkThread();
        if (LOGV) {
            Log.d("BasePlayQueue", String.format("clearQueueAfterPosition: position=%s", Integer.valueOf(position)));
        }
        DatabaseWrapper beginWriteTxn = this.mStore.beginWriteTxn();
        try {
            try {
                QueueUtils.ItemIdAndOrders itemIdAndOrders = getItemIdAndOrders(beginWriteTxn, position);
                if (LOGV) {
                    long j = itemIdAndOrders.mOrder;
                    StringBuilder sb = new StringBuilder(55);
                    sb.append("clearQueueAfterPosition: itemOrder=");
                    sb.append(j);
                    Log.d("BasePlayQueue", sb.toString());
                }
                String valueOf = String.valueOf("ItemOrder > ");
                String valueOf2 = String.valueOf(Long.toString(itemIdAndOrders.mOrder));
                beginWriteTxn.delete(getQueueTableName(), valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf), null);
                this.mStore.endWriteTxn(beginWriteTxn, true);
                return true;
            } catch (FileNotFoundException e) {
                Log.w("BasePlayQueue", "Failed to find current track", e);
                this.mStore.endWriteTxn(beginWriteTxn, false);
                return false;
            }
        } catch (Throwable th) {
            this.mStore.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void checkThread() {
        MusicUtils.assertNotMainThread();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isQueueContentChangedAfterCopy() {
        return this.mIsQueueContentChangedAfterCopy;
    }

    @Override // com.google.android.music.store.PlayQueue
    public void copyFromPlayQueue(PlayQueue playQueue) {
        if (playQueue instanceof BasePlayQueue) {
            copyQueueSqlTable((BasePlayQueue) playQueue);
            setCurrentPosition(playQueue.getCurrentPosition());
            setShuffleMode(playQueue.getShuffleMode());
            setShowFutureItems(playQueue.getShowFutureItems());
            this.mIsQueueContentChangedAfterCopy = false;
            return;
        }
        throw new IllegalArgumentException("Unsupported copyFromPlayQueue operation");
    }

    @Override // com.google.android.music.store.PlayQueue
    public PlayQueueItem getPlayQueueItem(int position) {
        checkThread();
        return getPlayQueueItemInternal(position);
    }

    private PlayQueueItem getPlayQueueItemInternal(int position) {
        ColumnIndexableCursor columnIndexableCursor;
        ColumnIndexableCursor playQueueCursor = getPlayQueueCursor();
        if (playQueueCursor == null) {
            return null;
        }
        try {
            if (playQueueCursor.moveToPosition(position)) {
                columnIndexableCursor = playQueueCursor;
                try {
                    PlayQueueItem playQueueItem = new PlayQueueItem(position, new ContentIdentifier(playQueueCursor.getLong(0, -1L), ContentIdentifier.Domain.fromDBValue(playQueueCursor.getInt(2, -1))), playQueueCursor.getString(18, (String) null), playQueueCursor.getString(3, (String) null), playQueueCursor.getString(5, (String) null), playQueueCursor.getString(6, (String) null), playQueueCursor.getString(7, (String) null), playQueueCursor.getString(8, (String) null), playQueueCursor.getString(9, (String) null), playQueueCursor.getString(10, (String) null), playQueueCursor.getLong(11, 0L), playQueueCursor.getInt(12, -1) == 1 && playQueueCursor.getInt(13, -1) == 1, playQueueCursor.getLong(1, 0L), playQueueCursor.getInt(4, 0), playQueueCursor.getString(14), playQueueCursor.getInt(15), playQueueCursor.getInt(16), playQueueCursor.getLong(17), getContainerAndUpdatePlayState(position, false), playQueueCursor.getString(19, (String) null), playQueueCursor.getLong(20));
                    IOUtils.safeClose(columnIndexableCursor);
                    return playQueueItem;
                } catch (Throwable th) {
                    th = th;
                    IOUtils.safeClose(columnIndexableCursor);
                    throw th;
                }
            }
            IOUtils.safeClose(playQueueCursor);
            return null;
        } catch (Throwable th2) {
            /* JADX unused: th = th2; */
            columnIndexableCursor = playQueueCursor;
        }
        return null;
    }

    @Override // com.google.android.music.store.PlayQueue
    public int getQueueLength() {
        checkThread();
        return getQueueLengthInternal();
    }

    private int getQueueLengthInternal() {
        ColumnIndexableCursor playQueueCursor = getPlayQueueCursor();
        if (playQueueCursor == null) {
            return 0;
        }
        try {
            return playQueueCursor.getCount();
        } finally {
            IOUtils.safeClose(playQueueCursor);
        }
    }

    @Override // com.google.android.music.store.PlayQueue
    public boolean setCurrentPosition(int position) {
        checkThread();
        if (position == this.mCurrentPosition) {
            return false;
        }
        this.mCurrentPosition = position;
        getContainerAndUpdatePlayState(position, true);
        if (this.mShowFutureItems) {
            saveStateAndNotifyListener(1);
        } else {
            saveStateAndNotifyListener(0);
        }
        return true;
    }

    @Override // com.google.android.music.store.PlayQueue
    public int getShuffleMode() {
        checkThread();
        return this.mShuffleMode;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onRefreshQueue() {
    }

    private ColumnIndexableCursor getPlayQueueCursor() {
        return getQueueCursorInternal(this.PLAY_QUEUE_ITEM_PROJECTION, 0, null, null, null, new CancellationSignal(), true);
    }

    private boolean queue(SongList songList, int containerPlayPosition, int queueMode, int queueState, boolean shuffleList) {
        List<Track> list;
        boolean z;
        PlayQueueAddResult playNext;
        SongList songList2 = songList;
        if (!RecentItemsManager.addRecentlyPlayedItem(this.mContext, songList2)) {
            String valueOf = String.valueOf(songList);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 36);
            sb.append("Unable to add song list to recents: ");
            sb.append(valueOf);
            Log.i("BasePlayQueue", sb.toString());
        }
        List<Track> list2 = null;
        if (!(songList2 instanceof ExternalSongList)) {
            list = null;
        } else {
            boolean z2 = songList2 instanceof TracksSongList;
            if (z2 && (list2 = ((TracksSongList) songList2).getTracks()) != null && LOGV) {
                for (Track track : list2) {
                    Log.d("BasePlayQueue", String.format("queue: nid=%s wentryId=%s ", track.mNautilusId, track.mWentryId));
                }
            }
            if (!songList.isLockerOnly() || z2) {
                songList2 = addToDatabase((ExternalSongList) songList2);
                if (songList2 == null) {
                    return false;
                }
                list = list2;
            } else {
                list = list2;
            }
        }
        if (list != null && list.size() > 0) {
            z = list.get(0).mWentryId != null;
        } else {
            z = false;
        }
        if (songList2.getDomain() == ContentIdentifier.Domain.PODCASTS || z) {
            this.mShuffleMode = 0;
        }
        ContainerDescriptor containerDescriptor = songList2.getContainerDescriptor(this.mContext);
        Cursor songListCursor = getSongListCursor(songList2, this.QUEUE_SONGLIST_PROJECTION);
        boolean z3 = this.mShuffleMode == 1;
        if (queueState == 1) {
            if (queueMode == 0) {
                playNext = play(containerDescriptor, songListCursor, shuffleList, this.mCurrentPosition, containerPlayPosition, z3, false, list);
            } else if (queueMode != 2) {
                StringBuilder sb2 = new StringBuilder(57);
                sb2.append("QueueMode not supported for queue play state: ");
                sb2.append(queueMode);
                throw new IllegalArgumentException(sb2.toString());
            } else {
                playNext = queue(containerDescriptor, songListCursor, queueState, this.mCurrentPosition, z3, list);
            }
        } else if (queueState == 2) {
            if (queueMode == 1) {
                playNext = playNext(containerDescriptor, songListCursor, shuffleList, this.mCurrentPosition);
            } else if (queueMode != 2) {
                StringBuilder sb3 = new StringBuilder(57);
                sb3.append("QueueMode not supported for queue play state: ");
                sb3.append(queueMode);
                throw new IllegalArgumentException(sb3.toString());
            } else {
                playNext = queue(containerDescriptor, songListCursor, queueState, this.mCurrentPosition, z3, list);
            }
        } else {
            StringBuilder sb4 = new StringBuilder(36);
            sb4.append("Unsupported queue state: ");
            sb4.append(queueState);
            throw new IllegalArgumentException(sb4.toString());
        }
        boolean z4 = playNext.getAddedSize() > 0;
        if (z4) {
            int playPosition = playNext.getPlayPosition();
            this.mCurrentPosition = playPosition;
            if (playPosition == -1) {
                this.mCurrentPosition = 0;
            }
            saveStateAndNotifyListener(0);
        }
        return z4 && onAddPlayQueueAdd(playNext, z);
    }

    protected boolean onAddPlayQueueAdd(PlayQueueAddResult result, boolean isWoodStock) {
        return true;
    }

    private SongList addToDatabase(ExternalSongList externalSongList) {
        long[] addToStore = externalSongList.addToStore(this.mContext, false);
        if (addToStore != null && addToStore.length > 0) {
            SelectedSongList selectedSongList = new SelectedSongList(externalSongList.getContainerDescriptor(this.mContext), addToStore);
            selectedSongList.setLockerOnly(externalSongList.isLockerOnly());
            return selectedSongList;
        }
        return null;
    }

    private Cursor getSongListCursor(SongList songList, String[] cols) {
        Uri contentUri = songList.getContentUri(this.mContext);
        if (contentUri == null) {
            return null;
        }
        Uri.Builder buildUpon = contentUri.buildUpon();
        buildUpon.appendQueryParameter("queueInternal", String.valueOf(true));
        if (songList.isLockerOnly()) {
            buildUpon.appendQueryParameter("lockerOnly", String.valueOf(true));
        }
        ColumnIndexableCursor query = MusicUtils.query(this.mContext, buildUpon.build(), cols, null, null, null, songList.getShouldFilter(), songList.mayIncludeExternalContent());
        if (query == null) {
            String valueOf = String.valueOf(contentUri);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 30);
            sb.append("Null cursor when querying uri=");
            sb.append(valueOf);
            Log.w("BasePlayQueue", sb.toString());
        }
        return query;
    }

    @Override // com.google.android.music.store.PlayQueue
    public Cursor getQueueCursor(String[] projectionIn, int filter, String containerType, String containerId, String containerExtId, CancellationSignal cancellationSignal, boolean internalQuery) {
        checkThread();
        return getQueueCursorInternal(projectionIn, filter, containerType, containerId, containerExtId, cancellationSignal, internalQuery);
    }

    private ColumnIndexableCursor getQueueCursorInternal(String[] projectionIn, int filter, String containerType, String containerId, String containerExtId, CancellationSignal cancellationSignal, boolean internalQuery) {
        String str;
        SQLiteQueryBuilder createQueryBuilder = createQueryBuilder();
        StringBuilder sb = new StringBuilder();
        if (MusicContentProvider.isValidInteger(containerType)) {
            String queueContainersType = getQueueContainersType();
            StringBuilder sb2 = new StringBuilder(String.valueOf(queueContainersType).length() + 1 + String.valueOf(containerType).length());
            sb2.append(queueContainersType);
            sb2.append("=");
            sb2.append(containerType);
            MusicContentProvider.appendAndCondition(sb, sb2.toString());
        }
        String queueContainersId = getQueueContainersId();
        if (MusicContentProvider.isValidInteger(containerId)) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(queueContainersId).length() + 1 + String.valueOf(containerId).length());
            sb3.append(queueContainersId);
            sb3.append("=");
            sb3.append(containerId);
            MusicContentProvider.appendAndCondition(sb, sb3.toString());
        } else if (MusicContentProvider.isValidInteger(containerExtId)) {
            String queueContainersExtId = getQueueContainersExtId();
            String quoteStringValue = DbUtils.quoteStringValue(containerExtId);
            StringBuilder sb4 = new StringBuilder(String.valueOf(queueContainersExtId).length() + 1 + String.valueOf(quoteStringValue).length());
            sb4.append(queueContainersExtId);
            sb4.append("=");
            sb4.append(quoteStringValue);
            MusicContentProvider.appendAndCondition(sb, sb4.toString());
        }
        MusicContentProvider.appendMusicFilteringCondition(sb, filter, true, this.mMusicPreferences.isExplicitRestrictedByParentControl());
        if (sb.length() > 0) {
            createQueryBuilder.appendWhere(sb);
        }
        DatabaseWrapper beginRead = getStore().beginRead();
        if (internalQuery || this.mShowFutureItems) {
            str = null;
        } else {
            str = String.valueOf(getCurrentPosition() + 1);
        }
        try {
            ColumnIndexableCursor query = beginRead.query(createQueryBuilder, projectionIn, (String) null, (String[]) null, (String) null, (String) null, getQueueItemOrder(), str, cancellationSignal);
            query.getCount();
            return query;
        } finally {
            getStore().endRead(beginRead);
        }
    }

    private SQLiteQueryBuilder createQueryBuilder() {
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        String queueTableName = getQueueTableName();
        String queueContainerTableName = getQueueContainerTableName();
        String queueItemsContainerId = getQueueItemsContainerId();
        String queueContainersId = getQueueContainersId();
        StringBuilder sb = new StringBuilder(String.valueOf(queueTableName).length() + 46 + String.valueOf(queueContainerTableName).length() + String.valueOf(queueItemsContainerId).length() + String.valueOf(queueContainersId).length());
        sb.append(queueTableName);
        sb.append(" JOIN ");
        sb.append("MUSIC");
        sb.append(" ON ");
        sb.append("MusicId");
        sb.append(" = ");
        sb.append("MUSIC.Id");
        sb.append(" JOIN ");
        sb.append(queueContainerTableName);
        sb.append(" ON ");
        sb.append(queueItemsContainerId);
        sb.append(" = ");
        sb.append(queueContainersId);
        sQLiteQueryBuilder.setTables(sb.toString());
        sQLiteQueryBuilder.setProjectionMap(getQueueCursorProjectionMap());
        return sQLiteQueryBuilder;
    }

    @Override // com.google.android.music.store.PlayQueue
    public Cursor getQueueItemCursor(String[] projectionIn, long id, CancellationSignal cancellationSignal) {
        checkThread();
        SQLiteQueryBuilder createQueryBuilder = createQueryBuilder();
        String queueIdColumnName = getQueueIdColumnName();
        StringBuilder sb = new StringBuilder(String.valueOf(queueIdColumnName).length() + 21);
        sb.append(queueIdColumnName);
        sb.append("=");
        sb.append(id);
        createQueryBuilder.appendWhere(sb.toString());
        DatabaseWrapper beginRead = getStore().beginRead();
        try {
            ColumnIndexableCursor query = beginRead.query(createQueryBuilder, projectionIn, (String) null, (String[]) null, (String) null, (String) null, (String) null, (String) null, cancellationSignal);
            query.getCount();
            return query;
        } finally {
            getStore().endRead(beginRead);
        }
    }

    public void forceRefresh() {
        checkThread();
        onRefreshQueue();
    }

    @Override // com.google.android.music.store.PlayQueue
    public boolean getShowFutureItems() {
        return this.mShowFutureItems;
    }

    @Override // com.google.android.music.store.PlayQueue
    public boolean setShowFutureItems(boolean show) {
        checkThread();
        if (this.mShowFutureItems == show) {
            return false;
        }
        this.mShowFutureItems = show;
        saveState();
        return true;
    }

    @Override // com.google.android.music.store.PlayQueue
    public void registerOnQueueChangedListener(PlayQueue.Listener listener) {
        PlayQueue.Listener listener2 = this.mListener;
        if (listener2 == listener) {
            throw new IllegalStateException("Listener already registered");
        }
        if (listener2 != null) {
            String valueOf = String.valueOf(listener2);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 37);
            sb.append("Another listener already registered: ");
            sb.append(valueOf);
            Log.wtf("BasePlayQueue", sb.toString());
        }
        this.mListener = listener;
    }

    @Override // com.google.android.music.store.PlayQueue
    public void unregisterOnQueueChangedListener(PlayQueue.Listener listener) {
        if (this.mListener != listener) {
            throw new IllegalStateException("Listener not registered");
        }
        this.mListener = null;
    }

    @Override // com.google.android.music.store.PlayQueue
    public void dump(PrintWriter writer) {
        writer.println(String.valueOf(getClass().getSimpleName()).concat(":"));
        String valueOf = String.valueOf(new PlayQueue.PlayQueueState(this.mCurrentPosition, getQueueLengthInternal(), getPlayQueueItemInternal(this.mCurrentPosition), this.mShuffleMode));
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 7);
        sb.append("mState=");
        sb.append(valueOf);
        writer.println(sb.toString());
    }
}
