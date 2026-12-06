package com.google.android.music.store;

import android.database.sqlite.SQLiteStatement;
import com.google.android.music.api.PublicContentProviderConstants;
import java.util.UUID;

/* loaded from: classes2.dex */
public class QueueContainer {
    private String mCloudQueueId;
    private long mCloudQueueVersion;
    private String mExtData;
    private String mExtId;
    private long mId;
    private int mIsSevered;
    private String mName;
    private long mTracksContainerId;
    private int mType;

    private static String getInsertStatement(boolean isInCloudQueueMode) {
        String str = isInCloudQueueMode ? "CLOUD_QUEUE_CONTAINERS" : "QUEUE_CONTAINERS";
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 124);
        sb.append("insert into ");
        sb.append(str);
        sb.append(" ( ");
        sb.append("ContainerId");
        sb.append(", ");
        sb.append(PublicContentProviderConstants.Account.TYPE_COLUMN);
        sb.append(", ");
        sb.append(PublicContentProviderConstants.Account.NAME_COLUMN);
        sb.append(", ");
        sb.append("IS_SEVERED");
        sb.append(",");
        sb.append("ExtId");
        sb.append(", ");
        sb.append("ExtData");
        sb.append(", ");
        sb.append("CloudQueueId");
        sb.append(", ");
        sb.append("CloudQueueVersion");
        sb.append(") values (?,?,?,?,?,?,?,?)");
        return sb.toString();
    }

    private static String getInsertStatement(String tableName) {
        StringBuilder sb = new StringBuilder(String.valueOf(tableName).length() + 124);
        sb.append("insert into ");
        sb.append(tableName);
        sb.append(" ( ");
        sb.append("ContainerId");
        sb.append(", ");
        sb.append(PublicContentProviderConstants.Account.TYPE_COLUMN);
        sb.append(", ");
        sb.append(PublicContentProviderConstants.Account.NAME_COLUMN);
        sb.append(", ");
        sb.append("IS_SEVERED");
        sb.append(",");
        sb.append("ExtId");
        sb.append(", ");
        sb.append("ExtData");
        sb.append(", ");
        sb.append("CloudQueueId");
        sb.append(", ");
        sb.append("CloudQueueVersion");
        sb.append(") values (?,?,?,?,?,?,?,?)");
        return sb.toString();
    }

    private static String getUpdateStatement(boolean isInCloudQueueMode) {
        String str = isInCloudQueueMode ? "CLOUD_QUEUE_CONTAINERS" : "QUEUE_CONTAINERS";
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 123);
        sb.append("update ");
        sb.append(str);
        sb.append(" set ");
        sb.append("ContainerId");
        sb.append("=?, ");
        sb.append(PublicContentProviderConstants.Account.TYPE_COLUMN);
        sb.append("=?, ");
        sb.append(PublicContentProviderConstants.Account.NAME_COLUMN);
        sb.append("=?, ");
        sb.append("IS_SEVERED");
        sb.append("=?, ");
        sb.append("ExtId");
        sb.append("=?, ");
        sb.append("ExtData");
        sb.append("=?, ");
        sb.append("CloudQueueId");
        sb.append("=?, ");
        sb.append("CloudQueueVersion");
        sb.append("=? where ");
        sb.append("Id");
        sb.append("=?");
        return sb.toString();
    }

    private static String getUpdateStatement(String tableName) {
        StringBuilder sb = new StringBuilder(String.valueOf(tableName).length() + 123);
        sb.append("update ");
        sb.append(tableName);
        sb.append(" set ");
        sb.append("ContainerId");
        sb.append("=?, ");
        sb.append(PublicContentProviderConstants.Account.TYPE_COLUMN);
        sb.append("=?, ");
        sb.append(PublicContentProviderConstants.Account.NAME_COLUMN);
        sb.append("=?, ");
        sb.append("IS_SEVERED");
        sb.append("=?, ");
        sb.append("ExtId");
        sb.append("=?, ");
        sb.append("ExtData");
        sb.append("=?, ");
        sb.append("CloudQueueId");
        sb.append("=?, ");
        sb.append("CloudQueueVersion");
        sb.append("=? where ");
        sb.append("Id");
        sb.append("=?");
        return sb.toString();
    }

    public String toString() {
        return "[mId=" + this.mId + ",mTracksContainerId=" + this.mTracksContainerId + ",mType=" + this.mType + ",mName=" + this.mName + ",mIsSevered=" + this.mIsSevered + ",mExtId=" + this.mExtId + ",mExtData=" + this.mExtData + ",mCloudQueueId=" + this.mCloudQueueId + ",mCloudQueueVersion=" + this.mCloudQueueVersion + ",]";
    }

    public void setId(long id) {
        this.mId = id;
    }

    public void setTracksContainerId(long id) {
        this.mTracksContainerId = id;
    }

    public void setType(int type) {
        this.mType = type;
    }

    public void setName(String name) {
        this.mName = name;
    }

    public void setIsSevered(int value) {
        this.mIsSevered = value;
    }

    public void setExtId(String value) {
        this.mExtId = value;
    }

    public void setExtData(String value) {
        this.mExtData = value;
    }

    public void setCloudQueueId(String value) {
        this.mCloudQueueId = value;
    }

    public void generateNewCloudQueueId() {
        this.mCloudQueueId = UUID.randomUUID().toString();
    }

    public void setCloudQueueVersion(long value) {
        this.mCloudQueueVersion = value;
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
        statement.bindLong(1, this.mTracksContainerId);
        statement.bindLong(2, this.mType);
        String str = this.mName;
        if (str != null) {
            statement.bindString(3, str);
        } else {
            statement.bindNull(3);
        }
        statement.bindLong(4, this.mIsSevered);
        String str2 = this.mExtId;
        if (str2 != null) {
            statement.bindString(5, str2);
        } else {
            statement.bindNull(5);
        }
        String str3 = this.mExtData;
        if (str3 != null) {
            statement.bindString(6, str3);
        } else {
            statement.bindNull(6);
        }
        statement.bindString(7, this.mCloudQueueId);
        statement.bindLong(8, this.mCloudQueueVersion);
    }

    public long insert(SQLiteStatement insertStatement) {
        if (this.mId != 0) {
            throw new InvalidDataException("The local id for queue container must not be set for an insert.");
        }
        prepareInsertOrFullUpdate(insertStatement);
        long executeInsert = insertStatement.executeInsert();
        if (executeInsert == -1) {
            throw new RuntimeException("Failed to insert into queue container");
        }
        this.mId = executeInsert;
        return executeInsert;
    }

    public void update(SQLiteStatement updateStatement) {
        if (this.mId == 0) {
            throw new InvalidDataException("Object cannot be updated before it's created");
        }
        prepareInsertOrFullUpdate(updateStatement);
        updateStatement.bindLong(9, this.mId);
        updateStatement.execute();
    }
}
