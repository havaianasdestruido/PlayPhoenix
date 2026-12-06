package com.google.android.music.store;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.store.Schema;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;

@Deprecated
/* loaded from: classes2.dex */
public class OldMusicFile50 extends Syncable {
    static final String[] FULL_PROJECTION = {"MUSIC.Id", "SourceAccount", "SourceId", "_sync_version", "Size", "FileType", "FileDate", "LocalCopyPath", "LocalCopyType", "Title", "Album", "Artist", "AlbumArtist", "Composer", "Genre", "Year", "Duration", "TrackCount", "TrackNumber", "DiscCount", "DiscNumber", "Compilation", "BitRate", "AlbumArtLocation", "SongId", "AlbumId", "AlbumArtistId", "GenreId", "CanonicalName", "CanonicalAlbum", "CanonicalAlbumArtist", "CanonicalGenre", "PlayCount", "LastPlayDate", "AlbumArtistOrigin", "LocalCopySize", "LocalCopyBitrate", "TrackType", "ArtistOrigin", "ArtistId", "CanonicalArtist", "Rating", "_sync_dirty", "StoreId", "StoreAlbumId", "LocalCopyStorageType", "Domain"};
    private long mAddedTime;
    private String mAlbumArtLocation;
    private String mAlbumArtist;
    private long mAlbumArtistId;
    private long mAlbumId;
    private String mAlbumName;
    private int mBitrate;
    private String mCanonicalAlbum;
    private String mCanonicalAlbumArtist;
    private String mCanonicalGenre;
    private String mCanonicalTitle;
    private String mCanonicalTrackArtist;
    private boolean mCompilation;
    private String mComposer;
    private short mDiscCount;
    private short mDiscPosition;
    private long mDurationInMilliSec;
    private String mGenre;
    private long mGenreId;
    private long mLastPlayDate;
    private int mLocalCopyBitrate;
    private String mLocalCopyPath;
    private long mLocalCopySize;
    private long mLocalId;
    private int mPlayCount;
    private long mSize;
    private long mSongId;
    private String mStoreAlbumId;
    private String mStoreSongId;
    private String mTitle;
    private String mTrackArtist;
    private long mTrackArtistId;
    private short mTrackCountInAlbum;
    private short mTrackPositionInAlbum;
    private short mYear;
    private int mTrackType = 0;
    private int mFileType = 0;
    private int mLocalCopyType = 0;
    private int mLocalCopyStorageType = 0;
    private int mTrackArtistOrigin = 0;
    private int mAlbumArtistOrigin = 0;
    private boolean mAlbumArtLocationChanged = false;
    private int mDomain = 0;
    private int mRating = 0;
    private TagNormalizer mNormalizer = TagNormalizer.getDefaultInstance();

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("id=");
        sb.append(this.mLocalId);
        sb.append("; ");
        sb.append("account=");
        sb.append(this.mSourceAccount);
        sb.append("; ");
        sb.append("sourceId=");
        sb.append(this.mSourceId);
        sb.append("; ");
        sb.append("addedTime=");
        sb.append(this.mAddedTime);
        sb.append("; ");
        sb.append("size=");
        sb.append(this.mSize);
        sb.append("; ");
        sb.append("fileType=");
        sb.append(this.mFileType);
        sb.append("; ");
        sb.append("localPath=");
        sb.append(this.mLocalCopyPath);
        sb.append("; ");
        sb.append("localCopyType=");
        sb.append(this.mLocalCopyType);
        sb.append("; ");
        sb.append("localCopyStorageType=");
        sb.append(this.mLocalCopyStorageType);
        sb.append("; ");
        sb.append("title=");
        sb.append(this.mTitle);
        sb.append("; ");
        sb.append("artist=");
        sb.append(this.mTrackArtist);
        sb.append("; ");
        sb.append("artistOrigin=");
        sb.append(this.mTrackArtistOrigin);
        sb.append("; ");
        sb.append("albumArtist=");
        sb.append(this.mAlbumArtist);
        sb.append("; ");
        sb.append("albumArtistOrigin=");
        sb.append(this.mAlbumArtistOrigin);
        sb.append("; ");
        sb.append("album=");
        sb.append(this.mAlbumName);
        sb.append("; ");
        sb.append("composer=");
        sb.append(this.mComposer);
        sb.append("; ");
        sb.append("genre=");
        sb.append(this.mGenre);
        sb.append("; ");
        sb.append("position=");
        sb.append((int) this.mTrackPositionInAlbum);
        sb.append("; ");
        sb.append("year=");
        sb.append((int) this.mYear);
        sb.append("; ");
        sb.append("artLocation=");
        sb.append(this.mAlbumArtLocation);
        sb.append("; ");
        sb.append("rating=");
        sb.append(this.mRating);
        sb.append(": ");
        if (!TextUtils.isEmpty(this.mStoreSongId)) {
            sb.append("storeSongId=");
            sb.append(this.mStoreSongId);
            sb.append(": ");
        }
        if (!TextUtils.isEmpty(this.mStoreAlbumId)) {
            sb.append("storeAlbumId=");
            sb.append(this.mStoreAlbumId);
            sb.append(": ");
        }
        return sb.toString();
    }

    private final void setTrackArtist(String trackArtist, int trackArtistOrigin) {
        if (this.mTrackArtistOrigin != trackArtistOrigin || stringChanged(this.mTrackArtist, trackArtist)) {
            this.mTrackArtist = trackArtist;
            this.mTrackArtistOrigin = trackArtistOrigin;
            this.mCanonicalTrackArtist = null;
            this.mTrackArtistId = 0L;
            if (this.mAlbumArtistOrigin == 1) {
                if (trackArtistOrigin == 1) {
                    throw new IllegalArgumentException("Both track artist and album artist can't be derived");
                }
                setAlbumArtist(trackArtist, 1);
            }
        }
    }

    private final void setAlbumArtist(String albumArtist, int albumArtistOrigin) {
        if (this.mAlbumArtistOrigin != albumArtistOrigin || stringChanged(this.mAlbumArtist, albumArtist)) {
            this.mAlbumArtist = albumArtist;
            this.mAlbumArtistId = 0L;
            this.mCanonicalAlbumArtist = null;
            this.mAlbumId = 0L;
            this.mSongId = 0L;
            this.mAlbumArtistOrigin = albumArtistOrigin;
        }
    }

    private static boolean stringChanged(String oldValue, String newValue) {
        if (oldValue == null) {
            return newValue != null && newValue.length() > 0;
        } else if (newValue == null) {
            return oldValue.length() > 0;
        } else {
            return !oldValue.equals(newValue);
        }
    }

    @Override // com.google.android.music.store.Syncable
    public void reset() {
        super.reset();
        this.mLocalId = 0L;
        this.mTrackType = 0;
        this.mAddedTime = 0L;
        this.mSize = 0L;
        this.mFileType = 0;
        this.mAddedTime = 0L;
        this.mLocalCopyPath = null;
        this.mLocalCopyType = 0;
        this.mLocalCopySize = 0L;
        this.mLocalCopyBitrate = 0;
        this.mLocalCopyStorageType = 0;
        this.mPlayCount = 0;
        this.mLastPlayDate = 0L;
        this.mTitle = null;
        this.mTrackArtist = null;
        this.mTrackArtistOrigin = 0;
        this.mAlbumArtist = null;
        this.mAlbumArtistOrigin = 0;
        this.mAlbumName = null;
        this.mComposer = null;
        this.mGenre = null;
        this.mYear = (short) 0;
        this.mTrackCountInAlbum = (short) 0;
        this.mTrackPositionInAlbum = (short) 0;
        this.mDiscCount = (short) 0;
        this.mDiscPosition = (short) 0;
        this.mCompilation = false;
        this.mBitrate = 0;
        this.mDurationInMilliSec = 0L;
        this.mAlbumArtLocation = null;
        this.mAlbumArtLocationChanged = false;
        this.mRating = 0;
        this.mStoreSongId = null;
        this.mStoreAlbumId = null;
        this.mDomain = 0;
        resetDerivedFields();
    }

    public void resetDerivedFields() {
        this.mSongId = 0L;
        this.mAlbumArtistId = 0L;
        this.mTrackArtistId = 0L;
        this.mAlbumId = 0L;
        this.mGenreId = 0L;
        this.mCanonicalTitle = null;
        this.mCanonicalAlbum = null;
        this.mCanonicalAlbumArtist = null;
        this.mCanonicalTrackArtist = null;
        this.mCanonicalGenre = null;
    }

    private void prepareInsertOrFullUpdate(SQLiteStatement statement) {
        if (this.mSourceId == null || this.mSourceId.length() == 0) {
            throw new InvalidDataException("Source id must be set before saving to DB");
        }
        boolean z = !TextUtils.isEmpty(this.mStoreSongId);
        int i = this.mTrackType;
        boolean z2 = i == 1 || i == 3 || i == 2;
        if (z && !z2) {
            String str = this.mStoreSongId;
            String str2 = this.mSourceId;
            String str3 = this.mTitle;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 95 + String.valueOf(str2).length() + String.valueOf(str3).length());
            sb.append("Store song id is set for track that is not promo or purchase. Store song id: ");
            sb.append(str);
            sb.append(" ServerId:");
            sb.append(str2);
            sb.append(" Title: ");
            sb.append(str3);
            throw new InvalidDataException(sb.toString());
        }
        boolean z3 = !TextUtils.isEmpty(this.mStoreAlbumId);
        if (z3 && !z2) {
            String str4 = this.mStoreAlbumId;
            String str5 = this.mSourceId;
            String str6 = this.mTitle;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 97 + String.valueOf(str5).length() + String.valueOf(str6).length());
            sb2.append("Store album ID is set for track that is not promo or purchase. Store album ID: ");
            sb2.append(str4);
            sb2.append(" ServerId:");
            sb2.append(str5);
            sb2.append(" Title: ");
            sb2.append(str6);
            throw new InvalidDataException(sb2.toString());
        }
        boolean isEmpty = TextUtils.isEmpty(this.mLocalCopyPath);
        int i2 = this.mLocalCopyStorageType;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    if (isEmpty) {
                        throw new InvalidDataException("Local path is not set for storage type EXTERNAL");
                    }
                } else {
                    int i3 = this.mLocalCopyStorageType;
                    StringBuilder sb3 = new StringBuilder(32);
                    sb3.append("Invalid storage type:");
                    sb3.append(i3);
                    throw new InvalidDataException(sb3.toString());
                }
            } else if (isEmpty) {
                throw new InvalidDataException("Local path is not set for storage type INTERNAL");
            }
        } else if (!isEmpty) {
            String valueOf = String.valueOf(this.mLocalCopyPath);
            throw new InvalidDataException(valueOf.length() != 0 ? "Local path is set for storage type NONE: ".concat(valueOf) : new String("Local path is set for storage type NONE: "));
        }
        setDerivedFields();
        statement.clearBindings();
        statement.bindLong(1, this.mSourceAccount);
        statement.bindLong(37, this.mTrackType);
        statement.bindString(2, this.mSourceId);
        if (this.mSourceVersion == null) {
            statement.bindNull(3);
        } else {
            statement.bindString(3, this.mSourceVersion);
        }
        statement.bindLong(4, this.mSize);
        statement.bindLong(5, this.mFileType);
        statement.bindLong(6, this.mAddedTime);
        if (!isEmpty) {
            statement.bindString(7, this.mLocalCopyPath);
        } else {
            statement.bindNull(7);
        }
        statement.bindLong(8, this.mLocalCopyType);
        statement.bindLong(45, this.mLocalCopyStorageType);
        statement.bindLong(36, this.mLocalCopyBitrate);
        String str7 = this.mTitle;
        if (str7 == null) {
            str7 = "";
        }
        statement.bindString(9, str7);
        String str8 = this.mAlbumName;
        if (str8 == null) {
            str8 = "";
        }
        statement.bindString(10, str8);
        String str9 = this.mTrackArtist;
        if (str9 == null) {
            str9 = "";
        }
        statement.bindString(11, str9);
        statement.bindLong(38, this.mTrackArtistOrigin);
        String str10 = this.mAlbumArtist;
        if (str10 == null) {
            str10 = "";
        }
        statement.bindString(12, str10);
        statement.bindLong(13, this.mAlbumArtistOrigin);
        String str11 = this.mComposer;
        if (str11 == null) {
            str11 = "";
        }
        statement.bindString(14, str11);
        String str12 = this.mGenre;
        if (str12 == null) {
            str12 = "";
        }
        statement.bindString(15, str12);
        statement.bindLong(16, this.mYear);
        statement.bindLong(17, this.mDurationInMilliSec);
        statement.bindLong(18, this.mTrackCountInAlbum);
        statement.bindLong(19, this.mTrackPositionInAlbum);
        statement.bindLong(20, this.mDiscCount);
        statement.bindLong(21, this.mDiscPosition);
        statement.bindLong(22, this.mCompilation ? 1L : 0L);
        statement.bindLong(23, this.mBitrate);
        String str13 = this.mAlbumArtLocation;
        if (str13 == null || str13.length() == 0) {
            statement.bindNull(24);
        } else {
            statement.bindString(24, this.mAlbumArtLocation);
        }
        statement.bindLong(25, this.mSongId);
        statement.bindLong(26, this.mAlbumId);
        statement.bindLong(27, this.mAlbumArtistId);
        statement.bindLong(39, this.mTrackArtistId);
        statement.bindLong(28, this.mGenreId);
        String str14 = this.mCanonicalTitle;
        if (str14 == null) {
            str14 = "";
        }
        statement.bindString(29, str14);
        String str15 = this.mCanonicalAlbum;
        if (str15 == null) {
            str15 = "";
        }
        statement.bindString(30, str15);
        String str16 = this.mCanonicalAlbumArtist;
        if (str16 == null) {
            str16 = "";
        }
        statement.bindString(31, str16);
        String str17 = this.mCanonicalTrackArtist;
        if (str17 == null) {
            str17 = "";
        }
        statement.bindString(40, str17);
        String str18 = this.mCanonicalGenre;
        if (str18 == null) {
            str18 = "";
        }
        statement.bindString(32, str18);
        statement.bindLong(33, this.mPlayCount);
        statement.bindLong(34, this.mLastPlayDate);
        statement.bindLong(35, this.mLocalCopySize);
        statement.bindLong(41, this.mRating);
        statement.bindLong(42, this.mNeedsSync ? 1L : 0L);
        if (z) {
            statement.bindString(43, this.mStoreSongId);
        } else {
            statement.bindNull(43);
        }
        if (z3) {
            statement.bindString(44, this.mStoreAlbumId);
        } else {
            statement.bindNull(44);
        }
        statement.bindLong(46, this.mDomain);
    }

    public final void updateMusicFile(SQLiteStatement fullUpdateStatement, DatabaseWrapper db) {
        if (this.mLocalId == 0) {
            throw new IllegalStateException("Music file ID must be known in order to update db record");
        }
        prepareInsertOrFullUpdate(fullUpdateStatement);
        fullUpdateStatement.bindLong(47, this.mLocalId);
        fullUpdateStatement.execute();
        if (this.mAlbumArtLocationChanged) {
            db.delete("ARTWORK", "AlbumId=?", new String[]{Long.toString(this.mAlbumId)});
        }
    }

    void setDerivedFields() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        if (Schema.Music.EMPTY_CANONICAL_SORT_KEY.equals(this.mCanonicalAlbum)) {
            this.mCanonicalAlbum = null;
        }
        if (Schema.Music.EMPTY_CANONICAL_SORT_KEY.equals(this.mCanonicalAlbumArtist)) {
            this.mCanonicalAlbumArtist = null;
        }
        if (Schema.Music.EMPTY_CANONICAL_SORT_KEY.equals(this.mCanonicalTrackArtist)) {
            this.mCanonicalTrackArtist = null;
        }
        String str6 = this.mAlbumArtist;
        boolean z = true;
        boolean z2 = str6 != null && str6.trim().length() > 0;
        String str7 = this.mTrackArtist;
        boolean z3 = str7 != null && str7.trim().length() > 0;
        if (!z2 && z3) {
            setAlbumArtist(this.mTrackArtist, 1);
        } else if (!z3 && z2) {
            setTrackArtist(this.mAlbumArtist, 1);
        }
        if (this.mGenreId == 0) {
            String normalize = this.mNormalizer.normalize(this.mGenre);
            this.mCanonicalGenre = normalize;
            if (TextUtils.isEmpty(normalize) && (str5 = this.mGenre) != null) {
                this.mCanonicalGenre = str5;
            }
            this.mGenreId = Store.generateId(this.mCanonicalGenre);
        }
        if (this.mCanonicalTitle == null) {
            String str8 = this.mTitle;
            if (str8 == null || str8.length() == 0) {
                throw new InvalidDataException("Song title must not be empty");
            }
            String normalize2 = this.mNormalizer.normalize(this.mTitle);
            this.mCanonicalTitle = normalize2;
            if (TextUtils.isEmpty(normalize2) && (str4 = this.mTitle) != null) {
                this.mCanonicalTitle = str4;
            }
        }
        if (this.mCanonicalAlbum == null) {
            String normalize3 = this.mNormalizer.normalize(this.mAlbumName);
            this.mCanonicalAlbum = normalize3;
            if (TextUtils.isEmpty(normalize3) && (str3 = this.mAlbumName) != null) {
                this.mCanonicalAlbum = str3;
            }
        }
        if (this.mCanonicalAlbumArtist == null || this.mCanonicalTrackArtist == null || this.mAlbumArtistId == 0 || this.mTrackArtistId == 0) {
            String normalize4 = this.mNormalizer.normalize(this.mAlbumArtist);
            this.mCanonicalAlbumArtist = normalize4;
            if (TextUtils.isEmpty(normalize4) && (str2 = this.mAlbumArtist) != null) {
                this.mCanonicalAlbumArtist = str2;
            }
            this.mAlbumArtistId = Store.generateId(this.mCanonicalAlbumArtist);
            if (this.mAlbumArtistOrigin == 1 || this.mTrackArtistOrigin == 1 || !stringChanged(this.mTrackArtist, this.mAlbumArtist)) {
                this.mCanonicalTrackArtist = this.mCanonicalAlbumArtist;
                this.mTrackArtistId = this.mAlbumArtistId;
            } else {
                String normalize5 = this.mNormalizer.normalize(this.mTrackArtist);
                this.mCanonicalTrackArtist = normalize5;
                if (TextUtils.isEmpty(normalize5) && (str = this.mTrackArtist) != null) {
                    this.mCanonicalTrackArtist = str;
                }
                this.mTrackArtistId = Store.generateId(this.mCanonicalTrackArtist);
            }
        }
        if (this.mSongId == 0 || this.mAlbumId == 0) {
            boolean isEmpty = TextUtils.isEmpty(this.mCanonicalAlbum);
            StringBuilder sb = new StringBuilder();
            sb.append(this.mCanonicalAlbum);
            int i = this.mAlbumArtistOrigin;
            if ((i == 0 || i == 2) && (!isEmpty || !TextUtils.isEmpty(this.mCanonicalAlbumArtist))) {
                sb.append((char) 31);
                sb.append(this.mCanonicalAlbumArtist);
            } else if (isEmpty && !TextUtils.isEmpty(this.mCanonicalTrackArtist)) {
                sb.append((char) 31);
                sb.append(this.mCanonicalTrackArtist);
            } else {
                z = false;
            }
            if (this.mAlbumId == 0) {
                this.mAlbumId = Store.generateId(sb.toString());
            }
            if (this.mSongId == 0) {
                sb.append((char) 31);
                sb.append(this.mCanonicalTitle);
                sb.append((char) 31);
                sb.append((int) this.mDiscPosition);
                sb.append((char) 31);
                sb.append((int) this.mTrackPositionInAlbum);
                if (this.mCanonicalTrackArtist.length() > 0 && (!z || !this.mCanonicalTrackArtist.equals(this.mCanonicalAlbumArtist))) {
                    sb.append((char) 31);
                    sb.append(this.mCanonicalTrackArtist);
                }
                this.mSongId = Store.generateId(sb.toString());
            }
        }
        if (TextUtils.isEmpty(this.mCanonicalAlbum)) {
            this.mCanonicalAlbum = Schema.Music.EMPTY_CANONICAL_SORT_KEY;
        }
        if (TextUtils.isEmpty(this.mCanonicalAlbumArtist)) {
            this.mCanonicalAlbumArtist = Schema.Music.EMPTY_CANONICAL_SORT_KEY;
        }
        if (TextUtils.isEmpty(this.mCanonicalTrackArtist)) {
            this.mCanonicalTrackArtist = Schema.Music.EMPTY_CANONICAL_SORT_KEY;
        }
    }

    public void populateFromFullProjectionCursor(Cursor c) {
        this.mLocalId = c.getLong(0);
        this.mTrackType = c.getInt(37);
        this.mSourceAccount = c.getInt(1);
        this.mSourceId = c.getString(2);
        if (c.isNull(3)) {
            this.mSourceVersion = null;
        } else {
            this.mSourceVersion = c.getString(3);
        }
        this.mSize = c.getLong(4);
        this.mFileType = c.getInt(5);
        this.mAddedTime = c.getLong(6);
        this.mLocalCopyPath = c.getString(7);
        this.mLocalCopyType = c.getInt(8);
        this.mLocalCopyStorageType = c.getInt(45);
        this.mLocalCopyBitrate = c.getInt(36);
        this.mTitle = c.getString(9);
        this.mAlbumName = c.getString(10);
        this.mTrackArtist = c.getString(11);
        this.mTrackArtistOrigin = c.getInt(38);
        this.mAlbumArtist = c.getString(12);
        this.mAlbumArtistOrigin = c.getInt(34);
        this.mComposer = c.getString(13);
        this.mGenre = c.getString(14);
        this.mYear = c.getShort(15);
        this.mDurationInMilliSec = c.getLong(16);
        this.mTrackCountInAlbum = c.getShort(17);
        this.mTrackPositionInAlbum = c.getShort(18);
        this.mDiscCount = c.getShort(19);
        this.mDiscPosition = c.getShort(20);
        this.mCompilation = c.getInt(21) == 1;
        this.mBitrate = c.getInt(22);
        if (c.isNull(23)) {
            this.mAlbumArtLocation = null;
        } else {
            this.mAlbumArtLocation = c.getString(23);
        }
        this.mAlbumArtLocationChanged = false;
        this.mSongId = c.getLong(24);
        this.mAlbumId = c.getLong(25);
        this.mAlbumArtistId = c.getLong(26);
        this.mTrackArtistId = c.getLong(39);
        this.mGenreId = c.getLong(27);
        this.mCanonicalTitle = c.getString(28);
        this.mCanonicalAlbum = c.getString(29);
        this.mCanonicalAlbumArtist = c.getString(30);
        this.mCanonicalTrackArtist = c.getString(40);
        this.mCanonicalGenre = c.getString(31);
        this.mPlayCount = c.getInt(32);
        this.mLastPlayDate = c.getLong(33);
        this.mLocalCopySize = c.getLong(35);
        this.mRating = c.getInt(41);
        this.mNeedsSync = c.getInt(42) == 1;
        if (c.isNull(43)) {
            this.mStoreSongId = null;
        } else {
            this.mStoreSongId = c.getString(43);
        }
        if (c.isNull(44)) {
            this.mStoreAlbumId = null;
        } else {
            this.mStoreAlbumId = c.getString(44);
        }
        this.mDomain = c.getInt(46);
    }

    void load(DatabaseWrapper db, long localId) throws DataNotFoundException {
        ColumnIndexableCursor query = db.query("MUSIC", FULL_PROJECTION, "Id=?", new String[]{String.valueOf(localId)}, (String) null, (String) null, (String) null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    populateFromFullProjectionCursor(query);
                    return;
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }
        StringBuilder sb = new StringBuilder(51);
        sb.append("MusicFile with id ");
        sb.append(localId);
        sb.append(" is not found");
        throw new DataNotFoundException(sb.toString());
    }

    public static void fixUnknownAlbumsAndArtists50(DatabaseWrapper db) {
        SQLiteStatement sQLiteStatement;
        ColumnIndexableCursor query = db.query("MUSIC", new String[]{"MUSIC.Id"}, "CanonicalAlbum=\"\" OR CanonicalAlbumArtist=\"\"", (String[]) null, (String) null, (String) null, (String) null);
        SQLiteStatement sQLiteStatement2 = null;
        if (query != null) {
            try {
                OldMusicFile50 oldMusicFile50 = new OldMusicFile50();
                sQLiteStatement = db.compileStatement("update MUSIC set SourceAccount=?, SourceId=?, _sync_version=?, Size=?, FileType=?, FileDate=?, LocalCopyPath=?, LocalCopyType=?, Title=?, Album=?, Artist=?, AlbumArtist=?, AlbumArtistOrigin=?, Composer=?, Genre=?, Year=?, Duration=?, TrackCount=?, TrackNumber=?, DiscCount=?, DiscNumber=?, Compilation=?, BitRate=?, AlbumArtLocation=?, SongId=?, AlbumId=?, AlbumArtistId=?, GenreId=?, CanonicalName=?, CanonicalAlbum=?, CanonicalAlbumArtist=?, CanonicalGenre=?, PlayCount=?, LastPlayDate=?, LocalCopySize=?, LocalCopyBitrate=?, TrackType=?, ArtistOrigin=?, ArtistId=?, CanonicalArtist=?, Rating=?, _sync_dirty=?, StoreId=?,StoreAlbumId=?,LocalCopyStorageType=?,Domain=? where Id=?");
                try {
                    int count = query.getCount();
                    long[] jArr = new long[count];
                    int i = 0;
                    while (query.moveToNext()) {
                        jArr[i] = query.getLong(0);
                        i++;
                    }
                    IOUtils.safeClose(query);
                    for (int i2 = 0; i2 < count; i2++) {
                        try {
                            long j = jArr[i2];
                            try {
                                oldMusicFile50.load(db, j);
                                oldMusicFile50.resetDerivedFields();
                                oldMusicFile50.updateMusicFile(sQLiteStatement, db);
                            } catch (DataNotFoundException e) {
                                StringBuilder sb = new StringBuilder(54);
                                sb.append("Failed to load music file for id: ");
                                sb.append(j);
                                Log.w("OldMusicFile50", sb.toString());
                            }
                        } catch (Throwable th) {
                            th = th;
                            IOUtils.safeClose(sQLiteStatement2);
                            IOUtils.safeClose(sQLiteStatement);
                            throw th;
                        }
                    }
                    query = null;
                    sQLiteStatement2 = sQLiteStatement;
                } catch (Throwable th2) {
                    th = th2;
                    sQLiteStatement2 = query;
                    IOUtils.safeClose(sQLiteStatement2);
                    IOUtils.safeClose(sQLiteStatement);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                sQLiteStatement = null;
            }
        }
        IOUtils.safeClose(query);
        IOUtils.safeClose(sQLiteStatement2);
    }
}
