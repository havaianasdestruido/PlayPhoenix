package com.google.android.music.store;

import android.database.sqlite.SQLiteStatement;
import java.util.UUID;

/* loaded from: classes2.dex */
public class QueueItem {
    public static final String[] PROJECTION = {"Id", "MusicId", "QueueContainerId", "State", "ItemOrder", "ItemUnshuffledOrder", "WentryId", "CloudQueueVersion", "CloudQueueId"};
    private String mCloudQueueId;
    private long mId;
    private long mItemOrder;
    private long mItemUnshuffledlOrder;
    private long mMusicId;
    private long mQueueContainerId;
    private int mState;
    private long mVersion;
    private String mWentryId;

    private static final String getInsertStatement(boolean isInCloudQueueMode) {
        String str = isInCloudQueueMode ? "CLOUD_QUEUE_ITEMS" : "QUEUE_ITEMS";
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 148);
        sb.append("insert into ");
        sb.append(str);
        sb.append(" ( ");
        sb.append("MusicId");
        sb.append(", ");
        sb.append("QueueContainerId");
        sb.append(", ");
        sb.append("State");
        sb.append(", ");
        sb.append("ItemOrder");
        sb.append(", ");
        sb.append("ItemUnshuffledOrder");
        sb.append(", ");
        sb.append("WentryId");
        sb.append(", ");
        sb.append("CloudQueueVersion");
        sb.append(", ");
        sb.append("CloudQueueId");
        sb.append(") values (?,?,?,?,?,?,?,?)");
        return sb.toString();
    }

    private static final String getInsertStatement(String tableName) {
        StringBuilder sb = new StringBuilder(String.valueOf(tableName).length() + 148);
        sb.append("insert into ");
        sb.append(tableName);
        sb.append(" ( ");
        sb.append("MusicId");
        sb.append(", ");
        sb.append("QueueContainerId");
        sb.append(", ");
        sb.append("State");
        sb.append(", ");
        sb.append("ItemOrder");
        sb.append(", ");
        sb.append("ItemUnshuffledOrder");
        sb.append(", ");
        sb.append("WentryId");
        sb.append(", ");
        sb.append("CloudQueueVersion");
        sb.append(", ");
        sb.append("CloudQueueId");
        sb.append(") values (?,?,?,?,?,?,?,?)");
        return sb.toString();
    }

    private static final String getUpdateStatement(boolean isInCloudQueueMode) {
        String str = isInCloudQueueMode ? "CLOUD_QUEUE_ITEMS" : "QUEUE_ITEMS";
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 146);
        sb.append("update ");
        sb.append(str);
        sb.append(" set ");
        sb.append("MusicId");
        sb.append("=?, ");
        sb.append("QueueContainerId");
        sb.append("=?, ");
        sb.append("State");
        sb.append("=?, ");
        sb.append("ItemOrder");
        sb.append("=?, ");
        sb.append("ItemUnshuffledOrder");
        sb.append("=?, ");
        sb.append("WentryId");
        sb.append("=?, ");
        sb.append("CloudQueueVersion");
        sb.append("=?, ");
        sb.append("CloudQueueId");
        sb.append("=? where ");
        sb.append("Id");
        sb.append("=?");
        return sb.toString();
    }

    private static final String getUpdateStatement(String tableName) {
        StringBuilder sb = new StringBuilder(String.valueOf(tableName).length() + 146);
        sb.append("update ");
        sb.append(tableName);
        sb.append(" set ");
        sb.append("MusicId");
        sb.append("=?, ");
        sb.append("QueueContainerId");
        sb.append("=?, ");
        sb.append("State");
        sb.append("=?, ");
        sb.append("ItemOrder");
        sb.append("=?, ");
        sb.append("ItemUnshuffledOrder");
        sb.append("=?, ");
        sb.append("WentryId");
        sb.append("=?, ");
        sb.append("CloudQueueVersion");
        sb.append("=?, ");
        sb.append("CloudQueueId");
        sb.append("=? where ");
        sb.append("Id");
        sb.append("=?");
        return sb.toString();
    }

    public void reset() {
        this.mId = 0L;
        this.mMusicId = 0L;
        this.mQueueContainerId = 0L;
        this.mState = 0;
        this.mItemOrder = 0L;
        this.mItemUnshuffledlOrder = 0L;
        this.mWentryId = null;
        this.mVersion = 0L;
        this.mCloudQueueId = "";
    }

    public String toString() {
        return "[mId=" + this.mId + ",mMusicId=" + this.mMusicId + ",mQueueContainerId=" + this.mQueueContainerId + ",mState=" + this.mState + ",mItemOrder=" + this.mItemOrder + ",mItemUnshuffledlOrder=" + this.mItemUnshuffledlOrder + ",mWentryId=" + this.mWentryId + ",mVersion=" + this.mVersion + ",mCloudQueueId=" + this.mCloudQueueId + ",]";
    }

    public void setId(long id) {
        this.mId = id;
    }

    public long getMusicId() {
        return this.mMusicId;
    }

    public void setMusicId(long id) {
        this.mMusicId = id;
    }

    public void setQueueContainerId(long id) {
        this.mQueueContainerId = id;
    }

    public void setState(int state) {
        this.mState = state;
    }

    public long getItemOrder() {
        return this.mItemOrder;
    }

    public void setItemOrder(long order) {
        this.mItemOrder = order;
    }

    public long getItemUnshuffledOrder() {
        return this.mItemUnshuffledlOrder;
    }

    public void setItemUnshuffledOrder(long order) {
        this.mItemUnshuffledlOrder = order;
    }

    public void setWentryId(String value) {
        this.mWentryId = value;
    }

    public void setVersion(long version) {
        this.mVersion = version;
    }

    public void setCloudQueueId(String cloudQueueId) {
        this.mCloudQueueId = cloudQueueId;
    }

    public void generateNewCloudQueueId() {
        this.mCloudQueueId = UUID.randomUUID().toString();
    }

    public static SQLiteStatement compileInsertStatement(DatabaseWrapper db, boolean isInCloudQueueMode) {
        return db.compileStatement(getInsertStatement(isInCloudQueueMode));
    }

    public static SQLiteStatement compileUpdateStatement(DatabaseWrapper db, boolean isInCloudQueueMode) {
        return db.compileStatement(getUpdateStatement(isInCloudQueueMode));
    }

    public static SQLiteStatement compileInsertStatement(DatabaseWrapper db, String table) {
        return db.compileStatement(getInsertStatement(table));
    }

    public static SQLiteStatement compileUpdateStatement(DatabaseWrapper db, String table) {
        return db.compileStatement(getUpdateStatement(table));
    }

    private void prepareInsertOrFullUpdate(SQLiteStatement statement) {
        statement.clearBindings();
        statement.bindLong(1, this.mMusicId);
        statement.bindLong(2, this.mQueueContainerId);
        statement.bindLong(3, this.mState);
        statement.bindLong(4, this.mItemOrder);
        statement.bindLong(5, this.mItemUnshuffledlOrder);
        String str = this.mWentryId;
        if (str == null) {
            statement.bindNull(6);
        } else {
            statement.bindString(6, str);
        }
        statement.bindLong(7, this.mVersion);
        statement.bindString(8, this.mCloudQueueId);
    }

    public long insert(SQLiteStatement insertStatement) {
        if (this.mId != 0) {
            throw new InvalidDataException("The local id for queue item must not be set for an insert.");
        }
        prepareInsertOrFullUpdate(insertStatement);
        long executeInsert = insertStatement.executeInsert();
        if (executeInsert == -1) {
            throw new RuntimeException("Failed to insert into queue items");
        }
        this.mId = executeInsert;
        return executeInsert;
    }

    public void update(SQLiteStatement updateStatement) {
        if (this.mId == 0) {
            throw new InvalidDataException("Queue item cannot be updated before it's created");
        }
        prepareInsertOrFullUpdate(updateStatement);
        updateStatement.bindLong(9, this.mId);
        updateStatement.execute();
    }

    public static void updateQueueItemsToVersion(DatabaseWrapper db, long version, boolean isInCloudQueueMode) {
        String str = isInCloudQueueMode ? "CLOUD_QUEUE_ITEMS" : "QUEUE_ITEMS";
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 31);
        sb.append("update ");
        sb.append(str);
        sb.append(" set ");
        sb.append("CloudQueueVersion");
        sb.append("=?");
        SQLiteStatement compileStatement = db.compileStatement(sb.toString());
        compileStatement.bindLong(1, version);
        compileStatement.execute();
    }
}
