package com.google.android.music.provider.contracts;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.music.store.MusicContent;

/* loaded from: classes2.dex */
public final class GenreContract {
    public static final Uri CONTENT_URI = Uri.withAppendedPath(MusicContent.CONTENT_URI, "genres");

    public static Uri getGenreUri(Long genreId) {
        if (genreId != null && genreId.longValue() > 0) {
            return Uri.withAppendedPath(CONTENT_URI, Long.toString(genreId.longValue()));
        }
        return CONTENT_URI;
    }

    public static Uri getGenreMembersUri(long genreId, String sortParam) {
        Uri.Builder buildUpon = Uri.withAppendedPath(getGenreUri(Long.valueOf(genreId)), "members").buildUpon();
        if (!TextUtils.isEmpty(sortParam)) {
            buildUpon.appendQueryParameter("order", sortParam);
        }
        return buildUpon.build();
    }

    public static Uri getAlbumsOfGenreUri(long genreId) {
        if (genreId < 0) {
            StringBuilder sb = new StringBuilder(37);
            sb.append("Invalid genreId: ");
            sb.append(genreId);
            throw new IllegalArgumentException(sb.toString());
        }
        Uri.Builder buildUpon = CONTENT_URI.buildUpon();
        buildUpon.appendPath(Long.toString(genreId));
        buildUpon.appendPath("album");
        return buildUpon.build();
    }
}
