package com.google.android.music.provider.contracts;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.music.store.MusicContent;

/* loaded from: classes2.dex */
public final class PodcastSeriesContract {
    public static String convertToContentProviderString(long sortType) {
        int i = (int) sortType;
        if (i != 0) {
            if (i == 1) {
                return "reverseChronological";
            }
            throw new IllegalArgumentException("Invalid Schema.SortType supplied to conversion method.");
        }
        return "chronological";
    }

    public static long convertToSchemaSortType(String sortType) {
        if ("chronological".equals(sortType)) {
            return 0L;
        }
        if ("reverseChronological".equals(sortType)) {
            return 1L;
        }
        throw new IllegalArgumentException("Invalid sort type string supplied to conversion method.");
    }

    public static Uri getSeriesUri(String seriesId) {
        if (TextUtils.isEmpty(seriesId)) {
            throw new IllegalArgumentException("Empty series id");
        }
        return MusicContent.CONTENT_URI.buildUpon().appendPath("podcast").appendPath("series").appendPath(seriesId).build();
    }

    public static Uri getSeriesLocalStatusUri(String seriesId) {
        return getSeriesUri(seriesId).buildUpon().appendQueryParameter("localStatus", "true").build();
    }

    public static Uri getBrowseUri(String browseId) {
        if (TextUtils.isEmpty(browseId)) {
            throw new IllegalArgumentException("Empty browse id");
        }
        return MusicContent.CONTENT_URI.buildUpon().appendPath("podcast").appendPath("series").appendQueryParameter("type", "browse").appendQueryParameter("id", browseId).build();
    }

    public static Uri getSubscribeUri(String seriesId, boolean download, boolean notify, String sortType) {
        if (TextUtils.isEmpty(seriesId)) {
            throw new IllegalArgumentException("Empty series id");
        }
        return MusicContent.CONTENT_URI.buildUpon().appendPath("podcast").appendPath("series").appendPath(seriesId).appendQueryParameter("action", "subscribe").appendQueryParameter("autodownload", download ? "true" : "false").appendQueryParameter("notify", notify ? "true" : "false").appendQueryParameter("sortType", sortType).build();
    }

    public static Uri getUnsubscribeUri(String seriesId) {
        if (TextUtils.isEmpty(seriesId)) {
            throw new IllegalArgumentException("Empty series id");
        }
        return MusicContent.CONTENT_URI.buildUpon().appendPath("podcast").appendPath("series").appendPath(seriesId).appendQueryParameter("action", "unsubscribe").build();
    }

    public static Uri getSubscribedAndPinnedSeriesUri() {
        return MusicContent.CONTENT_URI.buildUpon().appendPath("podcast").appendPath("series").appendQueryParameter("type", "subscribedPinned").build();
    }

    public static Uri getNewnessTimestampUpdateUriForAllSeries() {
        Uri.Builder buildUpon = MusicContent.CONTENT_URI.buildUpon();
        buildUpon.appendPath("podcast");
        buildUpon.appendPath("series");
        buildUpon.appendQueryParameter("action", "updateNewness");
        return buildUpon.build();
    }
}
