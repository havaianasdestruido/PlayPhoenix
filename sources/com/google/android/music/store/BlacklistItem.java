package com.google.android.music.store;

import android.accounts.Account;
import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.store.Schema;
import java.util.List;

/* loaded from: classes2.dex */
public class BlacklistItem extends Syncable {
    private static final String[] PROJECTION = {"MAINSTAGE_BLACKLIST.Id", "MAINSTAGE_BLACKLIST.AlbumArtist", "MAINSTAGE_BLACKLIST.AlbumTitle", "MAINSTAGE_BLACKLIST.AlbumLocalId", "MAINSTAGE_BLACKLIST.AlbumMetajamId", "MAINSTAGE_BLACKLIST.ListShareToken", "MAINSTAGE_BLACKLIST.RadioRemoteId", "MAINSTAGE_BLACKLIST.RadioSeedId", "MAINSTAGE_BLACKLIST.RadioSeedType", "MAINSTAGE_BLACKLIST.ReasonType", "MAINSTAGE_BLACKLIST.DismissDate", "MAINSTAGE_BLACKLIST._sync_version", "MAINSTAGE_BLACKLIST.SourceAccount", "MAINSTAGE_BLACKLIST.SourceId", "MAINSTAGE_BLACKLIST._sync_dirty"};
    private String mAlbumArtist;
    private long mAlbumLocalId;
    private String mAlbumMetajamId;
    private String mAlbumTitle;
    private long mDismissDate;
    private long mId;
    private String mListShareToken;
    private String mRadioRemoteId;
    private String mRadioSeedId;
    private int mRadioSeedType;
    private int mReasonType;

    @Override // com.google.android.music.store.Syncable
    public void reset() {
        super.reset();
        this.mId = -1L;
        this.mAlbumArtist = null;
        this.mAlbumTitle = null;
        this.mAlbumLocalId = -1L;
        this.mAlbumMetajamId = null;
        this.mListShareToken = null;
        this.mRadioRemoteId = null;
        this.mRadioSeedId = null;
        this.mRadioSeedType = 0;
        this.mReasonType = Schema.MainstageBlacklist.REASON_TYPE_VALUE_UNKNOWN;
        this.mDismissDate = 0L;
    }

    public long getId() {
        return this.mId;
    }

    public String getAlbumArtist() {
        return this.mAlbumArtist;
    }

    public void setAlbumArtist(String albumArtist) {
        this.mAlbumArtist = albumArtist;
    }

    public String getAlbumTitle() {
        return this.mAlbumTitle;
    }

    public void setAlbumTitle(String albumTitle) {
        this.mAlbumTitle = albumTitle;
    }

    public long getAlbumLocalId() {
        return this.mAlbumLocalId;
    }

    public void setAlbumLocalId(long albumLocalId) {
        this.mAlbumLocalId = albumLocalId;
    }

    public String getAlbumMetajamId() {
        return this.mAlbumMetajamId;
    }

    public void setAlbumMetajamId(String albumMetajamId) {
        this.mAlbumMetajamId = albumMetajamId;
    }

    public String getListShareToken() {
        return this.mListShareToken;
    }

    public void setListShareToken(String listShareToken) {
        this.mListShareToken = listShareToken;
    }

    public String getRadioRemoteId() {
        return this.mRadioRemoteId;
    }

    public void setRadioRemoteId(String radioRemoteId) {
        this.mRadioRemoteId = radioRemoteId;
    }

    public String getRadioSeedId() {
        return this.mRadioSeedId;
    }

    public void setRadioSeedId(String radioSeedId) {
        this.mRadioSeedId = radioSeedId;
    }

    public int getRadioSeedType() {
        return this.mRadioSeedType;
    }

    public void setRadioSeedType(int radioSeedType) {
        this.mRadioSeedType = radioSeedType;
    }

    public int getReasonType() {
        return this.mReasonType;
    }

    public void setReasonType(int reasonType) {
        this.mReasonType = reasonType;
    }

    public long getDismissDate() {
        return this.mDismissDate;
    }

    public void setDismissDate(long dismissDate) {
        this.mDismissDate = dismissDate;
    }

    public static Cursor getBlacklistItemsToSync(DatabaseWrapper db) {
        return db.query("MAINSTAGE_BLACKLIST", PROJECTION, "MAINSTAGE_BLACKLIST._sync_dirty=1", (String[]) null, (String) null, (String) null, (String) null);
    }

    public void populateFromFullProjectionCursor(Cursor c) {
        this.mId = c.getLong(0);
        if (c.isNull(1)) {
            this.mAlbumArtist = null;
        } else {
            this.mAlbumArtist = c.getString(1);
        }
        if (c.isNull(2)) {
            this.mAlbumTitle = null;
        } else {
            this.mAlbumTitle = c.getString(2);
        }
        if (c.isNull(3)) {
            this.mAlbumLocalId = -1L;
        } else {
            this.mAlbumLocalId = c.getLong(3);
        }
        if (c.isNull(4)) {
            this.mAlbumMetajamId = null;
        } else {
            this.mAlbumMetajamId = c.getString(4);
        }
        if (c.isNull(5)) {
            this.mListShareToken = null;
        } else {
            this.mListShareToken = c.getString(5);
        }
        if (c.isNull(6)) {
            this.mRadioRemoteId = null;
        } else {
            this.mRadioRemoteId = c.getString(6);
        }
        if (c.isNull(7)) {
            this.mRadioSeedId = null;
        } else {
            this.mRadioSeedId = c.getString(7);
        }
        if (c.isNull(8)) {
            this.mRadioSeedType = 0;
        } else {
            this.mRadioSeedType = c.getInt(8);
        }
        if (c.isNull(9)) {
            this.mReasonType = Schema.MainstageBlacklist.REASON_TYPE_VALUE_UNKNOWN;
        } else {
            this.mReasonType = c.getInt(9);
        }
        if (c.isNull(10)) {
            this.mDismissDate = 0L;
        } else {
            this.mDismissDate = c.getLong(10);
        }
        if (c.isNull(11)) {
            this.mSourceVersion = null;
        } else {
            this.mSourceVersion = c.getString(11);
        }
        this.mNeedsSync = c.getInt(14) == 1;
        this.mSourceAccount = c.getInt(12);
        if (c.isNull(11)) {
            this.mSourceId = null;
        } else {
            this.mSourceId = c.getString(13);
        }
    }

