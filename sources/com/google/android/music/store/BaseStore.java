package com.google.android.music.store;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import com.google.android.music.log.Log;
import com.google.android.music.utils.MusicUtils;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public abstract class BaseStore {
    private Context mContext;
    private DatabaseWrapper mDatabaseWrapper;
    private DbHelper mDbOpener;
    private final AtomicBoolean mDowngraded = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes2.dex */
    public interface DbHelper {
        void close();

        String getDBPath();

        SQLiteDatabase getWritableDatabase() throws DowngradeException;
    }

    protected abstract DbHelper createDatabaseHelper(Context context);

    protected abstract int getDatabaseVersionInternal();

    /* JADX INFO: Access modifiers changed from: protected */
    public BaseStore(Context context) {
        MusicUtils.assertMainProcess(context, "Store being initialized in wrong process");
        this.mContext = context;
        String simpleName = getClass().getSimpleName();
        int databaseVersionInternal = getDatabaseVersionInternal();
        StringBuilder sb = new StringBuilder(String.valueOf(simpleName).length() + 30);
        sb.append(simpleName);
        sb.append(" database version: ");
        sb.append(databaseVersionInternal);
        Log.i("BaseStore", sb.toString());
        this.mDbOpener = createDatabaseHelper(this.mContext);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Context getContext() {
        return this.mContext;
    }

    public DatabaseWrapper beginRead() {
        return getDatabase();
    }

    public void endRead(DatabaseWrapper db) {
    }

    public DatabaseWrapper beginWriteTxn() {
        DatabaseWrapper database = getDatabase();
        database.beginTransaction();
        return database;
    }

    public void endWriteTxn(DatabaseWrapper db, boolean success) {
        db.endTransaction(success);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public DatabaseWrapper getDatabase() {
        if (!isDbAllowedOnMainThread()) {
            MusicUtils.assertNotMainThreadIfDev();
        }
        try {
            return getDatabaseWrapper(null);
        } catch (SQLiteException e) {
            if (this.mDbOpener.getDBPath() != null) {
                Log.e("BaseStore", "Error trying to open the DB", e);
                return downgrade(this.mDbOpener.getDBPath());
            }
            throw e;
        } catch (DowngradeException e2) {
            return downgrade(e2.getFilepath());
        }
    }

    protected boolean isDbAllowedOnMainThread() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public DatabaseWrapper getDatabaseWrapper(SQLiteDatabase db) {
        if (db == null) {
            db = this.mDbOpener.getWritableDatabase();
        }
        DatabaseWrapper databaseWrapper = this.mDatabaseWrapper;
        if (databaseWrapper == null || !databaseWrapper.isWrappingDatabase(db)) {
            this.mDatabaseWrapper = new DatabaseWrapper(db);
        }
        return this.mDatabaseWrapper;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public DatabaseWrapper downgrade(String path) {
        DatabaseWrapper databaseWrapper;
        synchronized (this.mDowngraded) {
            if (!this.mDowngraded.get()) {
                this.mDbOpener.close();
                if (new File(path).delete()) {
                    String valueOf = String.valueOf(path);
                    Log.i("BaseStore", valueOf.length() != 0 ? "Successfully deleted old database file at ".concat(valueOf) : new String("Successfully deleted old database file at "));
                } else {
                    String valueOf2 = String.valueOf(path);
                    Log.e("BaseStore", valueOf2.length() != 0 ? "Failed to delete old database file at ".concat(valueOf2) : new String("Failed to delete old database file at "));
                }
                this.mDowngraded.set(true);
            }
            databaseWrapper = getDatabaseWrapper(null);
        }
        return databaseWrapper;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void configureDatabaseConnection(SQLiteDatabase db) {
        db.disableWriteAheadLogging();
    }
}
