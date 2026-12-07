package com.google.android.music.store;

import android.content.ContentValues;
import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import com.google.android.gsf.Gservices;
import com.google.android.music.MusicGservicesKeys;
import com.google.android.music.log.Log;
import com.google.android.music.store.utils.DatabaseWrapperProvider;
import com.google.android.music.sync.google.model.Track;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.DbUtils;
import com.google.android.music.utils.IOUtils;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class PodcastEpisodeDatabaseRepository {
    private DatabaseWrapperProvider mDatabaseWrapperProvider;

    public PodcastEpisodeDatabaseRepository(DatabaseWrapperProvider databaseWrapperProvider) {
        this.mDatabaseWrapperProvider = databaseWrapperProvider;
    }

    public com.google.android.music.cloudclient.PodcastEpisode getByMetajamId(String metajamId) {
        if (TextUtils.isEmpty(metajamId)) {
            throw new IllegalArgumentException("No metajam ID passed to getEpisode");
        }
        String[] strArr = {metajamId};
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            ColumnIndexableCursor query = this.mDatabaseWrapperProvider.getDatabaseWrapper().query(false, "PODCAST_EPISODE", com.google.android.music.cloudclient.PodcastEpisode.getColumns(), "SourceId = ?", strArr, (String) null, (String) null, (String) null, (String) null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        com.google.android.music.cloudclient.PodcastEpisode episodeFromCursor = com.google.android.music.cloudclient.PodcastEpisode.episodeFromCursor(query);
                        IOUtils.safeClose(query);
                        return episodeFromCursor;
                    }
                } catch (Throwable th) {
                    th = th;
                    columnIndexableCursor = query;
                    IOUtils.safeClose(columnIndexableCursor);
                    throw th;
                }
            }
            IOUtils.safeClose(query);
            return null;
        } catch (Throwable th2) {
            /* JADX unused: th = th2; */
        }
        return null;
    }

    public com.google.android.music.cloudclient.PodcastEpisode getEpisode(DatabaseWrapper db, String episodeMetajamId) {
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            ColumnIndexableCursor query = db.query(false, "PODCAST_EPISODE", com.google.android.music.cloudclient.PodcastEpisode.getColumns(), "SourceId = ?", new String[]{episodeMetajamId}, (String) null, (String) null, (String) null, (String) null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        com.google.android.music.cloudclient.PodcastEpisode episodeFromCursor = com.google.android.music.cloudclient.PodcastEpisode.episodeFromCursor(query);
                        IOUtils.safeClose(query);
                        return episodeFromCursor;
                    }
                } catch (Throwable th) {
                    th = th;
                    columnIndexableCursor = query;
                    IOUtils.safeClose(columnIndexableCursor);
                    throw th;
                }
            }
            IOUtils.safeClose(query);
            return null;
        } catch (Throwable th2) {
            /* JADX unused: th = th2; */
        }
        return null;
    }

    public com.google.android.music.cloudclient.PodcastEpisode getByMusicId(Long musicId) {
        String[] strArr = {musicId.toString()};
        ColumnIndexableCursor columnIndexableCursor = null;
        com.google.android.music.cloudclient.PodcastEpisode episodeFromCursor = null;
        try {
            ColumnIndexableCursor query = this.mDatabaseWrapperProvider.getDatabaseWrapper().query(false, "PODCAST_EPISODE", com.google.android.music.cloudclient.PodcastEpisode.getColumns(), "MusicId = ?", strArr, (String) null, (String) null, (String) null, (String) null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        episodeFromCursor = com.google.android.music.cloudclient.PodcastEpisode.episodeFromCursor(query);
                    }
                } catch (Throwable th) {
                    th = th;
                    columnIndexableCursor = query;
                    IOUtils.safeClose(columnIndexableCursor);
                    throw th;
                }
            }
            IOUtils.safeClose(query);
            return episodeFromCursor;
        } catch (Throwable th2) {
            /* JADX unused: th = th2; */
        }
        return null;
    }

    public List<Long> tryToInsertOrUpdatePodcastEpisodes(int sourceAccount, List<com.google.android.music.cloudclient.PodcastEpisode> episodes) {
        DatabaseWrapper databaseWrapper = this.mDatabaseWrapperProvider.getDatabaseWrapper();
        databaseWrapper.beginTransaction();
        try {
            List<Long> tryToInsertOrUpdatePodcastEpisodes = tryToInsertOrUpdatePodcastEpisodes(databaseWrapper, sourceAccount, episodes);
            databaseWrapper.endTransaction(true);
            return tryToInsertOrUpdatePodcastEpisodes;
        } catch (Throwable th) {
            databaseWrapper.endTransaction(false);
            throw th;
        }
    }

    private boolean insertEpisode(DatabaseWrapper db, com.google.android.music.cloudclient.PodcastEpisode episode) {
        return db.insert("PODCAST_EPISODE", episode.getUpdatableFieldsAsContentValues()) != -1;
    }

    private boolean updateEpisode(DatabaseWrapper db, com.google.android.music.cloudclient.PodcastEpisode episode) {
        ContentValues updatableFieldsAsContentValues = episode.getUpdatableFieldsAsContentValues();
        StringBuilder sb = new StringBuilder();
        sb.append("Id");
        DbUtils.appendIN(sb, episode.mId);
        if (episode.mLastPlayedPositionMillis == 0) {
            String valueOf = String.valueOf(episode);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 48);
            sb2.append("Updating podcast episode=");
            sb2.append(valueOf);
            sb2.append(", with 0 play position.");
            Log.i("PodcastEpisodeDbRepo", sb2.toString());
        }
        return db.update("PODCAST_EPISODE", updatableFieldsAsContentValues, sb.toString(), null) != -1;
    }

    public List<Long> tryToInsertOrUpdatePodcastEpisodes(DatabaseWrapper db, int sourceAccount, List<com.google.android.music.cloudclient.PodcastEpisode> episodes) {
        String num = Integer.toString(sourceAccount);
        MusicFile musicFile = new MusicFile();
        ArrayList arrayList = new ArrayList(episodes.size());
        SQLiteStatement compileMusicInsertStatement = MusicFile.compileMusicInsertStatement(db);
        SQLiteStatement sQLiteStatement = null;
        try {
            long currentTimeMillis = System.currentTimeMillis();
            for (com.google.android.music.cloudclient.PodcastEpisode podcastEpisode : episodes) {
                if (podcastEpisode.mMusicId > 0) {
                    arrayList.add(Long.valueOf(podcastEpisode.mMusicId));
                } else {
                    Track formatAsTrack = podcastEpisode.formatAsTrack();
                    String podcastEpisodeId = formatAsTrack.getPodcastEpisodeId();
                    if (podcastEpisodeId != null && podcastEpisodeId.length() != 0) {
                        musicFile.reset();
                        if (!(MusicFile.readMusicFile(db, num, podcastEpisodeId, musicFile) != null)) {
                            formatAsTrack.formatAsMusicFile(musicFile);
                            musicFile.setSourceAccount(sourceAccount);
                            musicFile.setAddedTime(currentTimeMillis);
                            long tryToInsertMusicFile = musicFile.tryToInsertMusicFile(compileMusicInsertStatement);
                            if (tryToInsertMusicFile != -1) {
                                podcastEpisode.mMusicId = tryToInsertMusicFile;
                                arrayList.add(Long.valueOf(tryToInsertMusicFile));
                            }
                        } else {
                            arrayList.add(Long.valueOf(musicFile.getLocalId()));
                            formatAsTrack.formatAsMusicFile(musicFile);
                            musicFile.setSourceAccount(sourceAccount);
                            musicFile.setAddedTime(currentTimeMillis);
                            if (sQLiteStatement == null) {
                                sQLiteStatement = MusicFile.compileFullUpdateStatement(db);
                            }
                            musicFile.tryToUpdateMusicFile(sQLiteStatement, db);
                            podcastEpisode.mMusicId = musicFile.getLocalId();
                        }
                        com.google.android.music.cloudclient.PodcastEpisode episode = getEpisode(db, podcastEpisode.mEpisodeId);
                        if (episode == null) {
                            insertEpisode(db, podcastEpisode);
                        } else {
                            podcastEpisode.mId = episode.mId;
                            updateEpisode(db, podcastEpisode);
                        }
                    }
                    String str = formatAsTrack.mTitle;
                    StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 18);
                    sb.append("Track: ");
                    sb.append(str);
                    sb.append(" has no id.");
                    Log.e("PodcastEpisodeDbRepo", sb.toString());
                }
            }
            return arrayList;
        } finally {
            IOUtils.safeClose(compileMusicInsertStatement);
            IOUtils.safeClose(sQLiteStatement);
        }
    }

    public void updatePlayPosition(Context context, Long id, long positionMs) {
        boolean z;
        long j = Gservices.getLong(context.getContentResolver(), "music_podcast_finished_remaining_millis", MusicGservicesKeys.DEFAULT_MUSIC_PODCAST_FINISHED_REMAINING_MILLIS);
        DatabaseWrapper databaseWrapper = this.mDatabaseWrapperProvider.getDatabaseWrapper();
        databaseWrapper.beginTransaction();
        String[] strArr = {id.toString()};
        ContentValues contentValues = new ContentValues();
        contentValues.put("ResumePositionMillis", Long.valueOf(positionMs));
        try {
            try {
                z = databaseWrapper.update("PODCAST_EPISODE", contentValues, "MusicId=?", strArr) == 1;
                if (z) {
                    try {
                        databaseWrapper.execSQL("UPDATE PODCAST_EPISODE SET KeepOff=(KeepOff OR ?>=(DurationMillis-?)) WHERE MusicId=?", new Object[]{Long.valueOf(positionMs), Long.valueOf(j), id});
                    } catch (Throwable th) {
                        th = th;
                        databaseWrapper.endTransaction(z);
                        throw th;
                    }
                }
                databaseWrapper.endTransaction(z);
            } catch (SQLException e) {
                throw e;
            }
        } catch (Throwable th2) {
            /* JADX unused: th = th2; */
            z = false;
        }
    }

    public List<com.google.android.music.cloudclient.PodcastEpisode> getAllInSeries(com.google.android.music.cloudclient.PodcastSeries podcastSeries, boolean downloadedOnly) {
        String str;
        String str2;
        if (!downloadedOnly) {
            str = "SeriesSourceId = ?";
        } else {
            String valueOf = String.valueOf("SeriesSourceId = ?");
            String valueOf2 = String.valueOf(" AND EXISTS ( SELECT 1 FROM MUSIC WHERE MUSIC.Id=MusicId AND LocalCopyType=200 LIMIT 1)");
            str = valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
        }
        if (podcastSeries.mSortType == 0) {
            str2 = "PODCAST_EPISODE.EpisodeOrder>0 ASC, MAX(0, PODCAST_EPISODE.EpisodeOrder) DESC, PODCAST_EPISODE.PublicationTimestampMillis ASC ";
        } else {
            str2 = "PODCAST_EPISODE.EpisodeOrder>0 DESC, MAX(0, PODCAST_EPISODE.EpisodeOrder) ASC, PODCAST_EPISODE.PublicationTimestampMillis DESC ";
        }
        ImmutableList.Builder builder = new ImmutableList.Builder();
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            columnIndexableCursor = this.mDatabaseWrapperProvider.getDatabaseWrapper().query(false, "PODCAST_EPISODE", com.google.android.music.cloudclient.PodcastEpisode.getColumns(), str, new String[]{podcastSeries.mSeriesId}, (String) null, (String) null, str2, (String) null);
            if (columnIndexableCursor != null && columnIndexableCursor.moveToFirst()) {
                while (!columnIndexableCursor.isAfterLast()) {
                    builder.add((Object) com.google.android.music.cloudclient.PodcastEpisode.episodeFromCursor(columnIndexableCursor));
                    columnIndexableCursor.moveToNext();
                }
            }
            IOUtils.safeClose(columnIndexableCursor);
            return builder.build();
        } catch (Throwable th) {
            IOUtils.safeClose(columnIndexableCursor);
            throw th;
        }
    }
}
