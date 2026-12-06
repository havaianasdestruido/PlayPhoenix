package com.google.android.wearable.datatransfer.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import com.google.android.music.cloudclient.TrackJson;
import java.io.Closeable;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public final class DataSyncDatabase implements Closeable {
    private final DatabaseHelper mHelper;

    /* loaded from: classes2.dex */
    private static final class QueryGetQueueSize {
        static final String[] PROJECTION = {"COUNT(*) AS COUNT"};
        static final String SELECTION = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class QueryGetRequest {
        static final String[] PROJECTION = {"remoteNodeId", "remotePath", "retryCount"};
    }

    /* loaded from: classes2.dex */
    private static final class QueryGetSchedulableRequests {
        static final String[] PROJECTION = {"remoteNodeId", "remotePath", "localTargetFile", "retryCount"};
    }

    public DataSyncDatabase(Context context) {
        this(context, "WearableDataSync.db");
    }

    private DataSyncDatabase(Context context, String databaseName) {
        this.mHelper = new DatabaseHelper(context, databaseName);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.mHelper.close();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DataSyncRequest getRequest(File localTargetFile) {
        return getRequest(this.mHelper.getReadableDatabase(), localTargetFile);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getQueueSize() {
        Cursor query = this.mHelper.getReadableDatabase().query("Requests", QueryGetQueueSize.PROJECTION, QueryGetQueueSize.SELECTION, null, null, null, null);
        if (query != null) {
            try {
                if (query.moveToNext()) {
                    return query.getInt(0);
                }
            } finally {
                if (query != null) {
                    query.close();
                }
            }
        }
        Log.w("DataSyncDatabase", "QueryGetQueueSize failed");
        if (query != null) {
            query.close();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<DataSyncRequest> getSchedulableRequests(long currentTimeMillis, long maxDelayMillis) {
        ArrayList arrayList = new ArrayList();
        Cursor query = this.mHelper.getReadableDatabase().query("Requests", QueryGetSchedulableRequests.PROJECTION, "retryNextRequestTimestamp <= ? OR retryNextRequestTimestamp >= ?", new String[]{Long.toString(currentTimeMillis), Long.toString(currentTimeMillis + maxDelayMillis)}, null, null, "requestTimestamp ASC,localTargetFile ASC");
        while (query != null) {
            try {
                if (!query.moveToNext()) {
                    break;
                }
                arrayList.add(new DataSyncRequest(query.getString(0), query.getString(1), new File(query.getString(2)), query.getInt(3)));
            } finally {
                if (query != null) {
                    query.close();
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void scheduleRetry(File localTargetFile, int retryCount, long retryNextRequestTimestamp) {
        SQLiteDatabase writableDatabase = this.mHelper.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("retryCount", Integer.valueOf(retryCount));
        contentValues.put("retryNextRequestTimestamp", Long.valueOf(retryNextRequestTimestamp));
        writableDatabase.update("Requests", contentValues, "localTargetFile = ?", new String[]{localTargetFile.getAbsolutePath()});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean removeRequest(File localTargetFile) {
        return this.mHelper.getWritableDatabase().delete("Requests", "localTargetFile = ?", new String[]{localTargetFile.getAbsolutePath()}) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Long getNextRetryTimestamp(long currentTimeMillis, Collection<String> connectedNodes) {
        Cursor query = QueryGetNextRetryTimestamp.query(this.mHelper.getReadableDatabase(), currentTimeMillis, connectedNodes);
        if (query != null) {
            try {
                if (query.moveToNext()) {
                    return Long.valueOf(query.getLong(0));
                }
            } finally {
                if (query != null) {
                    query.close();
                }
            }
        }
        if (query != null) {
            query.close();
        }
        return null;
    }

    private static DataSyncRequest getRequest(SQLiteDatabase db, File localTargetFile) {
        Cursor query = db.query("Requests", QueryGetRequest.PROJECTION, "localTargetFile = ?", new String[]{localTargetFile.getAbsolutePath()}, null, null, null);
        if (query != null) {
            try {
                if (query.moveToNext()) {
                    Preconditions.checkState(query.getCount() == 1, "there should be a single entry");
                    return new DataSyncRequest(query.getString(0), query.getString(1), localTargetFile, query.getInt(2));
                }
            } finally {
                if (query != null) {
                    query.close();
                }
            }
        }
        if (query != null) {
            query.close();
        }
        return null;
    }

    /* loaded from: classes2.dex */
    private static final class DatabaseHelper extends SQLiteOpenHelper {
        DatabaseHelper(Context context, String databaseName) {
            super(context, databaseName, (SQLiteDatabase.CursorFactory) null, 3);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase db) {
            db.execSQL("CREATE TABLE Requests(remoteNodeId TEXT NOT NULL,remotePath TEXT NOT NULL,localTargetFile TEXT NOT NULL,requestTimestamp DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,retryCount INTEGER NOT NULL DEFAULT 0,retryNextRequestTimestamp INTEGER NOT NULL DEFAULT 0,PRIMARY KEY (localTargetFile))");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            if (oldVersion <= 2) {
                db.execSQL("DROP TABLE Requests");
                onCreate(db);
            } else if (oldVersion != newVersion) {
                throw new IllegalStateException("could not upgrade database");
            }
        }
    }

    /* loaded from: classes2.dex */
    private static final class QueryGetNextRetryTimestamp {
        private static final String[] PROJECTION = {"retryNextRequestTimestamp"};

        static Cursor query(SQLiteDatabase db, long currentTimeMillis, Collection<String> connectedNodes) {
            if (connectedNodes.isEmpty()) {
                return null;
            }
            return db.query("Requests", PROJECTION, makeSelectionString(connectedNodes.size()), makeSelectionArgs(currentTimeMillis, connectedNodes), null, null, "retryNextRequestTimestamp ASC", TrackJson.MEDIA_TYPE_TRACK);
        }

        private static String makeSelectionString(int numberOfConnectedNodes) {
            Preconditions.checkArgument(numberOfConnectedNodes > 0, "non-positive numberOfConnectedNodes");
            StringBuilder sb = new StringBuilder();
            sb.append("retryNextRequestTimestamp");
            sb.append(" > ? AND ");
            sb.append("remoteNodeId");
            sb.append(" IN(");
            for (int i = 0; i < numberOfConnectedNodes - 1; i++) {
                sb.append("?,");
            }
            sb.append("?)");
            return sb.toString();
        }

        private static String[] makeSelectionArgs(long currentTimeMillis, Collection<String> connectedNodes) {
            String[] strArr = new String[connectedNodes.size() + 1];
            strArr[0] = Long.toString(currentTimeMillis);
            int i = 1;
            for (String str : connectedNodes) {
                strArr[i] = str;
                i++;
            }
            return strArr;
        }
    }
}
