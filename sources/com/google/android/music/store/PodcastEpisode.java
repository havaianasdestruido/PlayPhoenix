package com.google.android.music.store;

import android.database.sqlite.SQLiteStatement;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* loaded from: classes2.dex */
public class PodcastEpisode extends Syncable {
    private static final String[] PROJECTION = {"PODCAST_EPISODE.Id", "PODCAST_EPISODE.SourceId", "PODCAST_EPISODE.Title", "PODCAST_EPISODE.SeriesSourceId", "PODCAST_EPISODE.SeriesTitle", "PODCAST_EPISODE.Author", "PODCAST_EPISODE.Description", "PODCAST_EPISODE.ExplicitType", "PODCAST_EPISODE.EpisodeArt", "PODCAST_EPISODE.PublicationTimestampMillis", "PODCAST_EPISODE.EpisodeOrder", "PODCAST_EPISODE.EpisodeFileSize", "PODCAST_EPISODE.DurationMillis", "PODCAST_EPISODE.ResumePositionMillis", "PODCAST_EPISODE.KeepOff", "PODCAST_EPISODE.MusicId"};
    private String mAuthor;
    private String mDescription;
    private long mDurationMillis;
    private String mEpisodeArt;
    private long mEpisodeOrder;
    private int mExplicitType;
    private long mFileSize;
    private long mId;
    private boolean mKeptOff;
    private long mMusicId;
    private long mPublicationTimestampMillis;
    private long mResumePositionMillis;
    private String mSeriesSourceId;
    private String mSeriesTitle;
    private String mTitle;

    public MusicFile formatAsMusicFile(MusicFile file) {
        if (file == null) {
            file = new MusicFile();
        }
        file.setFileType(5);
        file.setAddedTime(System.currentTimeMillis());
        file.setDomain(6);
        file.setTrackMetajamId(this.mSourceId);
        file.setSourceId(this.mSourceId);
        file.setSourceType(3);
        file.setSourceVersion(Long.toString(this.mPublicationTimestampMillis));
        file.setSourceAccount(this.mSourceAccount);
        file.setTitle(this.mTitle);
        file.setTrackArtist(this.mSeriesTitle);
        file.setDurationInMilliSec(this.mDurationMillis);
        file.setSize(this.mFileSize);
        file.setAlbumArtLocation(this.mEpisodeArt);
        file.setTrackExplicitType(ExplicitType.fromCloudType(this.mExplicitType));
        return file;
    }

    @Override // com.google.android.music.store.Syncable
    public void reset() {
        super.reset();
        this.mId = 0L;
        this.mTitle = null;
        this.mSeriesSourceId = null;
        this.mSeriesTitle = null;
        this.mAuthor = null;
        this.mDescription = null;
        this.mExplicitType = 0;
        this.mEpisodeArt = null;
        this.mPublicationTimestampMillis = 0L;
        this.mEpisodeOrder = 0L;
        this.mDurationMillis = 0L;
        this.mResumePositionMillis = 0L;
        this.mKeptOff = false;
        this.mMusicId = 0L;
    }

    public final long getId() {
        return this.mId;
    }

    public final void setTitle(String title) {
        this.mTitle = title;
    }

    public final String getSeriesSourceId() {
        return this.mSeriesSourceId;
    }

    public final void setSeriesSourceId(String seriesSourceId) {
        this.mSeriesSourceId = seriesSourceId;
    }

    public final void setSeriesTitle(String seriesTitle) {
        this.mSeriesTitle = seriesTitle;
    }

    public final void setAuthor(String author) {
        this.mAuthor = author;
    }

    public final void setDescription(String description) {
        this.mDescription = description;
    }

    public final void setExplicitType(int explicitType) {
        this.mExplicitType = explicitType;
    }

    public final void setEpisodeArt(String episodeArt) {
        this.mEpisodeArt = episodeArt;
    }

    public final void setPublicationTimestampMillis(long publicationTimestampMillis) {
        this.mPublicationTimestampMillis = publicationTimestampMillis;
    }

    public final void setEpisodeOrder(long episodeOrder) {
        this.mEpisodeOrder = episodeOrder;
    }

    public final void setFileSize(long fileSize) {
        this.mFileSize = fileSize;
    }

    public final void setDurationMillis(long durationMillis) {
        this.mDurationMillis = durationMillis;
    }

    public final long getMusicId() {
        return this.mMusicId;
    }

