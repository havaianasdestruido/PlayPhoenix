package com.google.android.music.provider.contracts;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.music.store.MusicContent;

/* loaded from: classes2.dex */
public final class PodcastEpisodeContract {
    public static Uri getEpisodesListBaseUri() {
        return MusicContent.CONTENT_URI.buildUpon().appendPath("podcast").appendPath("episode").build();
    }

    public static Uri getEpisodesBySeriesUri(String seriesId) {
        if (TextUtils.isEmpty(seriesId)) {
            throw new IllegalArgumentException("Empty series id");
        }
        return MusicContent.CONTENT_URI.buildUpon().appendPath("podcast").appendPath("episode").appendPath("byseries").appendPath(seriesId).build();
    }

    public static Uri getEpisodesByPodlistUri(String podlistId) {
        if (TextUtils.isEmpty(podlistId)) {
            throw new IllegalArgumentException("Emptry podlist id");
        }
        return MusicContent.CONTENT_URI.buildUpon().appendPath("podcast").appendPath("episode").appendPath("bypodlist").appendPath(podlistId).build();
    }

    public static Uri getEpisodeUri(String episodeId) {
        if (TextUtils.isEmpty(episodeId)) {
            throw new IllegalArgumentException("Empty episode id");
        }
        return MusicContent.CONTENT_URI.buildUpon().appendPath("podcast").appendPath("episode").appendPath("byid").appendPath(episodeId).build();
    }
}
