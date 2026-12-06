package com.google.android.music.provider.contracts;

import android.net.Uri;
import android.text.TextUtils;

/* loaded from: classes2.dex */
public final class BrowseStationContract {
    public static Uri getStationsUri(String categoryId) {
        if (TextUtils.isEmpty(categoryId)) {
            throw new IllegalArgumentException("Empty station category id");
        }
        Uri.Builder buildUpon = BrowseStationCategoryContract.CONTENT_URI.buildUpon();
        buildUpon.appendPath("radio_stations");
        buildUpon.appendPath(categoryId);
        return buildUpon.build();
    }
}
