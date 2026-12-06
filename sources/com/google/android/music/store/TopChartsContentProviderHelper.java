package com.google.android.music.store;

import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.cloudclient.AlbumJson;
import com.google.android.music.cloudclient.GetTopChartResponse;
import com.google.android.music.cloudclient.MusicCloud;
import com.google.android.music.cloudclient.TopChartHeaderJson;
import com.google.android.music.store.MusicContent;
import com.google.android.music.sync.google.model.Track;
import com.google.android.music.utils.DebugUtils;
import java.io.IOException;
import java.util.List;

/* loaded from: classes2.dex */
public class TopChartsContentProviderHelper {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.CONTENT_PROVIDER);
    private ContentCache mContentCache;
    private Context mContext;
    private MusicCloud mMusicCloud;

    public TopChartsContentProviderHelper(Context context, ContentCache contentCache, MusicCloud musicCloud) {
        this.mContext = context;
        this.mContentCache = contentCache;
        this.mMusicCloud = musicCloud;
    }

    public Cursor query(Uri uri, String[] projection) {
        String queryParameter = uri.getQueryParameter("genreid");
        GetTopChartResponse topCharts = getTopCharts(queryParameter);
        if (topCharts == null || topCharts.mTopChart == null || topCharts.mTopChart.isEmpty()) {
            Log.w("MusicTopCharts", "Empty response for top charts request");
            invalidateCache(queryParameter);
            return createMatrixCursor(projection);
        }
        String lastPathSegment = uri.getLastPathSegment();
        MatrixCursor createMatrixCursor = createMatrixCursor(projection);
        List<Track> list = topCharts.mTopChart.mTracks;
        List<AlbumJson> list2 = topCharts.mTopChart.mAlbums;
        TopChartHeaderJson topChartHeaderJson = topCharts.mTopChartHeader;
        if ("album".equals(lastPathSegment)) {
            if (list2 != null) {
                for (AlbumJson albumJson : list2) {
                    createMatrixCursor.addRow(ProjectionUtils.project(albumJson, projection));
                }
            }
        } else if ("track".equals(lastPathSegment)) {
            if (list != null) {
                for (Track track : list) {
                    createMatrixCursor.addRow(ProjectionUtils.project(track, projection));
                }
            }
        } else if (!"top_chart_header".equals(lastPathSegment)) {
            String valueOf = String.valueOf(lastPathSegment);
            Log.w("MusicTopCharts", valueOf.length() != 0 ? "invalid type for top charts : ".concat(valueOf) : new String("invalid type for top charts : "));
        } else if (topChartHeaderJson != null) {
            createMatrixCursor.addRow(ProjectionUtils.project(topChartHeaderJson, projection));
        }
        return createMatrixCursor;
    }

    private GetTopChartResponse getTopCharts(String genreId) {
        GetTopChartResponse topChartsResponse = this.mContentCache.getTopChartsResponse(genreId);
        if (topChartsResponse == null) {
            try {
                if (TextUtils.isEmpty(genreId)) {
                    topChartsResponse = this.mMusicCloud.getTopCharts();
                } else {
                    topChartsResponse = this.mMusicCloud.getTopChartsForGenre(genreId);
                }
                this.mContentCache.putTopChartsResponse(genreId, topChartsResponse);
            } catch (IOException e) {
                Log.w("MusicTopCharts", e.getMessage(), e);
            } catch (InterruptedException e2) {
                Log.w("MusicTopCharts", e2.getMessage(), e2);
            }
        }
        return topChartsResponse;
    }

    private void invalidateCache(String genreId) {
        this.mContentCache.removeTopChartsResponse(genreId);
    }

    private MatrixCursor createMatrixCursor(String[] projection) {
        MatrixCursor matrixCursor = new MatrixCursor(projection);
        matrixCursor.setNotificationUri(this.mContext.getContentResolver(), MusicContent.TopCharts.CONTENT_URI);
        return matrixCursor;
    }
}
