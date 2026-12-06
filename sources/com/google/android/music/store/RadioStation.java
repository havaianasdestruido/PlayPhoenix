package com.google.android.music.store;

import android.accounts.Account;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;
import com.google.common.base.Optional;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class RadioStation extends Syncable {
    private static final String[] PROJECTION = {"RADIO_STATIONS.Id", "RADIO_STATIONS.ClientId", "RADIO_STATIONS.Name", "RADIO_STATIONS.Description", "RADIO_STATIONS.RecentTimestamp", "RADIO_STATIONS.ArtworkLocation", "RADIO_STATIONS.ArtworkType", "RADIO_STATIONS.SeedSourceId", "RADIO_STATIONS.SeedSourceType", "RADIO_STATIONS._sync_dirty", "RADIO_STATIONS._sync_version", "RADIO_STATIONS.SourceAccount", "RADIO_STATIONS.SourceId", "RADIO_STATIONS.HighlightColor", "RADIO_STATIONS.ProfileImage", "RADIO_STATIONS.IsInLibrary", "RADIO_STATIONS.ArtCompositeSquare", "RADIO_STATIONS.ArtCompositeWide", "RADIO_STATIONS.BylineText", "RADIO_STATIONS.ContentCategory"};
    private static final String[] TOMBSTONE_PROJECTION = {"Id", "SourceId", "_sync_version"};
    private static int TOMBSTONE_PROJECTION_INDEX_ID = 0;
    private static int TOMBSTONE_PROJECTION_SOURCE_ID = 1;
    private static int TOMBSTONE_PROJECTION_SOURCE_VERSION = 2;
    private String mArtCompositeSquare;
    private String mArtCompositeWide;
    private String mArtworkLocation;
    private int mArtworkType;
    private String mBylineText;
    private String mClientId;
    private String mContentCategory;
    private String mDescription;
    private String mHighlightColor;
    private long mId;
    private boolean mIsInLibrary;
    private String mName;
    private String mProfileImage;
    private long mRecentTimestampMicrosec;
    private String mSeedSourceId;
    private int mSeedSourceType;

    @Override // com.google.android.music.store.Syncable
    public void reset() {
        super.reset();
        this.mId = 0L;
        this.mClientId = null;
        this.mName = null;
        this.mDescription = null;
        this.mRecentTimestampMicrosec = 0L;
        this.mArtworkLocation = null;
        this.mArtworkType = 0;
        this.mSeedSourceId = null;
        this.mSeedSourceType = 0;
        this.mHighlightColor = null;
        this.mProfileImage = null;
        this.mIsInLibrary = false;
        this.mArtCompositeSquare = null;
        this.mArtCompositeWide = null;
        this.mBylineText = null;
        this.mContentCategory = null;
    }

    public String toString() {
        return "[mId=" + this.mId + ",mClientId=" + this.mClientId + ",mName=" + this.mName + ",mDescription=" + this.mDescription + ",mRecentTimestampMicrosec=" + this.mRecentTimestampMicrosec + ",mArtworkLocation=" + this.mArtworkLocation + ",mArtworkType=" + this.mArtworkType + ",mSeedSourceId=" + this.mSeedSourceId + ",mSeedSourceType=" + this.mSeedSourceType + ",mSourceAccount=" + this.mSourceAccount + ",mSourceVersion=" + this.mSourceVersion + ",mSourceId=" + this.mSourceId + ",mNeedsSync=" + this.mNeedsSync + ",mHighlightColor=" + this.mHighlightColor + ",mProfileImage=" + this.mProfileImage + ",mIsInLibrary=" + this.mIsInLibrary + ",mArtCompositeSquare=" + this.mArtCompositeSquare + ",mArtCompositeWide=" + this.mArtCompositeWide + ",mBylineText=" + this.mBylineText + "mContentCategory=" + this.mContentCategory + "]";
    }

    public final long getId() {
        return this.mId;
    }

    public final void setClientId(String clientId) {
        this.mClientId = clientId;
    }

    public final String getClientId() {
        return this.mClientId;
    }

    public final String getName() {
        return this.mName;
    }

    public final void setName(String name) {
        this.mName = name;
    }

    public final String getDescription() {
        return this.mDescription;
    }

    public final void setDescription(String description) {
        this.mDescription = description;
    }

    public final void setRecentTimestampMicrosec(long recentTimestamp) {
        this.mRecentTimestampMicrosec = recentTimestamp;
    }

    public final long getRecentTimestampMicrosec() {
        return this.mRecentTimestampMicrosec;
    }

    public final void setArtworkLocation(String location) {
        this.mArtworkLocation = location;
    }

    public final String getArtworkLocation() {
        return this.mArtworkLocation;
    }

    public final void setArtworkType(int type) {
        this.mArtworkType = type;
    }

    public final int getArtworkType() {
        return this.mArtworkType;
    }

    public final void setSeedSourceId(String seedSourceId) {
        this.mSeedSourceId = seedSourceId;
    }

    public final String getSeedSourceId() {
        return this.mSeedSourceId;
    }

    public final void setSeedSourceType(int type) {
        this.mSeedSourceType = type;
    }

    public final int getSeedSourceType() {
        return this.mSeedSourceType;
    }

    public final void setHighlightColor(String highlightColor) {
        this.mHighlightColor = highlightColor;
    }

    public final void setProfileImage(String profileImage) {
        this.mProfileImage = profileImage;
    }

    public final boolean getIsInLibrary() {
        return this.mIsInLibrary;
    }

    public final void setIsInLibrary(boolean isInLibrary) {
        this.mIsInLibrary = isInLibrary;
    }

    public String getArtCompositeWide() {
        return this.mArtCompositeWide;
    }

    public void setArtCompositeWide(String artCompositeWide) {
        this.mArtCompositeWide = artCompositeWide;
    }

    public String getBylineText() {
        return this.mBylineText;
    }

    public void setBylineText(String bylineText) {
        this.mBylineText = bylineText;
    }

    public Optional<String> getContentCategory() {
        return Optional.fromNullable(this.mContentCategory);
    }

    public void setContentCategory(String contentCategory) {
        this.mContentCategory = contentCategory;
    }

    public String getArtCompositeSquare() {
        return this.mArtCompositeSquare;
    }

    public void setArtCompositeSquare(String artCompositeSquare) {
        this.mArtCompositeSquare = artCompositeSquare;
    }

    public static SQLiteStatement compileInsertStatement(DatabaseWrapper db) {
        return db.compileStatement("insert into RADIO_STATIONS ( ClientId, Name, Description, RecentTimestamp, ArtworkLocation, ArtworkType, SeedSourceId, SeedSourceType, _sync_dirty, _sync_version, SourceAccount, SourceId, HighlightColor, ProfileImage, IsInLibrary, ArtCompositeSquare, ArtCompositeWide, BylineText, ContentCategory) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
    }

    public static SQLiteStatement compileUpdateStatement(DatabaseWrapper db) {
        return db.compileStatement("update RADIO_STATIONS set ClientId=?, Name=?, Description=?, RecentTimestamp=?, ArtworkLocation=?, ArtworkType=?, SeedSourceId=?, SeedSourceType=?, _sync_dirty=?, _sync_version=?, SourceAccount=?, SourceId=?, HighlightColor=?, ProfileImage=?, IsInLibrary=?, ArtCompositeSquare=?, ArtCompositeWide=?, BylineText=?, ContentCategory=?  where Id=?");
    }

    private void prepareInsertOrFullUpdate(SQLiteStatement statement) {
        long j;
        statement.clearBindings();
        String str = this.mClientId;
        if (str == null) {
            throw new InvalidDataException("Client id must be set before storing");
        }
        statement.bindString(1, str);
        if (this.mName == null) {
            this.mName = "";
        }
        statement.bindString(2, this.mName);
        String str2 = this.mDescription;
        if (str2 == null) {
            statement.bindNull(3);
        } else {
            statement.bindString(3, str2);
        }
        statement.bindLong(4, this.mRecentTimestampMicrosec);
        String str3 = this.mArtworkLocation;
        if (str3 == null) {
            statement.bindNull(5);
        } else {
            statement.bindString(5, str3);
        }
        statement.bindLong(6, this.mArtworkType);
        String str4 = this.mSeedSourceId;
        if (str4 == null) {
            throw new InvalidDataException("Seed source id must be set before storing");
        }
        statement.bindString(7, str4);
        statement.bindLong(8, this.mSeedSourceType);
        if (this.mNeedsSync) {
            j = 1;
        } else {
            j = 0;
        }
        statement.bindLong(9, j);
        if (this.mSourceVersion == null) {
            statement.bindNull(10);
        } else {
            statement.bindString(10, this.mSourceVersion);
        }
        statement.bindLong(11, this.mSourceAccount);
        if (this.mSourceId == null) {
            statement.bindNull(12);
        } else {
            statement.bindString(12, this.mSourceId);
        }
        String str5 = this.mHighlightColor;
        if (str5 == null) {
            statement.bindNull(13);
        } else {
            statement.bindString(13, str5);
        }
        String str6 = this.mProfileImage;
        if (str6 == null) {
            statement.bindNull(14);
        } else {
            statement.bindString(14, str6);
        }
        statement.bindLong(15, this.mIsInLibrary ? 1L : 0L);
        String str7 = this.mArtCompositeSquare;
        if (str7 == null) {
            statement.bindNull(16);
        } else {
            statement.bindString(16, str7);
        }
        String str8 = this.mArtCompositeWide;
        if (str8 == null) {
            statement.bindNull(17);
        } else {
            statement.bindString(17, str8);
        }
        String str9 = this.mBylineText;
        if (str9 == null) {
            statement.bindNull(18);
        } else {
            statement.bindString(18, str9);
        }
        String str10 = this.mContentCategory;
        if (str10 == null) {
            statement.bindNull(19);
        } else {
            statement.bindString(19, str10);
        }
    }

    public void populateFromFullProjectionCursor(Cursor c) {
        this.mId = c.getLong(0);
        this.mClientId = c.getString(1);
        this.mName = c.getString(2);
        if (c.isNull(3)) {
            this.mDescription = null;
        } else {
            this.mDescription = c.getString(3);
        }
        this.mRecentTimestampMicrosec = c.getLong(4);
        if (c.isNull(5)) {
            this.mArtworkLocation = null;
        } else {
            this.mArtworkLocation = c.getString(5);
        }
        this.mArtworkType = c.getInt(6);
        this.mSeedSourceType = c.getInt(8);
        this.mSeedSourceId = c.getString(7);
        if (c.isNull(10)) {
            this.mSourceVersion = null;
        } else {
            this.mSourceVersion = c.getString(10);
        }
        this.mNeedsSync = c.getInt(9) == 1;
        this.mSourceAccount = c.getInt(11);
        if (c.isNull(10)) {
            this.mSourceId = null;
        } else {
            this.mSourceId = c.getString(12);
        }
        if (c.isNull(13)) {
            this.mHighlightColor = null;
        } else {
            this.mHighlightColor = c.getString(13);
        }
        if (c.isNull(14)) {
            this.mProfileImage = null;
        } else {
            this.mProfileImage = c.getString(14);
        }
        this.mIsInLibrary = c.getInt(15) == 1;
        if (c.isNull(16)) {
            this.mArtCompositeSquare = null;
        } else {
            this.mArtCompositeSquare = c.getString(16);
        }
        if (c.isNull(17)) {
            this.mArtCompositeWide = null;
        } else {
            this.mArtCompositeWide = c.getString(17);
        }
        if (c.isNull(18)) {
            this.mBylineText = null;
        } else {
            this.mBylineText = c.getString(18);
        }
        if (c.isNull(19)) {
            this.mContentCategory = null;
        } else {
            this.mContentCategory = c.getString(19);
        }
    }

    public long insert(SQLiteStatement insertStatement) {
        if (this.mId != 0) {
            throw new InvalidDataException("The local id of a radio station must not be set for an insert.");
        }
        if (this.mClientId == null) {
            this.mClientId = Store.generateClientId();
        }
        prepareInsertOrFullUpdate(insertStatement);
        long executeInsert = insertStatement.executeInsert();
        if (executeInsert == -1) {
            throw new RuntimeException("Failed to insert into radio stations");
        }
        this.mId = executeInsert;
        return executeInsert;
    }

    public void update(SQLiteStatement updateStatement) {
        if (this.mId == 0) {
            throw new InvalidDataException("Object cannot be updated before it's created");
        }
        prepareInsertOrFullUpdate(updateStatement);
        updateStatement.bindLong(20, this.mId);
        updateStatement.execute();
    }

    boolean delete(DatabaseWrapper db, boolean sync) {
        long j = this.mId;
        if (j == 0) {
            throw new InvalidDataException("Cannot delete object that was not loaded or created");
        }
        boolean z = db.delete("RADIO_STATIONS", "Id=?", new String[]{String.valueOf(j)}) > 0;
        if (sync && z) {
            createTombstoneIfNeeded(db, "RADIO_STATION_TOMBSTONES");
        }
        if (z) {
            deleteRadioSongs(db, this.mId);
        }
        return z;
    }

    public static boolean deleteById(Store store, long radioStationId) {
        DatabaseWrapper beginWriteTxn = store.beginWriteTxn();
        try {
            RadioStation read = read(beginWriteTxn, radioStationId);
            if (read == null) {
                return false;
            }
            return read.delete(beginWriteTxn, false);
        } finally {
            store.endWriteTxn(beginWriteTxn, true);
        }
    }

    public static void deleteBySourceInfo(DatabaseWrapper db, int sourceAccount, String sourceId) {
        RadioStation read = read(db, Integer.toString(sourceAccount), sourceId);
        if (read != null) {
            read.delete(db, false);
        }
    }

    static int deleteRadioSongs(DatabaseWrapper db, long radioStationId) {
        return db.delete("RADIO_SONGS", "RadioStationId=?", new String[]{String.valueOf(radioStationId)});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int deleteSubmittedRadioSongs(DatabaseWrapper db, long radioStationId) {
        return db.delete("RADIO_SONGS", "RadioStationId=? AND State=?", new String[]{String.valueOf(radioStationId), String.valueOf(1000)});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int markNewRadioSongsAsSubmitted(DatabaseWrapper db, long radioStationId) {
        ContentValues contentValues = new ContentValues(1);
        contentValues.put("State", (Integer) 1000);
        return db.update("RADIO_SONGS", contentValues, "RadioStationId=? AND State=?", new String[]{String.valueOf(radioStationId), String.valueOf(0)});
    }

    public static int addRadioSongs(DatabaseWrapper db, long radioStationId, List<Long> musicIds) throws SQLException {
        ContentValues contentValues = new ContentValues();
        contentValues.put("RadioStationId", Long.valueOf(radioStationId));
        int i = 0;
        for (Long l : musicIds) {
            if (l != null) {
                contentValues.put("MusicId", l);
                db.insertOrThrow("RADIO_SONGS", contentValues);
                i++;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<ContentIdentifier> getSubmittedRadioSongIds(Store store, long radioStationId) {
        DatabaseWrapper beginRead = store.beginRead();
        try {
            return getRadioSongIds(beginRead, radioStationId, 1000);
        } finally {
            store.endRead(beginRead);
        }
    }

    private static List<ContentIdentifier> getRadioSongIds(DatabaseWrapper db, long radioStationId, int state) {
        ArrayList arrayList = new ArrayList();
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            columnIndexableCursor = db.query("RADIO_SONGS JOIN MUSIC ON (RADIO_SONGS.MusicId=MUSIC.Id) ", new String[]{"MUSIC.Id", "Domain"}, "RadioStationId=? AND State=?", new String[]{String.valueOf(radioStationId), String.valueOf(state)}, (String) null, (String) null, "RADIO_SONGS.Id");
            if (columnIndexableCursor != null && columnIndexableCursor.moveToFirst()) {
                arrayList.add(new ContentIdentifier(columnIndexableCursor.getLong(0), ContentIdentifier.Domain.fromDBValue(columnIndexableCursor.getInt(1))));
            }
            return arrayList;
        } finally {
            IOUtils.safeClose(columnIndexableCursor);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int deleteOrphanedRadioSongs(DatabaseWrapper db) {
        return db.delete("RADIO_SONGS", "RADIO_SONGS.Id IN (SELECT rs.Id FROM RADIO_SONGS as rs  LEFT JOIN MUSIC ON ( rs.MusicId=MUSIC.Id ) WHERE MUSIC.Id IS NULL )", null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int deleteNewSongs(DatabaseWrapper db, long radioStationId) {
        return db.delete("RADIO_SONGS", "Id=? AND State=?", new String[]{String.valueOf(radioStationId), String.valueOf(0)});
    }

    public static RadioStation read(Context context, long localId) {
        Store store = Store.getInstance(context);
        DatabaseWrapper beginRead = store.beginRead();
        try {
            return read(beginRead, localId);
        } finally {
            store.endRead(beginRead);
        }
    }

    public static RadioStation read(DatabaseWrapper db, long localId) {
        ColumnIndexableCursor query = db.query("RADIO_STATIONS", PROJECTION, "Id=?", new String[]{String.valueOf(localId)}, (String) null, (String) null, (String) null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    RadioStation radioStation = new RadioStation();
                    radioStation.populateFromFullProjectionCursor(query);
                    return radioStation;
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }
        return null;
    }

    public static RadioStation read(DatabaseWrapper db, String sourceAccount, String sourceId) {
        ColumnIndexableCursor query = db.query("RADIO_STATIONS", PROJECTION, "SourceAccount=? AND SourceId=?", new String[]{sourceAccount, sourceId}, (String) null, (String) null, (String) null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    RadioStation radioStation = new RadioStation();
                    radioStation.populateFromFullProjectionCursor(query);
                    return radioStation;
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }
        return null;
    }

    public static RadioStation readEphemeralStation(DatabaseWrapper db, String seedId, int seedType) {
        ColumnIndexableCursor query = db.query("RADIO_STATIONS", PROJECTION, "SeedSourceId=? AND SeedSourceType=? AND SourceId IS NULL", new String[]{seedId, String.valueOf(seedType)}, (String) null, (String) null, (String) null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    RadioStation radioStation = new RadioStation();
                    radioStation.populateFromFullProjectionCursor(query);
                    return radioStation;
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }
        return null;
    }

    public static Cursor getRadioStationsToSync(DatabaseWrapper db) {
        return db.query("RADIO_STATIONS", PROJECTION, "RADIO_STATIONS._sync_dirty=1", (String[]) null, (String) null, (String) null, (String) null);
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

    public static Cursor getRadioStationTombstones(DatabaseWrapper db) {
        return db.query("RADIO_STATION_TOMBSTONES", TOMBSTONE_PROJECTION, (String) null, (String[]) null, (String) null, (String) null, (String) null);
    }

    public static int getSuggestedRadioSeedType(String seedId) {
        if (TextUtils.isEmpty(seedId)) {
            throw new IllegalArgumentException("empty seed id to check");
        }
        if (seedId.startsWith("T")) {
            return 2;
        }
        return 1;
    }

    public static long addRadioBySeedIdAndType(DatabaseWrapper db, Account account, String seedId, int seedType, String name, String urls, String artCompositeSquare, String artCompositeWide, String description, String highlightColor, String profileImage, String bylineText, String contentCategory) {
        RadioStation radioStation = new RadioStation();
        radioStation.setClientId(Store.generateClientId());
        radioStation.setSeedSourceId(seedId);
        radioStation.setSeedSourceType(seedType);
        radioStation.setName(name);
        radioStation.setArtworkLocation(urls);
        radioStation.setArtworkType(1);
        radioStation.setDescription(description);
        radioStation.setHighlightColor(highlightColor);
        radioStation.setProfileImage(profileImage);
        radioStation.setSourceAccount(Store.computeAccountHash(account));
        radioStation.setArtCompositeSquare(artCompositeSquare);
        radioStation.setArtCompositeWide(artCompositeWide);
        radioStation.setBylineText(bylineText);
        radioStation.setContentCategory(contentCategory);
        try {
            return radioStation.insert(compileInsertStatement(db));
        } catch (RuntimeException e) {
            Log.w("RadioStation", "Failed to insert recommended radio into radio station table, skipping");
            return -1L;
        }
    }
}
