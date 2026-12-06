package com.google.android.music.provider.contracts;

import android.net.Uri;
import com.google.android.music.store.MusicContent;

/* loaded from: classes2.dex */
public final class SearchSuggestContract {
    public static final Uri SUGGESTION_CONTENT_URI = Uri.withAppendedPath(MusicContent.CONTENT_URI, "searchsuggest");

    public static Uri getLocalSuggestionsUri(String searchString) {
        return SUGGESTION_CONTENT_URI.buildUpon().appendPath("local").appendPath(searchString).build();
    }

    public static Uri getRemoteSuggestionUri(String searchString) {
        return SUGGESTION_CONTENT_URI.buildUpon().appendPath("remote").appendPath(searchString).build();
    }
}