    public final void setMusicId(long musicId) {
        this.mMusicId = musicId;
    }

    public final void setResumePositionMillis(long resumePositionMillis) {
        this.mResumePositionMillis = resumePositionMillis;
    }

    public void populateFromFullProjectionCursor(ColumnIndexableCursor c) {
        this.mId = c.getLong(0, -1L);
        this.mSourceId = c.getString(1, (String) null);
        this.mTitle = c.getString(2, (String) null);
        this.mSeriesSourceId = c.getString(3, (String) null);
        this.mSeriesTitle = c.getString(4, (String) null);
        this.mAuthor = c.getString(5, (String) null);
        this.mDescription = c.getString(6, (String) null);
        this.mExplicitType = ExplicitType.fromSchemaType(c.getInt(7, 0)).getSchemaType();
        this.mEpisodeArt = c.getString(8, (String) null);
        this.mPublicationTimestampMillis = c.getLong(9, -1L);
        this.mEpisodeOrder = c.getLong(10, -1L);
        this.mFileSize = c.getLong(11, -1L);
        this.mDurationMillis = c.getLong(12, -1L);
        this.mResumePositionMillis = c.getLong(13, 0L);
        this.mKeptOff = c.getLong(14, 0L) == 1;
        this.mMusicId = c.getLong(15, -1L);
    }

