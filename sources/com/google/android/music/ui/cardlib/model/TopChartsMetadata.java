package com.google.android.music.ui.cardlib.model;

import android.content.Context;
import com.google.android.music.store.MusicContent;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;

/* loaded from: classes2.dex */
public class TopChartsMetadata {
    private final String mGenreId;
    private final String mHeaderArtUrl;

    private TopChartsMetadata(final String genreId, final String headerArtUrl) {
        this.mGenreId = genreId;
        this.mHeaderArtUrl = headerArtUrl;
    }

    public String getHeaderArtUrl() {
        return this.mHeaderArtUrl;
    }

    public String getGenreId() {
        return this.mGenreId;
    }

    public static TopChartsMetadata getForGenreId(final Context context, final String genreId) {
        try {
            ColumnIndexableCursor query = MusicUtils.query(context, MusicContent.TopCharts.getTopChartUri("top_chart_header", genreId), new String[]{"header_art_url"}, null, null, null);
            String str = "";
            if (query != null && query.moveToFirst()) {
                str = query.getString("header_art_url", "");
            }
            TopChartsMetadata topChartsMetadata = new TopChartsMetadata(genreId, str);
            IOUtils.safeClose(query);
            return topChartsMetadata;
        } catch (Throwable th) {
            IOUtils.safeClose(null);
            throw th;
        }
    }
}
