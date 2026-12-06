package com.google.android.music.store;

import android.content.ContentValues;
import android.util.Log;

/* loaded from: classes2.dex */
public abstract class Syncable {
    protected boolean mNeedsSync;
    protected int mSourceAccount;
    protected String mSourceId;
    protected String mSourceVersion;

    public void reset() {
        this.mSourceAccount = 0;
        this.mSourceVersion = null;
        this.mSourceId = null;
        this.mNeedsSync = false;
    }

    public final String getSourceId() {
        return this.mSourceId;
    }

    public final void setSourceId(String sourceId) {
        this.mSourceId = sourceId;
    }

    public final String getSourceVersion() {
        return this.mSourceVersion;
    }

    public final void setSourceVersion(String sourceVersion) {
        this.mSourceVersion = sourceVersion;
    }

    public final int getSourceAccount() {
        return this.mSourceAccount;
    }

    public final void setSourceAccount(int sourceAccount) {
        this.mSourceAccount = sourceAccount;
    }

    public final boolean doesNeedSync() {
        return this.mNeedsSync;
    }

    public final void setNeedsSync(boolean needsSync) {
        this.mNeedsSync = needsSync;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean createTombstoneIfNeeded(DatabaseWrapper db, final String tombstoneTable) {
        if (this.mSourceAccount != 0 && this.mSourceId != null) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("SourceAccount", Integer.valueOf(this.mSourceAccount));
            contentValues.put("SourceId", this.mSourceId);
            String str = this.mSourceVersion;
            if (str != null) {
                contentValues.put("_sync_version", str);
            }
            if (db.insertWithOnConflict(tombstoneTable, null, contentValues, 5) == -1) {
                Log.wtf("Syncable", "Failed to created a tombstone");
            } else {
                return true;
            }
        }
        return false;
    }
}