    public static SQLiteStatement compileInsertStatement(DatabaseWrapper db) {
        return db.compileStatement("insert into PODCAST_EPISODE ( SourceId, Title, SeriesSourceId, SeriesTitle, Author, Description, ExplicitType, EpisodeArt, PublicationTimestampMillis, EpisodeOrder, EpisodeFileSize, DurationMillis, ResumePositionMillis, KeepOff, MusicId) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
    }

    public static SQLiteStatement compileUpdateStatement(DatabaseWrapper db) {
        return db.compileStatement("update PODCAST_EPISODE set SourceId=?,Title=?,SeriesSourceId=?,SeriesTitle=?,Author=?,Description=?,ExplicitType=?,EpisodeArt=?,PublicationTimestampMillis=?,EpisodeOrder=?,EpisodeFileSize=?,DurationMillis=?,ResumePositionMillis=?,KeepOff=?,MusicId=? where Id=?");
    }

    public static SQLiteStatement compileDeleteStatement(DatabaseWrapper db) {
        return db.compileStatement("delete from PODCAST_EPISODE where SourceId=?");
    }

    public static SQLiteStatement compileDeleteDependentMusicStatement(DatabaseWrapper db) {
        return db.compileStatement("delete from MUSIC where Id in (  select MusicId   from PODCAST_EPISODE   where SourceId=? )");
    }

    public static SQLiteStatement compileDeleteOwningSeriesStatement(DatabaseWrapper db) {
        return db.compileStatement("delete from PODCAST_SERIES where SourceId=? and Subscribed=0 and 0 = (  select count(*)   from PODCAST_EPISODE   where SeriesSourceId=?    and SourceId!=?  )");
    }

    private void setRequiredString(SQLiteStatement statement, int index, String val, String error) {
        if (val == null) {
            throw new InvalidDataException(error);
        }
        statement.bindString(index, val);
    }

    private void prepareInsertOrFullUpdate(SQLiteStatement statement) {
        statement.clearBindings();
        setRequiredString(statement, 1, this.mSourceId, "mSourceId must be set before storing.");
        setRequiredString(statement, 2, this.mTitle, "mTitle must be set before storing.");
        setRequiredString(statement, 3, this.mSeriesSourceId, "mSeriesSourceId must be set before storing.");
        String str = this.mSeriesTitle;
        if (str == null) {
            str = "";
        }
        statement.bindString(4, str);
        String str2 = this.mDescription;
        if (str2 == null) {
            str2 = "";
        }
        statement.bindString(6, str2);
        String str3 = this.mAuthor;
        if (str3 == null) {
            str3 = "";
        }
        statement.bindString(5, str3);
        statement.bindLong(7, this.mExplicitType);
        String str4 = this.mEpisodeArt;
        statement.bindString(8, str4 != null ? str4 : "");
        statement.bindLong(9, this.mPublicationTimestampMillis);
        statement.bindLong(10, this.mEpisodeOrder);
        statement.bindLong(11, this.mFileSize);
        statement.bindLong(12, this.mDurationMillis);
        statement.bindLong(14, this.mKeptOff ? 1L : 0L);
        statement.bindLong(13, this.mResumePositionMillis);
        statement.bindLong(15, this.mMusicId);
    }

    public long insert(SQLiteStatement insertStatement) {
        if (this.mId > 0) {
            long j = this.mId;
            StringBuilder sb = new StringBuilder(84);
            sb.append("The local id of a podcast episode must not be set for an insert.");
            sb.append(j);
            throw new InvalidDataException(sb.toString());
        }
        prepareInsertOrFullUpdate(insertStatement);
        long executeInsert = insertStatement.executeInsert();
        if (executeInsert == -1) {
            throw new RuntimeException("Failed to insert into podcast episode");
        }
        this.mId = executeInsert;
        return executeInsert;
    }

    public void update(SQLiteStatement updateStatement) {
        if (this.mId <= 0) {
            throw new InvalidDataException("The local id of a podcast episode must be set for an update.");
        }
        prepareInsertOrFullUpdate(updateStatement);
        updateStatement.bindLong(16, this.mId);
        updateStatement.executeUpdateDelete();
    }

    public static void delete(DatabaseWrapper db, SQLiteStatement deleteStatement, SQLiteStatement deleteDependentMusicStatement, SQLiteStatement deleteOwningSeriesStatement, String seriesSourceId, String sourceId) {
        deleteDependentMusicStatement.clearBindings();
        deleteDependentMusicStatement.bindString(1, sourceId);
        deleteDependentMusicStatement.executeUpdateDelete();
        deleteStatement.clearBindings();
        deleteStatement.bindString(1, sourceId);
        if (deleteStatement.executeUpdateDelete() > 0) {
            deleteOwningSeriesStatement.clearBindings();
            deleteOwningSeriesStatement.bindString(1, seriesSourceId);
            deleteOwningSeriesStatement.bindString(2, seriesSourceId);
            deleteOwningSeriesStatement.bindString(3, sourceId);
            deleteOwningSeriesStatement.executeUpdateDelete();
        }
    }

    public static PodcastEpisode read(DatabaseWrapper db, String sourceId) {
        ColumnIndexableCursor query = db.query("PODCAST_EPISODE", PROJECTION, "SourceId=?", new String[]{String.valueOf(sourceId)}, (String) null, (String) null, (String) null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    PodcastEpisode podcastEpisode = new PodcastEpisode();
                    podcastEpisode.populateFromFullProjectionCursor(query);
                    return podcastEpisode;
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }
        return null;
    }

    public static int getNumberOfNewEpisodes(DatabaseWrapper db) {
        try {
            ColumnIndexableCursor query = db.query("PODCAST_EPISODE", new String[]{" COUNT(*) "}, " PublicationTimestampMillis > ( SELECT NewnessTimestampMillis FROM PODCAST_SERIES WHERE PODCAST_SERIES.SourceId = PODCAST_EPISODE.SeriesSourceId AND PODCAST_SERIES.Notify = 1 ) ", (String[]) null, (String) null, (String) null, (String) null);
            if (query != null && query.moveToFirst()) {
                int i = query.getInt(0);
                IOUtils.safeClose(query);
                return i;
            }
            throw new IllegalStateException("aggregate query result had no rows.");
        } catch (Throwable th) {
            IOUtils.safeClose(null);
            throw th;
        }
    }

    public static List<PodcastEpisode> getTopNewEpisodes(DatabaseWrapper db, String seriesId, int limit) {
        try {
            ColumnIndexableCursor query = db.query("PODCAST_EPISODE", PROJECTION, "SeriesSourceId=?", new String[]{String.valueOf(seriesId)}, (String) null, (String) null, "PublicationTimestampMillis DESC ", String.valueOf(limit));
            if (query == null) {
                ImmutableList of = ImmutableList.of();
                IOUtils.safeClose(query);
                return of;
            }
            ImmutableList.Builder builder = new ImmutableList.Builder();
            while (query.moveToNext()) {
                PodcastEpisode podcastEpisode = new PodcastEpisode();
                podcastEpisode.populateFromFullProjectionCursor(query);
                builder.add((ImmutableList.Builder) podcastEpisode);
            }
            ImmutableList build = builder.build();
            IOUtils.safeClose(query);
            return build;
        } catch (Throwable th) {
            IOUtils.safeClose(null);
            throw th;
        }
    }
}
