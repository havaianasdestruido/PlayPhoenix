package com.google.android.music.store;

import android.database.SQLException;
import android.text.TextUtils;
import com.google.android.music.log.Log;
import com.google.android.music.store.utils.DatabaseWrapperProvider;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.DbUtils;
import com.google.android.music.utils.IOUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class PodcastSeriesDatabaseRepository {
    private DatabaseWrapperProvider mDatabaseWrapperProvider;
    private PodcastEpisodeDatabaseRepository mPodcastEpisodeDatabaseRepository;

    public PodcastSeriesDatabaseRepository(DatabaseWrapperProvider databaseWrapperProvider, PodcastEpisodeDatabaseRepository podcastEpisodeDatabaseRepository) {
        this.mDatabaseWrapperProvider = databaseWrapperProvider;
        this.mPodcastEpisodeDatabaseRepository = podcastEpisodeDatabaseRepository;
    }

    public List<com.google.android.music.cloudclient.PodcastSeries> getSubscribedAndPinnedSeries() {
        return getSeriesQuery("Subscribed = ? OR EXISTS (SELECT 1 FROM KEEPON WHERE KEEPON.PodcastSeriesId = PODCAST_SERIES.Id) OR SourceId in (  SELECT PODCAST_EPISODE.SeriesSourceId  FROM KEEPON JOIN PODCAST_EPISODE ON (KEEPON.PodcastEpisodeId = PODCAST_EPISODE.Id)  ) ", new String[]{String.valueOf(1L)}, false, false, "(SELECT MAX(PublicationTimestampMillis) FROM PODCAST_EPISODE WHERE SeriesSourceId=PODCAST_SERIES.SourceId) DESC");
    }

    public com.google.android.music.cloudclient.PodcastSeries getSeries(String metajamId, boolean retrieveEpisodes, boolean downloadedOnly) {
        if (TextUtils.isEmpty(metajamId)) {
            throw new IllegalArgumentException("No metajam ID passed to getSeries");
        }
        List<com.google.android.music.cloudclient.PodcastSeries> seriesQuery = getSeriesQuery("SourceId = ?", new String[]{metajamId}, retrieveEpisodes, downloadedOnly, null);
        if (seriesQuery.size() > 0) {
            return seriesQuery.get(0);
        }
        return null;
    }

    private List<com.google.android.music.cloudclient.PodcastSeries> getSeriesQuery(String selection, String[] selectionArgs, boolean retrieveEpisodes, boolean downloadedOnly, String orderBy) {
        ArrayList<com.google.android.music.cloudclient.PodcastSeries> arrayList = new ArrayList();
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            columnIndexableCursor = this.mDatabaseWrapperProvider.getDatabaseWrapper().query(false, "PODCAST_SERIES", com.google.android.music.cloudclient.PodcastSeries.getColumns(), selection, selectionArgs, (String) null, (String) null, orderBy, (String) null);
            if (columnIndexableCursor != null) {
                columnIndexableCursor.moveToFirst();
                while (!columnIndexableCursor.isAfterLast()) {
                    arrayList.add(com.google.android.music.cloudclient.PodcastSeries.seriesFromCursor(columnIndexableCursor));
                    columnIndexableCursor.moveToNext();
                }
            }
            if (retrieveEpisodes) {
                for (com.google.android.music.cloudclient.PodcastSeries podcastSeries : arrayList) {
                    podcastSeries.mEpisodes.addAll(this.mPodcastEpisodeDatabaseRepository.getAllInSeries(podcastSeries, downloadedOnly));
                }
            }
            return arrayList;
        } finally {
            IOUtils.safeClose(columnIndexableCursor);
        }
    }

    public boolean insertSeries(int sourceAccount, com.google.android.music.cloudclient.PodcastSeries series) {
        boolean z;
        DatabaseWrapper databaseWrapper = this.mDatabaseWrapperProvider.getDatabaseWrapper();
        databaseWrapper.beginTransaction();
        try {
            z = databaseWrapper.insert("PODCAST_SERIES", series.getContentValues()) != -1;
        } catch (Throwable th) {
            th = th;
            z = false;
        }
        try {
            boolean z2 = z & (this.mPodcastEpisodeDatabaseRepository.tryToInsertOrUpdatePodcastEpisodes(databaseWrapper, sourceAccount, series.mEpisodes).size() == series.mEpisodes.size());
            databaseWrapper.endTransaction(z2);
            return z2;
        } catch (Throwable th2) {
            th = th2;
            databaseWrapper.endTransaction(z);
            throw th;
        }
    }

    public boolean updateSeries(int sourceAccount, com.google.android.music.cloudclient.PodcastSeries series) {
        boolean z;
        StringBuilder sb = new StringBuilder();
        sb.append("Id");
        DbUtils.appendIN(sb, series.mId);
        DatabaseWrapper databaseWrapper = this.mDatabaseWrapperProvider.getDatabaseWrapper();
        databaseWrapper.beginTransaction();
        try {
            z = databaseWrapper.update("PODCAST_SERIES", series.getContentValues(), sb.toString(), null) > 0;
        } catch (Throwable th) {
            th = th;
            z = false;
        }
        try {
            boolean z2 = z & (this.mPodcastEpisodeDatabaseRepository.tryToInsertOrUpdatePodcastEpisodes(databaseWrapper, sourceAccount, series.mEpisodes).size() == series.mEpisodes.size());
            databaseWrapper.endTransaction(z2);
            return z2;
        } catch (Throwable th2) {
            th = th2;
            databaseWrapper.endTransaction(z);
            throw th;
        }
    }

    public boolean updateSeriesNewnessTimestamp(String seriesId) {
        DatabaseWrapper databaseWrapper = this.mDatabaseWrapperProvider.getDatabaseWrapper();
        databaseWrapper.beginTransaction();
        try {
            try {
                databaseWrapper.execSQL("UPDATE PODCAST_SERIES SET NewnessTimestampMillis=COALESCE((SELECT MAX(PublicationTimestampMillis) FROM PODCAST_EPISODE WHERE SeriesSourceId=PODCAST_SERIES.SourceId),0) WHERE SourceId=?", new String[]{seriesId});
                databaseWrapper.endTransaction(true);
                return true;
            } catch (SQLException e) {
                String valueOf = String.valueOf(seriesId);
                Log.e("PodcastSeriesDbRepo", valueOf.length() != 0 ? "Failed to update series newness for ".concat(valueOf) : new String("Failed to update series newness for "), e);
                databaseWrapper.endTransaction(false);
                return false;
            }
        } catch (Throwable th) {
            databaseWrapper.endTransaction(false);
            throw th;
        }
    }

    public boolean updateAllSeriesNewnessTimestamp() {
        DatabaseWrapper databaseWrapper = this.mDatabaseWrapperProvider.getDatabaseWrapper();
        databaseWrapper.beginTransaction();
        boolean z = false;
        try {
            try {
                databaseWrapper.execSQL("UPDATE PODCAST_SERIES SET NewnessTimestampMillis=COALESCE((SELECT MAX(PublicationTimestampMillis) FROM PODCAST_EPISODE WHERE SeriesSourceId=PODCAST_SERIES.SourceId),0)");
                z = true;
            } catch (SQLException e) {
                Log.e("PodcastSeriesDbRepo", "Failed to update all series' newness.", e);
            }
            return z;
        } finally {
            databaseWrapper.endTransaction(false);
        }
    }
}
