package com.google.android.music.store;

import android.content.ContentValues;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteStatement;
import android.support.v4.app.NotificationCompat;
import android.support.v4.util.Pair;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.Factory;
import com.google.android.music.Provider;
import com.google.android.music.api.PublicContentProviderConstants;
import com.google.android.music.cloudclient.TrackJson;
import com.google.android.music.download.cache.CacheLocationManager;
import com.google.android.music.firebase.appindex.AppIndex;
import com.google.android.music.store.utils.DatabaseWrapperProvider;
import com.google.android.music.sync.google.model.SyncablePlaylistEntry;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.DbUtils;
import com.google.android.music.utils.IOUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class PlayListDatabaseRepository {
    private final AppIndex appIndex;
    private final CacheLocationManager mCacheLocationManager;
    private final MediaStoreContentProviderRepository mMediaStoreDbRepo;
    private static final String[] FULL_PROJECTION = {"LISTS.Id", "LISTS.MediaStoreId", "LISTS.Name", "LISTS.SourceAccount", "LISTS._sync_version", "LISTS.SourceId", "LISTS._sync_dirty", "LISTS.ListType", "LISTS.ListArtworkLocation", "LISTS.ShareToken", "LISTS.OwnerName", "LISTS.Description", "LISTS.OwnerProfilePhotoUrl", "LISTS.NameSort", "LISTS.EditorArtworkUrl"};
    private static final String[] PLAYLIST_TOMBSTONE_PROJECTION = {"Id", "SourceId", "_sync_version"};
    private static int TOMBSTONE_PROJECTION_INDEX_ID = 0;
    private static int TOMBSTONE_PROJECTION_SOURCE_ID = 1;
    private static int TOMBSTONE_PROJECTION_SOURCE_VERSION = 2;
    private static final String[] MUSIC_TABLE_PROJECTION = {"MUSIC.Id", "MUSIC.LocalCopyType", "MUSIC.SourceAccount", "MUSIC.SourceId"};
    private static final String[] COUNT_COLUMNS = {"count(1)"};

    public PlayListDatabaseRepository(Context context) {
        this(context, Store.getInstance(context).newDatabaseWrapperProvider(), new MediaStoreContentProviderRepository(context), CacheLocationManager.getInstance(context), Factory.getAppIndex(context));
    }

    public static Provider<PlayListDatabaseRepository> newProvider(final Context context) {
        return new Provider<PlayListDatabaseRepository>() { // from class: com.google.android.music.store.PlayListDatabaseRepository.1
            private PlayListDatabaseRepository mPlayListDatabaseRepository;

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.android.music.Provider
            public synchronized PlayListDatabaseRepository get() {
                if (this.mPlayListDatabaseRepository == null) {
                    this.mPlayListDatabaseRepository = new PlayListDatabaseRepository(context);
                }
                return this.mPlayListDatabaseRepository;
            }
        };
    }

    public PlayListDatabaseRepository(Context context, DatabaseWrapperProvider databaseWrapperProvider, MediaStoreContentProviderRepository mediaStoreDbRepo, CacheLocationManager cacheLocationManager, AppIndex appIndex) {
        this.mMediaStoreDbRepo = mediaStoreDbRepo;
        this.mCacheLocationManager = cacheLocationManager;
        this.appIndex = appIndex;
    }

    public SQLiteStatement compilePlayListInsertStatement(DatabaseWrapper db) {
        return db.compileStatement("insert into LISTS ( MediaStoreId, Name, _sync_version, _sync_dirty, SourceAccount, SourceId, ListType, ListArtworkLocation, ShareToken, OwnerName, Description,OwnerProfilePhotoUrl,NameSort,EditorArtworkUrl) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
    }

    public SQLiteStatement compilePlayListUpdateStatement(DatabaseWrapper db) {
        return db.compileStatement("update LISTS set MediaStoreId=?, Name=?, _sync_version=?, _sync_dirty=?, SourceAccount=?, SourceId=?, ListType=?, ListArtworkLocation=?, ShareToken=?, OwnerName=?, Description=?, OwnerProfilePhotoUrl=?, NameSort=?, EditorArtworkUrl=?  where Id=?");
    }

    public SQLiteStatement compilePlaylistDeleteStatement(DatabaseWrapper db) {
        return db.compileStatement("delete from LISTS where SourceAccount=? AND SourceId=?");
    }

    private static void prepareInsertOrFullUpdate(SQLiteStatement statement, PlayList list) {
        statement.clearBindings();
        if (list.getMediaStoreId() == 0) {
            statement.bindNull(1);
        } else {
            statement.bindLong(1, list.getMediaStoreId());
        }
        statement.bindString(2, list.getName() == null ? "" : list.getName());
        statement.bindString(13, list.getName() != null ? list.getName().toLowerCase() : "");
        statement.bindLong(7, list.getType());
        if (list.getArtworkLocation() == null) {
            statement.bindNull(8);
        } else {
            statement.bindString(8, list.getArtworkLocation());
        }
        if (list.getSourceVersion() == null) {
            statement.bindNull(3);
        } else {
            statement.bindString(3, list.getSourceVersion());
        }
        statement.bindLong(4, list.doesNeedSync() ? 1L : 0L);
        statement.bindLong(5, list.getSourceAccount());
        if (list.getSourceId() == null) {
            statement.bindNull(6);
        } else {
            statement.bindString(6, list.getSourceId());
        }
        if (list.getShareToken() == null) {
            statement.bindNull(9);
        } else {
            statement.bindString(9, list.getShareToken());
        }
        if (list.getOwnerName() == null) {
            statement.bindNull(10);
        } else {
            statement.bindString(10, list.getOwnerName());
        }
        if (list.getDescription() == null) {
            statement.bindNull(11);
        } else {
            statement.bindString(11, list.getDescription());
        }
        if (list.getOwnerProfilePhotoUrl() == null) {
            statement.bindNull(12);
        } else {
            statement.bindString(12, list.getOwnerProfilePhotoUrl());
        }
    }

    public PlayList createPlayList(DatabaseWrapper db, String name, String description) {
        return createPlayList(db, name, description, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PlayList createPlayList(DatabaseWrapper db, String name, String description, int type) {
        return createPlayList(db, 0, name, description, null, type, null, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PlayList createPlayList(DatabaseWrapper db, int sourceAccount, String name, String description, String ownerName, int type, String shareToken, String artUrl, String ownerProfilePhotoUrl, String editorArtworkUrl) {
        SQLiteStatement compilePlayListInsertStatement = null;
        PlayList playList = new PlayList();
        playList.setSourceAccount(sourceAccount);
        playList.setName(name);
        playList.setDescription(description);
        playList.setOwnerName(ownerName);
        try {
            if (type != 0 && type != 1) {
                if (type == 10 || type == 80 || type == 50 || type == 51) {
                    playList.setNeedsSync(false);
                    playList.setType(type);
                    playList.setShareToken(shareToken);
                    playList.setArtworkLocation(artUrl);
                    playList.setOwnerProfilePhotoUrl(ownerProfilePhotoUrl);
                    playList.setEditorArtworkUrl(editorArtworkUrl);
                    compilePlayListInsertStatement = compilePlayListInsertStatement(db);
                    insertList(compilePlayListInsertStatement, playList);
                    return playList;
                } else if (type == 70) {
                    throw new IllegalArgumentException("Shared with me playlists are not persisted");
                } else {
                    if (type != 71) {
                        StringBuilder sb = new StringBuilder(45);
                        sb.append("Unrecognized playlist type value: ");
                        sb.append(type);
                        throw new IllegalArgumentException(sb.toString());
                    }
                }
            }
            insertList(compilePlayListInsertStatement, playList);
            return playList;
        } finally {
            compilePlayListInsertStatement.close();
        }
        /* unreachable JADX tail:
        playList.setNeedsSync(true);
        playList.setType(type);
        playList.setShareToken(shareToken);
        playList.setArtworkLocation(artUrl);
        playList.setOwnerProfilePhotoUrl(ownerProfilePhotoUrl);
        playList.setEditorArtworkUrl(editorArtworkUrl);
        compilePlayListInsertStatement = compilePlayListInsertStatement(db);
        */
    }

    public long insertList(SQLiteStatement insertStatement, PlayList list) {
        if (list.getId() != 0) {
            throw new IllegalStateException("Playlist has a local id.  Forgot to call reset()?");
        }
        prepareInsertOrFullUpdate(insertStatement, list);
        try {
            list.setId(insertStatement.executeInsert());
            this.appIndex.indexPlaylist(list.getId());
            return list.getId();
        } catch (SQLiteConstraintException e) {
            String name = list.getName();
            String shareToken = list.getShareToken();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 49 + String.valueOf(shareToken).length());
            sb.append("Failed to insert into LISTS. Name: ");
            sb.append(name);
            sb.append(", ShareToken: ");
            sb.append(shareToken);
            Log.e("PlayList", sb.toString());
            return -1L;
        }
    }

    public void update(SQLiteStatement updateStatement, PlayList list) {
        if (list.getId() == 0) {
            throw new IllegalStateException("Cannot update object that has not been created");
        }
        prepareInsertOrFullUpdate(updateStatement, list);
        updateStatement.bindLong(15, list.getId());
        updateStatement.execute();
        this.appIndex.indexPlaylist(list.getId());
    }

    public void deleteBySourceInfo(SQLiteStatement deleteStatement, int sourceAccount, String sourceId, long localId) {
        deleteStatement.clearBindings();
        deleteStatement.bindLong(1, sourceAccount);
        deleteStatement.bindString(2, sourceId);
        deleteStatement.execute();
        if (localId > -1) {
            this.appIndex.deletePlaylist(localId);
        }
    }

    public int deleteById(DatabaseWrapper db, long localListId) {
        this.appIndex.deletePlaylist(localListId);
        return db.delete("LISTS", "Id=?", new String[]{String.valueOf(localListId)});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean delete(DatabaseWrapper db, boolean sync, boolean deleteItems, PlayList list) {
        if (list.getId() == 0) {
            throw new IllegalStateException("Cannot delete object that was not loaded or created");
        }
        this.appIndex.deletePlaylist(list.getId());
        int deleteById = deleteById(db, list.getId());
        boolean z = deleteById > 0;
        if (deleteById > 1) {
            Log.wtf("PlayList", "Deleted multiple objects");
        }
        if (sync && z) {
            list.createTombstoneIfNeeded(db, "LIST_TOMBSTONES");
        }
        if (deleteItems && z) {
            db.delete("LISTITEMS", "ListId=?", new String[]{String.valueOf(list.getId())});
        }
        return z;
    }

    public PlayList populateFromFullProjectionCursor(Cursor c, PlayList playList) {
        if (playList == null) {
            playList = new PlayList();
        }
        playList.setId(c.getLong(0));
        playList.setName(c.getString(2));
        playList.setType(c.getInt(7));
        if (c.isNull(8)) {
            playList.setArtworkLocation(null);
        } else {
            playList.setArtworkLocation(c.getString(8));
        }
        if (c.isNull(1)) {
            playList.setMediaStoreId(0L);
        } else {
            playList.setMediaStoreId(c.getLong(1));
        }
        if (c.isNull(3)) {
            playList.setSourceAccount(0);
        } else {
            playList.setSourceAccount(c.getInt(3));
        }
        playList.setSourceVersion(c.getString(4));
        playList.setSourceId(c.getString(5));
        playList.setNeedsSync(c.getInt(6) == 1);
        if (c.isNull(9)) {
            playList.setShareToken(null);
        } else {
            playList.setShareToken(c.getString(9));
        }
        if (c.isNull(10)) {
            playList.setOwnerName(null);
        } else {
            playList.setOwnerName(c.getString(10));
        }
        if (c.isNull(11)) {
            playList.setDescription(null);
        } else {
            playList.setDescription(c.getString(11));
        }
        if (c.isNull(12)) {
            playList.setOwnerProfilePhotoUrl(null);
        } else {
            playList.setOwnerProfilePhotoUrl(c.getString(12));
        }
        if (c.isNull(14)) {
            playList.setEditorArtworkUrl(null);
        } else {
            playList.setEditorArtworkUrl(c.getString(14));
        }
        return playList;
    }

    public PlayList populateFromTombstoneProjectionCursor(Cursor c) {
        PlayList playList = new PlayList();
        playList.setId(c.getLong(TOMBSTONE_PROJECTION_INDEX_ID));
        if (!c.isNull(TOMBSTONE_PROJECTION_SOURCE_ID)) {
            playList.setSourceId(c.getString(TOMBSTONE_PROJECTION_SOURCE_ID));
        }
        if (!c.isNull(TOMBSTONE_PROJECTION_SOURCE_VERSION)) {
            playList.setSourceVersion(c.getString(TOMBSTONE_PROJECTION_SOURCE_VERSION));
        }
        return playList;
    }

    public PlayList readPlayList(DatabaseWrapper db, String sourceAccount, String sourceId, PlayList playList) {
        ColumnIndexableCursor query = db.query("LISTS", FULL_PROJECTION, "SourceAccount=? AND SourceId=?", new String[]{sourceAccount, sourceId}, (String) null, (String) null, (String) null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    return populateFromFullProjectionCursor(query, playList);
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }
        return null;
    }

    public PlayList readPlayList(DatabaseWrapper db, String shareToken, PlayList playList) {
        ColumnIndexableCursor query = db.query("LISTS", FULL_PROJECTION, "ShareToken=?", new String[]{shareToken}, (String) null, (String) null, (String) null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    return populateFromFullProjectionCursor(query, playList);
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }
        return null;
    }

    public PlayList readPlayList(Context context, long playlistId, PlayList playList) {
        Store store = Store.getInstance(context);
        DatabaseWrapper beginRead = store.beginRead();
        try {
            return readPlayList(beginRead, playlistId, playList);
        } finally {
            store.endRead(beginRead);
        }
    }

    public PlayList readPlayList(DatabaseWrapper db, long playlistId, PlayList playList) {
        ColumnIndexableCursor query = db.query("LISTS", FULL_PROJECTION, "Id=?", new String[]{String.valueOf(playlistId)}, (String) null, (String) null, (String) null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    return populateFromFullProjectionCursor(query, playList);
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean modify(DatabaseWrapper db, long playlistId, String newName, String newDescription) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(PublicContentProviderConstants.Account.NAME_COLUMN, newName);
        contentValues.put("Description", newDescription);
        contentValues.put("NameSort", newName.toLowerCase());
        contentValues.put("_sync_dirty", (Integer) 1);
        return db.update("LISTS", contentValues, "Id=?", new String[]{String.valueOf(playlistId)}) > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void disconnectFromMediaStore(DatabaseWrapper db, long playlistId) {
        ContentValues contentValues = new ContentValues(1);
        contentValues.putNull("MediaStoreId");
        contentValues.putNull("SourceId");
        contentValues.put("_sync_dirty", (Integer) 1);
        db.update("LISTS", contentValues, "Id=? AND MediaStoreId NOT NULL", new String[]{String.valueOf(playlistId)});
    }

    private Collection<Long> getMediaStorePlaylistIds(DatabaseWrapper db) {
        ArrayList arrayList = new ArrayList();
        ColumnIndexableCursor query = db.query("LISTS", new String[]{"Id"}, "MediaStoreId NOT NULL", (String[]) null, (String) null, (String) null, (String) null);
        if (query != null) {
            while (query.moveToNext()) {
                try {
                    arrayList.add(Long.valueOf(query.getLong(0)));
                } finally {
                    IOUtils.safeClose(query);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int deleteAllMediaStorePlaylists(Context context) {
        Store store = Store.getInstance(context);
        DatabaseWrapper beginRead = store.beginRead();
        try {
            Collection<Long> mediaStorePlaylistIds = getMediaStorePlaylistIds(beginRead);
            store.endRead(beginRead);
            return deletePlaylistsAndItems(context, mediaStorePlaylistIds);
        } catch (Throwable th) {
            store.endRead(beginRead);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int deleteSyncedPlaylists(DatabaseWrapper db) {
        ArrayList arrayList = new ArrayList();
        ColumnIndexableCursor query = db.query("LISTS", new String[]{"Id"}, "SourceAccount != 0", (String[]) null, (String) null, (String) null, (String) null);
        if (query != null) {
            while (query.moveToNext()) {
                try {
                    arrayList.add(Long.valueOf(query.getLong(0)));
                } catch (Throwable th) {
                    IOUtils.safeClose(query);
                    throw th;
                }
            }
        }
        IOUtils.safeClose(query);
        copySideloadedPlaylistItems(db, arrayList);
        return deletePlaylistsAndItems(db, arrayList);
    }

    private void copySideloadedPlaylistItems(DatabaseWrapper db, Collection<Long> ids) {
        for (Long l : ids) {
            long longValue = l.longValue();
            String[] strArr = MUSIC_TABLE_PROJECTION;
            String valueOf = String.valueOf("ListId=? AND MUSIC.SourceAccount=");
            String valueOf2 = String.valueOf(MusicFile.MEDIA_STORE_SOURCE_ACCOUNT_AS_STRING);
            ColumnIndexableCursor query = db.query("LISTITEMS JOIN MUSIC ON (LISTITEMS.MusicId=MUSIC.Id) ", strArr, valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf), new String[]{String.valueOf(longValue)}, (String) null, (String) null, "ServerOrder, ClientPosition");
            if (query != null) {
                try {
                    if (query.getCount() > 0) {
                        appendItems(db, createPlayList(db, readPlayList(db, longValue, (PlayList) null).getName(), null).getId(), query, true, null, false, false);
                    }
                } finally {
                    IOUtils.safeClose(query);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int deletePlaylistsAndItems(Context context, Collection<Long> playlistIds) {
        int i;
        if (playlistIds.isEmpty()) {
            i = 0;
        } else {
            Store store = Store.getInstance(context);
            DatabaseWrapper beginWriteTxn = store.beginWriteTxn();
            try {
                i = deletePlaylistsAndItems(beginWriteTxn, playlistIds);
                store.endWriteTxn(beginWriteTxn, true);
            } catch (Throwable th) {
                store.endWriteTxn(beginWriteTxn, false);
                throw th;
            }
        }
        if (i > 0) {
            context.getContentResolver().notifyChange(MusicContent.CONTENT_URI, (ContentObserver) null, false);
        }
        return i;
    }

    private int deletePlaylistsAndItems(DatabaseWrapper db, Collection<Long> playlistIds) {
        if (playlistIds.isEmpty()) {
            return 0;
        }
        StringBuffer stringBuffer = new StringBuffer(playlistIds.size() * 6);
        stringBuffer.append("Id");
        DbUtils.appendIN(stringBuffer, playlistIds);
        int delete = db.delete("LISTS", stringBuffer.toString(), null);
        if (delete > 0) {
            stringBuffer.setLength(0);
            stringBuffer.append("ListId");
            DbUtils.appendIN(stringBuffer, playlistIds);
            db.delete("LISTITEMS", stringBuffer.toString(), null);
        }
        return delete;
    }

    public Cursor getPlaylistsToSync(DatabaseWrapper db) {
        String[] strArr = FULL_PROJECTION;
        String str = MusicFile.MEDIA_STORE_SOURCE_ACCOUNT_AS_STRING;
        String str2 = MusicFile.MEDIA_STORE_SOURCE_ACCOUNT_AS_STRING;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 170 + String.valueOf(str2).length());
        sb.append("_sync_dirty=1 AND (SourceAccount<>");
        sb.append(str);
        sb.append(" OR EXISTS(SELECT 1 FROM ");
        sb.append("LISTITEMS");
        sb.append(" JOIN MUSIC ON (LISTITEMS.MusicId=MUSIC.Id) ");
        sb.append(" WHERE ");
        sb.append("ListId");
        sb.append("=");
        sb.append("LISTS.Id");
        sb.append(" AND ");
        sb.append("MUSIC.SourceAccount");
        sb.append("<>");
        sb.append(str2);
        sb.append(" LIMIT 1))");
        return db.query("LISTS", strArr, sb.toString(), (String[]) null, (String) null, (String) null, (String) null);
    }

    public Cursor getPlaylistTombstones(DatabaseWrapper db) {
        return db.query("LIST_TOMBSTONES", PLAYLIST_TOMBSTONE_PROJECTION, (String) null, (String[]) null, (String) null, (String) null, (String) null);
    }

    private Pair<String, Integer> getLastItemPosition(DatabaseWrapper db, long playlistId) {
        String string;
        int i;
        ColumnIndexableCursor query = db.query("LISTITEMS", Item.ORDER_PROJECTION, "ListId=?", new String[]{String.valueOf(playlistId)}, (String) null, (String) null, "ServerOrder DESC, ClientPosition DESC", TrackJson.MEDIA_TYPE_TRACK);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    string = query.getString(Item.ORDER_PROJECTION_INDEX_SERVER);
                    i = query.getInt(Item.ORDER_PROJECTION_INDEX_CLIENT);
                    IOUtils.safeClose(query);
                    return new Pair<>(string, Integer.valueOf(i));
                }
            } catch (Throwable th) {
                IOUtils.safeClose(query);
                throw th;
            }
        }
        string = "";
        i = RecyclerView.UNDEFINED_DURATION;
        IOUtils.safeClose(query);
        return new Pair<>(string, Integer.valueOf(i));
    }

    private Pair<String, Integer> getFirstItemPosition(DatabaseWrapper db, long playlistId) {
        String string;
        int i;
        ColumnIndexableCursor query = db.query("LISTITEMS", Item.ORDER_PROJECTION, "ListId=?", new String[]{String.valueOf(playlistId)}, (String) null, (String) null, "ServerOrder, ClientPosition", TrackJson.MEDIA_TYPE_TRACK);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    string = query.getString(Item.ORDER_PROJECTION_INDEX_SERVER);
                    i = query.getInt(Item.ORDER_PROJECTION_INDEX_CLIENT);
                    IOUtils.safeClose(query);
                    return new Pair<>(string, Integer.valueOf(i));
                }
            } catch (Throwable th) {
                IOUtils.safeClose(query);
                throw th;
            }
        }
        string = "";
        i = RecyclerView.UNDEFINED_DURATION;
        IOUtils.safeClose(query);
        return new Pair<>(string, Integer.valueOf(i));
    }

    private Pair<String, Integer> getItemPosition(DatabaseWrapper db, long playlistId, long itemId) {
        ColumnIndexableCursor query = db.query("LISTITEMS", Item.ORDER_PROJECTION, "ListId=? AND Id=?", new String[]{String.valueOf(playlistId), String.valueOf(itemId)}, (String) null, (String) null, (String) null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    return new Pair<>(query.getString(Item.ORDER_PROJECTION_INDEX_SERVER), Integer.valueOf(query.getInt(Item.ORDER_PROJECTION_INDEX_CLIENT)));
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }
        StringBuilder sb = new StringBuilder(71);
        sb.append("Item ");
        sb.append(itemId);
        sb.append(" is not found in playlist ");
        sb.append(playlistId);
        throw new RuntimeException(sb.toString());
    }

    private int getNextClientPosition(DatabaseWrapper db, long playlistId, String serverPosition, int clientPosition) {
        ColumnIndexableCursor query = db.query("LISTITEMS", new String[]{"ClientPosition"}, "ListId=? AND ServerOrder=? AND ClientPosition>?", new String[]{String.valueOf(playlistId), serverPosition, String.valueOf(clientPosition)}, (String) null, (String) null, "ClientPosition", TrackJson.MEDIA_TYPE_TRACK);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    return query.getInt(0);
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }
        return RecyclerView.UNDEFINED_DURATION;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long appendItem(DatabaseWrapper db, long playlistId, long musicId, boolean canResetPositions, int dupeAction) {
        if (getItemCount(db, playlistId) >= 1000) {
            return -2147483648L;
        }
        if (dupeAction != 1 && isDuplicateItem(db, playlistId, musicId)) {
            return dupeAction == 0 ? 2147483647L : 0L;
        }
        Item item = new Item();
        item.setMusicId(musicId);
        item.setListId(playlistId);
        item.setNeedsSync(true);
        try {
            MusicFile summaryMusicFile = MusicFile.getSummaryMusicFile(db, musicId);
            item.setSourceAccount(summaryMusicFile.getSourceAccount());
            if (summaryMusicFile.getLocalCopyType() == 300) {
                setUuidAndRelativeFilePath(item, summaryMusicFile.getSourceId());
            }
            int i = 0;
            Pair<String, Integer> lastItemPosition = getLastItemPosition(db, playlistId);
            item.setServerPosition(lastItemPosition.first);
            if (lastItemPosition.second.intValue() > Integer.MIN_VALUE && (i = lastItemPosition.second.intValue() + 131072) <= lastItemPosition.second.intValue()) {
                if (canResetPositions) {
                    resetClientPositions(db, playlistId, lastItemPosition.first);
                    return appendItem(db, playlistId, musicId, false, dupeAction);
                }
                StringBuilder sb = new StringBuilder(54);
                sb.append("Failed to append item to playlist ");
                sb.append(playlistId);
                throw new RuntimeException(sb.toString());
            }
            item.setClientPosition(i);
            SQLiteStatement compileItemInsertStatement = Item.compileItemInsertStatement(db);
            try {
                long insertItem = item.insertItem(compileItemInsertStatement);
                this.appIndex.indexPlaylist(playlistId);
                return insertItem;
            } finally {
                IOUtils.safeClose(compileItemInsertStatement);
            }
        } catch (DataNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    private void setUuidAndRelativeFilePath(Item item, String sourceId) {
        String absolutePathForMediaStoreId = this.mMediaStoreDbRepo.getAbsolutePathForMediaStoreId(sourceId);
        if (TextUtils.isEmpty(absolutePathForMediaStoreId)) {
            String valueOf = String.valueOf(sourceId);
            Log.wtf("PlayList", valueOf.length() != 0 ? "Unable to find absolute path for sourceId=".concat(valueOf) : new String("Unable to find absolute path for sourceId="), new Throwable());
            item.setLocationEmulated(true);
        } else if (this.mCacheLocationManager.isFilePathEmulated(absolutePathForMediaStoreId)) {
            item.setLocationEmulated(true);
        } else {
            CacheLocationManager.UuidAndRelativePath uuidAndRelativeFilePath = getUuidAndRelativeFilePath(absolutePathForMediaStoreId);
            if (uuidAndRelativeFilePath == null) {
                String valueOf2 = String.valueOf(absolutePathForMediaStoreId);
                Log.wtf("PlayList", valueOf2.length() != 0 ? "Unable to find uuid/path for ".concat(valueOf2) : new String("Unable to find uuid/path for "), new Throwable());
                item.setLocationEmulated(true);
                return;
            }
            item.setSideloadedVolumeUuid(uuidAndRelativeFilePath.getUuid().toString());
            item.setSideloadedFileLocation(uuidAndRelativeFilePath.getRelativePath());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int appendAlbum(DatabaseWrapper db, long playlistId, long albumId, int dupeAction) {
        ColumnIndexableCursor query = db.query("MUSIC", MUSIC_TABLE_PROJECTION, "MUSIC.AlbumId=?", new String[]{Long.toString(albumId)}, "SongId", (String) null, "DiscNumber, TrackNumber, CanonicalName");
        try {
            return appendItems(db, playlistId, query, Integer.MAX_VALUE, true, null, false, true, true, 0L, dupeAction);
        } finally {
            IOUtils.safeClose(query);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int appendArtist(DatabaseWrapper db, long playlistId, long artistId, int dupeAction) {
        String l = Long.toString(artistId);
        ColumnIndexableCursor query = db.query("MUSIC", MUSIC_TABLE_PROJECTION, "AlbumArtistId=? OR ArtistId=?", new String[]{l, l}, "SongId", (String) null, "CanonicalName");
        try {
            return appendItems(db, playlistId, query, Integer.MAX_VALUE, true, null, false, true, true, 0L, dupeAction);
        } finally {
            IOUtils.safeClose(query);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int appendGenre(DatabaseWrapper db, long playlistId, long genreId, int dupeAction) {
        ColumnIndexableCursor query = db.query("MUSIC", MUSIC_TABLE_PROJECTION, "GenreId=?", new String[]{Long.toString(genreId)}, "SongId", (String) null, "CanonicalName");
        try {
            return appendItems(db, playlistId, query, Integer.MAX_VALUE, true, null, false, true, true, 0L, dupeAction);
        } finally {
            IOUtils.safeClose(query);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int appendGenre(DatabaseWrapper db, long playlistId, long genreId, long albumId, int dupeAction) {
        ColumnIndexableCursor query = db.query("MUSIC", MUSIC_TABLE_PROJECTION, "GenreId=? AND AlbumId=?", new String[]{Long.toString(genreId), Long.toString(albumId)}, "SongId", (String) null, "DiscNumber, TrackNumber, CanonicalName");
        try {
            return appendItems(db, playlistId, query, Integer.MAX_VALUE, true, null, false, true, true, 0L, dupeAction);
        } finally {
            IOUtils.safeClose(query);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int appendPlaylist(DatabaseWrapper db, long playlistId, long sourcePlaylistId, int dupeAction) {
        ColumnIndexableCursor query = db.query("LISTITEMS JOIN MUSIC ON (LISTITEMS.MusicId=MUSIC.Id) ", MUSIC_TABLE_PROJECTION, "ListId=?", new String[]{String.valueOf(sourcePlaylistId)}, (String) null, (String) null, "ServerOrder, ClientPosition");
        try {
            return appendItems(db, playlistId, query, Integer.MAX_VALUE, true, null, false, true, true, 0L, dupeAction);
        } finally {
            IOUtils.safeClose(query);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int appendItems(DatabaseWrapper db, long playlistId, Cursor musicCursor, boolean canResetPositions, Integer sourceAccount, boolean yieldIfCongested, boolean allOrNone) {
        return appendItems(db, playlistId, musicCursor, Integer.MAX_VALUE, canResetPositions, sourceAccount, yieldIfCongested, allOrNone, true, 0L, 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int appendItems(DatabaseWrapper db, long playlistId, Cursor musicCursor, int maxToAdd, boolean canResetPositions, Integer sourceAccount, boolean yieldIfCongested, boolean allOrNone, boolean sync, long playGroupId, int dupeAction) {
        int i;
        int i2;
        SQLiteStatement sQLiteStatement = null;
        int i3;
        long j;
        Item item;
        int i4;
        int i5;
        SQLiteStatement sQLiteStatement2;
        Item item2 = null;
        int i6;
        int i7 = 0;
        if (musicCursor == null) {
            return 0;
        }
        int i8 = 1;
        int count = (musicCursor.getCount() - musicCursor.getPosition()) - 1;
        int i9 = maxToAdd;
        if (count <= i9) {
            i9 = count;
        }
        if (i9 < 1) {
            return 0;
        }
        int itemCount = 1000 - getItemCount(db, playlistId);
        if (itemCount >= i9) {
            i = i9;
        } else if (allOrNone || itemCount == 0) {
            return RecyclerView.UNDEFINED_DURATION;
        } else {
            i = itemCount;
        }
        Pair<String, Integer> lastItemPosition = getLastItemPosition(db, playlistId);
        String str = lastItemPosition.first;
        int intValue = lastItemPosition.second.intValue();
        if (intValue > 0 && (Integer.MAX_VALUE - intValue) / 131072 < i - 1) {
            if (canResetPositions) {
                resetClientPositions(db, playlistId, str);
                return appendItems(db, playlistId, musicCursor, i, false, sourceAccount, yieldIfCongested, allOrNone, sync, playGroupId, dupeAction);
            }
            StringBuilder sb = new StringBuilder(64);
            sb.append("Failed to add ");
            sb.append(i);
            sb.append(" items to playlist ");
            sb.append(playlistId);
            throw new RuntimeException(sb.toString());
        }
        if (dupeAction != 0) {
            i2 = dupeAction;
        } else if (hasDuplicateItem(db, playlistId, musicCursor)) {
            return Integer.MAX_VALUE;
        } else {
            i2 = 1;
        }
        SQLiteStatement compileItemInsertStatement = Item.compileItemInsertStatement(db);
        int i10 = intValue + 131072;
        try {
            Item item3 = new Item();
            int i11 = i10;
            int i12 = 0;
            while (true) {
                if (!musicCursor.moveToNext()) {
                    sQLiteStatement = compileItemInsertStatement;
                    i3 = i12;
                    break;
                }
                long j2 = musicCursor.getLong(i7);
                try {
                    if (i2 == 2) {
                        j = j2;
                        item = item3;
                        i4 = i11;
                        i5 = i2;
                        sQLiteStatement2 = compileItemInsertStatement;
                        try {
                            if (isDuplicateItem(db, playlistId, j)) {
                                item3 = item;
                                i11 = i4;
                                compileItemInsertStatement = sQLiteStatement2;
                                i2 = i5;
                                i7 = 0;
                            }
                        } catch (Throwable th) {
                            th = th;
                            sQLiteStatement = sQLiteStatement2;
                            IOUtils.safeClose(sQLiteStatement);
                            throw th;
                        }
                    } else {
                        j = j2;
                        item = item3;
                        i4 = i11;
                        i5 = i2;
                        sQLiteStatement2 = compileItemInsertStatement;
                    }
                    item2.insertItem(sQLiteStatement);
                    int i13 = i4 + 131072;
                    i3 = i12 + 1;
                    if (i3 >= i) {
                        break;
                    }
                    if (!yieldIfCongested || i3 % NotificationCompat.FLAG_GROUP_SUMMARY != 0) {
                        i6 = i;
                    } else {
                        i6 = i;
                        db.yieldIfContendedSafely(200L);
                    }
                    i = i6;
                    compileItemInsertStatement = sQLiteStatement;
                    item3 = item2;
                    i11 = i13;
                    i12 = i3;
                    i2 = i5;
                    i7 = 0;
                    i8 = 1;
                } catch (Throwable th) {
                    IOUtils.safeClose(sQLiteStatement);
                    throw th;
                }
                int i14 = musicCursor.getInt(i8);
                item.reset();
                item2 = item;
                item2.setMusicId(j);
                item2.setListId(playlistId);
                item2.setServerPosition(str);
                item2.setClientPosition(i4);
                item2.setPlayGroupId(playGroupId);
                item2.setNeedsSync(sync);
                item2.setSourceAccount(musicCursor.getInt(2));
                if (i14 == 300) {
                    setUuidAndRelativeFilePath(item2, musicCursor.getString(3));
                }
                sQLiteStatement = sQLiteStatement2;
            }
            IOUtils.safeClose(sQLiteStatement);
            return i3;
        } catch (Throwable th) {
            sQLiteStatement = compileItemInsertStatement;
        }
        throw new AssertionError("Unreachable");
    }

    private CacheLocationManager.UuidAndRelativePath getUuidAndRelativeFilePath(String absolutePath) {
        if (!TextUtils.isEmpty(absolutePath)) {
            return this.mCacheLocationManager.getUuidAndRelativePath(absolutePath);
        }
        return null;
    }

    private boolean hasDuplicateItem(DatabaseWrapper db, long playlistId, Cursor c) {
        boolean z;
        int position = c.getPosition();
        while (true) {
            z = false;
            if (!c.moveToNext()) {
                break;
            } else if (isDuplicateItem(db, playlistId, c.getLong(0))) {
                z = true;
                break;
            }
        }
        c.moveToPosition(position);
        return z;
    }

    private boolean isDuplicateItem(DatabaseWrapper db, long playlistId, long musicId) {
        StringBuilder sb = new StringBuilder(String.valueOf("SELECT SongId FROM MUSIC as m3 WHERE m3.Id=?").length() + 67);
        sb.append("SELECT 1 FROM MUSIC AS m2 WHERE m2.SongId = (");
        sb.append("SELECT SongId FROM MUSIC as m3 WHERE m3.Id=?");
        sb.append(") AND m2.");
        sb.append("Id");
        sb.append("=m1.");
        sb.append("MusicId");
        String sb2 = sb.toString();
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            StringBuilder sb3 = new StringBuilder(String.valueOf(sb2).length() + 27);
            sb3.append(" m1.ListId=? AND EXISTS  (");
            sb3.append(sb2);
            sb3.append(")");
            columnIndexableCursor = db.query("LISTITEMS AS m1 ", (String[]) null, sb3.toString(), new String[]{String.valueOf(playlistId), String.valueOf(musicId)}, (String) null, (String) null, (String) null);
            if (columnIndexableCursor != null) {
                if (columnIndexableCursor.getCount() > 0) {
                    return true;
                }
            }
            return false;
        } finally {
            IOUtils.safeClose(columnIndexableCursor);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void appendItemsToTransientPlaylist(DatabaseWrapper db, long playlistId, int firstPosition, int sourceAccount, List<Long> musicIds) {
        SQLiteStatement compileItemInsertStatement = Item.compileItemInsertStatement(db);
        try {
            Item item = new Item();
            for (Long l : musicIds) {
                long longValue = l.longValue();
                item.reset();
                item.setSourceAccount(sourceAccount);
                item.setMusicId(longValue);
                item.setListId(playlistId);
                item.setClientPosition(firstPosition);
                item.setNeedsSync(false);
                item.insertItem(compileItemInsertStatement);
                firstPosition++;
            }
        } finally {
            IOUtils.safeClose(compileItemInsertStatement);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean appendItemsToSharedPlaylist(DatabaseWrapper db, long playlistId, int firstPosition, int sourceAccount, List<Long> musicIds, List<SyncablePlaylistEntry> entries) {
        SQLiteStatement compileItemInsertStatement = Item.compileItemInsertStatement(db);
        if (musicIds != null && entries != null) {
            try {
                if (musicIds.size() == entries.size()) {
                    Item item = new Item();
                    int i = firstPosition;
                    int i2 = 0;
                    boolean z = false;
                    while (i2 < musicIds.size()) {
                        long longValue = musicIds.get(i2).longValue();
                        item.reset();
                        item.setSourceAccount(sourceAccount);
                        item.setMusicId(longValue);
                        item.setListId(playlistId);
                        item.setClientPosition(i);
                        item.setServerPosition(entries.get(i2).mAbsolutePosition);
                        item.setNeedsSync(false);
                        item.mSourceVersion = String.valueOf(System.currentTimeMillis() * 1000);
                        item.insertItem(compileItemInsertStatement);
                        i++;
                        i2++;
                        z = true;
                    }
                    return z;
                }
            } finally {
                IOUtils.safeClose(compileItemInsertStatement);
            }
        }
        Log.w("PlayList", "Invalid collections musicIds and entries");
        return false;
    }

    int getItemCount(DatabaseWrapper db, long playlistId) {
        int i = 0;
        ColumnIndexableCursor query = db.query("LISTITEMS", COUNT_COLUMNS, "ListId=?", new String[]{Long.toString(playlistId)}, (String) null, (String) null, (String) null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    i = query.getInt(0);
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean moveItemToTop(DatabaseWrapper db, long playlistId, long itemId, boolean canResetPositions, boolean sync) {
        Pair<String, Integer> firstItemPosition = getFirstItemPosition(db, playlistId);
        String str = firstItemPosition.first;
        int intValue = firstItemPosition.second.intValue();
        int i = intValue != Integer.MIN_VALUE ? intValue - 131072 : 0;
        if (i >= intValue || i == Integer.MIN_VALUE) {
            resetClientPositions(db, playlistId, str);
            if (canResetPositions) {
                return moveItemToTop(db, playlistId, itemId, false, sync);
            }
            StringBuilder sb = new StringBuilder(52);
            sb.append("Failed to move item in playlist ");
            sb.append(playlistId);
            throw new RuntimeException(sb.toString());
        }
        setItemPosition(db, playlistId, itemId, str, i, sync);
        return true;
    }

    private void setItemPosition(DatabaseWrapper db, long playlistId, long itemId, String serverPosition, int clientPosition, boolean sync) {
        ContentValues contentValues = new ContentValues();
        if (serverPosition == null) {
            contentValues.putNull("ServerOrder");
        } else {
            contentValues.put("ServerOrder", serverPosition);
        }
        contentValues.put("ClientPosition", Integer.valueOf(clientPosition));
        if (sync) {
            contentValues.put("_sync_dirty", (Integer) 1);
        }
        db.update("LISTITEMS", contentValues, "ListId=? AND Id=?", new String[]{String.valueOf(playlistId), String.valueOf(itemId)});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean moveItem(DatabaseWrapper db, long playlistId, long itemId, long desiredPreviousItemId, boolean canResetPositions, boolean sync) {
        Pair<String, Integer> itemPosition = getItemPosition(db, playlistId, desiredPreviousItemId);
        String str = itemPosition.first;
        int intValue = itemPosition.second.intValue();
        int nextClientPosition = getNextClientPosition(db, playlistId, str, intValue);
        if (nextClientPosition == Integer.MIN_VALUE) {
            int i = intValue + 131072;
            if (i > intValue) {
                setItemPosition(db, playlistId, itemId, str, i, sync);
                return true;
            } else if (canResetPositions) {
                resetClientPositions(db, playlistId, str);
                return moveItem(db, playlistId, itemId, desiredPreviousItemId, false, sync);
            } else {
                StringBuilder sb = new StringBuilder(52);
                sb.append("Failed to move item in playlist ");
                sb.append(playlistId);
                throw new RuntimeException(sb.toString());
            }
        }
        int i2 = nextClientPosition - intValue;
        if (i2 > 1) {
            int i3 = intValue + (i2 / 2);
            if (i3 <= intValue || i3 >= nextClientPosition) {
                String valueOf = String.valueOf(itemPosition);
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 68);
                sb2.append("Error in calculating playlist item position.");
                sb2.append(valueOf);
                sb2.append("/");
                sb2.append(i3);
                sb2.append("/");
                sb2.append(nextClientPosition);
                throw new RuntimeException(sb2.toString());
            }
            setItemPosition(db, playlistId, itemId, str, i3, sync);
            return true;
        } else if (!canResetPositions) {
            StringBuilder sb3 = new StringBuilder(52);
            sb3.append("Failed to move item in playlist ");
            sb3.append(playlistId);
            throw new RuntimeException(sb3.toString());
        } else {
            resetPositions(db, playlistId, str, intValue, false);
            return moveItem(db, playlistId, itemId, desiredPreviousItemId, false, sync);
        }
    }

    private void resetClientPositions(DatabaseWrapper db, long playlistId, String serverPosition) {
        resetPositions(db, playlistId, serverPosition, RecyclerView.UNDEFINED_DURATION, true);
    }

    private void resetPositions(DatabaseWrapper db, long playlistId, String serverPosition, int startingPosition, boolean fullReset) {
        ColumnIndexableCursor query;
        ArrayList arrayList = new ArrayList();
        String[] strArr = {"Id", "ClientPosition"};
        int i = startingPosition + 131072;
        if (startingPosition == Integer.MIN_VALUE) {
            query = db.query("LISTITEMS", strArr, "ListId=? AND ServerOrder=? ", new String[]{String.valueOf(playlistId), serverPosition}, (String) null, (String) null, "ClientPosition");
            i = 0;
        } else {
            query = db.query("LISTITEMS", strArr, "ListId=? AND ServerOrder=? AND ClientPosition>?", new String[]{String.valueOf(playlistId), serverPosition, String.valueOf(startingPosition)}, (String) null, (String) null, "ClientPosition");
        }
        if (query != null) {
            int i2 = i;
            while (query.moveToNext()) {
                try {
                    long j = query.getLong(0);
                    int i3 = query.getInt(1);
                    if (!fullReset && i2 <= i3) {
                        break;
                    }
                    arrayList.add(Long.valueOf(j));
                    i2 += 131072;
                } catch (Throwable th) {
                    IOUtils.safeClose(query);
                    throw th;
                }
            }
        }
        IOUtils.safeClose(query);
        ContentValues contentValues = new ContentValues();
        String[] strArr2 = {String.valueOf(playlistId), null};
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            long longValue = ((Long) it.next()).longValue();
            contentValues.put("ClientPosition", Integer.valueOf(i));
            strArr2[1] = String.valueOf(longValue);
            db.update("LISTITEMS", contentValues, "ListId=? AND Id=?", strArr2);
            i += 131072;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int deleteLocalMusic(DatabaseWrapper db, long musicId) {
        int i = 0;
        ColumnIndexableCursor query = db.query("LISTITEMS JOIN MUSIC ON (LISTITEMS.MusicId=MUSIC.Id) ", Item.ITEM_PROJECTION, "MUSIC.SourceAccount=0 AND LISTITEMS.MusicId=?", new String[]{String.valueOf(musicId)}, (String) null, (String) null, (String) null);
        if (query != null) {
            try {
                int count = query.getCount();
                Item item = new Item();
                while (query.moveToNext()) {
                    item.populateFromFullProjectionCursor(query);
                    item.delete(db, false);
                }
                i = count;
            } finally {
                IOUtils.safeClose(query);
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int removeLocalOrphanedItems(Context context) {
        Store store = Store.getInstance(context);
        DatabaseWrapper beginWriteTxn = store.beginWriteTxn();
        int i = 0;
        boolean z = false;
        int i2 = 0;
        while (true) {
            try {
                ColumnIndexableCursor query = beginWriteTxn.query("LISTITEMS LEFT  JOIN MUSIC ON (LISTITEMS.MusicId=MUSIC.Id) ", Item.ITEM_PROJECTION, "MUSIC.SourceAccount=0 AND MUSIC.Id IS NULL", (String[]) null, (String) null, (String) null, (String) null, Store.OPERATIONS_PER_TXN_AS_STRING);
                if (query != null) {
                    int count = query.getCount();
                    i += count;
                    Item item = new Item();
                    while (query.moveToNext()) {
                        item.populateFromFullProjectionCursor(query);
                        item.delete(beginWriteTxn, true);
                    }
                    i2 = count;
                }
                IOUtils.safeClose(query);
                beginWriteTxn.yieldIfContendedSafely(200L);
                if (i2 <= 0) {
                    break;
                }
                z = true;
            } catch (Throwable th) {
                store.endWriteTxn(beginWriteTxn, z);
                throw th;
            }
        }
        store.endWriteTxn(beginWriteTxn, true);
        if (i > 0) {
            context.getContentResolver().notifyChange(MusicContent.CONTENT_URI, (ContentObserver) null, true);
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int removeOrphanedItems(DatabaseWrapper db) {
        return db.delete("LISTITEMS", "Id IN (SELECT LISTITEMS.Id FROM LISTITEMS LEFT  JOIN MUSIC ON (LISTITEMS.MusicId=MUSIC.Id)  WHERE MUSIC.Id IS NULL)", null);
    }

    /* loaded from: classes2.dex */
    public static class Item extends Syncable {
        private String mClientId;
        private long mClientPosition;
        private boolean mEmulated;
        private long mId;
        private long mListId;
        private long mMusicId;
        private long mPlayGroupId;
        private String mServerPosition;
        private String mSideloadedFileLocation;
        private String mUuidString;
        private static final String[] ITEM_PROJECTION = {"LISTITEMS.Id", "LISTITEMS.ListId", "LISTITEMS.MusicId", "LISTITEMS.ClientPosition", "LISTITEMS.ServerOrder", "LISTITEMS._sync_version", "LISTITEMS._sync_dirty", "LISTITEMS.SourceAccount", "LISTITEMS.SourceId", "LISTITEMS.ClientId", "LISTITEMS.PlayGroupId", "LISTITEMS.SideloadedFileLocation", "LISTITEMS.SideloadedVolumeUuid"};
        private static final String[] ITEM_TOMBSTONE_PROJECTION = {"Id", "SourceId", "_sync_version"};
        private static int TOMBSTONE_PROJECTION_INDEX_ID = 0;
        private static int TOMBSTONE_PROJECTION_SOURCE_ID = 1;
        private static int TOMBSTONE_PROJECTION_SOURCE_VERSION = 2;
        private static final String[] ORDER_PROJECTION = {"ServerOrder", "ClientPosition"};
        private static int ORDER_PROJECTION_INDEX_SERVER = 0;
        private static int ORDER_PROJECTION_INDEX_CLIENT = 1;

        @Override // com.google.android.music.store.Syncable
        public void reset() {
            super.reset();
            this.mId = 0L;
            this.mMusicId = 0L;
            this.mClientId = null;
            this.mListId = 0L;
            this.mClientPosition = -2147483648L;
            this.mServerPosition = "";
            this.mPlayGroupId = 0L;
            this.mSideloadedFileLocation = null;
            this.mUuidString = null;
            this.mEmulated = false;
        }

        public String toString() {
            return "[mId=" + this.mId + ",mMusicId=" + this.mMusicId + ",mClientId=" + this.mClientId + ",mListId=" + this.mListId + ",mClientPosition=" + this.mClientPosition + ",mServerPosition=" + this.mServerPosition + ",mPlayGroupId=" + this.mPlayGroupId + ",mSourceAccount=" + this.mSourceAccount + ",mSourceVersion=" + this.mSourceVersion + ",mSourceId=" + this.mSourceId + ",mNeedsSync=" + this.mNeedsSync + ",mSideloadedFileLocation=" + this.mSideloadedFileLocation + ",mUuidString=" + this.mUuidString + ",mEmulated=" + this.mEmulated + "]";
        }

        public final long getId() {
            return this.mId;
        }

        public final long getMusicId() {
            return this.mMusicId;
        }

        public final void setMusicId(long musicId) {
            this.mMusicId = musicId;
        }

        public final String getClientId() {
            return this.mClientId;
        }

        public final long getListId() {
            return this.mListId;
        }

        public final void setListId(long listId) {
            this.mListId = listId;
        }

        public final long getClientPosition() {
            return this.mClientPosition;
        }

        public final void setClientPosition(long position) {
            this.mClientPosition = position;
        }

        public final void setServerPosition(String serverPosition) {
            if (serverPosition == null) {
                throw new NullPointerException("Server position cannot be null");
            }
            this.mServerPosition = serverPosition;
        }

        public final void setPlayGroupId(long id) {
            this.mPlayGroupId = id;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSideloadedFileLocation(String location) {
            this.mSideloadedFileLocation = location;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSideloadedVolumeUuid(String uuid) {
            this.mUuidString = uuid;
        }

        public void setLocationEmulated(boolean emulated) {
            this.mEmulated = emulated;
        }

        public static SQLiteStatement compileItemInsertStatement(DatabaseWrapper db) {
            return db.compileStatement("insert into LISTITEMS ( ListId, MusicId, ClientPosition, ServerOrder, _sync_version, _sync_dirty, SourceAccount, SourceId, ClientId, PlayGroupId, SideloadedFileLocation, SideloadedVolumeUuid) values (?,?,?,?,?,?,?,?,?,?,?,?)");
        }

        public static SQLiteStatement compileItemUpdateStatement(DatabaseWrapper db) {
            return db.compileStatement("update LISTITEMS set ListId=?, MusicId=?, ClientPosition=?, ServerOrder=?, _sync_version=?, _sync_dirty=?,SourceAccount=?,SourceId=?,ClientId=?,PlayGroupId=?,SideloadedFileLocation=?,SideloadedVolumeUuid=? where Id=?");
        }

        public static SQLiteStatement compileItemDeleteStatement(DatabaseWrapper db) {
            return db.compileStatement("delete from LISTITEMS where SourceAccount=? AND SourceId=?");
        }

        private void prepareInsertOrFullUpdate(SQLiteStatement statement) {
            long j;
            statement.clearBindings();
            statement.bindLong(1, this.mListId);
            statement.bindLong(3, this.mClientPosition);
            statement.bindString(4, this.mServerPosition);
            statement.bindLong(2, this.mMusicId);
            if (this.mNeedsSync) {
                j = 1;
            } else {
                j = 0;
            }
            statement.bindLong(6, j);
            if (this.mSourceVersion == null) {
                statement.bindNull(5);
            } else {
                statement.bindString(5, this.mSourceVersion);
            }
            statement.bindLong(7, this.mSourceAccount);
            if (this.mSourceId == null) {
                statement.bindNull(8);
            } else {
                statement.bindString(8, this.mSourceId);
            }
            String str = this.mClientId;
            if (str == null) {
                statement.bindNull(9);
            } else {
                statement.bindString(9, str);
            }
            statement.bindLong(10, this.mPlayGroupId);
            if (TextUtils.isEmpty(this.mSideloadedFileLocation)) {
                statement.bindNull(11);
            } else {
                statement.bindString(11, this.mSideloadedFileLocation);
            }
            if (TextUtils.isEmpty(this.mUuidString)) {
                statement.bindNull(12);
            } else {
                statement.bindString(12, this.mUuidString);
            }
        }

        public void populateFromFullProjectionCursor(Cursor c) {
            this.mId = c.getLong(0);
            if (c.isNull(1)) {
                this.mListId = 0L;
            } else {
                this.mListId = c.getLong(1);
            }
            this.mMusicId = c.getLong(2);
            this.mClientPosition = c.getLong(3);
            this.mServerPosition = c.getString(4);
            if (c.isNull(5)) {
                this.mSourceVersion = null;
            } else {
                this.mSourceVersion = c.getString(5);
            }
            this.mNeedsSync = c.getInt(6) == 1;
            if (c.isNull(7)) {
                this.mSourceAccount = 0;
            } else {
                this.mSourceAccount = c.getInt(7);
            }
            this.mSourceId = c.getString(8);
            this.mClientId = c.getString(9);
            this.mPlayGroupId = c.getLong(10);
            if (c.isNull(11)) {
                this.mSideloadedFileLocation = null;
            } else {
                this.mSideloadedFileLocation = c.getString(11);
            }
            if (c.isNull(12)) {
                this.mUuidString = null;
            } else {
                this.mUuidString = c.getString(12);
            }
        }

        public void populateFromTombstoneProjectionCursor(Cursor c) {
            this.mId = c.getLong(TOMBSTONE_PROJECTION_INDEX_ID);
            if (!c.isNull(TOMBSTONE_PROJECTION_SOURCE_ID)) {
                this.mSourceId = c.getString(TOMBSTONE_PROJECTION_SOURCE_ID);
            }
            if (!c.isNull(TOMBSTONE_PROJECTION_SOURCE_VERSION)) {
                this.mSourceVersion = c.getString(TOMBSTONE_PROJECTION_SOURCE_VERSION);
            }
        }

        public long insertItem(SQLiteStatement insertStatement) {
            if (this.mId != 0) {
                throw new IllegalStateException("The local id of a playlist item must not be set for an insert.");
            }
            if (this.mListId == 0) {
                throw new InvalidDataException("The list id of a playlist item must be set for an insert.");
            }
            if (this.mMusicId == 0) {
                throw new InvalidDataException("The music id of a playlist item must be set for an insert.");
            }
            if (this.mClientId == null) {
                this.mClientId = Store.generateClientId();
            }
            if (!this.mEmulated) {
                boolean z = true;
                if ((this.mSourceAccount == 0) ^ ((TextUtils.isEmpty(this.mSideloadedFileLocation) || TextUtils.isEmpty(this.mUuidString)) ? false : false)) {
                    int i = this.mSourceAccount;
                    String str = this.mSideloadedFileLocation;
                    String str2 = this.mUuidString;
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 107 + String.valueOf(str2).length());
                    sb.append("The sideloaded file location/uuid must be non-empty iff the source account is the MediaStore: ");
                    sb.append(i);
                    sb.append(" ");
                    sb.append(str);
                    sb.append(" ");
                    sb.append(str2);
                    throw new InvalidDataException(sb.toString());
                }
            }
            prepareInsertOrFullUpdate(insertStatement);
            long executeInsert = insertStatement.executeInsert();
            if (executeInsert == -1) {
                throw new RuntimeException("Failed to insert into LISTS");
            }
            this.mId = executeInsert;
            return executeInsert;
        }

        public Item findPrecedingItem(DatabaseWrapper db, Item item, int accountId) {
            Item item2;
            if (this.mId != 0) {
                long j = this.mListId;
                if (j != 0) {
                    ColumnIndexableCursor query = db.query("LISTITEMS JOIN MUSIC ON (LISTITEMS.MusicId=MUSIC.Id) ", ITEM_PROJECTION, "LISTITEMS.ListId=? AND ((LISTITEMS.ServerOrder=? AND LISTITEMS.ClientPosition<?) OR LISTITEMS.ServerOrder<?) AND MUSIC.SourceAccount=?", new String[]{String.valueOf(j), this.mServerPosition, String.valueOf(this.mClientPosition), this.mServerPosition, String.valueOf(accountId)}, (String) null, (String) null, "ServerOrder DESC, ClientPosition DESC", TrackJson.MEDIA_TYPE_TRACK);
                    if (query != null) {
                        try {
                            if (query.moveToFirst()) {
                                if (item != null) {
                                    item2 = item;
                                } else {
                                    item2 = new Item();
                                }
                                item2.populateFromFullProjectionCursor(query);
                                return item2;
                            }
                        } finally {
                            IOUtils.safeClose(query);
                        }
                    }
                    return null;
                }
            }
            return null;
        }

        public Item findFollowingItem(DatabaseWrapper db, Item item, int accountId) {
            Item item2;
            if (this.mId != 0) {
                long j = this.mListId;
                if (j != 0) {
                    ColumnIndexableCursor query = db.query("LISTITEMS JOIN MUSIC ON (LISTITEMS.MusicId=MUSIC.Id) ", ITEM_PROJECTION, "LISTITEMS.ListId=? AND ((LISTITEMS.ServerOrder=? AND LISTITEMS.ClientPosition>?) OR LISTITEMS.ServerOrder>?) AND MUSIC.SourceAccount=?", new String[]{String.valueOf(j), this.mServerPosition, String.valueOf(this.mClientPosition), this.mServerPosition, String.valueOf(accountId)}, (String) null, (String) null, "ServerOrder, ClientPosition", TrackJson.MEDIA_TYPE_TRACK);
                    if (query != null) {
                        try {
                            if (query.moveToFirst()) {
                                if (item != null) {
                                    item2 = item;
                                } else {
                                    item2 = new Item();
                                }
                                item2.populateFromFullProjectionCursor(query);
                                return item2;
                            }
                        } finally {
                            IOUtils.safeClose(query);
                        }
                    }
                    return null;
                }
            }
            return null;
        }

        public void update(SQLiteStatement updateStatement) {
            if (this.mId == 0) {
                throw new IllegalStateException("Object cannot be updated before it's created");
            }
            prepareInsertOrFullUpdate(updateStatement);
            updateStatement.bindLong(13, this.mId);
            updateStatement.execute();
        }

        public static void deleteBySourceInfo(SQLiteStatement deleteStatement, int sourceAccount, String sourceId) {
            deleteStatement.clearBindings();
            deleteStatement.bindLong(1, sourceAccount);
            deleteStatement.bindString(2, sourceId);
            deleteStatement.execute();
        }

        public static void deleteById(DatabaseWrapper db, long localListId) {
            db.delete("LISTITEMS", "Id=?", new String[]{Long.toString(localListId)});
        }

        public static Item readItem(DatabaseWrapper db, long localItemId, Item item) {
            ColumnIndexableCursor query = db.query("LISTITEMS", ITEM_PROJECTION, "Id=?", new String[]{String.valueOf(localItemId)}, (String) null, (String) null, (String) null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        if (item == null) {
                            item = new Item();
                        }
                        item.populateFromFullProjectionCursor(query);
                        return item;
                    }
                } finally {
                    IOUtils.safeClose(query);
                }
            }
            return null;
        }

        public static Item readItem(DatabaseWrapper db, String sourceAccount, String sourceId, Item item) {
            ColumnIndexableCursor query = db.query("LISTITEMS", ITEM_PROJECTION, "SourceAccount=? AND SourceId=?", new String[]{sourceAccount, sourceId}, (String) null, (String) null, (String) null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        if (item == null) {
                            item = new Item();
                        }
                        item.populateFromFullProjectionCursor(query);
                        return item;
                    }
                } finally {
                    IOUtils.safeClose(query);
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean delete(DatabaseWrapper db, boolean sync) {
            long j = this.mId;
            if (j == 0) {
                throw new IllegalStateException("Cannot delete object that was not loaded or created");
            }
            int delete = db.delete("LISTITEMS", "Id=?", new String[]{String.valueOf(j)});
            boolean z = delete > 0;
            if (delete > 1) {
                Log.wtf("PlayList", "Deleted multiple objects");
            }
            if (sync && z) {
                createTombstoneIfNeeded(db, "LISTITEM_TOMBSTONES");
            }
            return z;
        }

        public static Cursor getItemsToSync(DatabaseWrapper db) {
            String[] strArr = ITEM_PROJECTION;
            String valueOf = String.valueOf("LISTITEMS._sync_dirty=1 AND MUSIC.SourceAccount<>");
            String valueOf2 = String.valueOf(MusicFile.MEDIA_STORE_SOURCE_ACCOUNT_AS_STRING);
            return db.query("LISTITEMS JOIN MUSIC ON (LISTITEMS.MusicId=MUSIC.Id) ", strArr, valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf), (String[]) null, (String) null, (String) null, "ServerOrder, ClientPosition");
        }

        public static Cursor getItemTombstones(DatabaseWrapper db) {
            return db.query("LISTITEM_TOMBSTONES", ITEM_TOMBSTONE_PROJECTION, (String) null, (String[]) null, (String) null, (String) null, (String) null);
        }
    }
}
