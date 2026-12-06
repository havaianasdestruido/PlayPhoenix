package com.google.android.music.provider.contracts;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.music.store.MusicContent;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Longs;
import java.util.List;

/* loaded from: classes2.dex */
public final class AudioContract {
    public static final Uri CONTENT_URI = Uri.withAppendedPath(MusicContent.CONTENT_URI, "audio");

    public static Uri getAudioUri(long id) {
        if (id > 0) {
            return ContentUris.withAppendedId(CONTENT_URI, id);
        }
        StringBuilder sb = new StringBuilder(37);
        sb.append("Invalid audio id:");
        sb.append(id);
        throw new IllegalArgumentException(sb.toString());
    }

    public static Uri getNautilusAudioUri(String nautilusId) {
        if (!TextUtils.isEmpty(nautilusId)) {
            return CONTENT_URI.buildUpon().appendPath(nautilusId).build();
        }
        String valueOf = String.valueOf(nautilusId);
        throw new IllegalArgumentException(valueOf.length() != 0 ? "Invalid audio id:".concat(valueOf) : new String("Invalid audio id:"));
    }

    public static Uri getSelectedAudioUri(long[] ids) {
        if (ids == null || ids.length < 1) {
            throw new IllegalArgumentException("Empty list of selected ids");
        }
        Uri.Builder buildUpon = CONTENT_URI.buildUpon();
        buildUpon.appendPath("selected");
        buildUpon.appendPath(Longs.join(",", ids));
        return buildUpon.build();
    }

    public static Uri getSelectedAudioUri(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            throw new IllegalArgumentException("Empty list of selected ids");
        }
        Uri.Builder buildUpon = CONTENT_URI.buildUpon();
        buildUpon.appendPath("selected");
        buildUpon.appendPath(TextUtils.join(",", ids));
        return buildUpon.build();
    }

    public static Uri getNautilusSelectedAudioUri(String[] ids) {
        if (ids == null || ids.length < 1) {
            throw new IllegalArgumentException("Empty list of selected ids");
        }
        Uri.Builder buildUpon = CONTENT_URI.buildUpon();
        buildUpon.appendPath("selected");
        buildUpon.appendPath(TextUtils.join(",", ids));
        return buildUpon.build();
    }

    public static Uri getAudioSorted(String sortParam) {
        if (TextUtils.isEmpty(sortParam)) {
            return CONTENT_URI;
        }
        return CONTENT_URI.buildUpon().appendQueryParameter("order", sortParam).build();
    }

    public static boolean hasAudio(Context context) {
        return MusicContent.existsContent(context, CONTENT_URI, new String[]{"_id"}, false, false);
    }

    public static boolean hasFilteredAudio(Context context) {
        return MusicContent.existsContent(context, CONTENT_URI, new String[]{"_id"}, true, false);
    }

    public static boolean hasServerAudio(Context context) {
        Uri.Builder buildUpon = CONTENT_URI.buildUpon();
        buildUpon.appendQueryParameter("hasServerAudio", String.valueOf(true));
        return MusicContent.existsContent(context, buildUpon.build(), new String[]{"_id"}, false, true);
    }

    public static void setRating(ContentResolver resolver, long audioId, int rating) {
        ContentValues contentValues = new ContentValues(1);
        contentValues.put("Rating", Integer.valueOf(rating));
        resolver.update(getAudioUri(audioId), contentValues, null, null);
    }

    public static Uri getTrackUriByMetajamId(String trackMetajamId) {
        return getTrackUri("metajamId", trackMetajamId);
    }

    public static Uri getTrackUriBySourceId(String sourceId) {
        return getTrackUri("sourceId", sourceId);
    }

    private static Uri getTrackUri(String extraKey, String trackId) {
        if (TextUtils.isEmpty(trackId)) {
            String valueOf = String.valueOf(trackId);
            throw new IllegalArgumentException(valueOf.length() != 0 ? "Invalid track id: ".concat(valueOf) : new String("Invalid track id: "));
        }
        Uri.Builder buildUpon = CONTENT_URI.buildUpon();
        buildUpon.appendQueryParameter(extraKey, trackId);
        buildUpon.appendQueryParameter("filter", MusicContent.PARAM_FILTER_USER_ALL);
        return buildUpon.build();
    }

    public static String getArtForTrack(Context context, String sourceId) {
        String string;
        Preconditions.checkNotNull(sourceId);
        ColumnIndexableCursor query = MusicUtils.query(context, CONTENT_URI, new String[]{"AlbumArtLocation"}, "SourceId=?", new String[]{sourceId}, null, false, true);
        if (query != null) {
            try {
                if (query.moveToFirst() && !query.isNull(0)) {
                    string = query.getString(0);
                    return string;
                }
            } finally {
                IOUtils.safeClose(query);
            }
        }
        string = null;
        return string;
    }
}
