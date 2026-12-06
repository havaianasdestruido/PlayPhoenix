package com.google.android.music.store;

import android.database.sqlite.SQLiteStatement;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class PodcastSeries extends Syncable {
    private static final String[] PROJECTION = {"PODCAST_SERIES.Id", "PODCAST_SERIES.SourceId", "PODCAST_SERIES.Title", "PODCAST_SERIES.Author", "PODCAST_SERIES.Description", "PODCAST_SERIES.ExplicitType", "PODCAST_SERIES.SeriesArt", "PODCAST_SERIES.Copyright", "PODCAST_SERIES.Link", "PODCAST_SERIES.TotalNumEpisodes", "PODCAST_SERIES.Subscribed", "PODCAST_SERIES.Notify", "PODCAST_SERIES.ContinuationToken", "PODCAST_SERIES.NewnessTimestampMillis", "PODCAST_SERIES.SortType"};
    private String mArt;
    private String mAuthor;
    private String mContinuationToken;
    private String mCopyright;
    private String mDescription;
    private int mExplicitType;
    private long mId;
    private String mLink;
    private long mNewnessTimestampMillis;
    private boolean mNotify;
    private int mSortType;
    private boolean mSubscribed;
    private String mTitle;
    private long mTotalNumEpisodes;

    @Override // com.google.android.music.store.Syncable
    public void reset() {
        super.reset();
        this.mId = 0L;
        this.mTitle = null;
        this.mAuthor = null;
        this.mDescription = null;
        this.mExplicitType = 0;
        this.mArt = null;
        this.mCopyright = null;
        this.mLink = null;
        this.mTotalNumEpisodes = 0L;
        this.mSubscribed = false;
        this.mNotify = false;
        this.mContinuationToken = null;
        this.mNewnessTimestampMillis = 0L;
        this.mSortType = 1;
    }

    public String toString() {
        return "[mId" + this.mId + ",mSourceId" + this.mSourceId + ",mTitle" + this.mTitle + ",mAuthor" + this.mAuthor + ",mDescription" + this.mDescription + ",mExplicitType" + this.mExplicitType + ",mArt" + this.mArt + ",mCopyright" + this.mCopyright + ",mLink" + this.mLink + ",mTotalNumEpisodes" + this.mTotalNumEpisodes + ",mSubscribed" + this.mSubscribed + ",mNotify" + this.mNotify + ",mContinuationToken" + this.mContinuationToken + ",mNewnessTimestampMillis" + this.mContinuationToken + "mSortType" + this.mSortType + ",]";
    }

    public final long getId() {
        return this.mId;
    }

    public final String getTitle() {
        return this.mTitle;
    }

    public final void setTitle(String title) {
        this.mTitle = title;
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

    public final void setArt(String art) {
        this.mArt = art;
    }

    public final void setCopyright(String copyright) {
        this.mCopyright = copyright;
    }

    public final void setLink(String link) {
        this.mLink = link;
    }

    public final void setTotalNumEpisodes(long totalNumEpisodes) {
        this.mTotalNumEpisodes = totalNumEpisodes;
    }

    public final boolean getSubscribed() {
        return this.mSubscribed;
    }

    public final void setSubscribed(boolean subscribed) {
        this.mSubscribed = subscribed;
    }

    public final boolean getNotify() {
        return this.mNotify;
    }

    public final void setNotify(boolean notify) {
        this.mNotify = notify;
    }

    public final void setContinuationToken(String continuationToken) {
        this.mContinuationToken = continuationToken;
    }

    public final void setNewnessTimestampMillis(long newnessTimestampMillis) {
        this.mNewnessTimestampMillis = newnessTimestampMillis;
    }

    public static SQLiteStatement compileInsertStatement(DatabaseWrapper db) {
        return db.compileStatement("insert into PODCAST_SERIES ( SourceId, Title, Author, Description, ExplicitType, SeriesArt, Copyright, Link, TotalNumEpisodes, Subscribed, Notify, ContinuationToken,NewnessTimestampMillis,SortType) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
    }

    public static SQLiteStatement compileUpdateStatement(DatabaseWrapper db) {
        return db.compileStatement("update PODCAST_SERIES set SourceId=?, Title=?, Author=?, Description=?, ExplicitType=?, SeriesArt=?, Copyright=?, Link=?, TotalNumEpisodes=?, Subscribed=?, Notify=?, ContinuationToken=?,  NewnessTimestampMillis=?, SortType=?  where Id=?");
    }

    public static SQLiteStatement compileDeleteStatement(DatabaseWrapper db) {
        return db.compileStatement("delete from PODCAST_SERIES where SourceId=?");
    }

    public static SQLiteStatement compileDeleteDependentEpisodesStatement(DatabaseWrapper db) {
        return db.compileStatement("delete from PODCAST_EPISODE where SourceId=?");
    }

    public static SQLiteStatement compileDeleteDependentMusicStatement(DatabaseWrapper db) {
        return db.compileStatement("delete from MUSIC where Id in (  select MusicId   from PODCAST_EPISODE   where SourceId=? )");
    }

    public void populateFromFullProjectionCursor(ColumnIndexableCursor c) {
        this.mId = c.getLong(0, -1L);
        this.mSourceId = c.getString(1, (String) null);
        this.mTitle = c.getString(2, (String) null);
        this.mAuthor = c.getString(3, (String) null);
        this.mDescription = c.getString(4, (String) null);
        this.mExplicitType = c.getInt(5, 0);
        this.mArt = c.getString(6, (String) null);
        this.mCopyright = c.getString(7, (String) null);
        this.mLink = c.getString(8, (String) null);
        this.mTotalNumEpisodes = c.getLong(9, -1L);
        this.mSubscribed = c.getLong(10, 0L) == 1;
        this.mNotify = c.getLong(11, 0L) == 1;
        this.mContinuationToken = c.getString(12, (String) null);
        this.mNewnessTimestampMillis = c.getLong(13, 0L);
        this.mSortType = c.getInt(14, 1);
    }

    public static PodcastSeries read(DatabaseWrapper db, String sourceId) {
        ColumnIndexableCursor query = db.query("PODCAST_SERIES", PROJECTION, "SourceId=?", new String[]{String.valueOf(sourceId)}, (String) null, (String) null, (String) null);
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    PodcastSeries podcastSeries = new PodcastSeries();
                    podcastSeries.populateFromFullProjectionCursor(query);
                    return podcastSeries;
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }
        return null;
    }

    private void setRequiredString(SQLiteStatement statement, int index, String val, String error) {
        if (val == null) {
            throw new InvalidDataException(error);
        }
        statement.bindString(index, val);
    }

    private void prepareInsertOrFullUpdate(SQLiteStatement statement) {
        long j;
        statement.clearBindings();
        setRequiredString(statement, 1, this.mSourceId, "sourceId must be set before storing.");
        setRequiredString(statement, 2, this.mTitle, "title must be set before storing.");
        setRequiredString(statement, 3, this.mAuthor, "author must be set before storing.");
        setRequiredString(statement, 6, this.mArt, "art must be set before storing.");
        String str = this.mDescription;
        if (str == null) {
            str = "";
        }
        statement.bindString(4, str);
        statement.bindLong(5, this.mExplicitType);
        String str2 = this.mLink;
        if (str2 == null) {
            str2 = "";
        }
        statement.bindString(8, str2);
        String str3 = this.mCopyright;
        if (str3 == null) {
            str3 = "";
        }
        statement.bindString(7, str3);
        statement.bindLong(9, this.mTotalNumEpisodes);
        if (this.mSubscribed) {
            j = 1;
        } else {
            j = 0;
        }
        statement.bindLong(10, j);
        statement.bindLong(11, this.mNotify ? 1L : 0L);
        String str4 = this.mContinuationToken;
        statement.bindString(12, str4 != null ? str4 : "");
        statement.bindLong(13, this.mNewnessTimestampMillis);
        statement.bindLong(14, this.mSortType);
    }

    public long insert(SQLiteStatement insertStatement) {
        if (this.mId != 0) {
            throw new InvalidDataException("The local id of a podcast series must not be set for an insert.");
        }
        prepareInsertOrFullUpdate(insertStatement);
        long executeInsert = insertStatement.executeInsert();
        if (executeInsert == -1) {
            throw new RuntimeException("Failed to insert into podcast series");
        }
        this.mId = executeInsert;
        return executeInsert;
    }

    public void update(SQLiteStatement updateStatement) {
        if (this.mId <= 0) {
            throw new InvalidDataException("The local id of a podcast series must be set for an update.");
        }
        prepareInsertOrFullUpdate(updateStatement);
        updateStatement.bindLong(15, this.mId);
        updateStatement.executeUpdateDelete();
    }

    public static void delete(DatabaseWrapper db, SQLiteStatement deleteStatement, SQLiteStatement deleteDependentEpisodesStatement, SQLiteStatement deleteDependentMusicStatement, String remoteId) {
        deleteStatement.clearBindings();
        deleteStatement.bindString(1, remoteId);
        if (deleteStatement.executeUpdateDelete() > 0) {
            deleteDependentMusicStatement.clearBindings();
            deleteDependentEpisodesStatement.clearBindings();
            deleteDependentMusicStatement.bindString(1, remoteId);
            deleteDependentEpisodesStatement.bindString(1, remoteId);
            deleteDependentMusicStatement.executeUpdateDelete();
            deleteDependentEpisodesStatement.executeUpdateDelete();
        }
    }

    public static List<PodcastSeries> getTopNewSeries(DatabaseWrapper db, int limit) {
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            columnIndexableCursor = db.query("PODCAST_SERIES", PROJECTION, "SourceId in ( select SeriesSourceId from PODCAST_EPISODE where  PublicationTimestampMillis > ( SELECT NewnessTimestampMillis FROM PODCAST_SERIES WHERE PODCAST_SERIES.SourceId = PODCAST_EPISODE.SeriesSourceId AND PODCAST_SERIES.Notify = 1 )  )", (String[]) null, (String) null, (String) null, (String) null, String.valueOf(limit));
            ArrayList arrayList = new ArrayList();
            while (columnIndexableCursor.moveToNext()) {
                PodcastSeries podcastSeries = new PodcastSeries();
                podcastSeries.populateFromFullProjectionCursor(columnIndexableCursor);
                arrayList.add(podcastSeries);
            }
            return arrayList;
        } finally {
            IOUtils.safeClose(columnIndexableCursor);
        }
    }

    public static ColumnIndexableCursor getPodcastSeriesToSync(DatabaseWrapper db) {
        return db.query("PODCAST_SERIES", PROJECTION, "PODCAST_SERIES._sync_dirty=1", (String[]) null, (String) null, (String) null, (String) null);
    }
}
