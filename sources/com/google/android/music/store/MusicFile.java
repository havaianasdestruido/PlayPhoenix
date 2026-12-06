package com.google.android.music.store;

import android.content.ContentValues;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteQueryBuilder;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.download.ContentIdentifier;
import com.google.android.music.store.Schema;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MimeTypeUtils;

/* loaded from: classes2.dex */
public class MusicFile extends Syncable {
    private long mAddedTime;
    private String mAlbumArtLocation;
    private String mAlbumArtist;
    private long mAlbumArtistId;
    private long mAlbumId;
    private String mAlbumIdSourceText;
    private String mAlbumMetajamId;
    private String mAlbumName;
    private String mArtistArtLocation;
    private String mArtistMetajamId;
    private int mBitrate;
    private String mCanonicalAlbum;
    private String mCanonicalAlbumArtist;
    private String mCanonicalGenre;
    private String mCanonicalTitle;
    private String mCanonicalTrackArtist;
    private String mClientId;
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
    private String mLocalCopyStorageVolumeId;
    private String mLocalCopyStreamAuthId;
    private long mLocalCopyStreamAuthTimestampMillisec;
    private int mLocalCopyStreamFidelity;
    private long mLocalId;
    private int mPlayCount;
    private long mRatingTimestampMicrosec;
    private long mSize;
    private long mSongId;
    private String mStoreSongId;
    private String mTitle;
    private String mTrackArtist;
    private long mTrackArtistId;
    private short mTrackCountInAlbum;
    private String mTrackMetajamId;
    private short mTrackPositionInAlbum;
    private String mVThumbnailUrl;
    private String mVid;
    private short mYear;
    public static final String MEDIA_STORE_SOURCE_ACCOUNT_AS_STRING = String.valueOf(0);
    public static final Integer MEDIA_STORE_SOURCE_ACCOUNT_AS_INTEGER = 0;
    private static String[] SUMMARY_PROJECTION = {"MUSIC.Id", "SourceAccount", "SourceId", "Size", "LocalCopyPath", "LocalCopyType", "Duration", "Album", "AlbumArtist", "AlbumArtistOrigin", "Artist", "Title", "LocalCopyStorageType", "LocalCopySize", "Domain", "SourceType", "Nid", "TrackType", "LocalCopyStorageVolumeId", "ArtistMetajamId", "StoreAlbumId", "LocalCopyStreamAuthId", "LocalCopyStreamAuthTimestampMillisec", "TrackExplicitType", "AlbumExplicitType", "LocalCopyQuality"};
    static final String[] FULL_PROJECTION = {"MUSIC.Id", "SourceAccount", "SourceId", "_sync_version", "Size", "FileType", "FileDate", "LocalCopyPath", "LocalCopyType", "Title", "Album", "Artist", "AlbumArtist", "Composer", "Genre", "Year", "Duration", "TrackCount", "TrackNumber", "DiscCount", "DiscNumber", "Compilation", "BitRate", "AlbumArtLocation", "SongId", "AlbumId", "AlbumArtistId", "GenreId", "CanonicalName", "CanonicalAlbum", "CanonicalAlbumArtist", "CanonicalGenre", "PlayCount", "LastPlayDate", "AlbumArtistOrigin", "LocalCopySize", "LocalCopyBitrate", "TrackType", "ArtistOrigin", "ArtistId", "CanonicalArtist", "Rating", "_sync_dirty", "StoreId", "StoreAlbumId", "LocalCopyStorageType", "Domain", "ArtistArtLocation", "SourceType", "Nid", "ClientId", "ArtistMetajamId", "AlbumIdSourceText", "LocalCopyStorageVolumeId", "RatingTimestampMicrosec", "Vid", "LocalCopyStreamFidelity", "VThumbnailUrl", "LocalCopyStreamAuthId", "LocalCopyStreamAuthTimestampMillisec", "TrackExplicitType", "AlbumExplicitType", "LocalCopyQuality"};
    private static final String[] DELETE_PROJECTION = {"Id", "LocalCopyType", "LocalCopyPath", "LocalCopyStorageType", "LocalCopyStorageVolumeId"};
    public static final String[] PLAYCOUNT_SYNC_PROJECTION = {"Id", "SourceAccount", "SourceId", "PlayCount", "LastPlayDate", "SourceType"};
    private static final String[] REFERENCES_PROJECTION = {"Id", "ClientId", "SourceAccount", "SourceId"};
    private int mTrackType = 0;
    private int mFileType = 0;
    private int mLocalCopyType = 0;
    private int mLocalCopyStorageType = 0;
    private int mTrackArtistOrigin = 0;
    private int mAlbumArtistOrigin = 0;
    private int mDomain = 0;
    private int mRating = 0;
    private int mSourceType = 0;
    private ExplicitType mTrackExplicitType = ExplicitType.UNKNOWN;
    private ExplicitType mAlbumExplicitType = ExplicitType.UNKNOWN;
    private int mLocalCopyQuality = 0;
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
        sb.append("sourceType=");
        sb.append(this.mSourceType);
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
        sb.append("localCopyStorageVolumeId=");
        sb.append(this.mLocalCopyStorageVolumeId);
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
        sb.append("albumArtLocation=");
        sb.append(this.mAlbumArtLocation);
        sb.append("; ");
        sb.append("artistArtLocation=");
        sb.append(this.mArtistArtLocation);
        sb.append("; ");
        sb.append("trackExplicitType=");
        sb.append(this.mTrackExplicitType);
        sb.append("; ");
        sb.append("albumExplicitType=");
        sb.append(this.mAlbumExplicitType);
        sb.append("; ");
        sb.append("rating=");
        sb.append(this.mRating);
        sb.append(": ");
        if (!TextUtils.isEmpty(this.mStoreSongId)) {
            sb.append("storeSongId=");
            sb.append(this.mStoreSongId);
            sb.append(": ");
        }
        if (!TextUtils.isEmpty(this.mAlbumMetajamId)) {
            sb.append("albumMetajamId=");
            sb.append(this.mAlbumMetajamId);
            sb.append(": ");
        }
        if (!TextUtils.isEmpty(this.mTrackMetajamId)) {
            sb.append("trackMetajamId=");
            sb.append(this.mTrackMetajamId);
            sb.append(": ");
        }
        if (!TextUtils.isEmpty(this.mClientId)) {
            sb.append("clientId=");
            sb.append(this.mClientId);
            sb.append("; ");
        }
        if (!TextUtils.isEmpty(this.mArtistMetajamId)) {
            sb.append("artistMetajamId=");
            sb.append(this.mArtistMetajamId);
            sb.append("; ");
        }
        sb.append("ratingTimestamp=");
        sb.append(this.mRatingTimestampMicrosec);
        sb.append("; ");
        sb.append("vid=");
        sb.append(this.mVid);
        sb.append("; ");
        sb.append("localCopyStreamFidelity=");
        sb.append(this.mLocalCopyStreamFidelity);
        sb.append("; ");
        sb.append("vUrl=");
        sb.append(this.mVThumbnailUrl);
        sb.append("; ");
        sb.append("localCopyStreamAuthId=");
        sb.append(this.mLocalCopyStreamAuthId);
        sb.append("; ");
        sb.append("localCopyStreamAuthTimestampMillisec=");
        sb.append(this.mLocalCopyStreamAuthTimestampMillisec);
        sb.append("; ");
        sb.append("localCopyQuality=");
        sb.append(this.mLocalCopyQuality);
        sb.append("; ");
        return sb.toString();
    }

    public final long getLocalId() {
        return this.mLocalId;
    }

    public final int getTrackType() {
        return this.mTrackType;
    }

    public final boolean isNautilus() {
        int i = this.mTrackType;
        return i == 4 || i == 5;
    }

    public final void setTrackType(int trackType) {
        this.mTrackType = trackType;
    }

    public final long getAddedTime() {
        return this.mAddedTime;
    }

    public boolean isPurchasedTrack() {
        return this.mTrackType == 1;
    }

    public final void setAddedTime(long addedTime) {
        if (addedTime < 315532800000L || addedTime > 4102444800000L) {
            StringBuilder sb = new StringBuilder(43);
            sb.append("Unexpected added time: ");
            sb.append(addedTime);
            Log.w("MusicStore", sb.toString());
        }
        this.mAddedTime = addedTime;
    }

    public final long getSize() {
        return this.mSize;
    }

    public final void setSize(long size) {
        this.mSize = size;
    }

    public final void setFileType(int fileType) {
        this.mFileType = fileType;
    }

    public final void setMimeType(String mimeType) {
        this.mFileType = MimeTypeUtils.getFileTypeForMimeType(mimeType);
    }

    public final String getLocalCopyPath() {
        return this.mLocalCopyPath;
    }

    public final int getLocalCopyType() {
        return this.mLocalCopyType;
    }

    public final void setLocalCopyType(int localCopyType) {
        this.mLocalCopyType = localCopyType;
    }

    public final int getLocalCopyStorageType() {
        return this.mLocalCopyStorageType;
    }

    public final String getLocalCopyStorageVolumeId() {
        return this.mLocalCopyStorageVolumeId;
    }

    public final long getLocalCopySize() {
        return this.mLocalCopySize;
    }

    public final String getTitle() {
        return this.mTitle;
    }

    public final void setTitle(String title) {
        if (stringChanged(this.mTitle, title)) {
            this.mTitle = title;
            this.mCanonicalTitle = null;
            this.mSongId = 0L;
        }
    }

    public final String getTrackArtist() {
        return this.mTrackArtist;
    }

    public final void setTrackArtist(String trackArtist) {
        setTrackArtist(trackArtist, 0);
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

    public final String getAlbumArtist() {
        return this.mAlbumArtist;
    }

    public final void setAlbumArtist(String albumArtist) {
        setAlbumArtist(albumArtist, 0);
    }

    public final void forceAlbumArtist(String albumArtist) {
        setAlbumArtist(albumArtist, 2);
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

    public final String getAlbumName() {
        return this.mAlbumName;
    }

    public final void setAlbumName(String albumName) {
        if (stringChanged(this.mAlbumName, albumName)) {
            this.mAlbumName = albumName;
            this.mAlbumId = 0L;
            this.mCanonicalAlbum = null;
            this.mSongId = 0L;
        }
    }

    public long getAlbumId() {
        return this.mAlbumId;
    }

    public final String getComposer() {
        return this.mComposer;
    }

    public final void setComposer(String composer) {
        this.mComposer = composer;
    }

    public final String getGenre() {
        return this.mGenre;
    }

    public final void setGenre(String genre) {
        if (stringChanged(this.mGenre, genre)) {
            this.mGenre = genre;
            this.mGenreId = 0L;
            this.mCanonicalGenre = null;
        }
    }

    public final short getTrackPositionInAlbum() {
        return this.mTrackPositionInAlbum;
    }

    public final void setTrackPositionInAlbum(short trackPositionInAlbum) {
        this.mTrackPositionInAlbum = trackPositionInAlbum;
    }

    public final short getYear() {
        return this.mYear;
    }

    public final void setYear(short year) {
        this.mYear = year;
    }

    public final long getDurationInMilliSec() {
        return this.mDurationInMilliSec;
    }

    public final void setDurationInMilliSec(long durationInMilliSec) {
        this.mDurationInMilliSec = durationInMilliSec;
    }

    public void setAlbumArtLocation(String albumArtLocation) {
        this.mAlbumArtLocation = albumArtLocation;
    }

    public void setArtistArtLocation(String artistArtLocation) {
        this.mArtistArtLocation = artistArtLocation;
    }

    public final short getDiscCount() {
        return this.mDiscCount;
    }

    public final void setDiscCount(short discCount) {
        this.mDiscCount = discCount;
    }

    public final short getDiscPosition() {
        return this.mDiscPosition;
    }

    public final void setDiscPosition(short discPosition) {
        this.mDiscPosition = discPosition;
    }

    public final long getLastPlayDate() {
        return this.mLastPlayDate;
    }

    public final int getPlayCount() {
        return this.mPlayCount;
    }

    public final int getRating() {
        return this.mRating;
    }

    public final void setRating(int rating) {
        throwIfInvalidRating(rating);
        this.mRating = rating;
    }

    public final String getStoreSongId() {
        return this.mStoreSongId;
    }

    public final void setStoreSongId(String storeSongId) {
        this.mStoreSongId = storeSongId;
    }

    public final String getAlbumMetajamId() {
        return this.mAlbumMetajamId;
    }

    public long getRatingTimestampMicrosec() {
        return this.mRatingTimestampMicrosec;
    }

    public void setRatingTimestampMicrosec(long timestamp) {
        this.mRatingTimestampMicrosec = timestamp;
    }

    public ContentIdentifier.Domain getDomain() {
        return convertDomain(this.mDomain);
    }

    private static ContentIdentifier.Domain convertDomain(int domain) {
        if (domain != 0) {
            if (domain != 1) {
                if (domain != 4) {
                    if (domain != 5) {
                        if (domain == 6) {
                            return ContentIdentifier.Domain.PODCASTS;
                        }
                        StringBuilder sb = new StringBuilder(27);
                        sb.append("Unknown domain: ");
                        sb.append(domain);
                        throw new IllegalArgumentException(sb.toString());
                    }
                    return ContentIdentifier.Domain.WOODSTOCK;
                }
                return ContentIdentifier.Domain.NAUTILUS;
            }
            return ContentIdentifier.Domain.SHARED;
        }
        return ContentIdentifier.Domain.DEFAULT;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.store.MusicFile$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$music$download$ContentIdentifier$Domain;

        static {
            int[] iArr = new int[ContentIdentifier.Domain.values().length];
            $SwitchMap$com$google$android$music$download$ContentIdentifier$Domain = iArr;
            try {
                iArr[ContentIdentifier.Domain.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$android$music$download$ContentIdentifier$Domain[ContentIdentifier.Domain.SHARED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$android$music$download$ContentIdentifier$Domain[ContentIdentifier.Domain.NAUTILUS.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$google$android$music$download$ContentIdentifier$Domain[ContentIdentifier.Domain.WOODSTOCK.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$android$music$download$ContentIdentifier$Domain[ContentIdentifier.Domain.PODCASTS.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
        }
    }

    private static int convertDomain(ContentIdentifier.Domain domain) {
        int i = AnonymousClass1.$SwitchMap$com$google$android$music$download$ContentIdentifier$Domain[domain.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            return 6;
                        }
                        String valueOf = String.valueOf(domain);
                        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 16);
                        sb.append("Unknown domain: ");
                        sb.append(valueOf);
                        throw new IllegalArgumentException(sb.toString());
                    }
                    return 5;
                }
                return 4;
            }
            return 1;
        }
        return 0;
    }

    public void setDomain(ContentIdentifier.Domain domain) {
        this.mDomain = convertDomain(domain);
    }

    public void setDomain(int domain) {
        this.mDomain = domain;
    }

    public final void setAlbumMetajamId(String albumMetajamId) {
        this.mAlbumMetajamId = albumMetajamId;
    }

    public static void throwIfInvalidRating(int rating) {
        if (rating < 0 || rating > 5) {
            StringBuilder sb = new StringBuilder(52);
            sb.append("Rating value of ");
            sb.append(rating);
            sb.append(" is out of expected range");
            throw new InvalidDataException(sb.toString());
        }
    }

    public final int getSourceType() {
        return this.mSourceType;
    }

    public final void setSourceType(int sourceType) {
        this.mSourceType = sourceType;
    }

    public final boolean isSourceTypeLocker() {
        return this.mSourceType == 2;
    }

    public final String getTrackMetajamId() {
        return this.mTrackMetajamId;
    }

    public final void setTrackMetajamId(String trackMetajamId) {
        this.mTrackMetajamId = trackMetajamId;
    }

    public final String getClientId() {
        return this.mClientId;
    }

    public final void setClientId(String clientId) {
        this.mClientId = clientId;
    }

    public final String getArtistMetajamId() {
        return this.mArtistMetajamId;
    }

    public final void setArtistMetajamId(String artistMetajamId) {
        this.mArtistMetajamId = artistMetajamId;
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

    public final void setVid(String vid) {
        this.mVid = vid;
    }

    public final void setVThumbnailUrl(String vThumbnailUrl) {
        this.mVThumbnailUrl = vThumbnailUrl;
    }

    public String getLocalCopyStreamAuthId() {
        return this.mLocalCopyStreamAuthId;
    }

    public long getLocalCopyStreamAuthTimestampMillisec() {
        return this.mLocalCopyStreamAuthTimestampMillisec;
    }

    public ExplicitType getTrackExplicitType() {
        return this.mTrackExplicitType;
    }

    public void setTrackExplicitType(ExplicitType trackExplicitType) {
        this.mTrackExplicitType = trackExplicitType;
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
        this.mLocalCopyStorageVolumeId = null;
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
        this.mArtistArtLocation = null;
        this.mTrackExplicitType = ExplicitType.UNKNOWN;
        this.mAlbumExplicitType = ExplicitType.UNKNOWN;
        this.mRating = 0;
        this.mStoreSongId = null;
        this.mAlbumMetajamId = null;
        this.mDomain = 0;
        resetDerivedFields();
        this.mSourceType = 0;
        this.mTrackMetajamId = null;
        this.mClientId = null;
        this.mArtistMetajamId = null;
        this.mAlbumIdSourceText = null;
        this.mRatingTimestampMicrosec = 0L;
        this.mVid = null;
        this.mLocalCopyStreamFidelity = 0;
        this.mVThumbnailUrl = null;
        this.mLocalCopyStreamAuthId = null;
        this.mLocalCopyStreamAuthTimestampMillisec = 0L;
        this.mLocalCopyQuality = 0;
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

    public static SQLiteStatement compileMusicInsertStatement(DatabaseWrapper db) {
        return db.compileStatement("insert into MUSIC ( SourceAccount, SourceId, _sync_version, Size, FileType, FileDate, LocalCopyPath, LocalCopyType, Title, Album, Artist, AlbumArtist, AlbumArtistOrigin, Composer, Genre, Year, Duration, TrackCount, TrackNumber, DiscCount, DiscNumber, Compilation, BitRate, AlbumArtLocation, SongId, AlbumId, AlbumArtistId, GenreId, CanonicalName, CanonicalAlbum, CanonicalAlbumArtist, CanonicalGenre, PlayCount, LastPlayDate, LocalCopySize, LocalCopyBitrate, TrackType, ArtistOrigin, ArtistId, CanonicalArtist, Rating, _sync_dirty, StoreId, StoreAlbumId, LocalCopyStorageType, Domain, ArtistArtLocation, SourceType, Nid,ClientId,ArtistMetajamId,AlbumIdSourceText,LocalCopyStorageVolumeId,RatingTimestampMicrosec,Vid,LocalCopyStreamFidelity,VThumbnailUrl,LocalCopyStreamAuthId,LocalCopyStreamAuthTimestampMillisec,TrackExplicitType,AlbumExplicitType,LocalCopyQuality) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
    }

    public static SQLiteStatement compileFullUpdateStatement(DatabaseWrapper db) {
        return db.compileStatement("update MUSIC set SourceAccount=?, SourceId=?, _sync_version=?, Size=?, FileType=?, FileDate=?, LocalCopyPath=?, LocalCopyType=?, Title=?, Album=?, Artist=?, AlbumArtist=?, AlbumArtistOrigin=?, Composer=?, Genre=?, Year=?, Duration=?, TrackCount=?, TrackNumber=?, DiscCount=?, DiscNumber=?, Compilation=?, BitRate=?, AlbumArtLocation=?, SongId=?, AlbumId=?, AlbumArtistId=?, GenreId=?, CanonicalName=?, CanonicalAlbum=?, CanonicalAlbumArtist=?, CanonicalGenre=?, PlayCount=?, LastPlayDate=?, LocalCopySize=?, LocalCopyBitrate=?, TrackType=?, ArtistOrigin=?, ArtistId=?, CanonicalArtist=?, Rating=?, _sync_dirty=?, StoreId=?,StoreAlbumId=?,LocalCopyStorageType=?,Domain=?,ArtistArtLocation=?,SourceType=?,Nid=?,ClientId=?,ArtistMetajamId=?,AlbumIdSourceText=?,LocalCopyStorageVolumeId=?,RatingTimestampMicrosec=?,Vid=?,LocalCopyStreamFidelity=?,VThumbnailUrl=?,LocalCopyStreamAuthId=?,LocalCopyStreamAuthTimestampMillisec=?,TrackExplicitType=?,AlbumExplicitType=?,LocalCopyQuality=? where Id=?");
    }

    private void prepareInsertOrFullUpdate(SQLiteStatement statement) {
        if (this.mSourceId == null || this.mSourceId.length() == 0) {
            throw new InvalidDataException("Source id must be set before saving to DB");
        }
        boolean z = !TextUtils.isEmpty(this.mStoreSongId);
        boolean z2 = !TextUtils.isEmpty(this.mAlbumMetajamId);
        boolean isEmpty = TextUtils.isEmpty(this.mLocalCopyPath);
        int i = this.mLocalCopyStorageType;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (isEmpty) {
                            throw new InvalidDataException("Local path is not set for storage type SECONDARY EXTERNAL");
                        }
                    } else {
                        int i2 = this.mLocalCopyStorageType;
                        StringBuilder sb = new StringBuilder(32);
                        sb.append("Invalid storage type:");
                        sb.append(i2);
                        throw new InvalidDataException(sb.toString());
                    }
                } else if (isEmpty) {
                    throw new InvalidDataException("Local path is not set for storage type EXTERNAL");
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
        String str = this.mTitle;
        if (str == null) {
            str = "";
        }
        statement.bindString(9, str);
        String str2 = this.mAlbumName;
        if (str2 == null) {
            str2 = "";
        }
        statement.bindString(10, str2);
        String str3 = this.mTrackArtist;
        if (str3 == null) {
            str3 = "";
        }
        statement.bindString(11, str3);
        statement.bindLong(38, this.mTrackArtistOrigin);
        String str4 = this.mAlbumArtist;
        if (str4 == null) {
            str4 = "";
        }
        statement.bindString(12, str4);
        statement.bindLong(13, this.mAlbumArtistOrigin);
        String str5 = this.mComposer;
        if (str5 == null) {
            str5 = "";
        }
        statement.bindString(14, str5);
        String str6 = this.mGenre;
        if (str6 == null) {
            str6 = "";
        }
        statement.bindString(15, str6);
        statement.bindLong(16, this.mYear);
        statement.bindLong(17, this.mDurationInMilliSec);
        statement.bindLong(18, this.mTrackCountInAlbum);
        statement.bindLong(19, this.mTrackPositionInAlbum);
        statement.bindLong(20, this.mDiscCount);
        statement.bindLong(21, this.mDiscPosition);
        statement.bindLong(22, this.mCompilation ? 1L : 0L);
        statement.bindLong(23, this.mBitrate);
        String str7 = this.mAlbumArtLocation;
        if (str7 == null || str7.length() == 0) {
            statement.bindNull(24);
        } else {
            statement.bindString(24, this.mAlbumArtLocation);
        }
        String str8 = this.mArtistArtLocation;
        if (str8 == null || str8.length() == 0) {
            statement.bindNull(47);
        } else {
            statement.bindString(47, this.mArtistArtLocation);
        }
        statement.bindLong(25, this.mSongId);
        statement.bindLong(26, this.mAlbumId);
        statement.bindLong(27, this.mAlbumArtistId);
        statement.bindLong(39, this.mTrackArtistId);
        statement.bindLong(28, this.mGenreId);
        String str9 = this.mCanonicalTitle;
        if (str9 == null) {
            str9 = "";
        }
        statement.bindString(29, str9);
        String str10 = this.mCanonicalAlbum;
        if (str10 == null) {
            str10 = "";
        }
        statement.bindString(30, str10);
        String str11 = this.mCanonicalAlbumArtist;
        if (str11 == null) {
            str11 = "";
        }
        statement.bindString(31, str11);
        String str12 = this.mCanonicalTrackArtist;
        if (str12 == null) {
            str12 = "";
        }
        statement.bindString(40, str12);
        String str13 = this.mCanonicalGenre;
        if (str13 == null) {
            str13 = "";
        }
        statement.bindString(32, str13);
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
        if (z2) {
            statement.bindString(44, this.mAlbumMetajamId);
        } else {
            statement.bindNull(44);
        }
        statement.bindLong(46, this.mDomain);
        statement.bindLong(48, this.mSourceType);
        String str14 = this.mTrackMetajamId;
        if (str14 != null) {
            statement.bindString(49, str14);
        } else {
            statement.bindNull(49);
        }
        String str15 = this.mClientId;
        if (str15 != null) {
            statement.bindString(50, str15);
        } else {
            statement.bindNull(50);
        }
        String str16 = this.mArtistMetajamId;
        if (str16 != null) {
            statement.bindString(51, str16);
        } else {
            statement.bindNull(51);
        }
        String str17 = this.mAlbumIdSourceText;
        if (str17 == null) {
            str17 = "";
        }
        statement.bindString(52, str17);
        String str18 = this.mLocalCopyStorageVolumeId;
        if (str18 != null) {
            statement.bindString(53, str18);
        } else {
            statement.bindNull(53);
        }
        statement.bindLong(54, this.mRatingTimestampMicrosec);
        String str19 = this.mVid;
        if (str19 != null) {
            statement.bindString(55, str19);
        } else {
            statement.bindNull(55);
        }
        statement.bindLong(56, this.mLocalCopyStreamFidelity);
        String str20 = this.mVThumbnailUrl;
        if (str20 != null) {
            statement.bindString(57, str20);
        } else {
            statement.bindNull(57);
        }
        String str21 = this.mLocalCopyStreamAuthId;
        if (str21 != null) {
            statement.bindString(58, str21);
        } else {
            statement.bindNull(58);
        }
        statement.bindLong(59, this.mLocalCopyStreamAuthTimestampMillisec);
        statement.bindLong(60, this.mTrackExplicitType.getSchemaType());
        statement.bindLong(61, this.mAlbumExplicitType.getSchemaType());
        statement.bindLong(62, this.mLocalCopyQuality);
    }

    public final long insertMusicFile(SQLiteStatement musicInsert) {
        if (this.mLocalId != 0) {
            throw new IllegalStateException("MusicFile already created. Forgot to call reset()?");
        }
        if (this.mClientId == null) {
            this.mClientId = Store.generateClientId();
        }
        prepareInsertOrFullUpdate(musicInsert);
        long executeInsert = musicInsert.executeInsert();
        if (executeInsert == -1) {
            throw new RuntimeException("Failed to insert into MUSIC");
        }
        this.mLocalId = executeInsert;
        return executeInsert;
    }

    public final long tryToInsertMusicFile(SQLiteStatement musicInsert) {
        if (this.mLocalId != 0) {
            throw new IllegalStateException("MusicFile already created. Forgot to call reset()?");
        }
        if (this.mClientId == null) {
            this.mClientId = Store.generateClientId();
        }
        try {
            prepareInsertOrFullUpdate(musicInsert);
            long executeInsert = musicInsert.executeInsert();
            if (executeInsert == -1) {
                String valueOf = String.valueOf(this.mSourceId);
                Log.e("MusicStore", valueOf.length() != 0 ? "Failed to insert music file: ".concat(valueOf) : new String("Failed to insert music file: "));
                return -1L;
            }
            this.mLocalId = executeInsert;
            return executeInsert;
        } catch (InvalidDataException e) {
            Log.e("MusicStore", String.format("Failed to insert music file %s. Invalid Data", this.mSourceId), e);
            return -1L;
        }
    }

    public final void updateMusicFile(SQLiteStatement fullUpdateStatement, DatabaseWrapper db) {
        if (this.mLocalId == 0) {
            throw new IllegalStateException("Music file ID must be known in order to update db record");
        }
        prepareInsertOrFullUpdate(fullUpdateStatement);
        fullUpdateStatement.bindLong(63, this.mLocalId);
        fullUpdateStatement.execute();
    }

    public final boolean tryToUpdateMusicFile(SQLiteStatement fullUpdateStatement, DatabaseWrapper db) {
        try {
            updateMusicFile(fullUpdateStatement, db);
            return true;
        } catch (RuntimeException e) {
            String valueOf = String.valueOf(this.mSourceId);
            Log.e("MusicStore", valueOf.length() != 0 ? "Failed to update file: ".concat(valueOf) : new String("Failed to update file: "), e);
            return false;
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
                String str9 = this.mTrackMetajamId;
                String str10 = this.mSourceId;
                StringBuilder sb = new StringBuilder(String.valueOf(str9).length() + 59 + String.valueOf(str10).length());
                sb.append("Song title must not be empty. mTrackMetajamId: ");
                sb.append(str9);
                sb.append(" mSourceId: ");
                sb.append(str10);
                throw new InvalidDataException(sb.toString());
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
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = new StringBuilder();
            sb2.append(this.mCanonicalAlbum);
            if (!TextUtils.isEmpty(this.mCanonicalAlbum)) {
                sb3.append(this.mCanonicalAlbum);
            } else {
                sb3.append(Schema.Music.EMPTY_CANONICAL_SORT_KEY);
            }
            int i = this.mAlbumArtistOrigin;
            if ((i == 0 || i == 2) && (!isEmpty || !TextUtils.isEmpty(this.mCanonicalAlbumArtist))) {
                sb2.append((char) 31);
                sb2.append(this.mCanonicalAlbumArtist);
                sb3.append((char) 31);
                if (!TextUtils.isEmpty(this.mCanonicalAlbumArtist)) {
                    sb3.append(this.mCanonicalAlbumArtist);
                } else {
                    sb3.append(Schema.Music.EMPTY_CANONICAL_SORT_KEY);
                }
            } else if (isEmpty && !TextUtils.isEmpty(this.mCanonicalTrackArtist)) {
                sb2.append((char) 31);
                sb2.append(this.mCanonicalTrackArtist);
                sb3.append((char) 31);
                sb3.append(this.mCanonicalTrackArtist);
            } else {
                z = false;
            }
            if (this.mAlbumId == 0) {
                if (!z) {
                    sb3.append((char) 31);
                    sb3.append(Schema.Music.EMPTY_CANONICAL_SORT_KEY);
                }
                this.mAlbumIdSourceText = sb3.toString();
                this.mAlbumId = Store.generateId(sb2.toString());
            }
            if (this.mSongId == 0) {
                if (this.mDomain == 6) {
                    sb2.append(this.mSourceId);
                } else {
                    sb2.append((char) 31);
                    sb2.append(this.mCanonicalTitle);
                    sb2.append((char) 31);
                    sb2.append((int) this.mDiscPosition);
                    sb2.append((char) 31);
                    sb2.append((int) this.mTrackPositionInAlbum);
                    if (this.mCanonicalTrackArtist.length() > 0 && (!z || !this.mCanonicalTrackArtist.equals(this.mCanonicalAlbumArtist))) {
                        sb2.append((char) 31);
                        sb2.append(this.mCanonicalTrackArtist);
                    }
                }
                this.mSongId = Store.generateId(sb2.toString());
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

    public static SQLiteStatement compileDeleteByLocalIdStatement(DatabaseWrapper db) {
        return db.compileStatement("delete from MUSIC where MUSIC.Id=?1");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String deleteAndGetLocalCacheFilepath(android.content.Context r11, com.google.android.music.store.DatabaseWrapper r12, int r13, java.lang.String r14) {
        /*
            r0 = 2
            java.lang.String[] r5 = new java.lang.String[r0]
            java.lang.String r13 = java.lang.String.valueOf(r13)
            r10 = 0
            r5[r10] = r13
            r13 = 1
            r5[r13] = r14
            java.lang.String[] r3 = com.google.android.music.store.MusicFile.DELETE_PROJECTION
            java.lang.String r2 = "MUSIC"
            java.lang.String r4 = "SourceAccount=?1 AND SourceId=?2"
            r6 = 0
            r7 = 0
            r8 = 0
            java.lang.String r9 = "1"
            r1 = r12
            com.google.android.music.utils.ColumnIndexableCursor r14 = r1.query(r2, r3, r4, r5, r6, r7, r8, r9)
            r1 = 0
            if (r14 == 0) goto L5f
            boolean r2 = r14.moveToFirst()     // Catch: java.lang.Throwable -> L5a
            if (r2 == 0) goto L5f
            java.lang.String r2 = r14.getString(r10)     // Catch: java.lang.Throwable -> L5a
            int r3 = r14.getInt(r13)     // Catch: java.lang.Throwable -> L5a
            r4 = 300(0x12c, float:4.2E-43)
            if (r3 == r4) goto L58
            boolean r3 = r14.isNull(r0)     // Catch: java.lang.Throwable -> L5a
            if (r3 != 0) goto L58
        L3b:
            java.lang.String r0 = r14.getString(r0)     // Catch: java.lang.Throwable -> L5a
            r3 = 4
            java.lang.String r3 = r14.getString(r3)     // Catch: java.lang.Throwable -> L5a
            java.util.UUID r3 = com.google.android.music.utils.MusicUtils.getUUIDFromString(r3)     // Catch: java.lang.Throwable -> L5a
            int r4 = r0.length()     // Catch: java.lang.Throwable -> L5a
            if (r4 <= 0) goto L58
            r4 = 3
            int r4 = r14.getInt(r4)     // Catch: java.lang.Throwable -> L5a
            java.io.File r11 = com.google.android.music.download.cache.CacheUtils.resolveMusicPath(r11, r0, r4, r3)     // Catch: java.lang.Throwable -> L5a
            goto L61
        L58:
            r11 = r1
            goto L61
        L5a:
            r11 = move-exception
            com.google.android.music.utils.IOUtils.safeClose(r14)
            throw r11
        L5f:
            r11 = r1
            r2 = r11
        L61:
            com.google.android.music.utils.IOUtils.safeClose(r14)
            if (r2 == 0) goto L79
            java.lang.String[] r13 = new java.lang.String[r13]
            r13[r10] = r2
            java.lang.String r14 = "MUSIC"
            java.lang.String r0 = "MUSIC.Id=?1"
            r12.delete(r14, r0, r13)
            java.lang.String r14 = "SHOULDKEEPON"
            java.lang.String r0 = "MusicId=?"
            r12.delete(r14, r0, r13)
        L79:
            if (r11 != 0) goto L7c
            goto L80
        L7c:
            java.lang.String r1 = r11.getAbsolutePath()
        L80:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.music.store.MusicFile.deleteAndGetLocalCacheFilepath(android.content.Context, com.google.android.music.store.DatabaseWrapper, int, java.lang.String):java.lang.String");
    }

    public static void delete(SQLiteStatement deleteByLocalIdStatement, long localId) {
        deleteByLocalIdStatement.clearBindings();
        deleteByLocalIdStatement.bindLong(1, localId);
        deleteByLocalIdStatement.execute();
    }

    public static void deleteByLocalId(Context context, long localId) {
        SQLiteStatement compileDeleteByLocalIdStatement;
        Store store = Store.getInstance(context);
        DatabaseWrapper beginWriteTxn = store.beginWriteTxn();
        SQLiteStatement sQLiteStatement = null;
        try {
            compileDeleteByLocalIdStatement = compileDeleteByLocalIdStatement(beginWriteTxn);
        } catch (Throwable th) {
            th = th;
        }
        try {
            delete(compileDeleteByLocalIdStatement, localId);
            IOUtils.safeClose(compileDeleteByLocalIdStatement);
            store.endWriteTxn(beginWriteTxn, true);
            context.getContentResolver().notifyChange(MusicContent.CONTENT_URI, (ContentObserver) null, false);
        } catch (Throwable th2) {
            th = th2;
            sQLiteStatement = compileDeleteByLocalIdStatement;
            IOUtils.safeClose(sQLiteStatement);
            store.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }

    public static MusicFile readMusicFile(DatabaseWrapper db, String sourceAccount, String sourceId, MusicFile file) {
        ColumnIndexableCursor query = db.query("MUSIC", FULL_PROJECTION, "SourceAccount=? AND SourceId=?", new String[]{sourceAccount, sourceId}, (String) null, (String) null, (String) null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    if (file == null) {
                        file = new MusicFile();
                    }
                    file.populateFromFullProjectionCursor(query);
                    return file;
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }
        return null;
    }

    public static MusicFile readAndResetPreservingReferences(DatabaseWrapper db, String sourceAccount, String sourceId, MusicFile file) {
        if (file == null) {
            file = new MusicFile();
        } else {
            file.reset();
        }
        ColumnIndexableCursor query = db.query("MUSIC", REFERENCES_PROJECTION, "SourceAccount=? AND SourceId=?", new String[]{sourceAccount, sourceId}, (String) null, (String) null, (String) null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    file.mLocalId = query.getLong(0);
                    if (!query.isNull(1)) {
                        file.mClientId = query.getString(1);
                    }
                    file.mSourceAccount = query.getInt(2);
                    file.mSourceId = query.getString(3);
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }
        return file;
    }

    public static Cursor getMusicFilesToSync(DatabaseWrapper db, long sourceAccount) {
        return db.query("MUSIC", FULL_PROJECTION, "SourceAccount=? AND _sync_dirty=1", new String[]{Long.toString(sourceAccount)}, (String) null, (String) null, (String) null);
    }

    static String[] getSummaryProjection() {
        return SUMMARY_PROJECTION;
    }

    void populateFromSummary(Cursor c, final int columnOffset) {
        this.mLocalId = c.getLong(columnOffset + 0);
        this.mSourceAccount = c.getInt(columnOffset + 1);
        this.mSourceId = c.getString(columnOffset + 2);
        this.mSize = c.getLong(columnOffset + 3);
        this.mLocalCopyPath = c.getString(columnOffset + 4);
        this.mLocalCopyType = c.getInt(columnOffset + 5);
        this.mDurationInMilliSec = c.getLong(columnOffset + 6);
        this.mAlbumName = c.getString(columnOffset + 7);
        this.mAlbumArtist = c.getString(columnOffset + 8);
        this.mAlbumArtistOrigin = c.getInt(columnOffset + 9);
        this.mTrackArtist = c.getString(columnOffset + 10);
        this.mTitle = c.getString(columnOffset + 11);
        this.mLocalCopyStorageType = c.getInt(columnOffset + 12);
        this.mLocalCopySize = c.getInt(columnOffset + 13);
        this.mDomain = c.getInt(columnOffset + 14);
        this.mSourceType = c.getInt(columnOffset + 15);
        this.mTrackMetajamId = c.getString(columnOffset + 16);
        this.mTrackType = c.getInt(columnOffset + 17);
        int i = columnOffset + 18;
        if (c.isNull(i)) {
            this.mLocalCopyStorageVolumeId = null;
        } else {
            this.mLocalCopyStorageVolumeId = c.getString(i);
        }
        this.mArtistMetajamId = c.getString(columnOffset + 19);
        this.mAlbumMetajamId = c.getString(columnOffset + 20);
        int i2 = columnOffset + 21;
        if (c.isNull(i2)) {
            this.mLocalCopyStreamAuthId = null;
        } else {
            this.mLocalCopyStreamAuthId = c.getString(i2);
        }
        this.mLocalCopyStreamAuthTimestampMillisec = c.getLong(columnOffset + 22);
        this.mTrackExplicitType = ExplicitType.fromSchemaType(c.getInt(columnOffset + 23));
        this.mAlbumExplicitType = ExplicitType.fromSchemaType(c.getInt(columnOffset + 24));
        this.mLocalCopyQuality = Schema.toLocalCopyQuality(c.getInt(columnOffset + 25));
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
        if (c.isNull(53)) {
            this.mLocalCopyStorageVolumeId = null;
        } else {
            this.mLocalCopyStorageVolumeId = c.getString(53);
        }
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
        if (c.isNull(47)) {
            this.mArtistArtLocation = null;
        } else {
            this.mArtistArtLocation = c.getString(47);
        }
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
            this.mAlbumMetajamId = null;
        } else {
            this.mAlbumMetajamId = c.getString(44);
        }
        this.mDomain = c.getInt(46);
        this.mSourceType = c.getInt(48);
        if (c.isNull(49)) {
            this.mTrackMetajamId = null;
        } else {
            this.mTrackMetajamId = c.getString(49);
        }
        if (c.isNull(50)) {
            this.mClientId = null;
        } else {
            this.mClientId = c.getString(50);
        }
        if (c.isNull(51)) {
            this.mArtistMetajamId = null;
        } else {
            this.mArtistMetajamId = c.getString(51);
        }
        this.mAlbumIdSourceText = c.getString(52);
        this.mRatingTimestampMicrosec = c.getLong(54);
        if (c.isNull(55)) {
            this.mVid = null;
        } else {
            this.mVid = c.getString(55);
        }
        this.mLocalCopyStreamFidelity = c.getInt(56);
        if (c.isNull(57)) {
            this.mVThumbnailUrl = null;
        } else {
            this.mVThumbnailUrl = c.getString(57);
        }
        if (c.isNull(58)) {
            this.mLocalCopyStreamAuthId = null;
        } else {
            this.mLocalCopyStreamAuthId = c.getString(58);
        }
        this.mLocalCopyStreamAuthTimestampMillisec = c.getLong(59);
        this.mTrackExplicitType = ExplicitType.fromSchemaType(c.getInt(60));
        this.mAlbumExplicitType = ExplicitType.fromSchemaType(c.getInt(61));
        this.mLocalCopyQuality = Schema.toLocalCopyQuality(c.getInt(62));
    }

    public void load(DatabaseWrapper db, long localId) throws DataNotFoundException {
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

    public static MusicFile getSummaryMusicFile(Store store, long musicId) throws DataNotFoundException {
        return getSummaryMusicFile(store.getDatabase(), musicId);
    }

    public static MusicFile getSummaryMusicFile(DatabaseWrapper db, long musicId) throws DataNotFoundException {
        String[] summaryProjection = getSummaryProjection();
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        sQLiteQueryBuilder.setTables("MUSIC");
        try {
            ColumnIndexableCursor query = db.query(sQLiteQueryBuilder, summaryProjection, "MUSIC.Id=?", new String[]{String.valueOf(musicId)}, (String) null, (String) null, (String) null);
            if (query == null || !query.moveToNext()) {
                StringBuilder sb = new StringBuilder(32);
                sb.append("Unknown id: ");
                sb.append(musicId);
                throw new DataNotFoundException(sb.toString());
            }
            MusicFile musicFile = new MusicFile();
            musicFile.populateFromSummary(query, 0);
            IOUtils.safeClose(query);
            return musicFile;
        } catch (Throwable th) {
            IOUtils.safeClose(null);
            throw th;
        }
    }

    public static long calculateAlbumId(String albumTitle, String albumArtist, boolean isArtistDerived) {
        if (TextUtils.isEmpty(albumTitle) && TextUtils.isEmpty(albumArtist)) {
            return 0L;
        }
        TagNormalizer defaultInstance = TagNormalizer.getDefaultInstance();
        StringBuilder sb = new StringBuilder();
        sb.append(defaultInstance.normalize(albumTitle));
        if (TextUtils.isEmpty(albumTitle) || TextUtils.isEmpty(albumArtist) || !isArtistDerived) {
            sb.append((char) 31);
        }
        if (useArtistForAlbumId(albumTitle, albumArtist, isArtistDerived)) {
            sb.append(defaultInstance.normalize(albumArtist));
        }
        return Store.generateId(sb.toString());
    }

    public static boolean useArtistForAlbumId(String albumTitle, String albumArtist, boolean isArtistDerived) {
        return !isArtistDerived || TextUtils.isEmpty(albumTitle);
    }

    public static void configureResetCacheEntry(ContentValues values) {
        values.putNull("LocalCopyPath");
        values.put("LocalCopyType", (Integer) 0);
        values.put("LocalCopyStorageType", (Integer) 0);
        values.put("LocalCopySize", (Integer) 0);
        values.putNull("LocalCopyStorageVolumeId");
        values.put("CacheDate", (Integer) 0);
        values.putNull("CpData");
        values.put("LocalCopyStreamFidelity", (Integer) 0);
        values.putNull("LocalCopyStreamAuthId");
        values.put("LocalCopyStreamAuthTimestampMillisec", (Integer) 0);
        values.put("LocalCopyBitrate", (Integer) 0);
        values.put("LocalCopyQuality", (Integer) 0);
    }

    public static int clearStaleEphemeralTracks(Store store, long cutoffMillis, boolean includePinned) {
        DatabaseWrapper beginWriteTxn = store.beginWriteTxn();
        try {
            ContentValues contentValues = new ContentValues();
            configureResetCacheEntry(contentValues);
            String str = "TrackType=4 AND CacheDate> 0 AND CacheDate< ?";
            if (!includePinned) {
                String valueOf = String.valueOf("TrackType=4 AND CacheDate> 0 AND CacheDate< ?");
                String valueOf2 = String.valueOf(" AND MUSIC.Id NOT IN (SELECT MusicId FROM RADIO_SONGS JOIN KEEPON ON RADIO_SONGS.RadioStationId=KEEPON.RadioStationId) AND MUSIC.Id NOT IN (SELECT MusicId FROM LISTITEMS JOIN KEEPON ON LISTITEMS.ListId=KEEPON.ListId)");
                str = valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
            }
            int update = beginWriteTxn.update("MUSIC", contentValues, str, new String[]{String.valueOf(cutoffMillis)});
            store.endWriteTxn(beginWriteTxn, true);
            return update;
        } catch (Throwable th) {
            store.endWriteTxn(beginWriteTxn, false);
            throw th;
        }
    }
}