    public static SQLiteStatement compileInsertStatement(DatabaseWrapper db) {
        return db.compileStatement("insert into MAINSTAGE_BLACKLIST ( AlbumArtist, AlbumTitle, AlbumLocalId, AlbumMetajamId, ListShareToken, RadioRemoteId, RadioSeedId, RadioSeedType, ReasonType, DismissDate, _sync_version, SourceAccount, SourceId, _sync_dirty) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
    }

    public long insert(SQLiteStatement insertStatement) {
        if (this.mId != -1) {
            throw new InvalidDataException("The local id of a blacklist item must not be set for an insert.");
        }
        prepareInsertOrFullUpdate(insertStatement);
        long executeInsert = insertStatement.executeInsert();
        if (executeInsert == -1) {
            throw new RuntimeException("Failed to insert into dismissed item");
        }
        this.mId = executeInsert;
        return executeInsert;
    }

    private void prepareInsertOrFullUpdate(SQLiteStatement statement) {
        statement.clearBindings();
        if (this.mAlbumLocalId >= 0 || !TextUtils.isEmpty(this.mAlbumMetajamId)) {
            long j = this.mAlbumLocalId;
            if (j < 0) {
                statement.bindNull(3);
            } else {
                statement.bindLong(3, j);
            }
            if (TextUtils.isEmpty(this.mAlbumMetajamId)) {
                statement.bindNull(4);
            } else {
                statement.bindString(4, this.mAlbumMetajamId);
            }
            if (TextUtils.isEmpty(this.mAlbumArtist)) {
                statement.bindNull(1);
            } else {
                statement.bindString(1, this.mAlbumArtist);
            }
            if (TextUtils.isEmpty(this.mAlbumTitle)) {
                statement.bindNull(2);
            } else {
                statement.bindString(2, this.mAlbumTitle);
            }
            addNullListBindings(statement);
            addNullRadioBindings(statement);
        } else if (!TextUtils.isEmpty(this.mListShareToken)) {
            statement.bindString(5, this.mListShareToken);
            addNullAlbumBindings(statement);
            addNullRadioBindings(statement);
        } else if (!TextUtils.isEmpty(this.mRadioSeedId)) {
            statement.bindString(7, this.mRadioSeedId);
            if (TextUtils.isEmpty(this.mRadioRemoteId)) {
                statement.bindNull(6);
            } else {
                statement.bindString(6, this.mRadioRemoteId);
            }
            int i = this.mRadioSeedType;
            if (i < 0) {
                throw new InvalidDataException("Radio seed type must be set before storing");
            }
            statement.bindLong(8, i);
            addNullAlbumBindings(statement);
            addNullListBindings(statement);
        } else {
            throw new InvalidDataException("No identifier set before storing");
        }
        statement.bindLong(10, this.mDismissDate);
        statement.bindLong(9, this.mReasonType);
        statement.bindLong(14, this.mNeedsSync ? 1L : 0L);
        if (this.mSourceVersion == null) {
            statement.bindNull(11);
        } else {
            statement.bindString(11, this.mSourceVersion);
        }
        statement.bindLong(12, this.mSourceAccount);
        if (this.mSourceId == null) {
            statement.bindNull(13);
        } else {
            statement.bindString(13, this.mSourceId);
        }
    }

    private void addNullAlbumBindings(SQLiteStatement statement) {
        statement.bindNull(3);
        statement.bindNull(4);
        statement.bindNull(1);
        statement.bindNull(2);
    }

    private void addNullListBindings(SQLiteStatement statement) {
        statement.bindNull(5);
    }

    private void addNullRadioBindings(SQLiteStatement statement) {
        statement.bindNull(6);
        statement.bindNull(7);
        statement.bindNull(8);
    }

    public static long replaceStaleItems(Account account, Store store, List<BlacklistItem> items) {
        DatabaseWrapper beginWriteTxn = store.beginWriteTxn();
        long j = 0;
        if (items == null) {
            Log.wtf("BlacklistItem", "No list proivded to replace stale blacklist items");
            return 0L;
        }
        try {
            int delete = beginWriteTxn.delete("MAINSTAGE_BLACKLIST", "_sync_dirty=?", new String[]{String.valueOf(0)});
            StringBuilder sb = new StringBuilder(36);
            sb.append(delete);
            sb.append(" blacklist items deleted.");
            Log.d("BlacklistItem", sb.toString());
            SQLiteStatement compileInsertStatement = compileInsertStatement(beginWriteTxn);
            for (BlacklistItem blacklistItem : items) {
                try {
                    blacklistItem.insert(compileInsertStatement);
                    if (j < blacklistItem.mDismissDate) {
                        j = blacklistItem.mDismissDate;
                    }
                } catch (RuntimeException e) {
                    String valueOf = String.valueOf(blacklistItem);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 25);
                    sb2.append("Ignoring blacklist item: ");
                    sb2.append(valueOf);
                    Log.w("BlacklistItem", sb2.toString(), e);
                }
            }
            store.endWriteTxn(beginWriteTxn, true);
            return j;
        } catch (Throwable th) {
            store.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }
}
