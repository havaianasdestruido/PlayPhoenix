package com.google.android.music.provider.contracts;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import com.google.android.music.store.MusicContent;
import com.google.common.base.Preconditions;

/* loaded from: classes2.dex */
public final class InnerjamDismissalsContract {
    private static Uri getInnerjamUri() {
        return Uri.withAppendedPath(MusicContent.CONTENT_URI, "innerjam");
    }

    private static Uri getListenNowBaseUri() {
        return Uri.withAppendedPath(getInnerjamUri(), "listen_now");
    }

    public static Uri getListenNowDismissalUri() {
        return getListenNowBaseUri().buildUpon().appendPath("dismiss").build();
    }

    public static void dismissInnerjamItem(Context context, String logToken, String dismissalToken, String dismissalKey) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(logToken);
        Preconditions.checkNotNull(dismissalToken);
        Preconditions.checkNotNull(dismissalKey);
        ContentValues contentValues = new ContentValues();
        contentValues.put("dismissId", dismissalKey);
        contentValues.put("logToken", logToken);
        contentValues.put("dismissToken", dismissalToken);
        context.getContentResolver().insert(getListenNowDismissalUri(), contentValues);
    }
}
