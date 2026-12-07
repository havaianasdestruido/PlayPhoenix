package com.google.android.music.utils;

import android.content.ContentValues;
import android.content.Context;
import android.util.Log;
import com.google.android.music.cloudclient.LegacyJsonUtils;
import com.google.android.music.cloudclient.PodcastBrowseHierarchyJson;
import com.google.android.music.medialist.PodcastSeriesEpisodeList;
import com.google.android.music.medialist.SinglePodcastEpisodeList;
import com.google.android.music.provider.contracts.PodcastEpisodeContract;
import com.google.android.music.provider.contracts.PodcastSeriesContract;
import com.google.android.music.store.DatabaseWrapper;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async.AsyncRunner;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class PodcastUtils {
    public static final long SKIP_FWD_MS = TimeUnit.SECONDS.toMillis(30);
    public static final long SKIP_BACK_MS = TimeUnit.SECONDS.toMillis(-10);

    public static void manageSubscription(Context context, PodcastSeriesEpisodeList songList) {
        new PodcastDialogProvider(context, songList).showSubscribeDialog();
    }

    public static void manageSubscriptionForEpisode(final Context context, final SinglePodcastEpisodeList songList) {
        MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.utils.PodcastUtils.1
            private PodcastSeriesEpisodeList mPodcastSeriesEpisodeList;

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void backgroundTask() {
                this.mPodcastSeriesEpisodeList = new PodcastSeriesEpisodeList(PodcastUtils.getSeriesIdForEpisode(context, songList.getNautilusId()));
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void taskCompleted() {
                if (!MusicUtils.isContextValid(context)) {
                    return;
                }
                PodcastUtils.manageSubscription(context, this.mPodcastSeriesEpisodeList);
            }
        });
    }

    public static boolean isSeriesSubscribed(Context context, String seriesId) {
        MusicUtils.assertNotMainThread();
        boolean z = false;
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            columnIndexableCursor = MusicUtils.safeQuery(context, PodcastSeriesContract.getSeriesLocalStatusUri(seriesId), new String[]{"series_subscribed"}, null, null, null);
            if (columnIndexableCursor.moveToFirst() && !columnIndexableCursor.isNull("series_subscribed")) {
                if (columnIndexableCursor.getInt("series_subscribed") == 1) {
                    z = true;
                }
            }
            return z;
        } catch (MusicUtils.QueryException e) {
            String valueOf = String.valueOf(seriesId);
            Log.e("PodcastUtils", valueOf.length() != 0 ? "Unable to retrieve subscription state for series: ".concat(valueOf) : new String("Unable to retrieve subscription state for series: "), e);
            return false;
        } finally {
            IOUtils.safeClose(columnIndexableCursor);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.io.Closeable] */
    public static String getSeriesIdForEpisode(Context context, String episodeId) {
        ColumnIndexableCursor columnIndexableCursor;
        MusicUtils.assertNotMainThread();
        try {
            try {
                columnIndexableCursor = MusicUtils.safeQuery(context, PodcastEpisodeContract.getEpisodeUri(episodeId), new String[]{"episode_series_id"}, null, null, null);
            } catch (MusicUtils.QueryException e) {
                e = e;
                columnIndexableCursor = null;
            } catch (Throwable th) {
                th = th;
                IOUtils.safeClose((java.io.Closeable) null);
                throw th;
            }
            try {
                if (false) { throw (MusicUtils.QueryException) null; }
                if (columnIndexableCursor.moveToFirst()) {
                    String string = columnIndexableCursor.getString("episode_series_id", (String) null);
                    IOUtils.safeClose(columnIndexableCursor);
                    return string;
                }
            } catch (MusicUtils.QueryException e) {
                String valueOf = String.valueOf(episodeId);
                Log.e("PodcastUtils", valueOf.length() != 0 ? "Unable to retrieve podcast series id for episode: ".concat(valueOf) : new String("Unable to retrieve podcast series id for episode: "), e);
                IOUtils.safeClose(columnIndexableCursor);
                return null;
            }
            IOUtils.safeClose(columnIndexableCursor);
            return null;
        } catch (Throwable th) {
            IOUtils.safeClose((java.io.Closeable) null);
            if (th instanceof RuntimeException) { throw (RuntimeException) th; } if (th instanceof Error) { throw (Error) th; } throw new RuntimeException(th);
        }
    }

    public static void updateAllSeriesNewness(final Context context) {
        MusicUtils.assertNotMainThread();
        context.getContentResolver().update(PodcastSeriesContract.getNewnessTimestampUpdateUriForAllSeries(), new ContentValues(), null, null);
    }

    public static int setEpisodeKeepOff(DatabaseWrapper db, long dbEpisodeId, boolean keepOff) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("KeepOff", Integer.valueOf(keepOff ? 1 : 0));
        return db.update("PODCAST_EPISODE", contentValues, "Id=?", new String[]{Long.toString(dbEpisodeId)});
    }

    public static PodcastBrowseHierarchyJson getBrowseHierarchy() {
        try {
            String podcastBrowseTopLevelCategories = ConfigUtils.getPodcastBrowseTopLevelCategories();
            if (podcastBrowseTopLevelCategories == null) {
                return new PodcastBrowseHierarchyJson();
            }
            return (PodcastBrowseHierarchyJson) LegacyJsonUtils.parseFromJsonString(PodcastBrowseHierarchyJson.class, podcastBrowseTopLevelCategories);
        } catch (IOException e) {
            Log.e("PodcastUtils", "Error parsing browse groups.  Returning empty hierarchy.", e);
            return new PodcastBrowseHierarchyJson();
        }
    }
}
