package com.google.android.music.store;

import android.database.sqlite.SQLiteStatement;

/* loaded from: classes2.dex */
public class CloudQueue {
    private int mId;
    private int mRepeatMode;
    private int mShuffleMode;
    private long mVersion;

    public String toString() {
        return "[mId=" + this.mId + ",mVersion=" + this.mVersion + ",mRepeatMode=" + this.mRepeatMode + ",mShuffleMode=" + this.mShuffleMode + ",]";
    }

    public static void update(DatabaseWrapper db, long version, int repeatMode, int shuffleMode) {
        SQLiteStatement compileStatement = db.compileStatement("insert or replace into CLOUD_QUEUE (Id, Version, RepeatMode, ShuffleMode) values (?, ?, ?, ?);");
        compileStatement.bindLong(1, 0L);
        compileStatement.bindLong(2, version);
        compileStatement.bindLong(3, repeatMode);
        compileStatement.bindLong(4, shuffleMode);
        compileStatement.execute();
    }
}
